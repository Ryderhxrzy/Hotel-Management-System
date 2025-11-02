CREATE DATABASE IF NOT EXISTS hotel_management;

USE hotel_management;

CREATE TABLE user_accounts (
    ID INT PRIMARY KEY AUTO_INCREMENT,
    user_name VARCHAR(30) NOT NULL,
    pass VARCHAR(30) NOT NULL,
    pin INT NOT NULL
);

INSERT INTO user_accounts (user_name, pass, pin)
VALUES ('test', '123', '1234'),
('admin', 'password', '1111');

CREATE TABLE room_information (
    id INT PRIMARY KEY AUTO_INCREMENT,
    status VARCHAR(30) NOT NULL,
    roomNumber INT UNIQUE,
    maxOccupancy INT,
    bedType VARCHAR(20),
    rate DOUBLE,
    floorNumber INT,
    lastCleanedDate DATE,
    specialFeatures VARCHAR(50)
);

INSERT INTO room_information (status, roomNumber, maxOccupancy, bedType, rate, floorNumber, lastCleanedDate, specialFeatures)
VALUES 
    ('Available', 22, 2, 'Twin', 180.0, 4, '2023-05-24', 'City View'),
    ('Available', 60, 4, 'Queen', 520.0, 4, '2023-05-23', 'Fireplace'),
    ('Available', 20, 2, 'King', 630.0, 4, '2023-05-22', 'Ocean View'),
    ('Available', 31, 3, 'Double', 700.0, 4, '2023-05-21', 'Balcony'),
    ('Available', 61, 2, 'Queen', 550.0, 4, '2023-05-20', 'Garden View'),
    ('Available', 62, 2, 'Queen', 650.0, 4, '2023-05-14', 'City View'),
    ('Available', 66, 2, 'Double', 720.0, 3, '2023-05-13', 'Balcony'),
    ('Available', 65, 2, 'King', 780.0, 3, '2023-05-12', 'Mountain View'),
    ('Available', 64, 2, 'Twin', 420.0, 3, '2023-05-11', 'Gym Access'),
    ('Available', 67, 2, 'King', 850.0, 3, '2023-05-09', 'Beachfront'),
    ('Available', 68, 2, 'Double', 680.0, 2, '2023-05-08', 'Pool Access'),
    ('Available', 69, 2, 'Queen', 620.0, 2, '2023-05-07', 'City Skyline View'),
    ('Available', 70, 2, 'Twin', 440.0, 2, '2023-05-06', 'Gym Access'),
    ('Available', 21, 2, 'King', 970.0, 4, '2023-05-05', 'Beachfront'),
    ('Under Clean', 23, 2, 'Double', 720.0, 4, '2023-05-04', 'Balcony'),
    ('Under Clean', 24, 2, 'Queen', 590.0, 4, '2023-05-03', 'City Skyline View'),
    ('Available', 25, 2, 'King', 850.0, 4, '2023-05-02', 'Beachfront'),
    ('Available', 26, 2, 'Double', 680.0, 4, '2023-05-01', 'Pool Access'),
    ('Under Clean', 27, 2, 'Queen', 620.0, 4, '2023-04-30', 'City Skyline View'),
    ('Available', 63, 2, 'Twin', 440.0, 4, '2023-04-29', 'Gym Access'),
    ('Available', 30, 2, 'King', 970.0, 4, '2023-04-28', 'Beachfront'),
    ('Available', 35, 2, 'Double', 720.0, 3, '2023-04-27', 'Balcony'),
    ('Available', 34, 2, 'Queen', 590.0, 3, '2023-04-26', 'City Skyline View'),
    ('Available', 33, 2, 'King', 850.0, 3, '2023-04-25', 'Beachfront'),
    ('Available', 32, 2, 'Double', 680.0, 3, '2023-04-24', 'Pool Access'),
    ('Available', 41, 2, 'Queen', 620.0, 3, '2023-04-23', 'City Skyline View'),
    ('Available', 40, 2, 'Twin', 440.0, 3, '2023-04-22', 'Gym Access'),
    ('Available', 39, 2, 'King', 970.0, 3, '2023-04-21', 'Beachfront'),
    ('Available', 38, 2, 'Double', 720.0, 3, '2023-04-20', 'Balcony'),
    ('Available', 37, 2, 'Queen', 590.0, 3, '2023-04-19', 'City Skyline View'),
    ('Available', 36, 2, 'King', 850.0, 3, '2023-04-18', 'Beachfront'),
    ('Available', 46, 2, 'Double', 680.0, 2, '2023-04-17', 'Pool Access'),
    ('Under Clean', 45, 2, 'Queen', 620.0, 2, '2023-04-16', 'City Skyline View'),
    ('Available', 44, 2, 'Twin', 440.0, 2, '2023-04-15', 'Gym Access'),
    ('Reserve', 43, 2, 'Double', 720.0, 2, '2023-04-14', 'Balcony'),
    ('Available', 42, 2, 'Queen', 590.0, 2, '2023-04-13', 'City Skyline View'),
    ('Available', 52, 2, 'King', 850.0, 2, '2023-04-12', 'Beachfront'),
    ('Available', 51, 2, 'Double', 680.0, 2, '2023-04-11', 'Pool Access'),
    ('Available', 50, 2, 'Queen', 620.0, 2, '2023-04-10', 'City Skyline View'),
    ('Available', 49, 2, 'Twin', 440.0, 2, '2023-04-09', 'Gym Access'),
    ('Under Clean', 48, 2, 'King', 970.0, 2, '2023-04-08', 'Beachfront'),
    ('Available', 47, 2, 'Double', 720.0, 2, '2023-04-07', 'Balcony'),
    ('Available', 53, 2, 'Queen', 590.0, 1, '2023-04-06', 'City Skyline View'),
    ('Available', 54, 2, 'Queen', 160.0, 1, '2023-05-25', 'Fireplace'),
    ('Available', 55, 2, 'King', 850.0, 1, '2023-04-05', 'Beachfront'),
    ('Available', 56, 2, 'Double', 680.0, 1, '2023-04-04', 'Pool Access'),
    ('Available', 57, 2, 'Queen', 620.0, 1, '2023-04-03', 'City Skyline View'),
    ('Available', 58, 2, 'Twin', 440.0, 1, '2023-04-02', 'Gym Access'),
    ('Under Clean', 59, 2, 'King', 970.0, 1, '2023-04-01', 'Beachfront');
    
