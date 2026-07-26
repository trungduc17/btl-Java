# ⚽ Sportify Admin Dashboard - Hệ Thống Quản Lý Sân Thể Thao 

## Giới thiệu dự án
**Sportify Admin Dashboard** là một ứng dụng được xây dựng bằng **Java Swing** dành riêng cho người quản trị (Admin) của hệ thống Sportify. Ứng dụng cung cấp giao diện trực quan giúp Admin dễ dàng quản lý toàn bộ dữ liệu của hệ thống đặt sân bóng, theo dõi doanh thu và xuất báo cáo một cách chuyên nghiệp.

Ứng dụng này hoạt động độc lập hoặc song song với hệ thống Website Spring Boot, sử dụng chung cơ sở dữ liệu MySQL `sportify`.

## 🌟 Các tính năng chính (Modules)

1. Dashboard (Tổng quan):
   - Theo dõi nhanh số lượng phiếu đặt trong ngày, số sân đang hoạt động.
   - Thống kê tỷ lệ phần trăm các trạng thái đặt sân (Hoàn thành, Đã đặt cọc, Hủy).
2. Quản lý Danh mục (Sport Types):
   - Thêm, sửa, xóa các bộ môn thể thao (Bóng đá, Tennis, Cầu lông...).
3. Quản lý Sân bóng (Fields):
   - Quản lý thông tin sân, cấu hình giá sân (VNĐ/ca), trạng thái bảo trì/hoạt động.
4. Quản lý Người dùng (Users):
   - Xem danh sách và quản lý thông tin khách hàng.
5. Quản lý Đặt sân (Bookings):
   - Mô hình Master-Detail linh hoạt.
   - Tự động lọc sân theo Danh mục, chặn đặt trùng lịch (Conflict Check).
   - Hỗ trợ Xuất hóa đơn ra file PDF chuyên nghiệp.
6. **Báo cáo Thống kê (Statistics):
   - Trực quan hóa doanh thu theo từng tháng trong năm bằng biểu đồ cột (JFreeChart).

## 🛠 Công nghệ sử dụng
- **Ngôn ngữ:** Java 17 (hoặc tương đương)
- **Giao diện:** Java Swing
- **Cơ sở dữ liệu:** MySQL
- **Thư viện bên thứ ba (qua Maven):**
  - `mysql-connector-j`: Kết nối CSDL MySQL.
  - `itextpdf` (5.5.13.3): Hỗ trợ xuất phiếu đặt sân ra file PDF.
  - `jfreechart` (1.5.3): Vẽ biểu đồ thống kê doanh thu trực quan.

##  Hướng dẫn cài đặt và chạy ứng dụng

### Bước 1: Chuẩn bị Cơ sở dữ liệu
1. Mở XAMPP/MySQL Workbench và tạo Database có tên là `sportify`.
2. Import file SQL chứa cấu trúc CSDL vào Database `sportify`.
3. Lưu ý: DB cần hỗ trợ tài khoản `root` và mật khẩu rỗng `""` ở cổng `3306`. 
   *(Nếu DB của bạn có mật khẩu, hãy sửa cấu hình trong file `src/main/java/duan/sportify/admin/utils/DBConnect.java`)*.

### Bước 2: Cài đặt và Mở dự án
1. Dự án sử dụng Maven để quản lý thư viện. Hãy mở dự án bằng bất kỳ IDE nào hỗ trợ Java Maven như **NetBeans**, **IntelliJ IDEA**, hoặc **Eclipse**.
2. Đợi IDE tự động tải các thư viện Dependencies (iTextPDF, JFreeChart, MySQL Connector) về máy.

### Bước 3: Chạy ứng dụng
1. Điều hướng tới file khởi chạy chính: 
   `src/main/java/duan/sportify/admin/Main.java`
2. Click chuột phải vào file `Main.java` và chọn **Run File** (hoặc Run 'Main.main()').
3. Chương trình sẽ tự động đồng bộ hóa cấu trúc Database (chuyển đổi kiểu dữ liệu cột nếu cần) và hiển thị giao diện Đăng nhập (hoặc vào thẳng Dashboard).

---

