package GP2.format.xls;

import org.apache.poi.ss.util.CellRangeAddress;

public class FormatCoordinates {
    private final int left;
    private final int top;
    private final int right;
    private final int bottom;

    public FormatCoordinates(int left, int top, int right, int bottom) {
        this.left = left;
        this.top = top;
        this.right = right;
        this.bottom = bottom;
    }

    public int getLeft() {
        return left;
    }

    public int getTop() {
        return top;
    }

    public int getRight() {
        return right;
    }

    public int getBottom() {
        return bottom;
    }

    public CellRangeAddress toCellRangeAddress() {
        return new CellRangeAddress(top, bottom, left, right);
    }
}