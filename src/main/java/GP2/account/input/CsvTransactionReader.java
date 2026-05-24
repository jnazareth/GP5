package GP2.account.input;

import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.fasterxml.jackson.databind.MappingIterator;
import com.fasterxml.jackson.databind.ObjectReader;
import com.fasterxml.jackson.dataformat.csv.CsvMapper;
import com.fasterxml.jackson.dataformat.csv.CsvSchema;

import GP2.account.mapping.ffv2;
import GP2.account.mapping.source;
import GP2.account.processing.GroupMappingBuilder;
import GP2.account.processing.TransactionProcessor;
import GP2.format.GPFormatter;
import GP2.utils.Constants;

public class CsvTransactionReader {
    private static final Logger logger = LogManager.getLogger(CsvTransactionReader.class);

    private final TransactionProcessor processor = new TransactionProcessor();

    private boolean skipLine(String data) {
        return data == null || data.isEmpty() || data.startsWith("#");
    }

    private Class<? extends source> getSourceClass() {
        return ffv2.class; // can be changed to mint.class or ffv.class
    }

    public void readAndProcess(String fileName) {
        GPFormatter formatter = new GPFormatter();

        int lineNo = 0;

        try (Reader reader = new FileReader(fileName)) {
            CsvMapper csvMapper = new CsvMapper();
            CsvSchema schema = CsvSchema.emptySchema().withHeader();
            ObjectReader oReader = csvMapper.reader(getSourceClass()).with(schema);
            MappingIterator<source> iterator = oReader.readValues(reader);

            while (iterator.hasNext()) {
                lineNo++;
                source current = iterator.next();

                if (skipLine(current.getDate())) continue;

                String group = current.getGroup().isEmpty() ? Constants._DEFAULT_GROUP : current.getGroup();

                if (!processor.process(lineNo, current.getDate(), current.getDescription(), current.getAmount(),
                        current.getFrom(), current.getTo(), group, current.getAction())) continue;

                if (formatter != null)
                    formatter.prepareToExportGroup(current.getDate(), current.getCategory(), current.getSubCategory(),
                            current.getDescription(), current.getAmount(), current.getFrom(), current.getTo(), group,
                            current.getAction());
            }

            new GroupMappingBuilder().build(fileName);

            if (formatter != null) {
                formatter.exportToCSVGroup(fileName);
            }
        } catch (IOException e) {
            logger.error("Error reading CSV file: {}", e.getMessage(), e);
        }
    }
}