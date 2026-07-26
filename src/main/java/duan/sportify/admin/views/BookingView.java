package duan.sportify.admin.views;

import duan.sportify.admin.models.Booking;
import duan.sportify.admin.models.BookingDetail;
import duan.sportify.admin.models.Field;
import duan.sportify.admin.models.SportType;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionListener;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class BookingView extends JPanel {

    private JTextField txtBookingId, txtUsername, txtPhone, txtPrice, txtNote, txtSearch, txtSearchDate;
    private JComboBox<String> cbStatus, cbFilterStatus, cbTimeSlot;
    private JComboBox<SportType> cbSportType;
    private JComboBox<Field> cbField;
    private List<Field> allFields;
    private JTextField txtPlayDate;
    private JTable masterTable, detailTable;
    private DefaultTableModel masterModel, detailModel;
    private JButton btnAdd, btnUpdate, btnDelete, btnClear, btnSearch, btnExportPDF;

    private SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm");
    private SimpleDateFormat dateOnly = new SimpleDateFormat("dd/MM/yyyy");

    public BookingView() {
        setLayout(new BorderLayout(0, 10));
        initUI();
    }

    private void initUI() {
        JPanel topPanel = new JPanel(new BorderLayout());
        
        // --- Form Panel ---
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createTitledBorder("Thông tin Phiếu Đặt Sân (Bao gồm chi tiết)"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Row 0
        gbc.gridx = 0; gbc.gridy = 0; formPanel.add(new JLabel("Mã Phiếu:"), gbc);
        gbc.gridx = 1; txtBookingId = new JTextField(15); txtBookingId.setEditable(false); formPanel.add(txtBookingId, gbc);
        gbc.gridx = 2; formPanel.add(new JLabel("Username:"), gbc);
        gbc.gridx = 3; txtUsername = new JTextField(15); formPanel.add(txtUsername, gbc);
        gbc.gridx = 4; formPanel.add(new JLabel("SĐT:"), gbc);
        gbc.gridx = 5; txtPhone = new JTextField(15); formPanel.add(txtPhone, gbc);

        // Row 1
        gbc.gridx = 0; gbc.gridy = 1; formPanel.add(new JLabel("Danh mục:"), gbc);
        gbc.gridx = 1; cbSportType = new JComboBox<>(); formPanel.add(cbSportType, gbc);
        gbc.gridx = 2; formPanel.add(new JLabel("Chọn Sân:"), gbc);
        gbc.gridx = 3; cbField = new JComboBox<>(); formPanel.add(cbField, gbc);
        gbc.gridx = 4; formPanel.add(new JLabel("Ngày chơi (dd/MM/yyyy):"), gbc);
        gbc.gridx = 5; txtPlayDate = new JTextField(15); formPanel.add(txtPlayDate, gbc);

        // Row 2
        gbc.gridx = 0; gbc.gridy = 2; formPanel.add(new JLabel("Giờ chơi:"), gbc);
        gbc.gridx = 1; 
        cbTimeSlot = new JComboBox<>(new String[]{"07:00-08:30", "08:30-10:00", "10:00-11:30", "14:00-15:30", "15:30-17:00", "17:30-19:00", "19:00-20:30"}); 
        formPanel.add(cbTimeSlot, gbc);
        gbc.gridx = 2; formPanel.add(new JLabel("Tổng tiền:"), gbc);
        gbc.gridx = 3; txtPrice = new JTextField(15); formPanel.add(txtPrice, gbc);
        gbc.gridx = 4; formPanel.add(new JLabel("Trạng thái:"), gbc);
        gbc.gridx = 5; 
        cbStatus = new JComboBox<>(new String[]{"Hoàn thành", "Đã đặt cọc", "Hủy đặt"}); 
        formPanel.add(cbStatus, gbc);

        // Row 3
        gbc.gridx = 0; gbc.gridy = 3; formPanel.add(new JLabel("Ghi chú:"), gbc);
        gbc.gridx = 1; txtNote = new JTextField(15); formPanel.add(txtNote, gbc);

        // --- Event for Cascading ComboBox ---
        cbSportType.addActionListener(e -> {
            if (cbSportType.getSelectedItem() != null && allFields != null) {
                SportType selectedType = (SportType) cbSportType.getSelectedItem();
                cbField.removeAllItems();
                for (Field f : allFields) {
                    if (f.getSportTypeId().equals(selectedType.getSportTypeId())) {
                        cbField.addItem(f);
                    }
                }
            }
        });

        // --- Buttons Panel ---
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        btnAdd = new JButton("Thêm Phiếu");
        btnUpdate = new JButton("Sửa Phiếu");
        btnDelete = new JButton("Xóa Phiếu");
        btnClear = new JButton("Làm mới");
        btnExportPDF = new JButton("Xuất PDF Phiếu Đặt");
        
        btnPanel.add(btnAdd);
        btnPanel.add(btnUpdate);
        btnPanel.add(btnClear);
        btnPanel.add(btnDelete);
        btnPanel.add(btnExportPDF);

        // --- Search Panel ---
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        searchPanel.add(new JLabel("Tìm User/SĐT:"));
        txtSearch = new JTextField(10);
        searchPanel.add(txtSearch);
        
        searchPanel.add(new JLabel("Lọc Trạng thái:"));
        cbFilterStatus = new JComboBox<>(new String[]{"Tất cả", "Hoàn thành", "Đã đặt cọc", "Hủy đặt"});
        searchPanel.add(cbFilterStatus);

        searchPanel.add(new JLabel("Lọc Ngày đặt (dd/MM/yyyy):"));
        txtSearchDate = new JTextField(10);
        searchPanel.add(txtSearchDate);

        btnSearch = new JButton("Tìm & Lọc");
        searchPanel.add(btnSearch);

        JPanel centerTop = new JPanel(new BorderLayout());
        centerTop.add(formPanel, BorderLayout.CENTER);
        centerTop.add(btnPanel, BorderLayout.SOUTH);

        topPanel.add(centerTop, BorderLayout.CENTER);
        topPanel.add(searchPanel, BorderLayout.SOUTH);

        add(topPanel, BorderLayout.NORTH);

        // --- Master Table (Bookings) ---
        masterModel = new DefaultTableModel(new Object[]{"Mã Đặt", "Username", "SĐT", "Ngày đặt", "Tổng tiền", "Trạng thái", "Ghi chú"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        masterTable = new JTable(masterModel);
        masterTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane masterScroll = new JScrollPane(masterTable);
        masterScroll.setBorder(BorderFactory.createTitledBorder("Danh sách Phiếu Đặt Sân (Master)"));
        masterScroll.setPreferredSize(new Dimension(800, 200));

        // --- Detail Table (BookingDetails) ---
        detailModel = new DefaultTableModel(new Object[]{"Mã CTT", "Mã Sân", "Giờ chơi", "Ngày chơi", "Giá"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        detailTable = new JTable(detailModel);
        JScrollPane detailScroll = new JScrollPane(detailTable);
        detailScroll.setBorder(BorderFactory.createTitledBorder("Chi tiết Đặt Sân (Detail)"));
        detailScroll.setPreferredSize(new Dimension(800, 100));

        JSplitPane splitPane = new JSplitPane(JSplitPane.VERTICAL_SPLIT, masterScroll, detailScroll);
        splitPane.setResizeWeight(0.6);
        add(splitPane, BorderLayout.CENTER);
    }
    
    // --- GETTERS & SETTERS CHO CONTROLLER ---

    public void loadSportTypes(List<SportType> types) {
        cbSportType.removeAllItems();
        for (SportType t : types) {
            cbSportType.addItem(t);
        }
    }

    public void loadFields(List<Field> fields) {
        this.allFields = fields;
        if (cbSportType.getItemCount() > 0) {
            cbSportType.setSelectedIndex(0); // This triggers the cascade
        }
    }

    public void setMasterData(List<Booking> bookings) {
        masterModel.setRowCount(0);
        detailModel.setRowCount(0);
        for (Booking b : bookings) {
            masterModel.addRow(new Object[]{
                    b.getBookingId(),
                    b.getUsername(),
                    b.getPhone(),
                    sdf.format(b.getBookingDate()),
                    b.getBookingPrice(),
                    b.getBookingStatus(),
                    b.getNote()
            });
        }
    }

    public void setDetailData(List<BookingDetail> details) {
        detailModel.setRowCount(0);
        for (BookingDetail d : details) {
            detailModel.addRow(new Object[]{
                    d.getBookingDetailId(),
                    d.getFieldId(),
                    d.getTimeSlot(),
                    dateOnly.format(d.getPlayDate()),
                    d.getPrice()
            });
        }
    }

    public void setFormEditMode(Booking b, BookingDetail detail) {
        txtBookingId.setText(String.valueOf(b.getBookingId()));
        txtUsername.setText(b.getUsername());
        txtPhone.setText(b.getPhone());
        txtPrice.setText(String.valueOf(b.getBookingPrice()));
        txtNote.setText(b.getNote());
        cbStatus.setSelectedItem(b.getBookingStatus());

        if (detail != null) {
            txtPlayDate.setText(dateOnly.format(detail.getPlayDate()));
            cbTimeSlot.setSelectedItem(detail.getTimeSlot());
            
            // Find field to set sport type
            Field selectedField = null;
            if (allFields != null) {
                for (Field f : allFields) {
                    if (f.getFieldId() == detail.getFieldId()) {
                        selectedField = f;
                        break;
                    }
                }
            }
            
            // Set sport type
            if (selectedField != null) {
                for (int i = 0; i < cbSportType.getItemCount(); i++) {
                    if (cbSportType.getItemAt(i).getSportTypeId().equals(selectedField.getSportTypeId())) {
                        cbSportType.setSelectedIndex(i);
                        break;
                    }
                }
                // Set field
                for (int i = 0; i < cbField.getItemCount(); i++) {
                    if (cbField.getItemAt(i).getFieldId() == detail.getFieldId()) {
                        cbField.setSelectedIndex(i);
                        break;
                    }
                }
            }
        }
    }

    public void clearForm() {
        txtBookingId.setText("");
        txtUsername.setText("");
        txtPhone.setText("");
        txtPrice.setText("");
        txtNote.setText("");
        txtPlayDate.setText("");
        cbStatus.setSelectedIndex(0);
        if (cbField.getItemCount() > 0) cbField.setSelectedIndex(0);
        cbTimeSlot.setSelectedIndex(0);
        masterTable.clearSelection();
    }

    public Booking getBookingFromForm(Date originalDate) {
        return new Booking(
                txtBookingId.getText().isEmpty() ? 0 : Integer.parseInt(txtBookingId.getText()),
                txtUsername.getText().trim(),
                originalDate != null ? originalDate : new Date(),
                txtPrice.getText().isEmpty() ? 0 : Double.parseDouble(txtPrice.getText()),
                txtPhone.getText().trim(),
                txtNote.getText().trim(),
                cbStatus.getSelectedItem().toString()
        );
    }

    public BookingDetail getDetailFromForm(int bookingId) {
        Field selectedField = (Field) cbField.getSelectedItem();
        Date pd = null;
        try {
            pd = dateOnly.parse(txtPlayDate.getText().trim());
        } catch (Exception e) {}
        return new BookingDetail(
                0,
                bookingId,
                cbTimeSlot.getSelectedItem().toString(),
                pd,
                selectedField != null ? selectedField.getFieldId() : 0,
                txtPrice.getText().isEmpty() ? 0 : Double.parseDouble(txtPrice.getText())
        );
    }

    public String getIdFromForm() {
        return txtBookingId.getText();
    }

    public String getSearchKeyword() {
        return txtSearch.getText().trim();
    }
    
    public String getFilterStatus() {
        return cbFilterStatus.getSelectedItem().toString();
    }
    
    public String getFilterDate() {
        return txtSearchDate.getText().trim();
    }

    public JTable getMasterTable() { return masterTable; }

    public boolean validateForm() {
        if (txtUsername.getText().trim().isEmpty() || txtPhone.getText().trim().isEmpty() || txtPrice.getText().trim().isEmpty() || txtPlayDate.getText().trim().isEmpty() || cbField.getSelectedItem() == null) {
            showMessage("Vui lòng nhập đầy đủ thông tin (kể cả Sân, Ngày chơi)!", true);
            return false;
        }
        if (!txtPhone.getText().trim().matches("^(0|\\+84)[0-9]{9}$")) {
            showMessage("Số điện thoại không hợp lệ (phải bắt đầu bằng 0 hoặc +84 và gồm 10 chữ số)!", true);
            return false;
        }
        try {
            Double.parseDouble(txtPrice.getText().trim());
        } catch (NumberFormatException e) {
            showMessage("Giá tiền phải là số hợp lệ!", true);
            return false;
        }
        try {
            dateOnly.setLenient(false);
            Date playDate = dateOnly.parse(txtPlayDate.getText().trim());
            
            Date bookingDate = new Date(); // Default to today
            if (!txtBookingId.getText().isEmpty() && masterTable.getSelectedRow() != -1) {
                try {
                    bookingDate = sdf.parse(masterTable.getValueAt(masterTable.getSelectedRow(), 3).toString());
                } catch (Exception ex) {}
            }
            Date normalizedBookingDate = dateOnly.parse(dateOnly.format(bookingDate));
            if (playDate.before(normalizedBookingDate)) {
                showMessage("Ngày chơi không được phép diễn ra trước Ngày đặt sân!", true);
                return false;
            }
        } catch (ParseException e) {
            showMessage("Ngày chơi không hợp lệ (Định dạng: dd/MM/yyyy)!", true);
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

    // --- ĐĂNG KÝ SỰ KIỆN CHO CONTROLLER ---
    
    public void addAddListener(ActionListener listener) { btnAdd.addActionListener(listener); }
    public void addUpdateListener(ActionListener listener) { btnUpdate.addActionListener(listener); }
    public void addDeleteListener(ActionListener listener) { btnDelete.addActionListener(listener); }
    public void addClearListener(ActionListener listener) { btnClear.addActionListener(listener); }
    public void addSearchListener(ActionListener listener) { btnSearch.addActionListener(listener); }
    public void addExportPDFListener(ActionListener listener) { btnExportPDF.addActionListener(listener); }
}
