package GP2.transaction.allocation;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import GP2.context.AppContextProvider;
import GP2.input.InputProcessor;
import GP2.input.parser.FromToTokens;
import GP2.person.action.TransactionType;
import GP2.transaction.Transaction;
import GP2.transaction.Transaction.TransactionDirection;
import GP2.utils.amount.AmountUtils;

public class AmountAllocations extends AmountAllocationsBase {
    private static final Logger logger = LogManager.getLogger(AmountAllocations.class);

    InputProcessor          iProcessor = new InputProcessor();

    AllAllocation           allAllocation ;
    RemainderAllocation     remAllocation ;
    IndividualAllocation    indivAllocation ;

    public AmountAllocations(TransactionDirection td, String gName, String in, Double amt, TransactionType tt) {
        allAllocation = new AllAllocation(td, gName, tt);
        remAllocation = new RemainderAllocation(td, gName, tt);
        indivAllocation = new IndividualAllocation(td, gName, tt);

        int numActive = AppContextProvider.instance().groups().get(gName).getAllActiveCount(gName);

        String s = percentageToAmounts(amt, in) ;
        iProcessor.processFrTo("", 0, amt, numActive, s) ;
    }

    private String percentageToAmounts(Double amt, String in) {
		if (in.indexOf(FromToTokens.PERCENTAGE) == -1) return in;
		return AmountUtils.stripPercentage(amt, in) ;
	}

    public void process() {
        try {
            allAllocation.process(iProcessor);
            remAllocation.process(iProcessor);
            indivAllocation.process(iProcessor);
        } catch (Exception e) {
            logger.error("Error occurred during amountAllocations process: {}", e.getMessage(), e);
        }
    }
}
