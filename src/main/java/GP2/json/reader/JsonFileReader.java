package GP2.json.reader;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;

import GP2.utils.file.FileHelper;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.BufferedReader;
import java.io.IOException;

public class JsonFileReader {
    private static final Logger logger = LogManager.getLogger(JsonFileReader.class);

    private final ObjectMapper objectMapper;

    public JsonFileReader() {
        this.objectMapper = new ObjectMapper();
        this.objectMapper.findAndRegisterModules();
        this.objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
    }

    public <T> T readObject(String fileName, Class<T> targetType) throws IOException {
        try (BufferedReader reader = FileHelper.getFileReader2(fileName)) {
            return objectMapper.readValue(reader, targetType);


        } catch (IOException e) {
            logger.error("Error reading JSON file: {}", fileName, e);
            throw e;
        }
    }
}