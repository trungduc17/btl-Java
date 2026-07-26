package duan.sportify.admin.views;

import duan.sportify.admin.models.User;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.List;

public class UserView extends JPanel {

    private JTextField txtUsername, txtPassword, txtFirstName, txtLastName, txtPhone, txtEmail, txtAddress, txtSearch;
    private JRadioButton rdoMale, rdoFemale, rdoActive, rdoInactive;
    private JTable table;
    private DefaultTableModel tableModel;
    private JButton btnAdd, btnUpdate, btnDelete, btnClear, btnSearch;

    public UserView() {
        setLayout(new BorderLayout());
        initUI();
    }

    private void initUI() {
        JPanel topPanel = new JPanel(new BorderLayout());
        
        // Form Panel
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createTitledBorder("Thông tin Người dùng"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Row 0
        gbc.gridx = 0; gbc.gridy = 0; formPanel.add(new JLabel("Username:"), gbc);
        gbc.gridx = 1; txtUsername = new JTextField(15); formPanel.add(txtUsername, gbc);
        gbc.gridx = 2; formPanel.add(new JLabel("Mật khẩu:"), gbc);
        gbc.gridx = 3; txtPassword = new JTextField(15); formPanel.add(txtPassword, gbc);

        // Row 1
        gbc.gridx = 0; gbc.gridy = 1; formPanel.add(new JLabel("Tên (Firstname):"), gbc);
        gbc.gridx = 1; txtFirstName = new JTextField(15); formPanel.add(txtFirstName, gbc);
        gbc.gridx = 2; formPanel.add(new JLabel("Họ (Lastname):"), gbc);
        gbc.gridx = 3; txtLastName = new JTextField(15); formPanel.add(txtLastName, gbc);

        // Row 2
        gbc.gridx = 0; gbc.gridy = 2; formPanel.add(new JLabel("Số điện thoại:"), gbc);
        gbc.gridx = 1; txtPhone = new JTextField(15); formPanel.add(txtPhone, gbc);
        gbc.gridx = 2; formPanel.add(new JLabel("Email:"), gbc);
        gbc.gridx = 3; txtEmail = new JTextField(15); formPanel.add(txtEmail, gbc);

        // Row 3
        gbc.gridx = 0; gbc.gridy = 3; formPanel.add(new JLabel("Địa chỉ:"), gbc);
        gbc.gridx = 1; gbc.gridwidth = 3; txtAddress = new JTextField(40); formPanel.add(txtAddress, gbc);
        gbc.gridwidth = 1;

        // Row 4
        gbc.gridx = 0; gbc.gridy = 4; formPanel.add(new JLabel("Giới tính:"), gbc);
        gbc.gridx = 1; 
        JPanel genderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        rdoMale = new JRadioButton("Nam", true);
        rdoFemale = new JRadioButton("Nữ");
        ButtonGroup bgGender = new ButtonGroup(); bgGender.add(rdoMale); bgGender.add(rdoFemale);
        genderPanel.add(rdoMale); genderPanel.add(rdoFemale);
        formPanel.add(genderPanel, gbc);
        
        gbc.gridx = 2; formPanel.add(new JLabel("Trạng thái:"), gbc);
        gbc.gridx = 3;
        JPanel statusPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        rdoActive = new JRadioButton("Hoạt động", true);
        rdoInactive = new JRadioButton("Khóa");
        ButtonGroup bgStatus = new ButtonGroup(); bgStatus.add(rdoActive); bgStatus.add(rdoInactive);
        statusPanel.add(rdoActive); statusPanel.add(rdoInactive);
        formPanel.add(statusPanel, gbc);

        // Buttons Panel
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        btnAdd = new JButton("Thêm");
        btnUpdate = new JButton("Sửa");
        btnDelete = new JButton("Xóa");
        btnClear = new JButton("Làm mới");
        btnPanel.add(btnAdd); btnPanel.add(btnUpdate); btnPanel.add(btnDelete); btnPanel.add(btnClear);

        // Search Panel
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        searchPanel.add(new JLabel("Tìm Username/Email:"));
        txtSearch = new JTextField(15);
        btnSearch = new JButton("Tìm");
        searchPanel.add(txtSearch); searchPanel.add(btnSearch);

        JPanel centerTop = new JPanel(new BorderLayout());
        centerTop.add(formPanel, BorderLayout.CENTER);
        centerTop.add(btnPanel, BorderLayout.SOUTH);

        topPanel.add(centerTop, BorderLayout.CENTER);
        topPanel.add(searchPanel, BorderLayout.SOUTH);
        add(topPanel, BorderLayout.NORTH);

        // Table
        tableModel = new DefaultTableModel(new Object[]{"Username", "Họ Tên", "SDT", "Email", "Giới tính", "Trạng thái"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Danh sách Người dùng"));
        add(scrollPane, BorderLayout.CENTER);
    }

    // --- GETTERS & SETTERS CHO CONTROLLER ---

    public void setTableData(List<User> list) {
        tableModel.setRowCount(0);
        for (User u : list) {
            tableModel.addRow(new Object[]{
                    u.getUsername(),
                    u.getFirstName() + " " + u.getLastName(),
                    u.getPhone(),
                    u.getEmail(),
                    u.isGender() ? "Nam" : "Nữ",
                    u.isStatus() ? "Hoạt động" : "Khóa"
            });
        }
    }

    public void setFormEditMode(User u) {
        txtUsername.setText(u.getUsername());
        txtPassword.setText(u.getPassword());
        txtFirstName.setText(u.getFirstName());
        txtLastName.setText(u.getLastName());
        txtPhone.setText(u.getPhone());
        txtEmail.setText(u.getEmail());
        txtAddress.setText(u.getAddress());
        if (u.isGender()) rdoMale.setSelected(true); else rdoFemale.setSelected(true);
        if (u.isStatus()) rdoActive.setSelected(true); else rdoInactive.setSelected(true);
        
        txtUsername.setEditable(false);
    }

    public void clearForm() {
        txtUsername.setText(""); txtPassword.setText("");
        txtFirstName.setText(""); txtLastName.setText("");
        txtPhone.setText(""); txtEmail.setText("");
        txtAddress.setText(""); txtSearch.setText("");
        rdoMale.setSelected(true); rdoActive.setSelected(true);
        txtUsername.setEditable(true);
        table.clearSelection();
    }

    public User getUserFromForm() {
        return new User(
                txtUsername.getText().trim(),
                txtPassword.getText().trim(),
                txtFirstName.getText().trim(),
                txtLastName.getText().trim(),
                txtPhone.getText().trim(),
                txtEmail.getText().trim(),
                txtAddress.getText().trim(),
                null, // image
                rdoMale.isSelected(),
                rdoActive.isSelected()
        );
    }
    
    public String getUsernameFromForm() {
        return txtUsername.getText().trim();
    }

    public String getSearchKeyword() {
        return txtSearch.getText().trim();
    }

    public boolean validateForm() {
        if (txtUsername.getText().trim().isEmpty() || txtPassword.getText().trim().isEmpty() || 
            txtFirstName.getText().trim().isEmpty() || txtPhone.getText().trim().isEmpty()) {
            showMessage("Vui lòng nhập đầy đủ các trường bắt buộc!", true);
            return false;
        }
        if (!txtEmail.getText().matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            showMessage("Email không đúng định dạng!", true);
            return false;
        }
        if (!txtPhone.getText().matches("^(0|\\+84)\\d{9,10}$")) {
            showMessage("Số điện thoại không đúng định dạng!", true);
            return false;
        }
        return true;
    }

    public void showMessage(String message, boolean isError) {
        if (isError) {
            JOptionPane.showMessageDialog(this, message, "Lỗi", JOptionPane.ERROR_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, message, "Thông báo", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    public int showConfirm(String message) {
        return JOptionPane.showConfirmDialog(this, message, "Xác nhận", JOptionPane.YES_NO_OPTION);
    }
    
    public JTable getTable() {
        return table;
    }

    // --- ĐĂNG KÝ SỰ KIỆN CHO CONTROLLER ---

    public void addAddListener(ActionListener listener) { btnAdd.addActionListener(listener); }
    public void addUpdateListener(ActionListener listener) { btnUpdate.addActionListener(listener); }
    public void addDeleteListener(ActionListener listener) { btnDelete.addActionListener(listener); }
    public void addClearListener(ActionListener listener) { btnClear.addActionListener(listener); }
    public void addSearchListener(ActionListener listener) { btnSearch.addActionListener(listener); }
}
