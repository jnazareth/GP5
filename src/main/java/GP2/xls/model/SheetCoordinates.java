package GP2.xls.model;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

public class SheetCoordinates {
    private final Set<Integer> range;
    private final String coords;

    public SheetCoordinates(String coords) {
        this.coords = coords;
        this.range = buildRange(coords);
    }

    public Set<Integer> toSet() {
        return range;
    }

    public String asString() {
        //return coords;
        return Optional.ofNullable(coords).orElse(null);
    }

    private Set<Integer> buildRange(String source) {
        Set<Integer> values = new HashSet<>();
        if (source == null || source.isBlank()) {
            return values;
        }

        String[] pieces = source.split(",");
        for (String piece : pieces) {
            int[] start = {0};
            int[] end = {0};
            parseStartEnd(piece.trim(), start, end);

            for (int i = start[0]; i <= end[0]; i++) {
                values.add(i - 1); // zero-based
            }
        }
        return values;
    }

    private void parseStartEnd(String text, int[] start, int[] end) {
        final String leftBracket = "[";
        final String rightBracket = "]";
        final String rangeSeparator = ":";

        int startIndex = text.indexOf(leftBracket);
        int rangeIndex = text.indexOf(rangeSeparator);
        int endIndex = text.indexOf(rightBracket);

        if (startIndex == -1 || rangeIndex == -1 || endIndex == -1) {
            throw new IllegalArgumentException("Invalid coordinate range: " + text);
        }

        String startValue = text.substring(startIndex + 2, rangeIndex);
        String endValue = text.substring(rangeIndex + 2, endIndex);

        start[0] = Integer.parseInt(startValue);
        end[0] = Integer.parseInt(endValue);
    }
}