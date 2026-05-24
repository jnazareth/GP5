package GP2.xls.model;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import GP2.group.mapping.csvFileJSON;

import java.util.Set;

public class SheetProperties {
    private static final Logger logger = LogManager.getLogger(SheetProperties.class);

    private String csvFileName;
    private int headerCount;

    private SheetCoordinates rows;
    private SheetCoordinates columns;
    private String format = "_($* #,##0.00_);_($* (#,##0.00);_($* \"-\"??_);_(@_)";

    private SheetCoordinates header;
    private String area = "[R2:R18][C1:C18]";
    private SheetCoordinates formatColumn;
    private String formatFormat = "_($* #,##0.00_);_($* (#,##0.00);_($* \"-\"??_);_(@_)";

    private final String nullString = "null";

    public int maxColumns;
    public int maxRows;
    public int amountLocation;
    public int personLocation;
    public int pivotColumnStart;
    public int pivotColumnEnd;

    public SheetProperties buildDerivedRanges() {
        this.rows = new SheetCoordinates("[R" + (headerCount + 1) + ":R" + (maxRows + headerCount) + "]");
        this.columns = new SheetCoordinates(
                "[C" + amountLocation + ":C" + amountLocation + "]," +
                "[C" + pivotColumnStart + ":C" + maxColumns + "]"
        );
        this.header = new SheetCoordinates("[R" + headerCount + ":R" + headerCount + "]");
        this.formatColumn = new SheetCoordinates("[C" + pivotColumnStart + ":C" + pivotColumnEnd + "]");
        return this;
    }

    public String getCsvFileName() {
        return csvFileName;
    }

    public SheetProperties setCsvFileName(String csvFileName) {
        this.csvFileName = csvFileName;
        return this;
    }

    public int getHeaderCount() {
        return headerCount;
    }

    public SheetProperties setHeaderCount(int headerCount) {
        this.headerCount = headerCount;
        return this;
    }

    public SheetProperties setRows(String rows) {
        this.rows = new SheetCoordinates(rows);
        return this;
    }

    public Set<Integer> getRows() {
        return rows.toSet();
    }

    public String getRowsAsString() {
        return returnIfPresent(rows);
    }

    public SheetProperties setColumns(String columns) {
        this.columns = new SheetCoordinates(columns);
        return this;
    }

    public Set<Integer> getColumns() {
        return columns.toSet();
    }

    public String getColumnsAsString() {
        return returnIfPresent(columns);
    }

    public String getFormat() {
        return format;
    }

    public SheetProperties setFormat(String format) {
        this.format = format;
        return this;
    }

    public SheetProperties setHeader(String header) {
        this.header = new SheetCoordinates(header);
        return this;
    }

    public Set<Integer> getHeader() {
        return header.toSet();
    }

    public String getHeaderAsString() {
        return returnIfPresent(header);
    }

    public String getArea() {
        return area;
    }

    public SheetProperties setArea(String area) {
        this.area = area;
        return this;
    }

    public SheetProperties setFormatColumn(String formatColumn) {
        this.formatColumn = new SheetCoordinates(formatColumn);
        return this;
    }

    public Set<Integer> getFormatColumn() {
        return formatColumn.toSet();
    }

    public String getFormatColumnAsString() {
        return returnIfPresent(formatColumn);
    }

    public String getFormatFormatAsString() {
        return formatFormat;
    }

    public Integer getFormatFormat() {
        return 7;
    }

    public SheetProperties setFormatFormat(String formatFormat) {
        this.formatFormat = formatFormat;
        return this;
    }

    private String returnIfPresent(SheetCoordinates value) {
        if (value == null) return nullString;
        else return value.asString();
    }

    public csvFileJSON toCsvFileJSON() {
        try {
            return csvFileJSON.fromSheetProperties(this);
        } catch (Exception e) {
            logger.error("Error occurred while converting SheetProperties to csvFileJSON", e);
            return null;
        }
    }

    @Override
    public String toString() {
        final String sep = "|";
        return csvFileName + sep +
                headerCount + sep +
                getRowsAsString() + sep +
                getColumnsAsString() + sep +
                getFormat() + sep +
                getHeaderAsString() + sep +
                getFormatColumnAsString() + sep +
                getFormatFormat();
    }
}