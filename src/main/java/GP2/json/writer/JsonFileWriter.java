package GP2.json.writer;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;

import GP2.utils.file.FileHelper;

import java.io.BufferedWriter;
import java.io.IOException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class JsonFileWriter {
    private static final Logger logger = LogManager.getLogger(JsonFileWriter.class);

    private final ObjectMapper objectMapper;

    public JsonFileWriter() {
        this.objectMapper = new ObjectMapper();
        this.objectMapper.findAndRegisterModules();
        this.objectMapper.enable(SerializationFeature.INDENT_OUTPUT);
    }

    public void write(String fileName, Object value) throws IOException {
        try (BufferedWriter writer = FileHelper.getFileWriter2(fileName)) {
            objectMapper.writeValue(writer, value);
        }
    }
}