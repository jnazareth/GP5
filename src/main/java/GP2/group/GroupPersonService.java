package GP2.group;

import GP2.context.AppContextProvider;
import GP2.person.model.Person;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public class GroupPersonService {

    public List<String> getSortedPersons(String groupName) {
        List<String> result = new ArrayList<>();

        Map<String, Person> group = AppContextProvider.instance()
                .groups()
                .get(groupName)
                .getCollection();

        List<String> keys = new ArrayList<>(group.keySet());
        Collections.sort(keys);

        for (String key : keys) {
            result.add(group.get(key).m_name);
        }

        return result;
    }
}