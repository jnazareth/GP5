package GP2.format.export;

import GP2.format.export.RowLayout.CellLayout;

public class ExportTemplateBuilder {

    public RowLayout createTemplate(RowLayout headerRow) {
        RowLayout template = new RowLayout(headerRow);
        for (int i = 1; i <= template.length(); i++) {
            template.setValue(i, "");
        }
        return template;
    }

    public RowLayout fillTemplate(RowLayout template, RowLayout source) {
        RowLayout row = new RowLayout(template);
        for (CellLayout c : row.getCells()) {
            RowLayout.CellLayout sourceCell = source.getCell(c.getName());
            if (sourceCell != null) {
                row.setValue(c.getName(), sourceCell.getValue());
            }
        }
        return row;
    }
}