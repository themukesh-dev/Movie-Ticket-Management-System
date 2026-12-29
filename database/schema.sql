CREATE DATABASE ticketdb;

USE ticketdb;

CREATE TABLE user(
    user_id INT AUTO_INCREMENT=100 PRIMARY KEY,
    name VARCHAR(50),
    age INT,
    gender ENUM ('Male','Female','Other'),
    phone_no VARCHAR(10),
    userName VARCHAR(100) UNIQUE,
    passWord VARCHAR(50)
);

CREATE TABLE admin(
    admin_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50),
    age INT,
    gender ENUM ('Male','Female','Other'),
    phone_no VARCHAR(10),
    userName VARCHAR(100) UNIQUE,
    passWord VARCHAR(50)
);

CREATE TABLE movie (
    movie_id INT AUTO_INCREMENT PRIMARY KEY,
    movie_name VARCHAR(100) NOT NULL,
    director_name VARCHAR(100),
    genre VARCHAR(50),
    language VARCHAR(50),
    release_date DATE
);

CREATE TABLE theatre(
    theatre_id INT AUTO_INCREMENT PRIMARY KEY,
    theatre_name VARCHAR(100) NOT NULL,
    location VARCHAR(500),
    city VARCHAR(50)
);
ALTER TABLE theatre AUTO_INCREMENT=100;

CREATE TABLE screen (
    screen_id INT AUTO_INCREMENT PRIMARY KEY,
    theatre_id INT NOT NULL,
    screen_number INT NOT NULL,
    screen_name VARCHAR(100),
    total_seats INT NOT NULL,

    FOREIGN KEY (theatre_id) REFERENCES theatre(theatre_id),
    UNIQUE (theatre_id, screen_number)
);
ALTER TABLE screen AUTO_INCREMENT=100;

CREATE TABLE shows (
    show_id INT AUTO_INCREMENT PRIMARY KEY,
    movie_id INT NOT NULL,
    screen_id INT NOT NULL,
    show_date DATE NOT NULL,
    show_time TIME NOT NULL,
    ticket_price DECIMAL(8,2) NOT NULL,

    FOREIGN KEY (movie_id) REFERENCES movie(movie_id),
    FOREIGN KEY (screen_id) REFERENCES screen(screen_id)
);
ALTER TABLE shows AUTO_INCREMENT=100;

CREATE TABLE seat (
    seat_id INT AUTO_INCREMENT PRIMARY KEY,
    screen_id INT NOT NULL,
    row_name VARCHAR(5) NOT NULL,
    seat_number INT NOT NULL,
    seat_type ENUM('Regular', 'Premium', 'Recliner') DEFAULT 'Regular',

    FOREIGN KEY (screen_id) REFERENCES screen(screen_id),
    UNIQUE (screen_id, row_name, seat_number)
);
ALTER TABLE seat AUTO_INCREMENT=1000;

CREATE TABLE show_seat (
    show_seat_id INT AUTO_INCREMENT PRIMARY KEY,
    show_id INT NOT NULL,
    seat_id INT NOT NULL,
    booking_status ENUM('Available', 'Booked') DEFAULT 'Available',

    FOREIGN KEY (show_id) REFERENCES shows(show_id),
    FOREIGN KEY (seat_id) REFERENCES seat(seat_id),

    UNIQUE (show_id, seat_id)
);

CREATE TABLE booking (
    booking_id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    show_id INT NOT NULL,
    booking_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    total_amount DECIMAL(10,2) NOT NULL,
    FOREIGN KEY (user_id) REFERENCES user(user_id),
    FOREIGN KEY (show_id) REFERENCES shows(show_id)
);

CREATE TABLE booking_seat (
    booking_seat_id INT AUTO_INCREMENT PRIMARY KEY,
    booking_id INT NOT NULL,
    show_seat_id INT NOT NULL,
    FOREIGN KEY (booking_id) REFERENCES booking(booking_id),
    FOREIGN KEY (show_seat_id) REFERENCES show_seat(show_seat_id),
    UNIQUE (show_seat_id)
);


