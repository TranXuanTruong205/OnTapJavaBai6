import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DateTimeFormatter df = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        KhachSan ks = new KhachSan();

        System.out.print("Nhap so khach tro: ");
        int n = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < n; i++) {
            System.out.println("--- Khach thu " + (i + 1) + " ---");
            System.out.print("Ho ten: ");
            String ten = sc.nextLine();
            System.out.print("Ngay sinh (dd/MM/yyyy): ");
            LocalDate ns = LocalDate.parse(sc.nextLine(), df);
            System.out.print("So CMND: ");
            String cmnd = sc.nextLine();
            System.out.print("So ngay tro: ");
            int soNgay = Integer.parseInt(sc.nextLine());
            System.out.print("Loai phong: ");
            String loaiPhong = sc.nextLine();
            System.out.print("Gia phong/ngay: ");
            double gia = Double.parseDouble(sc.nextLine());

            ks.nhapKhach(new Nguoi(ten, ns, cmnd), soNgay, loaiPhong, gia);
        }

        System.out.println("\n--- Danh sach khach dang tro ---");
        ks.hienThi();

        System.out.print("\nNhap CMND de tinh tien tra phong: ");
        ks.tinhTienTheoCmnd(sc.nextLine());

        System.out.print("\nNhap CMND de xoa khach: ");
        ks.xoaTheoCmnd(sc.nextLine());

        System.out.println("\n--- Danh sach con lai ---");
        ks.hienThi();

        sc.close();
    }
}
