package id.ac.uniska.pbo2.siperpus.service;

import id.ac.uniska.pbo2.siperpus.model.Pengguna;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AutentikasiServiceTest {

    @Test
    void hashSamaDenganSha256MySql() {
        // Nilai dari SELECT SHA2('admin123', 256) di MySQL
        String diharapkan = "240be518fabd2724ddb6f04eeb1da5967448d7e831c08c8fa822809f74c720a9";
        assertEquals(diharapkan, AutentikasiService.hash("admin123".toCharArray()));
    }

    @Test
    void loginBerhasilMengembalikanPengguna() throws LoginGagalException {
        Pengguna contoh = new Pengguna(1, "admin", "Administrator");
        AutentikasiService service = new AutentikasiService((user, hash) -> {
            assertEquals("admin", user);
            assertEquals(AutentikasiService.hash("rahasia".toCharArray()), hash);
            return contoh;
        });

        Pengguna hasil = service.login("  admin  ", "rahasia".toCharArray());
        assertEquals(contoh, hasil);
    }

    @Test
    void loginKosongDitolakTanpaMenyentuhDao() {
        AutentikasiService service = new AutentikasiService((user, hash) -> {
            fail("DAO tidak boleh dipanggil saat isian kosong");
            return null;
        });

        assertThrows(LoginGagalException.class,
                () -> service.login("", "rahasia".toCharArray()));
        assertThrows(LoginGagalException.class,
                () -> service.login("admin", new char[0]));
    }

    @Test
    void salahKataSandiMelemparPesanUmum() {
        AutentikasiService service = new AutentikasiService((user, hash) -> null);

        LoginGagalException ex = assertThrows(LoginGagalException.class,
                () -> service.login("admin", "salah".toCharArray()));
        assertEquals("Username atau kata sandi salah.", ex.getMessage());
    }
}