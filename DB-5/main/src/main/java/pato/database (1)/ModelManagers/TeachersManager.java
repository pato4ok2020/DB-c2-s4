package pato.database.ModelManagers;

import java.sql.*;
import java.util.ArrayList;
import java.util.Collection;

import pato.database.Database.Database;
import pato.database.Models.Teacher;

public class TeachersManager {

    public Collection<Teacher> readAll(Database db) throws SQLException {
        String sql = "SELECT * FROM teachers";

        try (Connection c = db.getConnection(); Statement s = c.createStatement(); ResultSet r = s.executeQuery(sql)) {
            Collection<Teacher> teachers = new ArrayList<>();
            while (r.next()) {
                teachers.add(new Teacher(
                        r.getInt("id"),
                        r.getString("last_name"),
                        r.getString("first_name"),
                        r.getString("middle_name"),
                        r.getString("degree"),
                        r.getString("rank")));
            }
            return teachers;
        }
    }

    public Teacher readById(Integer id, Database db) throws SQLException {
        String sql = "SELECT * FROM teachers WHERE id = ?";

        try (Connection c = db.getConnection(); PreparedStatement s = c.prepareStatement(sql)) {
            s.setInt(1, id);
            try (ResultSet r = s.executeQuery()) {
                if (r.next()) {
                    return new Teacher(
                            r.getInt("id"),
                            r.getString("last_name"),
                            r.getString("first_name"),
                            r.getString("middle_name"),
                            r.getString("degree"),
                            r.getString("rank"));
                }
                return null;
            }
        }
    }

    public void removeById(Integer id, Database db) throws SQLException {
        String sql = "DELETE FROM teachers WHERE id = ?";

        try (Connection c = db.getConnection(); PreparedStatement s = c.prepareStatement(sql)) {
            s.setInt(1, id);
            s.executeUpdate();
        }
    }

    public void removeAll(Database db) throws SQLException {
        String sql = "DELETE FROM teachers";

        try (Connection c = db.getConnection(); PreparedStatement s = c.prepareStatement(sql)) {
            s.executeUpdate();
        }
    }

    public void addRecord(Teacher teacher, Database db) throws SQLException {
        String sql = "INSERT INTO teachers (last_name, first_name, middle_name, degree, rank) VALUES (?, ?, ?, ?, ?)";

        try (Connection c = db.getConnection(); PreparedStatement s = c.prepareStatement(sql)) {
            s.setString(1, teacher.getLastName());
            s.setString(2, teacher.getFirstName());
            s.setString(3, teacher.getMiddleName());
            s.setString(4, teacher.getDegree());
            s.setString(5, teacher.getRank());
            s.executeUpdate();
        }
    }

    public void updateRecord(Teacher teacher, Database db) throws SQLException {
        String sql = "UPDATE teachers SET last_name = ?, first_name = ?, middle_name = ?, degree = ?, rank = ? WHERE id = ?";

        try (Connection c = db.getConnection(); PreparedStatement s = c.prepareStatement(sql)) {
            s.setString(1, teacher.getLastName());
            s.setString(2, teacher.getFirstName());
            s.setString(3, teacher.getMiddleName());
            s.setString(4, teacher.getDegree());
            s.setString(5, teacher.getRank());
            s.setInt(6, teacher.getId());
            s.executeUpdate();
        }
    }
}