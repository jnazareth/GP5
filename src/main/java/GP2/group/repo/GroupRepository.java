package GP2.group.repo;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import GP2.context.AppContextProvider;
import GP2.group.model.Groups;
import GP2.group.model.Groups.Group;
import GP2.person.model.Person;

import java.util.Map;
import java.util.Objects;

public class GroupRepository {
    private static final Logger logger = LogManager.getLogger(GroupRepository.class);

    public Group findGroup(String groupName) {
        try {
            if (AppContextProvider.instance().groups() == null) {
                return null;
            }
            return AppContextProvider.instance().groups().get(groupName);
        } catch (Exception e) {
            logger.error("Error occurred while finding group '{}'", groupName, e);
            return null;
        }
    }

    public boolean groupExists(String groupName) {
        return findGroup(groupName) != null;
    }

    public Group getOrCreateGroup(String groupName) {
        Objects.requireNonNull(groupName, "group name");

        Groups groups = AppContextProvider.instance().groups();
        if (groups == null) {
            throw new IllegalStateException("Groups collection is not initialized in AppContextProvider");
        }

        Group group = groups.get(groupName);
        if (group == null) {
            group = groups.new Group(groupName);
            groups.put(groupName, group);
        }
        return group;
    }

    public Person findPerson(String groupName, String personName) {
        try {
            Group group = findGroup(groupName);
            if (group == null) {
                return null;
            }

            Map<String, Person> people = group.getCollection();
            if (people == null) {
                return null;
            }

            return people.get(personName);
        } catch (Exception e) {
            logger.error("Error occurred while finding person '{}' in group '{}'", personName, groupName, e);
            return null;
        }
    }

    public boolean personExists(String groupName, String personName) {
        return findPerson(groupName, personName) != null;
    }
}