CREATE TABLE checkin_info (
    id INT PRIMARY KEY AUTO_INCREMENT,
    room_no INT NOT NULL,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    phone_number VARCHAR(20) NOT NULL,
    email VARCHAR(100) NOT NULL,
    bed_type VARCHAR(50) NOT NULL,
    rate DOUBLE NOT NULL,
    floor INT NOT NULL,
    checkin_date DATE NOT NULL,
    checkout_date DATE NOT NULL,
    FOREIGN KEY (room_no) REFERENCES room_information(roomNumber) ON DELETE CASCADE ON UPDATE CASCADE
);

/*INSERT INTO checkin_info (room_no, first_name, last_name, phone_number, email, bed_type, rate, floor, checkin_date, checkout_date)
VALUES
    ('22', 'John', 'Doe', '123456789', 'john.doe@example.com', 'Single', 100.0, 1, '2023-01-01', '2023-01-05'),
    ('23', 'Jane', 'Smith', '987654321', 'jane.smith@example.com', 'Double', 150.0, 2, '2023-01-02', '2023-01-06'),
    ('24', 'Michael', 'Johnson', '456789123', 'michael.johnson@example.com', 'Twin', 120.0, 1, '2023-01-03', '2023-01-07'),
    ('25', 'Emily', 'Williams', '321654987', 'emily.williams@example.com', 'Single', 100.0, 2, '2023-01-04', '2023-01-08'),
    ('26', 'David', 'Brown', '789123456', 'david.brown@example.com', 'Double', 150.0, 1, '2023-01-05', '2023-01-09'),
    ('27', 'Olivia', 'Jones', '654987321', 'olivia.jones@example.com', 'Twin', 120.0, 2, '2023-01-06', '2023-01-10'),
    ('28', 'James', 'Davis', '987123654', 'james.davis@example.com', 'Single', 100.0, 1, '2023-01-07', '2023-01-11'),
    ('29', 'Sophia', 'Miller', '321789654', 'sophia.miller@example.com', 'Double', 150.0, 2, '2023-01-08', '2023-01-12'),
    ('30', 'Daniel', 'Wilson', '456123987', 'daniel.wilson@example.com', 'Twin', 120.0, 1, '2023-01-09', '2023-01-13'),
    ('31', 'Mia', 'Taylor', '789654123', 'mia.taylor@example.com', 'Single', 100.0, 2, '2023-01-10', '2023-01-14'),
    ('32', 'Alexander', 'Anderson', '654321789', 'alexander.anderson@example.com', 'Double', 150.0, 1, '2023-01-11', '2023-01-15'),
    ('33', 'Abigail', 'Thomas', '987654123', 'abigail.thomas@example.com', 'Twin', 120.0, 2, '2023-01-12', '2023-01-16'),
    ('34', 'Ethan', 'Roberts', '321987654', 'ethan.roberts@example.com', 'Single', 100.0, 1, '2023-01-13', '2023-01-17'),
    ('35', 'Charlotte', 'Jackson', '654123987', 'charlotte.jackson@example.com', 'Double', 150.0, 2, '2023-01-14', '2023-01-18'),
    ('36', 'Henry', 'White', '987321654', 'henry.white@example.com', 'Twin', 120.0, 1, '2023-01-15', '2023-01-19'),
    ('37', 'Amelia', 'Harris', '123987654', 'amelia.harris@example.com', 'Single', 100.0, 2, '2023-01-16', '2023-01-20'),
    ('38', 'Benjamin', 'Martin', '321654789', 'benjamin.martin@example.com', 'Double', 150.0, 1, '2023-01-17', '2023-01-21'),
    ('39', 'Ava', 'Thompson', '654789321', 'ava.thompson@example.com', 'Twin', 120.0, 2, '2023-01-18', '2023-01-22'),
    ('40', 'William', 'Garcia', '789321654', 'william.garcia@example.com', 'Single', 100.0, 1, '2023-01-19', '2023-01-23'),
    ('41', 'Sofia', 'Lee', '456987321', 'sofia.lee@example.com', 'Double', 150.0, 2, '2023-01-20', '2023-01-24');*/

CREATE TABLE user_check_in (
    ID INT PRIMARY KEY AUTO_INCREMENT,
    status VARCHAR(50) NOT NULL,
    username VARCHAR(50) NOT NULL,
    fullname VARCHAR(50) NOT NULL,
    email VARCHAR(150) NOT NULL,
    id_number VARCHAR(50) NOT NULL,
    phone_number VARCHAR(50) NOT NULL,
    payment_type VARCHAR(50) NOT NULL,
    check_in_date DATE NOT NULL,
    check_out_date DATE NOT NULL,
    no_of_stay VARCHAR(50) NOT NULL,
    total_price VARCHAR(50) NOT NULL,
    amount_paid VARCHAR(50) NOT NULL,
    change_amount VARCHAR(50) NOT NULL,
    room_type VARCHAR(50) NOT NULL,
    room_number VARCHAR(50) NOT NULL
);

