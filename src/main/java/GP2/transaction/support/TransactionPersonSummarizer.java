package GP2.transaction.support;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import GP2.person.model.Person;
import GP2.transaction.checksum.CheckSums;

public class TransactionPersonSummarizer {
    private static final Logger logger = LogManager.getLogger(TransactionPersonSummarizer.class);

    public void update(Person person, CheckSums checkSums) {
        person.m_amount.put(Person.AccountEntry.checksumTRANSACTION, checkSums.getTransactionChecksum());
        person.m_amount.put(Person.AccountEntry.checksumGROUPTOTALS, checkSums.getGroupTotalsChecksum());
        person.m_amount.put(Person.AccountEntry.checksumINDIVIDUALTOTALS, checkSums.getIndividualTotalsChecksum());
    }
}

