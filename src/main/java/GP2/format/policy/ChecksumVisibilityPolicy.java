package GP2.format.policy;

import GP2.context.AppContextProvider;
import GP2.group.model.Groups;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ChecksumVisibilityPolicy {
    private static final Logger logger = LogManager.getLogger(ChecksumVisibilityPolicy.class);    

    public boolean showTransactionChecksum(Groups.Group group) {
        return shouldShow(group != null && group.hasTransactionChecksumFailure());
    }

    public boolean showGroupTotalsChecksum(Groups.Group group) {
        return shouldShow(group != null && group.hasGroupTotalsChecksumFailure());
    }

    public boolean showIndividualTotalsChecksum(Groups.Group group) {
        return shouldShow(group != null && group.hasIndividualTotalsChecksumFailure());
    }

    private boolean shouldShow(boolean checksumFailed) {
        boolean suppressCS = AppContextProvider.instance().buildSettings().isSuppressCS();
        return !suppressCS || checksumFailed;
    }        
}