package id.ac.uniska.pbo2.siperpus;

import com.formdev.flatlaf.FlatLightLaf;
import id.ac.uniska.pbo2.siperpus.controller.BukuController;
import id.ac.uniska.pbo2.siperpus.dao.bukuDao;
import id.ac.uniska.pbo2.siperpus.dao.memori.BukuDaoMemori;
import id.ac.uniska.pbo2.siperpus.view.PanelBuku;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class AplikasiPerpustakaan {

    public static void main(String[] args) {
        FlatLightLaf.setup();
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("SiPerpus - Data Buku");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            PanelBuku panelBuku = new PanelBuku();
            frame.setContentPane(panelBuku);

            bukuDao dao = BukuDaoMemori.denganContoh();
            new BukuController(dao, panelBuku);

            frame.setSize(900, 550);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}