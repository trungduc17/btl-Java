-- Tạo Database
CREATE DATABASE IF NOT EXISTS sportify CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE sportify;

-- Bảng Danh mục Sân (sporttype)
CREATE TABLE IF NOT EXISTS sporttype (
    sporttypeid VARCHAR(6) PRIMARY KEY,
    categoryname VARCHAR(30) NOT NULL
);

-- Bảng Người dùng (users)
CREATE TABLE IF NOT EXISTS users (
    username VARCHAR(16) PRIMARY KEY,
    passwords VARCHAR(16) NOT NULL,
    firstname VARCHAR(50) NOT NULL,
    lastname VARCHAR(50),
    phone VARCHAR(10) NOT NULL,
    email VARCHAR(50) NOT NULL,
    address VARCHAR(100) NOT NULL,
    image VARCHAR(50),
    gender BOOLEAN,
    status BOOLEAN
);

-- Bảng Sân bóng (field)
CREATE TABLE IF NOT EXISTS field (
    fieldid INT AUTO_INCREMENT PRIMARY KEY,
    sporttypeid VARCHAR(6) NOT NULL,
    namefield VARCHAR(50) NOT NULL,
    descriptionfield VARCHAR(200),
    price DOUBLE NOT NULL,
    image VARCHAR(100),
    address VARCHAR(200) NOT NULL,
    status BOOLEAN,
    FOREIGN KEY (sporttypeid) REFERENCES sporttype(sporttypeid) ON UPDATE CASCADE ON DELETE RESTRICT
);

-- Bảng Ca (shifts) - Dùng cho chi tiết đặt sân
CREATE TABLE IF NOT EXISTS shifts (
    shiftid INT AUTO_INCREMENT PRIMARY KEY,
    starttime TIME,
    endtime TIME
);

-- Bảng Phiếu đặt sân (bookings)
CREATE TABLE IF NOT EXISTS bookings (
    bookingid INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(16) NOT NULL,
    bookingdate DATETIME NOT NULL,
    bookingprice DOUBLE NOT NULL,
    phone VARCHAR(10) NOT NULL,
    note VARCHAR(200),
    bookingstatus VARCHAR(20) NOT NULL,
    FOREIGN KEY (username) REFERENCES users(username) ON UPDATE CASCADE ON DELETE RESTRICT
);

-- Bảng Chi tiết đặt sân (bookingdetails)
CREATE TABLE IF NOT EXISTS bookingdetails (
    bookingdetailid INT AUTO_INCREMENT PRIMARY KEY,
    bookingid INT NOT NULL,
    shiftid INT NOT NULL,
    playdate DATE NOT NULL,
    fieldid INT NOT NULL,
    price DOUBLE NOT NULL,
    FOREIGN KEY (bookingid) REFERENCES bookings(bookingid) ON UPDATE CASCADE ON DELETE CASCADE,
    FOREIGN KEY (fieldid) REFERENCES field(fieldid) ON UPDATE CASCADE ON DELETE RESTRICT
    -- Có thể thêm khóa ngoại cho shiftid nếu cần: FOREIGN KEY (shiftid) REFERENCES shifts(shiftid)
);

-- INSERT DỮ LIỆU MẪU (Dummy Data)

-- Thêm Danh mục thể thao
INSERT INTO sporttype (sporttypeid, categoryname) VALUES 
('B01', 'Sân Bóng Đá'),
('T01', 'Sân Tennis'),
('C01', 'Sân Cầu Lông');

-- Thêm Users
INSERT INTO users (username, passwords, firstname, lastname, phone, email, address, gender, status) VALUES 
('admin01', '123456', 'Nguyễn', 'Văn Admin', '0912345678', 'admin@gmail.com', 'Hà Nội', 1, 1),
('khach01', '123456', 'Trần', 'Thị Khách', '0987654321', 'khach@gmail.com', 'HCM', 0, 1);

-- Thêm Sân Bóng
INSERT INTO field (sporttypeid, namefield, descriptionfield, price, address, status) VALUES 
('B01', 'Sân Bóng Nam Từ Liêm', 'Sân cỏ nhân tạo 7 người', 300000, 'Nam Từ Liêm, HN', 1),
('T01', 'Sân Tennis Mỹ Đình', 'Sân tiêu chuẩn', 500000, 'Mỹ Đình, HN', 1);

-- Thêm Phiếu Đặt Sân
INSERT INTO bookings (username, bookingdate, bookingprice, phone, note, bookingstatus) VALUES 
('khach01', NOW(), 300000, '0987654321', 'Đá giao lưu', 'Đã xác nhận');

-- Thêm Chi Tiết Đặt Sân
INSERT INTO bookingdetails (bookingid, shiftid, playdate, fieldid, price) VALUES 
(1, 1, CURDATE(), 1, 300000);
