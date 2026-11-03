/*
 * Nama  : [Nama Anda]
 * NPM   : [NPM Anda]
 */
package id.ac.uniska.pbo2.p08;

public class NilaiMahasiswa {
    private String npm;
    private String nama;
    private double tugas;
    private double uts;
    private double uas;

    public NilaiMahasiswa(String npm, String nama, double tugas, double uts, double uas) {
        this.npm = npm;
        this.nama = nama;
        this.tugas = tugas;
        this.uts = uts;
        this.uas = uas;
    }

    public String getNpm() { return npm; }
    public String getNama() { return nama; }
    public double getTugas() { return tugas; }
    public double getUts() { return uts; }
    public double getUas() { return uas; }

    public double hitungNilaiAkhir() {
        return (0.30 * tugas) + (0.30 * uts) + (0.40 * uas);
    }

    public String hitungHurufMutu() {
        double akhir = hitungNilaiAkhir();
        if (akhir >= 80) return "A";
        else if (akhir >= 75) return "B+";
        else if (akhir >= 70) return "B";
        else if (akhir >= 65) return "C+";
        else if (akhir >= 60) return "C";
        else if (akhir >= 40) return "D";
        else return "E";
    }
}