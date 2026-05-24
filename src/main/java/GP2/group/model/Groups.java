package GP2.group.model;

import GP2.context.AppContextProvider;
import GP2.person.action.ActionState;
import GP2.person.action.ActionTargetType;
import GP2.person.model.Person;
import GP2.xcur.CrossCurrency;

import java.util.Map;
import java.util.Set;
import java.util.HashMap;
import java.util.HashSet;

public class Groups extends Object {
	private Map<String, Group> m_Groups = new HashMap<String, Group>(); // String/key = groupName

	public Group get(String group) {
		return m_Groups.get(group) ;
	}

	public void put(String g, Group ag) {
		m_Groups.put(g, ag);
	}

	public Set<String> keys() {
		return m_Groups.keySet();
	}

	public int size() {
		return m_Groups.size();
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("Groups{").append(System.lineSeparator());
		for (String key : m_Groups.keySet()) {
			sb.append(key).append("::").append(System.lineSeparator());
			Group aG = this.get(key);
			sb.append(aG).append(System.lineSeparator());
		}
		return sb.toString();
	}

// --------------------------------------------------------------------------------------
    public class Group extends HashMap<String, Person> {
		private Map<String, Person> m_aGroup = new HashMap<String, Person>() ;
        private ActionTargetType	m_gType ;
        public ActionState          m_gState ;
		public CrossCurrency		m_ccurrency ;
        public String				m_GroupName ;

        private boolean transactionChecksumFailed;
        private boolean groupTotalsChecksumFailed;
        private boolean individualTotalsChecksumFailed;

		public Group (String name) {
            m_GroupName = name; 
            m_gType = ActionTargetType.GROUP ;
            m_gState = ActionState.ADD;
        }

		public Person put(String s, Person p) {
			return m_aGroup.put(s, p) ;
		}

		public Map<String, Person> getCollection() {
			return m_aGroup;
		}

		public ActionTargetType getType() {
			return m_gType ;
		}

		public boolean isActive() {
			return m_gState.isActive();
		}

		public HashSet<String> getAllActive(String gName) {
			HashSet<String> allSet = new HashSet<String>() ;

			for (String keysPeople : m_aGroup.keySet()) {
				Person person = m_aGroup.get(keysPeople);
				if (person.isActive()) allSet.add(person.m_name) ;
			}
			return allSet ;	
		}

		public int getAllActiveCount(String gName) {
			return getAllActive(gName).size();
		}

		public void setActionState(ActionState state) {
			m_gState = state;
		}

		public void setChecksumResults(boolean transactionChecksumFailed,
                                       boolean groupTotalsChecksumFailed,
                                       boolean individualTotalsChecksumFailed) {
            this.transactionChecksumFailed = transactionChecksumFailed;
            this.groupTotalsChecksumFailed = groupTotalsChecksumFailed;
            this.individualTotalsChecksumFailed = individualTotalsChecksumFailed;
        }

        public boolean hasTransactionChecksumFailure() {
            return transactionChecksumFailed;
        }

        public boolean hasGroupTotalsChecksumFailure() {
            return groupTotalsChecksumFailed;
        }

        public boolean hasIndividualTotalsChecksumFailure() {
            return individualTotalsChecksumFailed;
        }

        public boolean showTransactionChecksum() {
            return shouldShowChecksum(transactionChecksumFailed);
        }

        public boolean showGroupTotalsChecksum() {
            return shouldShowChecksum(groupTotalsChecksumFailed);
        }

        public boolean showIndividualTotalsChecksum() {
            return shouldShowChecksum(individualTotalsChecksumFailed);
        }

        private boolean shouldShowChecksum(boolean checksumFailed) {
            boolean suppressCS = AppContextProvider.instance().buildSettings().isSuppressCS();
            return !suppressCS || checksumFailed;
        }

		public void dumpCollection() {
            System.out.println(m_GroupName + "::");
			for (String keysPeople : m_aGroup.keySet()) {
                Person Person = m_aGroup.get(keysPeople);
                System.out.print(Person.m_name + "\t");
            }
			return ;
		}

		@Override
		public String toString() {
	        StringBuilder persoStringBuilder = new StringBuilder();

			for (String keysPeople : m_aGroup.keySet()) {
                Person Person = m_aGroup.get(keysPeople);
                persoStringBuilder.append(Person.m_name).append("\t");
            }

			return String.format(
					"Group{name='%s', type=%s, state=%s, transactionChecksumFailed=%s, groupTotalsChecksumFailed=%s, individualTotalsChecksumFailed=%s, persons=%s}",
					m_GroupName,
					m_gType,
					m_gState,
					transactionChecksumFailed,
					groupTotalsChecksumFailed,
					individualTotalsChecksumFailed,
					persoStringBuilder.toString()
			);
    	}
	}
}
