package Quanlynhansu;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

// Lớp giao diện hiển thị và thao tác nhân viên
public class Employepanel extends JPanel {
    // ===== Khai báo các thành phần giao diện =====
    private JTextField txtMa, txtTen, txtChucVu, txtPhong, txtLuong, txtSdt, txtEmail, txtTim;
    private JTable table;
    private DefaultTableModel model;
    private EmployeManager manager;

    public Employepanel() {
        // Tạo đối tượng quản lý nhân viên
        manager = new EmployeManager();

        // Sử dụng bố cục BorderLayout (chia thành Bắc – Trung – Nam)
        setLayout(new BorderLayout(10, 10));

        // ===================== PANEL THÔNG TIN =====================
        JPanel info = new JPanel(new GridBagLayout());
        info.setBorder(BorderFactory.createTitledBorder("Thông Tin Nhân Viên"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;

        // Tạo các ô nhập liệu
        txtMa = new JTextField(10);
        txtTen = new JTextField(15);
        txtChucVu = new JTextField(15);
        txtPhong = new JTextField(15);
        txtLuong = new JTextField(10);
        txtSdt = new JTextField(10);
        txtEmail = new JTextField(15);

        // Thêm label + ô nhập liệu vào panel
        gbc.gridx = 0; gbc.gridy = 0; info.add(new JLabel("Mã NV:"), gbc);
        gbc.gridx = 1; info.add(txtMa, gbc);
        gbc.gridx = 2; info.add(new JLabel("Tên:"), gbc);
        gbc.gridx = 3; info.add(txtTen, gbc);

        gbc.gridx = 0; gbc.gridy = 1; info.add(new JLabel("Chức vụ:"), gbc);
        gbc.gridx = 1; info.add(txtChucVu, gbc);
        gbc.gridx = 2; info.add(new JLabel("Phòng ban:"), gbc);
        gbc.gridx = 3; info.add(txtPhong, gbc);

        gbc.gridx = 0; gbc.gridy = 2; info.add(new JLabel("Lương:"), gbc);
        gbc.gridx = 1; info.add(txtLuong, gbc);
        gbc.gridx = 2; info.add(new JLabel("SĐT:"), gbc);
        gbc.gridx = 3; info.add(txtSdt, gbc);

        gbc.gridx = 0; gbc.gridy = 3; info.add(new JLabel("Email:"), gbc);
        gbc.gridx = 1; gbc.gridwidth = 3; gbc.fill = GridBagConstraints.HORIZONTAL;
        info.add(txtEmail, gbc);

        add(info, BorderLayout.NORTH); // Panel thông tin nằm trên cùng

        // ===================== BẢNG NHÂN VIÊN =====================
        String[] cols = {"Mã NV", "Tên", "Chức vụ", "Phòng ban", "Lương", "SĐT", "Email"};
        model = new DefaultTableModel(cols, 0);
        table = new JTable(model);
        loadTable(); // Nạp dữ liệu mẫu vào bảng

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createTitledBorder("Danh Sách Nhân Viên"));
        add(scroll, BorderLayout.CENTER);

        // ===================== CÁC NÚT CHỨC NĂNG =====================
        JPanel btns = new JPanel();
        JButton btnThem = new JButton("Thêm");
        JButton btnXoa = new JButton("Xóa");
        JButton btnCapNhat = new JButton("Cập nhật");
        JButton btnMoi = new JButton("Làm mới");
        JButton btnTim = new JButton("Tìm");
        txtTim = new JTextField(15);

        // Thêm các nút vào panel
        btns.add(btnThem);
        btns.add(btnCapNhat);
        btns.add(btnXoa);
        btns.add(btnMoi);
        btns.add(new JLabel("Tìm kiếm:"));
        btns.add(txtTim);
        btns.add(btnTim);

        add(btns, BorderLayout.SOUTH); // Panel nút nằm ở dưới

        // ===================== XỬ LÝ SỰ KIỆN =====================

        // Nút THÊM
        btnThem.addActionListener(e -> {
            Employe emp = new Employe(
                    txtMa.getText(),
                    txtTen.getText(),
                    txtChucVu.getText(),
                    txtPhong.getText(),
                    Double.parseDouble(txtLuong.getText()),
                    txtSdt.getText(),
                    txtEmail.getText()
            );
            manager.add(emp);     // Thêm vào danh sách
            loadTable();          // Cập nhật lại bảng
        });

        // Nút XÓA
        btnXoa.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                manager.remove(row);
                loadTable();
            } else {
                JOptionPane.showMessageDialog(this, "Chọn hàng cần xóa!");
            }
        });

        // Nút CẬP NHẬT
        btnCapNhat.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                Employe emp = new Employe(
                        txtMa.getText(),
                        txtTen.getText(),
                        txtChucVu.getText(),
                        txtPhong.getText(),
                        Double.parseDouble(txtLuong.getText()),
                        txtSdt.getText(),
                        txtEmail.getText()
                );
                manager.update(row, emp);
                loadTable();
            } else {
                JOptionPane.showMessageDialog(this, "Chọn hàng để cập nhật!");
            }
        });

        // Nút LÀM MỚI (xóa trắng form nhập)
        btnMoi.addActionListener(e -> {
            txtMa.setText("");
            txtTen.setText("");
            txtChucVu.setText("");
            txtPhong.setText("");
            txtLuong.setText("");
            txtSdt.setText("");
            txtEmail.setText("");
        });

        // Nút TÌM KIẾM
        btnTim.addActionListener(e -> {
            String keyword = txtTim.getText();
            Employe found = manager.findByName(keyword);
            if (found != null) {
                JOptionPane.showMessageDialog(this, "Tìm thấy: " + found.getTen());
            } else {
                JOptionPane.showMessageDialog(this, "Không tìm thấy!");
            }
        });
    }

    // ===== Nạp lại dữ liệu lên bảng =====
    private void loadTable() {
        model.setRowCount(0); // Xóa tất cả hàng cũ
        for (Employe e : manager.getAll()) {
            model.addRow(new Object[]{
                e.getMaNV(), e.getTen(), e.getChucVu(),
                e.getPhongBan(), e.getLuong(), e.getSdt(), e.getEmail()
            });
        }
    }
}
