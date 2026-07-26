package duan.sportify.admin.views;

import duan.sportify.admin.models.Field;
import duan.sportify.admin.models.SportType;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.List;

public class FieldView extends JPanel {

    private JTextField txtId, txtName, txtDesc, txtPrice, txtAddress, txtSearch;
    private JComboBox<SportType> cbSportType;
    private JComboBox<String> cbFilterCategory, cbFilterStatus;
    private JRadioButton rdoActive, rdoInactive;
    private JTable table;
    private DefaultTableModel tableModel;
    private JButton btnAdd, btnUpdate, btnDelete, btnClear, btnSearch;

    public FieldView() {
        setLayout(new BorderLayout());
        initUI();
    }

    private void initUI() {
        JPanel topPanel = new JPanel(new BorderLayout());
        
        // Form Panel
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createTitledBorder("Thông tin Sân bóng"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Row 0
        gbc.gridx = 0; gbc.gridy = 0; formPanel.add(new JLabel("Mã Sân (Tự sinh):"), gbc);
        gbc.gridx = 1; txtId = new JTextField(15); txtId.setEditable(false); formPanel.add(txtId, gbc);
        gbc.gridx = 2; formPanel.add(new JLabel("Tên sân:"), gbc);
        gbc.gridx = 3; txtName = new JTextField(15); formPanel.add(txtName, gbc);

        // Row 1
        gbc.gridx = 0; gbc.gridy = 1; formPanel.add(new JLabel("Loại sân:"), gbc);
        gbc.gridx = 1; cbSportType = new JComboBox<>(); formPanel.add(cbSportType, gbc);
        gbc.gridx = 2; formPanel.add(new JLabel("Giá (VNĐ/ca):"), gbc);
        gbc.gridx = 3; txtPrice = new JTextField(15); formPanel.add(txtPrice, gbc);

        // Row 2
        gbc.gridx = 0; gbc.gridy = 2; formPanel.add(new JLabel("Địa chỉ:"), gbc);
        gbc.gridx = 1; gbc.gridwidth = 3; txtAddress = new JTextField(40); formPanel.add(txtAddress, gbc);
        gbc.gridwidth = 1;
        
        // Row 3
        gbc.gridx = 0; gbc.gridy = 3; formPanel.add(new JLabel("Mô tả:"), gbc);
        gbc.gridx = 1; gbc.gridwidth = 3; txtDesc = new JTextField(40); formPanel.add(txtDesc, gbc);
        gbc.gridwidth = 1;

        // Row 4
        gbc.gridx = 0; gbc.gridy = 4; formPanel.add(new JLabel("Trạng thái:"), gbc);
        gbc.gridx = 1; 
        JPanel statusPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        rdoActive = new JRadioButton("Hoạt động", true);
        rdoInactive = new JRadioButton("Bảo trì");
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
        searchPanel.add(new JLabel("Lọc Danh Mục:"));
        cbFilterCategory = new JComboBox<>();
        cbFilterCategory.addItem("Tất cả");
        searchPanel.add(cbFilterCategory);

        searchPanel.add(new JLabel("Trạng thái:"));
        cbFilterStatus = new JComboBox<>(new String[]{"Tất cả", "Hoạt động", "Bảo trì"});
        searchPanel.add(cbFilterStatus);

        searchPanel.add(new JLabel("Tìm tên sân:"));
        txtSearch = new JTextField(15);
        btnSearch = new JButton("Tìm & Lọc");
        searchPanel.add(txtSearch); 
        searchPanel.add(btnSearch);

        JPanel centerTop = new JPanel(new BorderLayout());
        centerTop.add(formPanel, BorderLayout.CENTER);
        centerTop.add(btnPanel, BorderLayout.SOUTH);

        topPanel.add(centerTop, BorderLayout.CENTER);
        topPanel.add(searchPanel, BorderLayout.SOUTH);
        add(topPanel, BorderLayout.NORTH);

        // Table
        tableModel = new DefaultTableModel(new Object[]{"ID", "Tên sân", "Loại", "Giá", "Địa chỉ", "Trạng thái"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Danh sách Sân bóng"));
        add(scrollPane, BorderLayout.CENTER);
    }
    
    // --- GETTERS & SETTERS CHO CONTROLLER ---

    public void loadSportTypes(List<SportType> list) {
        cbSportType.removeAllItems();
        cbFilterCategory.removeAllItems();
        cbFilterCategory.addItem("Tất cả");
        for (SportType st : list) {
            cbSportType.addItem(st);
            cbFilterCategory.addItem(st.getCategoryName());
        }
    }

    public void setTableData(List<Field> list) {
        tableModel.setRowCount(0);
        for (Field f : list) {
            tableModel.addRow(new Object[]{
                    f.getFieldId(),
                    f.getNameField(),
                    f.getSportTypeId(),
                    f.getPrice(),
                    f.getAddress(),
                    f.isStatus() ? "Hoạt động" : "Bảo trì"
            });
        }
    }

    public void setFormEditMode(Field f) {
        txtId.setText(String.valueOf(f.getFieldId()));
        txtName.setText(f.getNameField());
        txtPrice.setText(String.valueOf(f.getPrice()));
        txtAddress.setText(f.getAddress());
        txtDesc.setText(f.getDescriptionField());
        if (f.isStatus()) rdoActive.setSelected(true); else rdoInactive.setSelected(true);
        
        for (int i = 0; i < cbSportType.getItemCount(); i++) {
            if (cbSportType.getItemAt(i).getSportTypeId().equals(f.getSportTypeId())) {
                cbSportType.setSelectedIndex(i);
                break;
            }
        }
    }

    public void clearForm() {
        txtId.setText(""); txtName.setText("");
        txtPrice.setText(""); txtAddress.setText("");
        txtDesc.setText(""); txtSearch.setText("");
        if (cbSportType.getItemCount() > 0) cbSportType.setSelectedIndex(0);
        rdoActive.setSelected(true);
        table.clearSelection();
    }

    public Field getFieldFromForm() {
        SportType st = (SportType) cbSportType.getSelectedItem();
        return new Field(
                txtId.getText().isEmpty() ? 0 : Integer.parseInt(txtId.getText()),
                st.getSportTypeId(),
                txtName.getText().trim(),
                txtDesc.getText().trim(),
                Double.parseDouble(txtPrice.getText().trim()),
                null, // image
                txtAddress.getText().trim(),
                rdoActive.isSelected()
        );
    }

    public String getIdFromForm() {
        return txtId.getText();
    }

    public String getSearchKeyword() {
        return txtSearch.getText().trim();
    }
    
    public String getFilterCategory() {
        return cbFilterCategory.getSelectedItem() == null ? "Tất cả" : cbFilterCategory.getSelectedItem().toString();
    }
    
    public String getFilterStatus() {
        return cbFilterStatus.getSelectedItem() == null ? "Tất cả" : cbFilterStatus.getSelectedItem().toString();
    }

    public boolean validateForm() {
        if (txtName.getText().trim().isEmpty() || txtPrice.getText().trim().isEmpty() || 
            txtAddress.getText().trim().isEmpty() || cbSportType.getSelectedItem() == null) {
            showMessage("Vui lòng nhập đầy đủ các trường bắt buộc!", true);
            return false;
        }
        try {
            double price = Double.parseDouble(txtPrice.getText().trim());
            if (price < 0) {
                showMessage("Giá sân không được âm!", true);
                return false;
            }
        } catch (NumberFormatException e) {
            showMessage("Giá sân phải là số!", true);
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
