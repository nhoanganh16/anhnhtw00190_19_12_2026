import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SanPhamServiceTest {
    private SanPhamService sanPhamService;
    @BeforeEach
    void setUp() {
        sanPhamService = new SanPhamService();
    }
    @Test
    void addSP_HL_SoLuong_1(){
        SanPham sanPham = new SanPham("SP1", "Tivi", 2026, 20000f, 1, "Dien Tu");
        assertTrue(sanPhamService.addSanPham(sanPham));
    }
    @Test
    void addSP_HL_SoLuong_2(){
        SanPham sanPham = new SanPham("SP2", "Tivi", 2026, 20000f, 2, "Dien Tu");
        assertTrue(sanPhamService.addSanPham(sanPham));
    }
    @Test
    void addSP_HL_SoLuong_99(){
        SanPham sanPham = new SanPham("SP3", "Tivi", 2026, 20000f, 99, "Dien Tu");
        assertTrue(sanPhamService.addSanPham(sanPham));
    }
    @Test
    void addSP_HL_SoLuong_100(){
        SanPham sanPham = new SanPham("SP4", "Tivi", 2026, 20000f, 100, "Dien Tu");
        assertTrue(sanPhamService.addSanPham(sanPham));
    }
    @Test
    void addSP_KHL_SoLuong_0(){
        assertThrows(IllegalArgumentException.class, () -> sanPhamService.addSanPham(new SanPham("SP5", "Tivi", 2026, 20000f, 0, "Dien Tu")));
    }
    @Test
    void addSP_KHL_SoLuong_101(){
        assertThrows(IllegalArgumentException.class, () -> sanPhamService.addSanPham(new SanPham("SP6", "Tivi", 2026, 20000f, 101, "Dien Tu")));
    }
    @Test
    void addSP_KHL_Ma_Ton_Tai(){
        SanPham sanPham1 = new SanPham("SP7", "Tivi", 2026, 20000f, 100, "Dien Tu");
        assertTrue(sanPhamService.addSanPham(sanPham1));
        SanPham sanPham2 = new SanPham("SP7", "Tivi", 2026, 20000f, 100, "Dien Tu");
        assertThrows(IllegalArgumentException.class, () -> sanPhamService.addSanPham(sanPham2));
    }





}