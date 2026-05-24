package GP2.group.support;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import GP2.person.action.ActionTargetType;

import java.util.Set;

public class GroupActionReporter {
    private static final Logger logger = LogManager.getLogger(GroupActionReporter.class);

    public void reportMissingGroup(String groupName) {
        logger.warn("Group '{}' does not exist. Use: \"{} (*:group)\" to create", groupName, groupName);
    }

    public void reportMissingPerson(String personName) {
        logger.warn("Person '{}' does not exist. Use: \"{} (*:self)\" to create", personName, personName);
    }

    public void reportMissingTarget(ActionTargetType targetType, String name) {
        if (targetType == ActionTargetType.GROUP) {
            reportMissingGroup(name);
        } else if (targetType == ActionTargetType.SELF) {
            reportMissingPerson(name);
        } else {
            logger.warn("Missing target '{}' for targetType '{}'", name, targetType);
        }
    }

    public void reportMissingResolvedGroup(String resolvedGroup, Set<String> actionGroups) {
        logger.warn("Resolved group '{}' was not found in action groups {}. Add it under \"group\" to resolve.",
                resolvedGroup, actionGroups);
    }

    public void traceProcessingGroup(String groupName, boolean exists) {
        logger.trace("Processing actions for group '{}', exists: {}", groupName, exists);
    }

    public void errorProcessing(String action, String groupName, Exception e) {
        logger.error("Error occurred while processing group action. action: {}, group: {}", action, groupName, e);
    }

    public void errorHandler(String groupName, Exception e) {
        logger.error("Error occurred while handling action for group '{}'", groupName, e);
    }
}
