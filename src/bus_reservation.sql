CREATE DATABASE busresv;
USE busresv;

CREATE TABLE bus (
    id INT NOT NULL,
    ac TINYINT(1),
    capacity INT,
    PRIMARY KEY (id)
);

CREATE TABLE booking (
    passenger_name VARCHAR(50),
    bus_no INT,
    travel_date DATE,
    FOREIGN KEY (bus_no) REFERENCES bus(id)
);

INSERT INTO bus VALUES
(1,1,40),
(2,0,35),
(3,1,50);
