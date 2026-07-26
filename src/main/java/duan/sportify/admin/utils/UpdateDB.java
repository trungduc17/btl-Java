package duan.sportify.admin.utils;

import java.sql.Connection;
import java.sql.Statement;

public class UpdateDB {
    public static void main(String[] args) {
        try (Connection conn = DBConnect.getConnection();
             Statement stmt = conn.createStatement()) {
            
            try {
                stmt.executeUpdate("ALTER TABLE bookingdetails DROP COLUMN shiftid");
            } catch (Exception e) {
                System.out.println("Drop shiftid failed, maybe already dropped: " + e.getMessage());
            }

            try {
                stmt.executeUpdate("ALTER TABLE bookingdetails ADD COLUMN timeslot VARCHAR(20) NOT NULL AFTER fieldid");
            } catch (Exception e) {
                System.out.println("Add timeslot failed, maybe already exists: " + e.getMessage());
            }

            System.out.println("DB SCHEMA UPDATE COMPLETE.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
