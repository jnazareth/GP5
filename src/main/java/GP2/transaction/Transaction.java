package GP2.transaction;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Map;

import GP2.context.AppContextProvider;
import GP2.person.action.TransactionType;
import GP2.person.model.Person;
import GP2.transaction.allocation.AmountAllocations;
import GP2.transaction.checksum.CheckSums;
import GP2.transaction.checksum.TransactionChecksumCalculator;
import GP2.transaction.support.TransactionPersonInitializer;
import GP2.transaction.support.TransactionPersonSummarizer;
import GP2.transaction.support.TransactionSettingsUpdater;

public class Transaction {
    private static final Logger logger = LogManager.getLogger(Transaction.class);

    public enum TransactionDirection {
        FROM(0),
        TO(1);

        private final int value;

        TransactionDirection(int value) {
            this.value = value;
        }
    }

    private final String groupName;
    private final TransactionType transactionType;
    private final AmountAllocations fromAllocations;
    private final AmountAllocations toAllocations;

    private final TransactionPersonInitializer initializer = new TransactionPersonInitializer();
    private final TransactionChecksumCalculator checksumCalculator = new TransactionChecksumCalculator();
    private final TransactionPersonSummarizer summarizer = new TransactionPersonSummarizer();
    private final TransactionSettingsUpdater settingsUpdater = new TransactionSettingsUpdater();

    public Transaction(String groupName, String from, String to, String amount, TransactionType transactionType) {
        this.groupName = groupName;
        this.transactionType = transactionType;

        Double parsedAmount = parseAmount(amount, from, to);
        this.fromAllocations = new AmountAllocations(TransactionDirection.FROM, groupName, from, parsedAmount, transactionType);
        this.toAllocations = new AmountAllocations(TransactionDirection.TO, groupName, to, parsedAmount, transactionType);
    }

    public void init() {
        try {
            for (Person person : getGroupPeople().values()) {
                initializer.reset(person);
            }
        } catch (Exception e) {
            logger.error("Error occurred during Transaction init for group: {}", groupName, e);
        }
    }

    public void process() {
        try {
            fromAllocations.process();
            toAllocations.process();
        } catch (Exception e) {
            logger.error("Error occurred during Transaction process for group: {}", groupName, e);
        }
    }

    public void sum() {
        try {
            Map<String, Person> people = getGroupPeople();
            CheckSums checkSums = checksumCalculator.calculate(people, transactionType);

            for (Person person : people.values()) {
                if (!person.isActive()) {
                    continue;
                }
                summarizer.update(person, checkSums);
            }
            settingsUpdater.update(AppContextProvider.instance().groups().get(groupName), checkSums);
        } catch (Exception e) {
            logger.error("Error occurred during Transaction sum for group: {}", groupName, e);
        }
    }

    private Double parseAmount(String amount, String from, String to) {
        try {
            return Double.parseDouble(amount);
        } catch (NumberFormatException e) {
            logger.error("Error parsing amount: {} for group: {}, from: {}, to: {}, transaction type: {}",
                    amount, groupName, from, to, transactionType, e);
            return 0.0d;
        }
    }

    private Map<String, Person> getGroupPeople() {
        return AppContextProvider.instance().groups().get(groupName).getCollection();
    }
}
