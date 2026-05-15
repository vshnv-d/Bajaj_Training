create database  customer;
use customer;

create table customer(
custid int primary key,
custName varchar(20) not null,
custAddress varchar(20) not null,
custMobile varchar(10) not null unique
);
                    
CREATE TABLE bill (
    billId INT PRIMARY KEY,
    custId INT,
    product VARCHAR(100),
    quantity INT,
    totalAmount DOUBLE,
    FOREIGN KEY (custId) REFERENCES customer(custId)
);