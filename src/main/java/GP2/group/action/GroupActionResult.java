package GP2.group.action;

import GP2.person.action.TransactionType;

public class GroupActionResult {
    private final ActionProcessStatus status;
    private final TransactionType transactionType;
    private final String resolvedGroup;
    private final String message;

    public GroupActionResult(
            ActionProcessStatus status,
            TransactionType transactionType,
            String resolvedGroup,
            String message) {
        this.status = status;
        this.transactionType = transactionType;
        this.resolvedGroup = resolvedGroup;
        this.message = message;
    }

    public static GroupActionResult completed(String resolvedGroup) {
        return new GroupActionResult(ActionProcessStatus.COMPLETED, null, resolvedGroup, null);
    }

    public static GroupActionResult stopped(String resolvedGroup, TransactionType transactionType, String message) {
        return new GroupActionResult(ActionProcessStatus.STOPPED, transactionType, resolvedGroup, message);
    }

    public static GroupActionResult skipped(String resolvedGroup, TransactionType transactionType, String message) {
        return new GroupActionResult(ActionProcessStatus.SKIPPED, transactionType, resolvedGroup, message);
    }

    public static GroupActionResult failed(String resolvedGroup, TransactionType transactionType, String message) {
        return new GroupActionResult(ActionProcessStatus.FAILED, transactionType, resolvedGroup, message);
    }

    public ActionProcessStatus getStatus() {
        return status;
    }

    public TransactionType getTransactionType() {
        return transactionType;
    }

    public String getResolvedGroup() {
        return resolvedGroup;
    }

    public String getMessage() {
        return message;
    }

    public boolean isCompleted() {
        return status == ActionProcessStatus.COMPLETED;
    }

    public boolean isStopped() {
        return status == ActionProcessStatus.STOPPED;
    }

    public boolean isSkipped() {
        return status == ActionProcessStatus.SKIPPED;
    }

    public boolean isFailed() {
        return status == ActionProcessStatus.FAILED;
    }
}
