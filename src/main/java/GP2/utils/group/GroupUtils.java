package GP2.utils.group;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import GP2.utils.Constants;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;

public final class GroupUtils {
    private static final Logger logger = LogManager.getLogger(GroupUtils.class);

    private GroupUtils() {
    }

    public static List<String> sortWithDefaultGroupFirst(Set<String> groups) {
        List<String> sortedGroups = new ArrayList<>(groups);

        try {
            final String defaultGroup = Constants._DEFAULT_GROUP;

            if (!groups.contains(defaultGroup)) {
                Collections.sort(sortedGroups);
                return sortedGroups;
            }

            sortedGroups.remove(defaultGroup);
            Collections.sort(sortedGroups);

            List<String> result = new ArrayList<>(groups.size());
            result.add(defaultGroup);
            result.addAll(sortedGroups);
            return result;
        } catch (Exception e) {
            logger.error("Error occurred during sortWithDefaultGroupFirst", e);
            return sortedGroups;
        }
    }
}