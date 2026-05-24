package GP2.account.processing;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import GP2.context.AppContextProvider;
import GP2.group.GroupProcessor;
import GP2.person.action.TransactionType;
import GP2.transaction.Transaction;

public class TransactionProcessor {
    private static final Logger logger = LogManager.getLogger(TransactionProcessor.class);

    public boolean process(int lineNo, String item, String desc, String amt, String from, String to, String group, String action) {
        try {
            GroupProcessor gp = new GroupProcessor();

            if (gp.doGroupAction(action, group).isSkipped()) return false;
            if (!AppContextProvider.instance().groups().get(group).isActive()) return false;

            Transaction transaction = new Transaction(group, from, to, amt, TransactionType.NORMAL);
            transaction.init();
            transaction.process();
            transaction.sum();

            return true;
        } catch (Exception e) {
            logger.error("Error processing transaction - Line: {}, Item: {}, Desc: {}, Amt: {}, From: {}, To: {}, Group: {}, Action: {}. Error: {}",
                    lineNo, item, desc, amt, from, to, group, action, e.getMessage(), e);
            return false;
        }
    }
}