package GP2.input;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import GP2.input.model.FromToParseResult;
import GP2.input.parser.FromToParser;
import GP2.input.support.FromToAllocator;

public class InputProcessor {
    private static final Logger logger = LogManager.getLogger(InputProcessor.class);

    private final FromToParser parser = new FromToParser();
    private final FromToAllocator allocator = new FromToAllocator();

    private FromToParseResult input = new FromToParseResult();

    public void processFrTo(String item, int idx, Double amt, int nActive, String sInput) {
        try {
            input = parser.parse(sInput);
            allocator.allocate(input, amt, nActive);
        } catch (Exception e) {
            logger.error("Error occurred while processing from-to", e);
        }
    }

    public FromToParseResult getInput() {
        return input;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("InputProcessor{").append(System.lineSeparator());
        sb.append("input=").append(input).append(System.lineSeparator());
        sb.append('}');
        return sb.toString();
    }
}