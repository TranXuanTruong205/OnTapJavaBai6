import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;

public class KhachSan {
    private static class KhachTro {
        Nguoi nguoi;
        int soNgay;
        String loaiPhong;
        double giaPhong;

        KhachTro(Nguoi nguoi, int soNgay, String loaiPhong, double giaPhong) {
            this.nguoi = nguoi;
            this.soNgay = soNgay;
            this.loaiPhong = loaiPhong;
            this.giaPhong = giaPhong;
        }

        double tinhTien() {
            return soNgay * giaPhong;
        }

        public String toString() {
            return nguoi.toString() +
                   ", So ngay tro: " + soNgay +
                   ", Loai phong: " + loaiPhong +
                   ", Gia phong/ngay: " + giaPhong;
        }
    }

    private ArrayList<KhachTro> ds = new ArrayList<>();

    public void nhapKhach(Nguoi nguoi, int soNgay, String loaiPhong, double giaPhong) {
        ds.add(new KhachTro(nguoi, soNgay, loaiPhong, giaPhong));
    }

    public void hienThi() {
        if (ds.isEmpty()) {
            System.out.println("Khong co khach tro nao.");
            return;
        }
        for (KhachTro k : ds) {
            System.out.println(k);
        }
    }

    public void xoaTheoCmnd(String cmnd) {
        Iterator<KhachTro> it = ds.iterator();
        boolean timThay = false;
        while (it.hasNext()) {
            if (it.next().nguoi.getCmnd().equals(cmnd)) {
                it.remove();
                timThay = true;
            }
        }
        if (timThay) System.out.println("Da xoa khach co CMND: " + cmnd);
        else System.out.println("Khong tim thay CMND: " + cmnd);
    }

    public void tinhTienTheoCmnd(String cmnd) {
        for (KhachTro k : ds) {
            if (k.nguoi.getCmnd().equals(cmnd)) {
                System.out.println("Tien khach " + cmnd + " phai tra: " + k.tinhTien());
                return;
            }
        }
        System.out.println("Khong tim thay CMND: " + cmnd);
    }
}
