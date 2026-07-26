package duan.sportify.admin.views;

import duan.sportify.admin.models.SportType;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.List;

public class SportTypeView extends JPanel {

    private JTextField txtId, txtName, txtSearch;
    private JTable table;
    private DefaultTableModel tableModel;
    private JButton btnAdd, btnUpdate, btnDelete, btnClear, btnSearch;

    public SportTypeView() {
        setLayout(new BorderLayout());
        initUI();
    }

    private void initUI() {
        JPanel topPanel = new JPanel(new BorderLayout());
        
        // Form Panel
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createTitledBorder("Thông tin Danh mục"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("Mã loại sân (SportTypeId):"), gbc);
        gbc.gridx = 1;
        txtId = new JTextField(20);
        formPanel.add(txtId, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(new JLabel("Tên danh mục:"), gbc);
        gbc.gridx = 1;
        txtName = new JTextField(20);
        formPanel.add(txtName, gbc);

        // Buttons Panel
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        btnAdd = new JButton("Thêm");
        btnUpdate = new JButton("Sửa");
        btnDelete = new JButton("Xóa");
        btnClear = new JButton("Làm mới");
        btnPanel.add(btnAdd);
        btnPanel.add(btnUpdate);
        btnPanel.add(btnDelete);
        btnPanel.add(btnClear);

        // Search Panel
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        searchPanel.add(new JLabel("Tìm kiếm:"));
        txtSearch = new JTextField(15);
        btnSearch = new JButton("Tìm");
        searchPanel.add(txtSearch);
        searchPanel.add(btnSearch);

        JPanel northCenterPanel = new JPanel(new BorderLayout());
        northCenterPanel.add(formPanel, BorderLayout.CENTER);
        northCenterPanel.add(btnPanel, BorderLayout.SOUTH);

        topPanel.add(northCenterPanel, BorderLayout.CENTER);
        topPanel.add(searchPanel, BorderLayout.SOUTH);

        add(topPanel, BorderLayout.NORTH);

        // Center Panel (Table)
        tableModel = new DefaultTableModel(new Object[]{"Mã Danh Mục", "Tên Danh Mục"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Danh sách Danh mục"));
        add(scrollPane, BorderLayout.CENTER);
    }

    // --- GETTERS & SETTERS CHO CONTROLLER ---

    public void setTableData(List<SportType> list) {
        tableModel.setRowCount(0);
        for (SportType st : list) {
            tableModel.addRow(new Object[]{st.getSportTypeId(), st.getCategoryName()});
        }
    }

    public SportType getSportTypeFromForm() {
        return new SportType(txtId.getText().trim(), txtName.getText().trim());
    }

    public void clearForm() {
        txtId.setText("");
        txtName.setText("");
        txtId.setEditable(true);
        table.clearSelection();
    }

    public void setFormEditMode(SportType st) {
        txtId.setText(st.getSportTypeId());
        txtName.setText(st.getCategoryName());
        txtId.setEditable(false);
    }

    public String getSearchKeyword() {
        return txtSearch.getText().trim();
    }

    public boolean validateForm() {
        if (txtId.getText().trim().isEmpty() || txtName.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ thông tin!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (!txtId.getText().matches("[A-Z][0-9]{2}")) {
            JOptionPane.showMessageDialog(this, "Mã loại sân phải có định dạng (VD: B01, T02)!", "Lỗi", JOptionPane.ERROR_MESSAGE);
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
