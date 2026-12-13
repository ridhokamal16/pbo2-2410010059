package id.ac.uniska.pbo2.siperpus;

import com.formdev.flatlaf.FlatLightLaf;
import id.ac.uniska.pbo2.siperpus.controller.BukuController;
import id.ac.uniska.pbo2.siperpus.dao.bukuDao;
import id.ac.uniska.pbo2.siperpus.dao.jdbc.BukuDaoJdbc;
import id.ac.uniska.pbo2.siperpus.view.PanelBuku;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class AplikasiPerpustakaan {
    public static void main(String[] args) {
        FlatLightLaf.setup();
        SwingUtilities.invokeLater(() -> {
            bukuDao dao = new BukuDaoJdbc();
            PanelBuku panelBuku = new PanelBuku();
            new BukuController(dao, panelBuku);

            JFrame frame = new JFrame("SiPerpus: Data Buku (MySQL)");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setContentPane(panelBuku);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}