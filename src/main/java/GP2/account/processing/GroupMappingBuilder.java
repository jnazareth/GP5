package GP2.account.processing;

import java.nio.file.Path;
import java.util.Set;

import GP2.context.AppContextProvider;
import GP2.group.mapping.csvFileJSON;
import GP2.group.mapping.groupCsvJsonMapping;
import GP2.utils.Constants;
import GP2.utils.file.FileHelper;
import GP2.xls.model.SheetProperties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class GroupMappingBuilder {
    private static final Logger logger = LogManager.getLogger(GroupMappingBuilder.class);

    private String makeOutFileName(int type, String groupName, String fileName) {
        String ext = (type == 0) ? Constants.OUT_EXTENSION : Constants.OUT_JSON_EXTENSION;
        int sepIndex = fileName.lastIndexOf(Constants.OUT_FILESEP);
        return (sepIndex == -1)
                ? ext
                : groupName + Constants.OUT_FILESEP + fileName.substring(0, sepIndex) + Constants.OUT_FILE + ext;
    }
        
    public groupCsvJsonMapping build(String csvFileName) {
        if (AppContextProvider.instance().groups() == null) return null;

        Path dir = AppContextProvider.instance().buildSettings().getDir();
        Set<String> groupNames = AppContextProvider.instance().groups().keys();
        for (String group : groupNames) {
            String csvFile = null, jsonFile = null;
            csvFileJSON csvJson = null;
            SheetProperties sheetProps = new SheetProperties();

            Path cFile = FileHelper.buildGroupOutputFile(group, csvFileName);
            csvFile = cFile != null ? dir.resolve(cFile).toString() : null;

            if (AppContextProvider.instance().buildSettings().isJson()) {
                //jsonFile = makeOutFileName(1, group, csvFileName);
                String jsonFileName = makeOutFileName(1, group, csvFileName);
                jsonFile = dir.resolve(jsonFileName).toString();
                csvJson = new csvFileJSON();
            }
            AppContextProvider.instance().map().addItem(group, csvFile, jsonFile, csvJson, sheetProps);
        }
        return AppContextProvider.instance().map();
    }
}