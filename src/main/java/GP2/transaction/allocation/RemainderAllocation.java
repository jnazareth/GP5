package GP2.transaction.allocation;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.HashSet;
import java.util.Iterator;

import GP2.context.AppContextProvider;
import GP2.group.model.Groups.Group;
import GP2.input.InputProcessor;
import GP2.input.model.FromToBucket;
import GP2.input.model.FromToEntry;
import GP2.input.model.FromToType;
import GP2.person.action.TransactionType;
import GP2.transaction.Transaction;
import GP2.transaction.Transaction.TransactionDirection;

public class RemainderAllocation extends AmountAllocationsBase {
	private static final Logger logger = LogManager.getLogger(RemainderAllocation.class);

	public RemainderAllocation(TransactionDirection td, String gName, TransactionType tt) {
        super.m_keyAllocation = FromToType.REMAINDER;

        super.m_groupName = gName;
        super.m_tDirection = td;
		super.m_tType = tt;
	}

    private HashSet<String> getIndivInput(InputProcessor ip) {
		HashSet<String> indivInput = new HashSet<String>() ;
		FromToBucket bucket = ip.getInput().getBucket(FromToType.INDIVIDUAL) ;
		if (bucket != null) {
			Iterator<FromToEntry> iter = bucket.getEntries().iterator();
			while (iter.hasNext()) {
				FromToEntry na = iter.next();
				indivInput.add(na.getName()) ;
			}
		}
		return indivInput ;
	}

	private HashSet<String> getRemActive(HashSet<String> all, HashSet<String> indiv) {
		HashSet<String> diff = new HashSet<String>(all) ;
        diff.removeAll(indiv) ;
		return diff ;
	}

    protected void process(InputProcessor ip) {  
		try {
			FromToBucket bucket = ip.getInput().getBucket(super.m_keyAllocation) ;
			if (bucket == null) return ;

			HashSet<String> setRem = null ;
			int rSize = 1 ;
			try {	// prepare sets
                Group g = AppContextProvider.instance().groups().get(super.m_groupName) ;
        
				setRem = getRemActive(g.getAllActive(super.m_groupName), getIndivInput(ip));
				rSize = setRem.size() ;
			}  catch (Exception e) {
				logger.error("Error occurred during RemainderAllocation process for group: {}", super.m_groupName, e);
				return ;
			}
			Iterator<FromToEntry> iter = bucket.getEntries().iterator() ;
			while (iter.hasNext()) {
				FromToEntry na = iter.next();
				if (na.getAmount() == null) continue ;
				Double individualAmount = na.getAmount() / rSize ;
				super.putIndivAmount(super.m_groupName, individualAmount, setRem) ;
			}
		} catch (Exception e) {
			logger.error("Error occurred during RemainderAllocation process for group: {}", super.m_groupName, e);
		}
    }
}
