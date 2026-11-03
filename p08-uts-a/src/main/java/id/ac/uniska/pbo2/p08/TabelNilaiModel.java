/*
 * Nama  : [Nama Anda]
 * NPM   : [NPM Anda]
 */
package id.ac.uniska.pbo2.p08;

import javax.swing.table.AbstractTableModel;
import java.util.ArrayList;
import java.util.List;

public class TabelNilaiModel extends AbstractTableModel {
    private final List<NilaiMahasiswa> listData;
    private final String[] kolom = {"NPM", "Nama", "Tugas", "UTS", "UAS", "Akhir", "Huruf"};

    public TabelNilaiModel(List<NilaiMahasiswa> listData) {
        this.listData = listData != null ? listData : new ArrayList<>();
    }

    @Override
    public int getRowCount() {
        return listData.size();
    }

    @Override
    public int getColumnCount() {
        return kolom.length;
    }

    @Override
    public String getColumnName(int columnIndex) {
        return kolom[columnIndex];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        NilaiMahasiswa mhs = listData.get(rowIndex);
        switch (columnIndex) {
            case 0: return mhs.getNpm();
            case 1: return mhs.getNama();
            case 2: return mhs.getTugas();
            case 3: return mhs.getUts();
            case 4: return mhs.getUas();
            case 5: return String.format(java.util.Locale.US, "%.2f", mhs.hitungNilaiAkhir());
            case 6: return mhs.hitungHurufMutu();
            default: return null;
        }
    }

    public void tambahData(NilaiMahasiswa mhs) {
        listData.add(mhs);
        fireTableRowsInserted(listData.size() - 1, listData.size() - 1);
    }

    public void bersihkanData() {
        int size = listData.size();
        if (size > 0) {
            listData.clear();
            fireTableRowsDeleted(0, size - 1);
        }
    }

    public List<NilaiMahasiswa> getListData() {
        return listData;
    }
}