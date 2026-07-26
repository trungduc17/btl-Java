package duan.sportify.admin.controllers;

import duan.sportify.admin.dao.BookingDAO;
import duan.sportify.admin.dao.BookingDetailDAO;
import duan.sportify.admin.dao.FieldDAO;
import duan.sportify.admin.dao.SportTypeDAO;
import duan.sportify.admin.models.Booking;
import duan.sportify.admin.models.BookingDetail;
import duan.sportify.admin.utils.PDFExporter;
import duan.sportify.admin.views.BookingView;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.util.Date;
import java.util.List;

public class BookingController {
    private BookingView view;
    private BookingDAO bookingDAO;
    private BookingDetailDAO detailDAO;
    private FieldDAO fieldDAO;
    private SportTypeDAO sportTypeDAO;
    private List<Booking> currentBookings;

    public BookingController(BookingView view, BookingDAO bookingDAO, BookingDetailDAO detailDAO, FieldDAO fieldDAO, SportTypeDAO sportTypeDAO) {
        this.view = view;
        this.bookingDAO = bookingDAO;
        this.detailDAO = detailDAO;
        this.fieldDAO = fieldDAO;
        this.sportTypeDAO = sportTypeDAO;

        refreshData();

        this.view.addAddListener(new AddAction());
        this.view.addUpdateListener(new UpdateAction());
        this.view.addDeleteListener(new DeleteAction());
        this.view.addClearListener(e -> {
            view.clearForm();
            loadMasterData();
        });
        this.view.addSearchListener(new SearchAction());
        this.view.addExportPDFListener(new ExportPDFAction());

        this.view.getMasterTable().getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && view.getMasterTable().getSelectedRow() != -1) {
                int row = view.getMasterTable().getSelectedRow();
                int bookingId = (int) view.getMasterTable().getValueAt(row, 0);
                
                Booking selected = null;
                for (Booking b : currentBookings) {
                    if (b.getBookingId() == bookingId) {
                        selected = b;
                        break;
                    }
                }
                
                List<BookingDetail> details = detailDAO.getByBookingId(bookingId);
                BookingDetail detail = details.isEmpty() ? null : details.get(0);

                if (selected != null) {
                    view.setFormEditMode(selected, detail);
                }
                view.setDetailData(details);
            }
        });
    }

    public void refreshData() {
        view.loadSportTypes(sportTypeDAO.getAll());
        view.loadFields(fieldDAO.getAll());
        loadMasterData();
    }

    private void loadMasterData() {
        String keyword = view.getSearchKeyword();
        String status = view.getFilterStatus();
        String date = view.getFilterDate();
        
        currentBookings = bookingDAO.filter(keyword, status, date);
        view.setMasterData(currentBookings);
    }

    class AddAction implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            if (view.validateForm()) {
                BookingDetail pendingDetail = view.getDetailFromForm(0);
                
                // Check conflict
                if (detailDAO.checkConflict(pendingDetail.getFieldId(), pendingDetail.getPlayDate(), pendingDetail.getTimeSlot(), 0)) {
                    view.showMessage("Sân này đã có người đặt trong khoảng thời gian trên!", true);
                    return;
                }

                Booking b = view.getBookingFromForm(new Date()); 
                int newBookingId = bookingDAO.insert(b);
                if (newBookingId > 0) {
                    pendingDetail.setBookingId(newBookingId);
                    detailDAO.insert(pendingDetail);
                    view.showMessage("Thêm phiếu đặt sân thành công!", false);
                    view.clearForm();
                    loadMasterData();
                } else {
                    view.showMessage("Thêm thất bại. Nguyên nhân có thể do Username (Khách hàng) chưa tồn tại trong hệ thống!", true);
                }
            }
        }
    }

    class UpdateAction implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            if (view.getIdFromForm().isEmpty()) {
                view.showMessage("Vui lòng chọn phiếu đặt sân để sửa!", true);
                return;
            }
            if (view.validateForm()) {
                int bookingId = Integer.parseInt(view.getIdFromForm());
                
                BookingDetail pendingDetail = view.getDetailFromForm(bookingId);
                // Check conflict excluding current booking
                if (detailDAO.checkConflict(pendingDetail.getFieldId(), pendingDetail.getPlayDate(), pendingDetail.getTimeSlot(), bookingId)) {
                    view.showMessage("Sân này đã có người đặt trong khoảng thời gian trên!", true);
                    return;
                }

                Date originalDate = new Date();
                for (Booking b : currentBookings) {
                    if (b.getBookingId() == bookingId) {
                        originalDate = b.getBookingDate();
                        break;
                    }
                }
                Booking b = view.getBookingFromForm(originalDate);
                if (bookingDAO.update(b)) {
                    // Xóa chi tiết cũ và thêm mới (hoặc update)
                    detailDAO.deleteByBookingId(bookingId);
                    detailDAO.insert(pendingDetail);

                    view.showMessage("Cập nhật thành công!", false);
                    view.clearForm();
                    loadMasterData();
                } else {
                    view.showMessage("Cập nhật thất bại. Nguyên nhân có thể do Username không hợp lệ!", true);
                }
            }
        }
    }

    class DeleteAction implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            int row = view.getMasterTable().getSelectedRow();
            if (row == -1) {
                view.showMessage("Vui lòng chọn một phiếu đặt sân!", true);
                return;
            }
            int bookingId = (int) view.getMasterTable().getValueAt(row, 0);
            if (view.showConfirm("Bạn có chắc chắn muốn xóa phiếu này?\nHành động này sẽ xóa cả chi tiết đặt sân.") == JOptionPane.YES_OPTION) {
                detailDAO.deleteByBookingId(bookingId);
                if (bookingDAO.delete(bookingId)) {
                    view.showMessage("Xóa thành công!", false);
                    view.clearForm();
                    loadMasterData();
                } else {
                    view.showMessage("Xóa thất bại!", true);
                }
            }
        }
    }

    class SearchAction implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            loadMasterData();
        }
    }

    class ExportPDFAction implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            int row = view.getMasterTable().getSelectedRow();
            if (row == -1) {
                view.showMessage("Vui lòng chọn một phiếu đặt sân để xuất!", true);
                return;
            }

            int bookingId = (int) view.getMasterTable().getValueAt(row, 0);
            Booking selectedBooking = null;
            for (Booking b : currentBookings) {
                if (b.getBookingId() == bookingId) {
                    selectedBooking = b;
                    break;
                }
            }
            if (selectedBooking == null) return;

            List<BookingDetail> details = detailDAO.getByBookingId(bookingId);

            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setDialogTitle("Lưu file PDF");
            fileChooser.setSelectedFile(new File("Booking_" + bookingId + ".pdf"));
            if (fileChooser.showSaveDialog(view) == JFileChooser.APPROVE_OPTION) {
                File fileToSave = fileChooser.getSelectedFile();
                if (PDFExporter.exportBookingReceipt(fileToSave.getAbsolutePath(), selectedBooking, details)) {
                    view.showMessage("Xuất PDF thành công tại: " + fileToSave.getAbsolutePath(), false);
                } else {
                    view.showMessage("Có lỗi xảy ra khi xuất PDF!", true);
                }
            }
        }
    }
}
