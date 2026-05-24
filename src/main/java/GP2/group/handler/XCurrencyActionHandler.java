package GP2.group.handler;

import GP2.group.action.ActionProcessStatus;
import GP2.group.model.Groups.Group;
import GP2.group.repo.GroupRepository;
import GP2.person.action.ActionItem;
import GP2.xcur.CrossCurrency;

import java.util.EnumMap;

public class XCurrencyActionHandler implements ActionHandler {

    @Override
    public boolean supports(ActionItem item) {
        return item.getXCurrencyType() == CrossCurrency.XCurrencyType.XCurrency;
    }

    @Override
    public ActionProcessStatus handle(String groupName, ActionItem item, ActionHandlerContext context) {
        try {
            GroupRepository repository = context.getRepository();

            Group group = repository.getOrCreateGroup(groupName);
            for (EnumMap<CrossCurrency.XCurrencyProperties, String> props : item.getXCurrency().values()) {
                group.m_ccurrency = new CrossCurrency(props);
            }

            return ActionProcessStatus.COMPLETED;
        } catch (Exception e) {
            context.getReporter().errorHandler(groupName, e);
            return ActionProcessStatus.FAILED;
        }
    }
}
