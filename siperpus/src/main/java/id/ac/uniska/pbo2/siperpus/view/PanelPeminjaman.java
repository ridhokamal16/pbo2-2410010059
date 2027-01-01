/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package id.ac.uniska.pbo2.siperpus.view;
import id.ac.uniska.pbo2.siperpus.model.Anggota;
import id.ac.uniska.pbo2.siperpus.model.BarisLaporan;
import id.ac.uniska.pbo2.siperpus.model.Buku;
import javax.swing.ListSelectionModel;
/**
 *
 * @author muham
 */
public class PanelPeminjaman extends javax.swing.JPanel {

    // Dibuat sebelum initComponents() karena dipakai sebagai model JTable
    private final BarisLaporanTableModel model = new BarisLaporanTableModel();

    /** Membuat panel baru. */
    public PanelPeminjaman() {
        initComponents();

        // Kode tambahan yang tidak tersedia di jendela Properties
        peminjamanBaruLabel.putClientProperty("FlatLaf.styleClass", "h4");
        belumKembaliLabel.putClientProperty("FlatLaf.styleClass", "h4");
        anggotaCombo.setRenderer(new PenampilPilihan());
        bukuCombo.setRenderer(new PenampilPilihan());
        tanggalPinjamField.putClientProperty("JTextField.placeholderText", "dd/mm/yyyy");
        tanggalKembaliField.putClientProperty("JTextField.placeholderText", "dd/mm/yyyy");

        peminjamanTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        peminjamanTable.setDefaultRenderer(Long.class, new RupiahRenderer());
        peminjamanTable.getColumnModel().getColumn(0).setPreferredWidth(40);
        peminjamanTable.getColumnModel().getColumn(4).setPreferredWidth(220);

        // Tombol Kembalikan hanya aktif jika ada baris yang dipilih
        peminjamanTable.getSelectionModel().addListSelectionListener(
                e -> kembalikanButton.setEnabled(peminjamanTable.getSelectedRow() >= 0));
    }

    public void setTanggal(String tanggal) {
        tanggalPinjamField.setText(tanggal);
        tanggalKembaliField.setText(tanggal);
    }

    public javax.swing.JButton getPinjamButton() {
        return pinjamButton;
    }

    public javax.swing.JButton getKembalikanButton() {
        return kembalikanButton;
    }

    public void tampilkanPilihan(java.util.List<Anggota> daftarAnggota, java.util.List<Buku> daftarBuku) {
        javax.swing.DefaultComboBoxModel<Anggota> modelAnggota = new javax.swing.DefaultComboBoxModel<>();
        for (Anggota a : daftarAnggota) {
            modelAnggota.addElement(a);
        }
        anggotaCombo.setModel(modelAnggota);

        javax.swing.DefaultComboBoxModel<Buku> modelBuku = new javax.swing.DefaultComboBoxModel<>();
        for (Buku b : daftarBuku) {
            modelBuku.addElement(b);
        }
        bukuCombo.setModel(modelBuku);
    }

    public void tampilkanPeminjamanAktif(java.util.List<BarisLaporan> daftar, java.time.LocalDate acuan) {
        model.setData(daftar, acuan);
        statusLabel.setText(daftar.size() + " buku sedang dipinjam");
    }

    public Anggota getAnggotaTerpilih() {
        return (Anggota) anggotaCombo.getSelectedItem();
    }

    public Buku getBukuTerpilih() {
        return (Buku) bukuCombo.getSelectedItem();
    }

    public String getTanggalPinjam() {
        return tanggalPinjamField.getText();
    }

    public String getTanggalKembali() {
        return tanggalKembaliField.getText();
    }

    public BarisLaporan getPeminjamanTerpilih() {
        int baris = peminjamanTable.getSelectedRow();
        if (baris < 0) {
            return null;
        }
        int indeks = peminjamanTable.convertRowIndexToModel(baris);
        return model.ambil(indeks);
    }

    public void tampilkanInfo(String pesan) {
        javax.swing.JOptionPane.showMessageDialog(this, pesan, "Informasi",
                javax.swing.JOptionPane.INFORMATION_MESSAGE);
    }

    public void tampilkanPeringatan(String pesan) {
        javax.swing.JOptionPane.showMessageDialog(this, pesan, "Peringatan",
                javax.swing.JOptionPane.WARNING_MESSAGE);
    }

    public void tampilkanKesalahan(String pesan) {
        javax.swing.JOptionPane.showMessageDialog(this, pesan, "Kesalahan",
                javax.swing.JOptionPane.ERROR_MESSAGE);
    }

    public boolean konfirmasi(String pesan) {
        return javax.swing.JOptionPane.showConfirmDialog(this, pesan, "Konfirmasi",
                javax.swing.JOptionPane.YES_NO_OPTION) == javax.swing.JOptionPane.YES_OPTION;
    }

