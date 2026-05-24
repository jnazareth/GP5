package GP2.transaction.checksum;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class CheckSums {
    private static final Logger logger = LogManager.getLogger(CheckSums.class);

    private final Double transactionChecksum;
    private final Double groupTotalsChecksum;
    private final Double individualTotalsChecksum;

    public CheckSums(Double transactionChecksum, Double groupTotalsChecksum, Double individualTotalsChecksum) {
        this.transactionChecksum = transactionChecksum;
        this.groupTotalsChecksum = groupTotalsChecksum;
        this.individualTotalsChecksum = individualTotalsChecksum;
    }

    public Double getTransactionChecksum() {
        return transactionChecksum;
    }

    public Double getGroupTotalsChecksum() {
        return groupTotalsChecksum;
    }

    public Double getIndividualTotalsChecksum() {
        return individualTotalsChecksum;
    }

    public boolean hasTransactionChecksumError() {
        return toleranceCheck(transactionChecksum);
    }

    public boolean hasGroupTotalsChecksumError() {
        return toleranceCheck(groupTotalsChecksum);
    }

    public boolean hasIndividualTotalsChecksumError() {
        return toleranceCheck(individualTotalsChecksum);
    }

    private boolean toleranceCheck(Double value) {
        return Math.abs(value) > 0.0001d;
    }

    @Override
    public String toString() {
        return String.format("CheckSums{transactionChecksum=%.4f, groupTotalsChecksum=%.4f, individualTotalsChecksum=%.4f}",
                transactionChecksum, groupTotalsChecksum, individualTotalsChecksum);
    }
}