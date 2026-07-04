package pato.database.Database;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class CreateDeleteDatabase {

    private static final String CREATE_SQL = """
            CREATE TABLE IF NOT EXISTS teachers (
                id SERIAL PRIMARY KEY,
                last_name TEXT NOT NULL,
                first_name TEXT NOT NULL,
                middle_name TEXT NOT NULL,
                degree TEXT,
                rank TEXT
            );

            CREATE TABLE IF NOT EXISTS phones (
                teacher_id INTEGER NOT NULL REFERENCES teachers(id) ON UPDATE RESTRICT ON DELETE CASCADE,
                phone TEXT NOT NULL,
                PRIMARY KEY (teacher_id, phone)
            );

            CREATE TABLE IF NOT EXISTS roles (
                id SERIAL PRIMARY KEY,
                name TEXT NOT NULL
            );

            CREATE TABLE IF NOT EXISTS users (
                id SERIAL PRIMARY KEY,
                login TEXT NOT NULL UNIQUE,
                password TEXT NOT NULL,
                role_id INTEGER NOT NULL REFERENCES roles(id) ON DELETE RESTRICT,
                teacher_id INTEGER NOT NULL REFERENCES teachers(id) ON UPDATE RESTRICT ON DELETE CASCADE
            );

            CREATE TABLE IF NOT EXISTS chairs (
                id SERIAL PRIMARY KEY,
                name TEXT NOT NULL,
                office_number INTEGER NOT NULL
            );

            CREATE TABLE IF NOT EXISTS appointments (
                chair_id INTEGER NOT NULL REFERENCES chairs(id) ON UPDATE RESTRICT ON DELETE CASCADE,
                teacher_id INTEGER NOT NULL REFERENCES teachers(id) ON UPDATE RESTRICT ON DELETE CASCADE,
                post TEXT NOT NULL,
                rate NUMERIC(3, 2) NOT NULL CHECK (rate > 0 AND rate <= 2),
                PRIMARY KEY (chair_id, teacher_id)
            );

            CREATE TABLE IF NOT EXISTS specializations (
                id SERIAL PRIMARY KEY,
                code TEXT NOT NULL UNIQUE CHECK (length(code) = 12),
                name TEXT NOT NULL UNIQUE,
                chair_id INTEGER NOT NULL REFERENCES chairs(id) ON UPDATE RESTRICT ON DELETE CASCADE
            );

            CREATE TABLE IF NOT EXISTS groups (
                id SERIAL PRIMARY KEY,
                number TEXT NOT NULL UNIQUE,
                form TEXT NOT NULL CHECK (form IN ('очная', 'заочная')),
                start_year INTEGER NOT NULL CHECK(start_year <= EXTRACT(YEAR FROM CURRENT_DATE)),
                specialization_id INTEGER NOT NULL REFERENCES specializations(id) ON UPDATE RESTRICT ON DELETE CASCADE
            );
            """;

    private static final String DROP_SQL = """
            DROP TABLE IF EXISTS
                specializations,
                phones,
                chairs,
                teachers,
                appointments,
                users,
                roles,
                groups
            CASCADE;
            """;

    public void createStructure(Database db) throws SQLException {
        try (Connection c = db.getConnection(); Statement s = c.createStatement()) {
            s.execute(CREATE_SQL);
        }
    }

    public void dropAll(Database db) throws SQLException {
        try (Connection c = db.getConnection(); Statement s = c.createStatement()) {
            s.execute(DROP_SQL);
        }
    }
}
