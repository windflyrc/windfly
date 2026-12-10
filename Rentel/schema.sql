-- Rentel SQLite 数据库建表脚本（纯结构，不含数据）

CREATE TABLE IF NOT EXISTS Rooms (
    ID INTEGER PRIMARY KEY UNIQUE NOT NULL,
    Room_number INTEGER,
    Room_size INTEGER,
    Room_type INTEGER
);

CREATE TABLE IF NOT EXISTS Contract (
    ID NUMERIC PRIMARY KEY UNIQUE NOT NULL,
    Start_date DATE,
    Payment_day INTEGER,
    Duration INTEGER,
    Rental INTEGER,
    Deposit INTEGER,
    Payment_type INTEGER,
    Room_number INTEGER
);

CREATE TABLE IF NOT EXISTS Payment (
    ID INTEGER PRIMARY KEY UNIQUE NOT NULL,
    Contract_number NUMERIC,
    Amount INTEGER,
    Payment_date DATE,
    Remarks TEXT,
    Add_date DATE
);
