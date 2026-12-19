public class TinhTongSoLe {
    public int TinhTong(int a, int b) {
        if(a < 1 || b > 1000 || a > b){
            throw new IllegalArgumentException("Chi nhan cac so tu 1 -> 1000");
        }
        int tong = 0;
        for (int i = a; i <= b; i++) {
            if(i % 2 != 0){
                tong += i;
            }
        }
        return tong;
    }
}
