package duan.sportify.admin.controllers;

import duan.sportify.admin.dao.UserDAO;
import duan.sportify.admin.models.User;
import duan.sportify.admin.views.UserView;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class UserController {
    private UserView view;
    private UserDAO dao;

    public UserController(UserView view, UserDAO dao) {
        this.view = view;
        this.dao = dao;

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
                String username = view.getTable().getValueAt(row, 0).toString();
                List<User> users = dao.searchByUsernameOrEmail(username);
                if (!users.isEmpty()) {
                    view.setFormEditMode(users.get(0));
                }
            }
        });
    }

    private void loadData() {
        List<User> list = dao.getAll();
        view.setTableData(list);
    }

    class AddAction implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            if (view.validateForm()) {
                if (dao.insert(view.getUserFromForm())) {
                    view.showMessage("Thêm thành công!", false);
                    view.clearForm();
                    loadData();
                } else {
                    view.showMessage("Thêm thất bại. Username có thể đã tồn tại.", true);
                }
            }
        }
    }

    class UpdateAction implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            if (view.validateForm()) {
                if (dao.update(view.getUserFromForm())) {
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
            String username = view.getUsernameFromForm();
            if (username.isEmpty()) {
                view.showMessage("Vui lòng chọn người dùng cần xóa!", true);
                return;
            }
            if (view.showConfirm("Bạn có chắc chắn muốn xóa user này?") == JOptionPane.YES_OPTION) {
                if (dao.delete(username)) {
                    view.showMessage("Xóa thành công!", false);
                    view.clearForm();
                    loadData();
                } else {
                    view.showMessage("Xóa thất bại. Người dùng này có thể đang có phiếu đặt sân.", true);
                }
            }
        }
    }

    class SearchAction implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String keyword = view.getSearchKeyword();
            List<User> list = dao.searchByUsernameOrEmail(keyword);
            view.setTableData(list);
        }
    }
}
