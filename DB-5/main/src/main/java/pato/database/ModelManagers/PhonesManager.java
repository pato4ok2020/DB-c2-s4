package pato.database.ModelManagers;

import java.sql.*;
import java.util.ArrayList;
import java.util.Collection;

import pato.database.Database.Database;
import pato.database.Models.Phone;

public class PhonesManager {

    public Collection<Phone> readAll(Database db) throws SQLException {
        String sql = "SELECT * FROM phones";

        try (Connection c = db.getConnection(); Statement s = c.createStatement(); ResultSet r = s.executeQuery(sql)) {
            Collection<Phone> phones = new ArrayList<>();
            while (r.next()) {
                phones.add(new Phone(
                        r.getInt("teacher_id"),
                        r.getString("phone")));
            }
            return phones;
        }
    }

    public Collection<Phone> readByTeacherId(Integer teacherId, Database db) throws SQLException {
        String sql = "SELECT * FROM phones WHERE teacher_id = ?";

        try (Connection c = db.getConnection(); PreparedStatement s = c.prepareStatement(sql)) {
            s.setInt(1, teacherId);

            try (ResultSet r = s.executeQuery()) {
                Collection<Phone> phones = new ArrayList<>();
                while (r.next()) {
                    phones.add(new Phone(
                            r.getInt("teacher_id"),
                            r.getString("phone")));
                }
                return phones;
            }
        }
    }

    public void removeByTeacherId(Integer teacherId, Database db) throws SQLException {
        String sql = "DELETE FROM phones WHERE teacher_id=?";

        try (Connection c = db.getConnection(); PreparedStatement s = c.prepareStatement(sql)) {
            s.setInt(1, teacherId);
            s.executeUpdate();
        }
    }

    public void removeAll(Database db) throws SQLException {
        String sql = "DELETE FROM phones";

        try (Connection c = db.getConnection(); PreparedStatement s = c.prepareStatement(sql)) {
            s.executeUpdate();
        }
    }

    public void addRecord(Phone phone, Database db) throws SQLException {
        String sql = "INSERT INTO phones (teacher_id, phone) VALUES (?, ?)";

        try (Connection c = db.getConnection(); PreparedStatement s = c.prepareStatement(sql)) {
            s.setInt(1, phone.getTeacherId());
            s.setString(2, phone.getPhone());
            s.executeUpdate();
        }
    }
}
