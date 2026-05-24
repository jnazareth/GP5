package GP2.context;

import GP2.cli.config.BuildSettings;
import GP2.group.mapping.groupCsvJsonMapping;
import GP2.group.model.Groups;

public class AppContext {
    private final Groups groups;
    private groupCsvJsonMapping map;
    private BuildSettings buildSettings;

    public AppContext(Groups groups, groupCsvJsonMapping groupCsvJsonMap, BuildSettings buildSettings) {
        this.groups = groups;
        this.map = groupCsvJsonMap;
        this.buildSettings = buildSettings;
    }    
    public Groups groups() { return groups; }
    public groupCsvJsonMapping map() { return map; }
    public BuildSettings buildSettings() { return buildSettings; }

    public void setMap(groupCsvJsonMapping m) { map = m; }
    public void setBuildSettings(BuildSettings bs) { buildSettings = bs; }

}
