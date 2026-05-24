package GP2.transaction.checksum;

import java.util.Map;

import GP2.person.action.TransactionType;
import GP2.person.model.Person;
import GP2.utils.amount.AmountUtils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class TransactionChecksumCalculator {
    private static final Logger logger = LogManager.getLogger(TransactionChecksumCalculator.class);

    public CheckSums calculate(Map<String, Person> people, TransactionType transactionType) {
        Double fromTotal = 0.0d;
        Double toTotal = 0.0d;
        Double spentTotal = 0.0d;
        Double paidTotal = 0.0d;
        Double individualIn = 0.0d;
        Double individualOut = 0.0d;

        for (Person person : people.values()) {
            if (!person.isActive()) {
                continue;
            }

            fromTotal += person.m_amount.get(Person.AccountEntry.FROM);
            toTotal += person.m_amount.get(Person.AccountEntry.TO);

            if (transactionType != TransactionType.CLEARING) {
                spentTotal += person.m_amount.get(Person.AccountEntry.SPENT);
                paidTotal += person.m_amount.get(Person.AccountEntry.PAID);
            }
            Double transactionSum = (person.m_amount.get(Person.AccountEntry.FROM) + ((-1)*person.m_amount.get(Person.AccountEntry.TO))) ;
            person.incAmount(Person.AccountEntry.OWE_OWED, transactionSum);

            individualIn = person.m_amount.get(Person.AccountEntry.OWE_OWED)
                    + person.m_amount.get(Person.AccountEntry.SPENT);
            individualOut = person.m_amount.get(Person.AccountEntry.PAID);
        }

        Double transactionChecksum = AmountUtils.truncateToTwoDecimals(fromTotal - toTotal);
        Double groupTotalsChecksum = AmountUtils.truncateToTwoDecimals(spentTotal - paidTotal); 
        Double individualChecksum = AmountUtils.truncateToTwoDecimals(individualIn - individualOut); 

        return new CheckSums(
            transactionChecksum,
            groupTotalsChecksum,
            individualChecksum);
        }

    @SuppressWarnings("unused")
    @Deprecated
    private Double randomizeChecksum(Double checksum) {
        // Add a small random value to the checksum to simulate minor floating-point variations
        Double randomNoise = (Math.random() + 0.5f) ;//* 0.01d; // Random value between -0.000005 and 0.000005
        return checksum + randomNoise;
    }    
}
