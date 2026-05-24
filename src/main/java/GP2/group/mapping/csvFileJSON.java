package GP2.group.mapping;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import GP2.xls.model.SheetProperties;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties({ "csvFile", "format" })
public class csvFileJSON {
    private static final Logger logger = LogManager.getLogger(csvFileJSON.class);

    @JsonProperty("csvFile")
    private String csvFileName;

    @JsonProperty("headers")
    private Long headers;

    @JsonProperty("table")
    private Table table;

    @JsonProperty("pivot")
    private Pivot pivot;

    public String getCSVFileName() {
        return csvFileName;
    }

    public void setCSVFileName(String csvFileName) {
        this.csvFileName = csvFileName;
    }

    public Long getHeaders() {
        return headers;
    }

    public void setHeaders(Long headers) {
        this.headers = headers;
    }

    public Table getTable() {
        return table;
    }

    public void setTable(Table table) {
        this.table = table;
    }

    public void setTable(String rows, String columns, String format) {
        if (this.table == null) {
            this.table = new Table();
        }
        if (rows != null) {
            this.table.setRows(rows);
        }
        if (columns != null) {
            this.table.setColumns(columns);
        }
        if (format != null) {
            this.table.setFormat(format);
        }
    }

    public Pivot getPivot() {
        return pivot;
    }

    public void setPivot(Pivot pivot) {
        this.pivot = pivot;
    }

    public void setPivot(String header, String area, Format format) {
        if (this.pivot == null) {
            this.pivot = new Pivot();
        }
        if (header != null) {
            this.pivot.setHeader(header);
        }
        if (area != null) {
            this.pivot.setArea(area);
        }
        if (format != null) {
            this.pivot.setFormat(format);
        }
    }

    public Format getFormat() {
        return pivot == null ? null : pivot.getFormat();
    }

    public void setFormat(String columns, String format) {
        if (this.pivot == null) {
            this.pivot = new Pivot();
        }
        if (this.pivot.getFormat() == null) {
            this.pivot.setFormat(new Format());
        }
        if (columns != null) {
            this.pivot.getFormat().setColumns(columns);
        }
        if (format != null) {
            this.pivot.getFormat().setFormat(format);
        }
    }

    public static csvFileJSON fromSheetProperties(SheetProperties sp) {
        csvFileJSON json = new csvFileJSON();
        json.setCSVFileName(sp.getCsvFileName());
        json.setHeaders((long) sp.getHeaderCount());
        json.setTable(sp.getRowsAsString(), sp.getColumnsAsString(), sp.getFormat());
        json.setFormat(sp.getFormatColumnAsString(), sp.getFormatFormatAsString());
        json.setPivot(sp.getHeaderAsString(), sp.getArea(), json.getFormat());
        return json;
    }

    public SheetProperties toSheetProperties() {
        SheetProperties properties = new SheetProperties()
                .setCsvFileName(csvFileName)
                .setHeaderCount(headers == null ? 0 : headers.intValue());

        if (table != null) {
            properties
                    .setRows(table.getRows())
                    .setColumns(table.getColumns())
                    .setFormat(table.getFormat());
        }

        if (pivot != null) {
            properties
                    .setHeader(pivot.getHeader())
                    .setArea(pivot.getArea());

            if (pivot.getFormat() != null) {
                properties
                        .setFormatColumn(pivot.getFormat().getColumns())
                        .setFormatFormat(pivot.getFormat().getFormat());
            }
        }

        return properties;
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Table {
        private static final Logger logger = LogManager.getLogger(Table.class);

        @JsonProperty("rows")
        private String rows;

        @JsonProperty("columns")
        private String columns;

        @JsonProperty("format")
        private String format;

        public String getRows() {
            return rows;
        }

        public void setRows(String rows) {
            this.rows = rows;
        }

        public String getColumns() {
            return columns;
        }

        public void setColumns(String columns) {
            this.columns = columns;
        }

        public String getFormat() {
            return format;
        }

        public void setFormat(String format) {
            this.format = format;
        }

        @Override
        public String toString() {
            return "Table{" +
                    "rows='" + rows + '\'' +
                    ", columns='" + columns + '\'' +
                    ", format='" + format + '\'' +
                    '}';
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Pivot {
        private static final Logger logger = LogManager.getLogger(Pivot.class);

        @JsonProperty("area")
        private String area;

        @JsonProperty("header")
        private String header;

        @JsonProperty("format")
        private Format format;

        public String getArea() {
            return area;
        }

        public void setArea(String area) {
            this.area = area;
        }

        public String getHeader() {
            return header;
        }

        public void setHeader(String header) {
            this.header = header;
        }

        public Format getFormat() {
            return format;
        }

        public void setFormat(Format format) {
            this.format = format;
        }

        @Override
        public String toString() {
            return "Pivot{" +
                    "area='" + area + '\'' +
                    "header='" + header + '\'' +
                    ", format=" + format +
                    '}';
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Format {
        private static final Logger logger = LogManager.getLogger(Format.class);

        @JsonProperty("columns")
        private String columns;

        @JsonProperty("format")
        private String format;

        public String getColumns() {
            return columns;
        }

        public void setColumns(String columns) {
            this.columns = columns;
        }

        public String getFormat() {
            return format;
        }

        public void setFormat(String format) {
            this.format = format;
        }

        @Override
        public String toString() {
            return "Format{" +
                    "columns='" + columns + '\'' +
                    ", format='" + format + '\'' +
                    '}';
        }
    }

    @Override
    public String toString() {
        return "csvFileJSON{" +
                "csvFile='" + csvFileName + '\'' +
                ", headers=" + headers +
                ", table=" + table +
                ", pivot=" + pivot +
                '}';
    }
}