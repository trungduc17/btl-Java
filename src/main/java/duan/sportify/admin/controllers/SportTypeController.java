package duan.sportify.admin.controllers;

import duan.sportify.admin.dao.SportTypeDAO;
import duan.sportify.admin.models.SportType;
import duan.sportify.admin.views.SportTypeView;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class SportTypeController {
    private SportTypeView view;
    private SportTypeDAO dao;

    public SportTypeController(SportTypeView view, SportTypeDAO dao) {
        this.view = view;
        this.dao = dao;

        // Tải dữ liệu ban đầu
        loadData();

        // Gắn sự kiện từ View
        this.view.addAddListener(new AddAction());
        this.view.addUpdateListener(new UpdateAction());
        this.view.addDeleteListener(new DeleteAction());
        this.view.addClearListener(e -> {
            view.clearForm();
            loadData();
        });
        this.view.addSearchListener(new SearchAction());

        // Lắng nghe sự kiện click trên Table
        this.view.getTable().getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && view.getTable().getSelectedRow() != -1) {
                int row = view.getTable().getSelectedRow();
                String id = view.getTable().getValueAt(row, 0).toString();
                String name = view.getTable().getValueAt(row, 1).toString();
                view.setFormEditMode(new SportType(id, name));
            }
        });
    }

    private void loadData() {
        List<SportType> list = dao.getAll();
        view.setTableData(list);
    }

    // --- CÁC CLASS XỬ LÝ SỰ KIỆN ---

    class AddAction implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            if (view.validateForm()) {
                SportType st = view.getSportTypeFromForm();
                if (dao.insert(st)) {
                    view.showMessage("Thêm thành công!", false);
                    view.clearForm();
                    loadData();
                } else {
                    view.showMessage("Thêm thất bại. Mã loại sân có thể đã tồn tại.", true);
                }
            }
        }
    }

    class UpdateAction implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            if (view.validateForm()) {
                SportType st = view.getSportTypeFromForm();
                if (dao.update(st)) {
                    view.showMessage("Cập nhật thành công!", false);
                    view.clearForm();
                    loadData();
                } else {
                    view.showMessage("Cập nhật thất bại.", true);
                }
            }
        }
    }

    class DeleteAction implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            SportType st = view.getSportTypeFromForm();
            if (st.getSportTypeId() == null || st.getSportTypeId().isEmpty()) {
                view.showMessage("Vui lòng chọn dòng cần xóa!", true);
                return;
            }
            if (view.showConfirm("Bạn có chắc chắn muốn xóa?") == JOptionPane.YES_OPTION) {
                if (dao.delete(st.getSportTypeId())) {
                    view.showMessage("Xóa thành công!", false);
                    view.clearForm();
                    loadData();
                } else {
                    view.showMessage("Xóa thất bại. Có thể danh mục này đang có sân liên kết.", true);
                }
            }
        }
    }

    class SearchAction implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String keyword = view.getSearchKeyword();
            List<SportType> list = dao.searchByName(keyword);
            view.setTableData(list);
        }
    }
}
