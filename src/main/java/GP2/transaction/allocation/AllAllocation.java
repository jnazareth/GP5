package GP2.transaction.allocation;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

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

public class AllAllocation extends AmountAllocationsBase {
	private static final Logger logger = LogManager.getLogger(AllAllocation.class);

	public AllAllocation(TransactionDirection td, String gName, TransactionType tt) {
        super.m_keyAllocation = FromToType.ALL;
        super.m_groupName = gName;
        super.m_tDirection = td;
		super.m_tType = tt;
	}

    protected void process(InputProcessor ip) {  
		try {
			FromToBucket bucket = ip.getInput().getBucket(super.m_keyAllocation) ;
			if (bucket == null) return ;

			Group g = AppContextProvider.instance().groups().get(super.m_groupName) ;
			Iterator<FromToEntry> iter = bucket.getEntries().iterator() ;
			while (iter.hasNext()) {
				FromToEntry na = iter.next();
				if (na.getAmount() == null) continue ;
				Double individualAmount  = na.getAmount() / bucket.getCount() ;
				super.putIndivAmount(super.m_groupName, individualAmount, g.getAllActive(super.m_groupName)) ;
			}
		} catch (Exception e) {
			logger.error("Error occurred during AllAllocation process for group: {}", super.m_groupName, e);
		}
    }
}