    private static class PenampilPilihan extends javax.swing.DefaultListCellRenderer {
        @Override
        public java.awt.Component getListCellRendererComponent(javax.swing.JList<?> list, Object value,
                int index, boolean isSelected, boolean cellHasFocus) {
            super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
            if (value instanceof Anggota a) {
                setText(a.npm() + "  " + a.nama());
            } else if (value instanceof Buku b) {
                setText(b.kode() + "  " + b.judul() + " (stok " + b.stok() + ")");
            }
            return this;
        }
    }
    
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        atasPanel = new javax.swing.JPanel();
        peminjamanBaruLabel = new javax.swing.JLabel();
        formPanel = new javax.swing.JPanel();
        anggotaLabel = new javax.swing.JLabel();
        bukuLabel = new javax.swing.JLabel();
        tanggalPinjamLabel = new javax.swing.JLabel();
        anggotaCombo = new javax.swing.JComboBox<>();
        bukuCombo = new javax.swing.JComboBox<>();
        tanggalPinjamField = new javax.swing.JTextField();
        pinjamButton = new javax.swing.JButton();
        tengahPanel = new javax.swing.JPanel();
        belumKembaliLabel = new javax.swing.JLabel();
        peminjamanScroll = new javax.swing.JScrollPane();
        peminjamanTable = new javax.swing.JTable();
        bawahPanel = new javax.swing.JPanel();
        kembaliPanel = new javax.swing.JPanel();
        tanggalKembaliLabel = new javax.swing.JLabel();
        tanggalKembaliField = new javax.swing.JTextField();
        kembalikanButton = new javax.swing.JButton();
        statusLabel = new javax.swing.JLabel();

        setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 12, 12, 12));
        setLayout(new java.awt.BorderLayout(0, 16));

        atasPanel.setLayout(new java.awt.BorderLayout(0, 6));

        peminjamanBaruLabel.setText("Peminjaman Baru");
        atasPanel.add(peminjamanBaruLabel, java.awt.BorderLayout.NORTH);

        formPanel.setLayout(new java.awt.GridBagLayout());

        anggotaLabel.setText("Anggota");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        formPanel.add(anggotaLabel, gridBagConstraints);

        bukuLabel.setText("Buku");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        formPanel.add(bukuLabel, gridBagConstraints);

        tanggalPinjamLabel.setText("Tanggal Pinjam");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 2;
        gridBagConstraints.gridy = 0;
        formPanel.add(tanggalPinjamLabel, gridBagConstraints);

        anggotaCombo.setModel(new javax.swing.DefaultComboBoxModel<>());
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.weightx = 1.0;
        formPanel.add(anggotaCombo, gridBagConstraints);

        bukuCombo.setModel(new javax.swing.DefaultComboBoxModel<>());
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.weightx = 1.0;
        formPanel.add(bukuCombo, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 3;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        formPanel.add(tanggalPinjamField, gridBagConstraints);

        pinjamButton.setText("Pinjam");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 3;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        formPanel.add(pinjamButton, gridBagConstraints);

        atasPanel.add(formPanel, java.awt.BorderLayout.CENTER);

        add(atasPanel, java.awt.BorderLayout.NORTH);

        tengahPanel.setLayout(new java.awt.BorderLayout(0, 6));

        belumKembaliLabel.setText("Belum Kembali");
        tengahPanel.add(belumKembaliLabel, java.awt.BorderLayout.NORTH);

        peminjamanTable.setModel(model);
        peminjamanScroll.setViewportView(peminjamanTable);

        tengahPanel.add(peminjamanScroll, java.awt.BorderLayout.CENTER);

        add(tengahPanel, java.awt.BorderLayout.CENTER);

        bawahPanel.setLayout(new java.awt.BorderLayout(0, 8));

        kembaliPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT));

        tanggalKembaliLabel.setText("Tanggal Kembali");
        kembaliPanel.add(tanggalKembaliLabel);
        kembaliPanel.add(tanggalKembaliField);

        kembalikanButton.setText("Kembalikan");
        kembalikanButton.setEnabled(false);
        kembaliPanel.add(kembalikanButton);

        statusLabel.setText("Status");
        kembaliPanel.add(statusLabel);

        bawahPanel.add(kembaliPanel, java.awt.BorderLayout.PAGE_END);

        add(bawahPanel, java.awt.BorderLayout.SOUTH);
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<Anggota> anggotaCombo;
    private javax.swing.JLabel anggotaLabel;
    private javax.swing.JPanel atasPanel;
    private javax.swing.JPanel bawahPanel;
    private javax.swing.JLabel belumKembaliLabel;
    private javax.swing.JComboBox<Buku> bukuCombo;
    private javax.swing.JLabel bukuLabel;
    private javax.swing.JPanel formPanel;
    private javax.swing.JPanel kembaliPanel;
    private javax.swing.JButton kembalikanButton;
    private javax.swing.JLabel peminjamanBaruLabel;
    private javax.swing.JScrollPane peminjamanScroll;
    private javax.swing.JTable peminjamanTable;
    private javax.swing.JButton pinjamButton;
    private javax.swing.JLabel statusLabel;
    private javax.swing.JTextField tanggalKembaliField;
    private javax.swing.JLabel tanggalKembaliLabel;
    private javax.swing.JTextField tanggalPinjamField;
    private javax.swing.JLabel tanggalPinjamLabel;
    private javax.swing.JPanel tengahPanel;
    // End of variables declaration//GEN-END:variables
}
