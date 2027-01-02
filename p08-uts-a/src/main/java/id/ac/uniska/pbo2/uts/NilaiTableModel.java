// Nama: Ridho Kamaal | NPM: 2410010059
package id.ac.uniska.pbo2.uts;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import javax.swing.table.AbstractTableModel;

public class NilaiTableModel extends AbstractTableModel {
    private static final String[] KOLOM = {
        "NPM", "Nama", "Tugas", "UTS", "UAS", "Akhir", "Huruf"
    };
    private static final Locale LOCALE_ID = new Locale("id", "ID");

    private final List<NilaiMahasiswa> data = new ArrayList<>();

    public void tambahData(NilaiMahasiswa item) {
        data.add(item);
        int row = data.size() - 1;
        fireTableRowsInserted(row, row);
    }

    public boolean isNpmTerdaftar(String npm) {
        for (NilaiMahasiswa m : data) {
            if (m.getNpm().equals(npm)) {
                return true;
            }
        }
        return false;
    }

    public int getJumlahMahasiswa() {
        return data.size();
    }

    public double getRataRataNilaiAkhir() {
        if (data.isEmpty()) return 0.0;
        double total = 0.0;
        for (NilaiMahasiswa m : data) {
            total += m.getNilaiAkhir();
        }
        return total / data.size();
    }

    @Override
    public int getRowCount() { return data.size(); }

    @Override
    public int getColumnCount() { return KOLOM.length; }

    @Override
    public String getColumnName(int column) { return KOLOM[column]; }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        NilaiMahasiswa m = data.get(rowIndex);
        return switch (columnIndex) {
            case 0 -> m.getNpm();
            case 1 -> m.getNama();
            case 2 -> m.getTugas();
            case 3 -> m.getUts();
            case 4 -> m.getUas();
            case 5 -> String.format(LOCALE_ID, "%.2f", m.getNilaiAkhir());
            case 6 -> m.getHurufMutu();
            default -> "";
        };
    }
}