package duan.sportify.admin.controllers;

import duan.sportify.admin.dao.FieldDAO;
import duan.sportify.admin.dao.SportTypeDAO;
import duan.sportify.admin.models.Field;
import duan.sportify.admin.models.SportType;
import duan.sportify.admin.views.FieldView;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class FieldController {
    private FieldView view;
    private FieldDAO dao;
    private SportTypeDAO sportTypeDAO; // For loading combobox

    public FieldController(FieldView view, FieldDAO dao, SportTypeDAO sportTypeDAO) {
        this.view = view;
        this.dao = dao;
        this.sportTypeDAO = sportTypeDAO;

        // Load ComboBox SportTypes
        view.loadSportTypes(this.sportTypeDAO.getAll());
        
        loadData();

        this.view.addAddListener(new AddAction());
        this.view.addUpdateListener(new UpdateAction());
        this.view.addDeleteListener(new DeleteAction());
        this.view.addClearListener(e -> {
            view.clearForm();
            loadData();
        });
        this.view.addSearchListener(new SearchAction());

        this.view.getTable().getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && view.getTable().getSelectedRow() != -1) {
                int row = view.getTable().getSelectedRow();
                int id = (int) view.getTable().getValueAt(row, 0);
                List<Field> fields = dao.getAll();
                for (Field f : fields) {
                    if (f.getFieldId() == id) {
                        view.setFormEditMode(f);
                        break;
                    }
                }
            }
        });
    }

    public void refreshData() {
        view.loadSportTypes(sportTypeDAO.getAll());
        loadData();
    }

    private void loadData() {
        List<Field> list = dao.getAll();
        view.setTableData(list);
    }

    class AddAction implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            if (view.validateForm()) {
                if (dao.insert(view.getFieldFromForm())) {
                    view.showMessage("Thêm thành công!", false);
                    view.clearForm();
                    loadData();
                } else {
                    view.showMessage("Thêm thất bại.", true);
                }
            }
        }
    }

    class UpdateAction implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            if (view.getIdFromForm().isEmpty()) {
                view.showMessage("Vui lòng chọn sân để sửa!", true);
                return;
            }
            if (view.validateForm()) {
                if (dao.update(view.getFieldFromForm())) {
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
            String idStr = view.getIdFromForm();
            if (idStr.isEmpty()) {
                view.showMessage("Vui lòng chọn sân để xóa!", true);
                return;
            }
            if (view.showConfirm("Bạn có chắc chắn muốn xóa sân này?") == JOptionPane.YES_OPTION) {
                if (dao.delete(Integer.parseInt(idStr))) {
                    view.showMessage("Xóa thành công!", false);
                    view.clearForm();
                    loadData();
                } else {
                    view.showMessage("Xóa thất bại. Sân này có thể đã được đặt.", true);
                }
            }
        }
    }

    class SearchAction implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String keyword = view.getSearchKeyword();
            String categoryName = view.getFilterCategory();
            String statusStr = view.getFilterStatus();
            
            String sportTypeId = "Tất cả";
            if (!"Tất cả".equals(categoryName)) {
                List<SportType> allTypes = sportTypeDAO.getAll();
                for (SportType st : allTypes) {
                    if (st.getCategoryName().equals(categoryName)) {
                        sportTypeId = st.getSportTypeId();
                        break;
                    }
                }
            }
            
            Boolean status = null;
            if ("Hoạt động".equals(statusStr)) status = true;
            else if ("Bảo trì".equals(statusStr)) status = false;

            List<Field> list = dao.filter(keyword, sportTypeId, status);
            view.setTableData(list);
        }
    }
}
