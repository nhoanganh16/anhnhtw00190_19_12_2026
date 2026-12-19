import java.util.ArrayList;
import java.util.List;

public class SanPhamService {
    private List<SanPham> listSP = new ArrayList<>();

    private void validate(SanPham sp){
        if(sp == null){
            throw new IllegalArgumentException("San pham khong duoc bo trong");
        }
        if(sp.getMa() == null || sp.getMa().trim().isEmpty()){
            throw new IllegalArgumentException("Ma san pham khong duoc bo trong");
        }
        if(sp.getSoLuong() < 1 || sp.getSoLuong() > 100){
            throw new IllegalArgumentException("So luong hop le tu 1 -> 100");
        }
    }
    public boolean addSanPham(SanPham sp){
        validate(sp);
        for(SanPham sp1 : listSP){
            if(sp1.getMa().equals(sp.getMa())){
                throw new IllegalArgumentException("Ma san pham da ton tai");
            }
        }
        listSP.add(sp);
        return true;
    }
}
