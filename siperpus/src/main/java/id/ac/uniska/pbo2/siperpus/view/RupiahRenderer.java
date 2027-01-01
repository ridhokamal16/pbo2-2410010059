package id.ac.uniska.pbo2.siperpus.view;

import id.ac.uniska.pbo2.siperpus.util.Format;
import javax.swing.table.DefaultTableCellRenderer;

public class RupiahRenderer extends DefaultTableCellRenderer {
    public RupiahRenderer() {
        setHorizontalAlignment(RIGHT);
    }

    @Override
    protected void setValue(Object value) {
        setText(value instanceof Number n ? Format.rupiah(n.longValue()) : "");
    }
}