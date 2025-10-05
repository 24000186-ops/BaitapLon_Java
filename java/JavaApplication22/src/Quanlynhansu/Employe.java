package Quanlynhansu;

// Lớp mô tả thông tin của 1 nhân viên
public class Employe {
    // ===== Thuộc tính =====
    private String maNV;
    private String ten;
    private String chucVu;
    private String phongBan;
    private double luong;
    private String sdt;
    private String email;

    // ===== Constructor =====
    public Employe(String maNV, String ten, String chucVu, String phongBan, double luong, String sdt, String email) {
        this.maNV = maNV;
        this.ten = ten;
        this.chucVu = chucVu;
        this.phongBan = phongBan;
        this.luong = luong;
        this.sdt = sdt;
        this.email = email;
    }

    // ===== Getter & Setter =====
    public String getMaNV() { return maNV; }
    public String getTen() { return ten; }
    public String getChucVu() { return chucVu; }
    public String getPhongBan() { return phongBan; }
    public double getLuong() { return luong; }
    public String getSdt() { return sdt; }
    public String getEmail() { return email; }

    public void setMaNV(String maNV) { this.maNV = maNV; }
    public void setTen(String ten) { this.ten = ten; }
    public void setChucVu(String chucVu) { this.chucVu = chucVu; }
    public void setPhongBan(String phongBan) { this.phongBan = phongBan; }
    public void setLuong(double luong) { this.luong = luong; }
    public void setSdt(String sdt) { this.sdt = sdt; }
    public void setEmail(String email) { this.email = email; }

    // ===== Hiển thị thông tin khi in ra =====
    @Override
    public String toString() {
        return maNV + " - " + ten;
    }
}
