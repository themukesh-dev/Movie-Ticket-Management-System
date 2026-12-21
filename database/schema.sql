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




