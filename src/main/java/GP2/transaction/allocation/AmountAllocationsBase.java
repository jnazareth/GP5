package GP2.transaction.allocation;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import GP2.context.AppContextProvider;
import GP2.input.InputProcessor;
import GP2.input.model.FromToType;
import GP2.person.action.TransactionType;
import GP2.person.model.Person;
import GP2.transaction.Transaction;
import GP2.transaction.Transaction.TransactionDirection;

public abstract class AmountAllocationsBase {
	private static final Logger logger = LogManager.getLogger(AmountAllocationsBase.class);

	String                  m_groupName ;
    TransactionDirection    m_tDirection ;
    FromToType              m_keyAllocation;
	TransactionType			m_tType;

    protected void putIndivAmount(String sGroupName, Double fAmount, HashSet<String> indiv) {
		try {
			Map<String, Person> aGroup = AppContextProvider.instance().groups().get(sGroupName).getCollection() ;
			Set<String> keysPeople = aGroup.keySet();
	        for (String personName : keysPeople) {
				Person person = aGroup.get(personName);
				if ( !(indiv.contains(person.m_name)) ) continue ;
                if ((m_tDirection.compareTo(TransactionDirection.FROM) == 0)) person.incAmount(Person.AccountEntry.FROM, fAmount) ;
                if ((m_tDirection.compareTo(TransactionDirection.TO) == 0)) person.incAmount(Person.AccountEntry.TO, fAmount) ;
				if (((m_tDirection.compareTo(TransactionDirection.FROM) == 0)) && ((m_tType.compareTo(TransactionType.CLEARING) != 0))) {
                    person.incAmount(Person.AccountEntry.PAID, fAmount) ;
				}
				if (((m_tDirection.compareTo(TransactionDirection.TO) == 0)) && ((m_tType.compareTo(TransactionType.CLEARING) != 0))) {
                    person.incAmount(Person.AccountEntry.TRANSACTION, fAmount) ;
                    person.incAmount(Person.AccountEntry.SPENT, fAmount) ;
				}
				// checksumINDIVIDUALTOTALS bug 3/13
				if ((m_tType.compareTo(TransactionType.CLEARING) == 0)) {
					if ((m_tDirection.compareTo(TransactionDirection.FROM) == 0)) person.incAmount(Person.AccountEntry.PAID, fAmount) ;
					if ((m_tDirection.compareTo(TransactionDirection.TO) == 0)) person.incAmount(Person.AccountEntry.PAID, -1*fAmount) ;
				}
				aGroup.put(person.m_name, person) ;
			}
		} catch (Exception e) {
			logger.error("Error occurred in putIndivAmount for group: {}, amount: {}, individuals: {}", sGroupName, fAmount, indiv, e);
		}
	}

    protected void process(InputProcessor ip) {  
    }
}
