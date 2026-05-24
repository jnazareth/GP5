package GP2.format.csv;

import GP2.context.AppContextProvider;
import GP2.format.export.ExportLayout;
import GP2.format.export.ExportRepository;
import GP2.format.export.ExportTemplateBuilder;
import GP2.format.export.RowLayout;
import GP2.xls.model.SheetProperties;

import org.apache.commons.io.FileUtils;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class CsvExportWriter {
    private static final Logger logger = LogManager.getLogger(CsvExportWriter.class);    

    private final CsvRowSerializer serializer;
    private final ExportTemplateBuilder templateBuilder;
    private final SheetPropertiesFactory sheetPropertiesFactory;

    public CsvExportWriter(CsvRowSerializer serializer,
                           ExportTemplateBuilder templateBuilder,
                           SheetPropertiesFactory sheetPropertiesFactory) {
        this.serializer = serializer;
        this.templateBuilder = templateBuilder;
        this.sheetPropertiesFactory = sheetPropertiesFactory;
    }

    public SheetProperties write(String group, ExportLayout layout, ExportRepository repository) throws Exception {
        String outFilename = AppContextProvider.instance().map().getGroupMap().get(group).getCsvFile();
        Path path = Path.of(outFilename);

        if (path.getParent() != null) {
            Files.createDirectories(path.getParent());
        }

        File f = path.toFile();

        int rowCounter = 0;
        int headerCounter = 0;

        try (FileOutputStream fos = FileUtils.openOutputStream(f);
             FileWriter fw = new FileWriter(fos.getFD());
             BufferedWriter out = new BufferedWriter(fw)) {

            out.write(serializer.toCsvLine(layout.getHeader0()));
            out.newLine();
            headerCounter++;

            out.write(serializer.toCsvLine(layout.getHeader1()));
            out.newLine();
            headerCounter++;

            RowLayout template = templateBuilder.createTemplate(layout.getHeader1());
            List<RowLayout> rows = repository.getRows(group);

            for (RowLayout row : rows) {
                RowLayout fullRow = templateBuilder.fillTemplate(template, row);
                out.write(serializer.toCsvLine(fullRow));
                out.newLine();
                rowCounter++;
            }
        }

        return sheetPropertiesFactory.build(group, rowCounter, headerCounter, layout);
    }
}