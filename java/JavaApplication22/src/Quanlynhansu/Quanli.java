package Quanlynhansu;

import javax.swing.*;

// File chính dùng để chạy ứng dụng
public class Quanli {
    public static void main(String[] args) {
        // Tạo cửa sổ (frame)
        JFrame frame = new JFrame("Hệ Thống Quản Lý Nhân Sự");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Khi tắt sẽ đóng chương trình
        frame.setSize(950, 600); // Kích thước cửa sổ
        frame.add(new Employepanel()); // Thêm panel quản lý nhân sự vào frame
        frame.setLocationRelativeTo(null); // Căn giữa màn hình
        frame.setVisible(true); // Hiển thị
    }
}
