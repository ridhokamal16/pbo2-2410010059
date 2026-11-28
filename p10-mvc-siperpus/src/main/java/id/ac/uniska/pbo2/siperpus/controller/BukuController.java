package id.ac.uniska.pbo2.siperpus.controller;

import id.ac.uniska.pbo2.siperpus.dao.bukuDao;
import id.ac.uniska.pbo2.siperpus.model.Buku;
import id.ac.uniska.pbo2.siperpus.view.PanelBuku;
import java.util.List;

public class BukuController {

    private final bukuDao dao;
    private final PanelBuku view;

    public BukuController(bukuDao dao, PanelBuku view) {
        this.dao = dao;
        this.view = view;

        view.getTambahButton().addActionListener(e -> tambah());
        view.getUbahButton().addActionListener(e -> ubah());
        view.getHapusButton().addActionListener(e -> hapus());
        view.getCariButton().addActionListener(e -> muatData());
        view.getCariField().addActionListener(e -> muatData());

        muatData();
    }

    public void muatData() {
        List<Buku> hasil = dao.cari(view.getKataKunci());
        view.tampilkanData(hasil);
    }

    private void tambah() {
        Buku draf = null;
        while (true) {
            Buku kandidat = view.tampilkanDialog("Tambah Buku", draf);
            if (kandidat == null) {
                return;
            }
            Buku kembar = dao.cariKode(kandidat.kode());
            if (kembar != null) {
                view.tampilkanKesalahan("Kode " + kandidat.kode() + " sudah dipakai buku lain.");
                draf = kandidat;
                continue;
            }
            dao.tambah(kandidat);
            muatData();
            view.tampilkanInfo("Buku \"" + kandidat.judul() + "\" ditambahkan.");
            return;
        }
    }

    private void ubah() {
        Buku dipilih = view.getBukuTerpilih();
        if (dipilih == null) {
            view.tampilkanKesalahan("Pilih satu baris buku terlebih dahulu.");
            return;
        }

        Buku draf = dipilih;
        while (true) {
            Buku hasil = view.tampilkanDialog("Ubah Buku", draf);
            if (hasil == null) {
                return;
            }
            Buku kembar = dao.cariKode(hasil.kode());
            if (kembar != null && kembar.id() != dipilih.id()) {
                view.tampilkanKesalahan("Kode " + hasil.kode() + " sudah dipakai buku lain.");
                draf = hasil;
                continue;
            }
            dao.ubah(hasil);
            muatData();
            view.tampilkanInfo("Buku \"" + hasil.judul() + "\" diperbarui.");
            return;
        }
    }

    private void hapus() {
        Buku dipilih = view.getBukuTerpilih();
        if (dipilih == null) {
            view.tampilkanKesalahan("Pilih satu baris buku terlebih dahulu.");
            return;
        }

        boolean yakin = view.konfirmasi(
                "Hapus buku \"" + dipilih.judul() + "\" (" + dipilih.kode() + ")?");
        if (!yakin) {
            return;
        }

        dao.hapus(dipilih.id());
        muatData();
        view.tampilkanInfo("Buku \"" + dipilih.judul() + "\" dihapus.");
    }
}