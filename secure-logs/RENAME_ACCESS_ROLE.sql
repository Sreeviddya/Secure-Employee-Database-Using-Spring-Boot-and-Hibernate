-- RENAME_ACCESS_ROLE.sql
-- Migration steps to rename column `access_role` -> `role` in `employee` table.
-- Pick the statement appropriate for your database and run it as a migration in your DB.

-- PostgreSQL / H2 (supports RENAME COLUMN):
-- This preserves column type and constraints.
ALTER TABLE employee RENAME COLUMN access_role TO role;

-- MySQL (older versions require CHANGE COLUMN and you must specify the column type and attributes):
-- Replace VARCHAR(50) NOT NULL with the actual type/constraints used in your schema.
ALTER TABLE employee CHANGE COLUMN `access_role` `role` VARCHAR(50) NOT NULL;

-- MariaDB is similar to MySQL; use the CHANGE COLUMN form if RENAME is not supported.

-- SQLite (requires table rebuild; example using a transaction):
-- SQLite doesn't support RENAME COLUMN on older versions; see SQLite docs. Example (manual rebuild):
-- 1) CREATE TABLE employee_new (... role ... );
-- 2) INSERT INTO employee_new(cols...) SELECT cols... FROM employee;
-- 3) DROP TABLE employee;
-- 4) ALTER TABLE employee_new RENAME TO employee;

-- After running one of the above, restart your application if necessary.

-- Optional: Quick-and-dirty (development only) alternative using JPA/Hibernate:
-- In src/main/resources/application.properties set:
-- spring.jpa.hibernate.ddl-auto=update
-- Note: This is not recommended for production databases; use a proper migration instead.

-- If you use Flyway, place a migration file under src/main/resources/db/migration like:
-- V2__rename_access_role.sql (with one of the statements above) and Flyway will apply it on startup.

