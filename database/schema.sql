CREATE DATABASE ticketdb;

USE ticketdb;

CREATE TABLE user(
    user_id INT AUTO_INCREMENT=100 PRIMARY KEY,
    name VARCHAR(50),
    age INT,
    gender ENUM ('Male','Female','Other'),
    phone_no VARCHAR(10),
    userName VARCHAR(100) UNIQUE
);

