import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SzyfrujTest {

    @Test
    void szyfrujKwadratemLezeliPusteSlowo() {
        Assertions.assertEquals("",Szyfruj.szyfrujKwadratem(""));
    }
    @Test
    void szyfrujKwadratemJezeli4Litery() {
        Assertions.assertEquals("tmoi", Szyfruj.szyfrujKwadratem("tomi"));
    }
    @Test
    void szyfrujKwadratemJezeli9Liter() {
        Assertions.assertEquals("pgmrr_oa_", Szyfruj.szyfrujKwadratem("program"));
    }
    @Test
    void szyfrujKwadratemJezeli16Liter() {
        Assertions.assertEquals("prs_rat_oma_gi__", Szyfruj.szyfrujKwadratem("programista"));
    }
}