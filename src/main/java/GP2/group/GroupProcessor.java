package GP2.group;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import GP2.group.action.ActionClassifier;
import GP2.group.action.GroupActionProcessor;
import GP2.group.action.GroupActionResult;
import GP2.group.handler.GroupTargetActionHandler;
import GP2.group.handler.SelfTargetActionHandler;
import GP2.group.handler.XCurrencyActionHandler;
import GP2.group.repo.GroupRepository;
import GP2.group.support.GroupActionReporter;
import GP2.person.GPAction;
import GP2.person.action.ActionItem;
import GP2.utils.Constants;

import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;

public class GroupProcessor {
    private static final Logger logger = LogManager.getLogger(GroupProcessor.class);

    private final GroupRepository repository;
    private final GroupActionReporter reporter;
    private final ActionClassifier classifier;
    private final GroupActionProcessor processor;

    public GroupProcessor() {
        this.repository = new GroupRepository();
        this.reporter = new GroupActionReporter();
        this.classifier = new ActionClassifier();
        this.processor = new GroupActionProcessor(
                repository,
                reporter,
                classifier,
                Arrays.asList(
                        new GroupTargetActionHandler(),
                        new SelfTargetActionHandler(),
                        new XCurrencyActionHandler()
                )
        );
    }

    public GroupActionResult doGroupAction(String action, String requestedGroup) {
        try {
            String resolvedGroup =
                    (requestedGroup == null || requestedGroup.trim().isEmpty())
                            ? Constants._DEFAULT_GROUP
                            : requestedGroup;
            HashMap<String, LinkedHashSet<ActionItem>> actions =
                    GPAction.breakdownActions2(action, resolvedGroup);

            GroupActionResult result = processor.process(actions, resolvedGroup);
            validateResolvedGroupPresence(actions.keySet(), resolvedGroup);

            return result;
        } catch (Exception e) {
            reporter.errorProcessing(action, requestedGroup, e);
            return GroupActionResult.failed(
                    requestedGroup,
                    null,
                    "Unhandled exception while processing group action");
        }
    }

    private void validateResolvedGroupPresence(Set<String> actionGroups, String resolvedGroup) {
        if (!actionGroups.contains(resolvedGroup)) {
            reporter.reportMissingResolvedGroup(resolvedGroup, actionGroups);
        }
    }
}
