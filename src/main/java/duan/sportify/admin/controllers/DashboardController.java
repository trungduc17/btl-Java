package duan.sportify.admin.controllers;

import duan.sportify.admin.dao.DashboardDAO;
import duan.sportify.admin.views.DashboardView;

public class DashboardController {
    
    private DashboardView view;
    private DashboardDAO dao;

    public DashboardController(DashboardView view, DashboardDAO dao) {
        this.view = view;
        this.dao = dao;
        refreshData();
    }

    public void refreshData() {
        int todayBookings = dao.getTodayBookingsCount();
        int activeFields = dao.getActiveFieldsCount();
        double todayRev = dao.getTodayRevenue();
        double monthRev = dao.getThisMonthRevenue();
        
        int completed = dao.getTodayStatusCount("Hoàn thành");
        int deposited = dao.getTodayStatusCount("Đã đặt cọc");
        int canceled = dao.getTodayStatusCount("Hủy đặt");

        view.updateData(todayBookings, activeFields, todayRev, monthRev, completed, deposited, canceled);
    }
}
