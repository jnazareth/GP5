package GP2.transaction.support;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import GP2.group.model.Groups;
import GP2.transaction.checksum.CheckSums;

public class TransactionSettingsUpdater {
    private static final Logger logger = LogManager.getLogger(TransactionSettingsUpdater.class);    

    public void update(Groups.Group group, CheckSums checkSums) {
        if (group == null || checkSums == null) {
            logger.warn("Skipped checksum update because group or checkSums was null");
            return;
        }

        boolean transactionFailed = checkSums.hasTransactionChecksumError();
        boolean groupTotalsFailed = checkSums.hasGroupTotalsChecksumError();
        boolean individualTotalsFailed = checkSums.hasIndividualTotalsChecksumError();

        group.setChecksumResults(transactionFailed, groupTotalsFailed, individualTotalsFailed);
    }    
}
