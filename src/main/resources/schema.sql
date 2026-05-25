CREATE TABLE IF NOT EXISTS users (
    name VARCHAR(255) PRIMARY KEY,
    skills TEXT,
    exp INTEGER
);

CREATE TABLE IF NOT EXISTS jobs (
    title VARCHAR(255) PRIMARY KEY,
    company VARCHAR(255),
    tags TEXT,
    exp INTEGER
);