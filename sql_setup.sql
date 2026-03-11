-- ==============================================
-- SQL Setup for Hibernate HQL Demo Project
-- ==============================================

-- Step 1: Create the database
CREATE DATABASE IF NOT EXISTS fsadexam;

-- Step 2: Use the database
USE fsadexam;

-- Step 3: The 'payment' table will be auto-created by Hibernate (hbm2ddl.auto=update)
-- But here is the equivalent SQL structure for reference:

CREATE TABLE IF NOT EXISTS payment (
    id INT PRIMARY KEY,
    name VARCHAR(255),
    date VARCHAR(255),
    status VARCHAR(255),
    amount DOUBLE
);

-- ==============================================
-- Sample Output After Running ClientDemo.java
-- ==============================================
--
-- =============================================
-- INSERT OPERATION:
-- Records inserted successfully!
--   -> Payment [id=101, name=Jagadeesh, date=2026-03-11, status=SUCCESS, amount=2500.0]
--   -> Payment [id=102, name=Ravi Kumar, date=2026-03-10, status=PENDING, amount=1800.5]
--   -> Payment [id=103, name=Sita Devi, date=2026-03-09, status=SUCCESS, amount=3200.75]
-- =============================================
--
-- =============================================
-- DELETE OPERATION (HQL with Named Parameter):
--   Query: DELETE FROM Payment WHERE id = :pid
--   Parameter :pid = 102
--   Rows deleted: 1
-- =============================================
--
-- All operations completed successfully!
