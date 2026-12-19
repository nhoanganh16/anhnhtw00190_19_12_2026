import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TinhTongSoLeTest {
    private TinhTongSoLe tinhTongSoLe;
    @BeforeEach
    void setUp() {
        tinhTongSoLe = new TinhTongSoLe();
    }
    @Test
    void HL_bien1(){
        int thucTe = tinhTongSoLe.TinhTong(1,1);
        int mongMuon = 1;
        assertEquals(mongMuon,thucTe);
    }
    @Test
    void HL_bien2(){
        int thucTe = tinhTongSoLe.TinhTong(1,2);
        int mongMuon = 1;
        assertEquals(mongMuon,thucTe);
    }
    @Test
    void HL_bien999(){
        int thucTe = tinhTongSoLe.TinhTong(1,999);
        int mongMuon = 250000;
        assertEquals(mongMuon,thucTe);
    }
    @Test
    void HL_bien1000(){
        int thucTe = tinhTongSoLe.TinhTong(999,1000);
        int mongMuon = 999;
        assertEquals(mongMuon,thucTe);
    }
    @Test
    void KHL_bien0(){
        assertThrows(IllegalArgumentException.class, () -> tinhTongSoLe.TinhTong(0,1));
    }
    @Test
    void KHL_bien1001(){
        assertThrows(IllegalArgumentException.class, () -> tinhTongSoLe.TinhTong(1,1001));
    }




}