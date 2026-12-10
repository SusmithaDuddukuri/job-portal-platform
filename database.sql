-- Job Portal Database Schema & Sample Data
-- Task ID: JV-BN-003 | Student Code: DAS-BN-003

CREATE DATABASE IF NOT EXISTS jobportal_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE jobportal_db;

-- Note: Tables are auto-created by Hibernate (ddl-auto=update).
-- This file can be used as a reference schema or for manual setup.

-- Users table structure (reference)
/*
CREATE TABLE users (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  username VARCHAR(255) NOT NULL UNIQUE,
  email VARCHAR(255) NOT NULL UNIQUE,
  password VARCHAR(255) NOT NULL,
  first_name VARCHAR(255),
  last_name VARCHAR(255),
  phone VARCHAR(50),
  role VARCHAR(50) NOT NULL,
  is_active BOOLEAN DEFAULT TRUE,
  created_at DATETIME
);
*/

-- After running the application once with MySQL, you can export a dump with:
-- mysqldump -u jobportal_user -p jobportal_db > database_dump.sql

-- Sample credentials (passwords are BCrypt hashed by the app):
-- admin / admin123
-- techcorp / employer123
-- innovate / employer123
-- john_doe / seeker123
-- jane_smith / seeker123
