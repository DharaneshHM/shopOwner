-- =====================================================
-- ShopOwner Database Setup Script
-- =====================================================
-- Run this script using psql or pgAdmin as a PostgreSQL
-- superuser (e.g. "postgres") BEFORE starting the Spring
-- Boot application.
--
-- It will:
--   1. Create the "admin" role/user (if it does not exist)
--   2. Create the "shopdb" database owned by "admin"
--   3. Create the "shopowner" table (optional - Hibernate
--      will also auto-create this table because
--      spring.jpa.hibernate.ddl-auto=update)
-- =====================================================

-- 1. Create the database user (role) if it does not already exist
DO
$$
BEGIN
   IF NOT EXISTS (SELECT FROM pg_catalog.pg_roles WHERE rolname = 'admin') THEN
      CREATE ROLE admin WITH LOGIN PASSWORD '1234';
   END IF;
END
$$;

-- Ensure the role can create databases / login
ALTER ROLE admin WITH LOGIN CREATEDB PASSWORD '1234';

-- 2. Create the database (run this part separately if using psql,
--    since CREATE DATABASE cannot run inside a DO block or a
--    transaction in some psql versions)
-- NOTE: If running via psql, you may need to run the next line
-- outside of this script or ensure you are NOT inside a transaction.
-- Example (run manually if the script errors on this line):
--   CREATE DATABASE shopdb OWNER admin;

-- The following conditional creation works when run via psql \gexec:
SELECT 'CREATE DATABASE shopdb OWNER admin'
WHERE NOT EXISTS (SELECT FROM pg_database WHERE datname = 'shopdb')\gexec

-- Grant all privileges on the database to admin
GRANT ALL PRIVILEGES ON DATABASE shopdb TO admin;

-- =====================================================
-- 3. Connect to shopdb before running the table creation below
--    In psql: \c shopdb
-- =====================================================

-- \c shopdb

-- Create the shopowner table (Hibernate will also create this
-- automatically on application startup, so this is optional but
-- provided for completeness / manual setup).
CREATE TABLE IF NOT EXISTS shopowner (
    id      BIGSERIAL PRIMARY KEY,
    name    VARCHAR(255) NOT NULL,
    address VARCHAR(255) NOT NULL
);

-- Grant table privileges to admin user
GRANT ALL PRIVILEGES ON TABLE shopowner TO admin;
GRANT ALL PRIVILEGES ON SEQUENCE shopowner_id_seq TO admin;

-- =====================================================
-- Optional: sample seed data (uncomment to use)
-- =====================================================
-- INSERT INTO shopowner (name, address) VALUES
--   ('John Doe', '123 Main Street, Springfield'),
--   ('Jane Smith', '456 Market Avenue, Rivertown');
