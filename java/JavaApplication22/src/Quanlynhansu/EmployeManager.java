package Quanlynhansu;

import java.util.ArrayList;
import java.util.List;

// Lớp quản lý danh sách nhân viên
public class EmployeManager {
    // Danh sách nhân viên
    private List<Employe> list = new ArrayList<>();

    // ===== Constructor (thêm dữ liệu mẫu) =====
    public EmployeManager() {
        list.add(new Employe("NV001", "Lê Ngọc Trọng", "Nhân viên", "IT", 15000000, "0901234567", "Trong@company.com"));
        list.add(new Employe("NV002", "Đỗ Văn Kỳ Thái", "Trưởng phòng", "Kế toán", 25000000, "0902345678", "Thai@company.com"));
        list.add(new Employe("NV003", "Giang Văn Tiến", "Nhân viên", "Nhân sự", 12000000, "0903456789", "Tien@company.com"));
    }

    // ===== Lấy toàn bộ danh sách =====
    public List<Employe> getAll() {
        return list;
    }

    // ===== Thêm nhân viên =====
    public void add(Employe e) {
        list.add(e);
    }

    // ===== Xóa nhân viên theo vị trí trong danh sách =====
    public void remove(int index) {
        list.remove(index);
    }

    // ===== Cập nhật thông tin nhân viên theo chỉ số hàng =====
    public void update(int index, Employe e) {
        list.set(index, e);
    }

    // ===== Tìm nhân viên theo tên (có chứa từ khóa) =====
    public Employe findByName(String keyword) {
        for (Employe e : list) {
            if (e.getTen().toLowerCase().contains(keyword.toLowerCase())) {
                return e;
            }
        }
        return null;
    }
}
