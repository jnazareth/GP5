package GP2.input.support;

import java.math.BigDecimal;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import GP2.input.model.FromToBucket;
import GP2.input.model.FromToEntry;
import GP2.input.model.FromToParseResult;
import GP2.input.model.FromToType;

public class FromToAllocator {
    private static final Logger logger = LogManager.getLogger(FromToAllocator.class);
    private static final BigDecimal TOLERANCE = BigDecimal.valueOf(0.01);

    public void allocate(FromToParseResult result, Double totalAmount, int totalActive) {
        if (result == null) {
            return;
        }

        assignCounts(result, totalActive);
        assignIndividualAmounts(result, totalAmount);
        assignRemainingAmounts(result, totalAmount);
        assignCounts(result, totalActive);
    }

    private void assignIndividualAmounts(FromToParseResult result, Double totalAmount) {
        FromToBucket all = result.getBucket(FromToType.ALL);
        FromToBucket rem = result.getBucket(FromToType.REMAINDER);

        if (all != null || rem != null) {
            return;
        }

        FromToBucket individual = result.getBucket(FromToType.INDIVIDUAL);
        if (individual == null) {
            return;
        }

        int nullCount = individual.getNullAmountCount();
        if (nullCount == 0) {
            return;
        }

        Double assigned = result.getTotalAmount(FromToType.INDIVIDUAL);
        Double eachAmount = (totalAmount - assigned) / nullCount;

        for (FromToEntry entry : individual.getMutableEntries()) {
            if (entry.getAmount() == null) {
                entry.setAmount(eachAmount);
            }
        }

        individual.setCount(individual.getCount() + nullCount);
    }

    private void assignRemainingAmounts(FromToParseResult result, Double totalAmount) {
        assignMissingAmount(result, FromToType.ALL, totalAmount);
        assignMissingAmount(result, FromToType.REMAINDER, totalAmount);
        assignMissingAmount(result, FromToType.INDIVIDUAL, totalAmount);

        BigDecimal allocated =
            BigDecimal.valueOf(result.getTotalAmount(FromToType.ALL))
                    .add(BigDecimal.valueOf(result.getTotalAmount(FromToType.REMAINDER)))
                    .add(BigDecimal.valueOf(result.getTotalAmount(FromToType.INDIVIDUAL)));

        BigDecimal diff = BigDecimal.valueOf(totalAmount).subtract(allocated).abs();
        if (diff.compareTo(TOLERANCE) > 0) {
            logger.warn("Amounts do not tally: {} <> {}, diff: {}", totalAmount, allocated, diff);
        }
    }

    private void assignMissingAmount(FromToParseResult result, FromToType type, Double totalAmount) {
        FromToBucket bucket = result.getBucket(type);
        if (bucket == null) {
            return;
        }

        for (FromToEntry entry : bucket.getMutableEntries()) {
            if (entry.getAmount() == null) {
                Double balance =
                        totalAmount
                        - result.getTotalAmount(FromToType.ALL)
                        - result.getTotalAmount(FromToType.REMAINDER)
                        - result.getTotalAmount(FromToType.INDIVIDUAL);

                entry.setAmount(balance);
            }
        }
    }

    private void assignCounts(FromToParseResult result, int totalActive) {
        int individualCount = 0;

        FromToBucket individual = result.getBucket(FromToType.INDIVIDUAL);
        if (individual != null) {
            boolean hasNull = false;
            for (FromToEntry entry : individual.getMutableEntries()) {
                if (entry.getAmount() == null) {
                    hasNull = true;
                    break;
                }
                individualCount++;
            }
            individual.setCount(hasNull ? 0 : individualCount);
        }

        FromToBucket remainder = result.getBucket(FromToType.REMAINDER);
        if (remainder != null) {
            remainder.setCount(totalActive - individualCount);
        }

        FromToBucket all = result.getBucket(FromToType.ALL);
        if (all != null) {
            all.setCount(totalActive);
        }
    }
}