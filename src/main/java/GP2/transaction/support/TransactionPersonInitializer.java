package GP2.transaction.support;

import GP2.person.model.Person;

public class TransactionPersonInitializer {

    public void reset(Person person) {
        person.m_amount.put(Person.AccountEntry.FROM, 0.0d);
        person.m_amount.put(Person.AccountEntry.TO, 0.0d);
        person.m_amount.put(Person.AccountEntry.TRANSACTION, 0.0d);
        person.m_amount.put(Person.AccountEntry.checksumTRANSACTION, 0.0d);
        person.m_amount.put(Person.AccountEntry.checksumGROUPTOTALS, 0.0d);
        person.m_amount.put(Person.AccountEntry.checksumINDIVIDUALTOTALS, 0.0d);
    }
}
