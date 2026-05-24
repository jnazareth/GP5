package GP2.person.model;

import java.util.EnumMap;

import GP2.person.action.ActionState;
import GP2.person.action.ActionTargetType;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Person {
    private static final Logger logger = LogManager.getLogger(Person.class);

    public enum AccountEntry {
        FROM,
        TO,
        TRANSACTION,
        OWE_OWED,
        checksumTRANSACTION,
        SPENT,
        PAID,
        checksumGROUPTOTALS,
        checksumINDIVIDUALTOTALS;

        public static final int size;
        static {
            size = values().length;
        }
    }

    public String m_name;
    public EnumMap<AccountEntry, Double> m_amount = new EnumMap<>(AccountEntry.class);
    private ActionTargetType m_gType;
    private ActionState m_gState;

    private void initAmounts() {
        for (AccountEntry ae : AccountEntry.values()) {
            m_amount.put(ae, 0.0d);
        }
    }

    public Person() {
        m_name = "";
        initAmounts();
        m_gType = ActionTargetType.SELF;
        m_gState = ActionState.DISABLE;
    }

    public Person(String name, boolean active) {
        m_name = name;
        initAmounts();
        m_gType = ActionTargetType.SELF;
        m_gState = active ? ActionState.ENABLE : ActionState.DISABLE;
    }

    public Person(String name, ActionState state) {
        m_name = name;
        initAmounts();
        m_gType = ActionTargetType.SELF;
        m_gState = state;
    }

    public void setActionState(ActionState state) {
        m_gState = state;
    }

    public Double incAmount(AccountEntry ae, Double d) {
        return m_amount.put(ae, d + m_amount.get(ae));
    }

    public Double decAmount(AccountEntry ae, Double d) {
        return m_amount.put(ae, d - m_amount.get(ae));
    }

    public boolean isActive() {
        return m_gState.isActive();
    }

    public String getName() {
        return m_name;
    }

    @Override
    public String toString() {
        StringBuilder amounts = new StringBuilder();
        for (AccountEntry ae : AccountEntry.values()) {
            amounts.append(ae.ordinal())
                    .append("::")
                    .append(ae.name())
                    .append("::")
                    .append(m_amount.get(ae))
                    .append("\n");
        }
        return m_name + "," + amounts;
    }
}