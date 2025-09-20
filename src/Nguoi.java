import java.time.LocalDate;

public class Nguoi {
    private String hoTen;
    private LocalDate ngaySinh;
    private String cmnd;

    public Nguoi(String hoTen, LocalDate ngaySinh, String cmnd) {
        this.hoTen = hoTen;
        this.ngaySinh = ngaySinh;
        this.cmnd = cmnd;
    }

    public String getCmnd() {
        return cmnd;
    }

    public String toString() {
        return "Ho ten: " + hoTen +
               ", Ngay sinh: " + ngaySinh +
               ", CMND: " + cmnd;
    }
}
