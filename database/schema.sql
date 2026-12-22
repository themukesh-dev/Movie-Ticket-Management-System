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


