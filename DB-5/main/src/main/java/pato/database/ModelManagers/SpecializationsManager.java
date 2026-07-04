package pato.database.ModelManagers;

import java.sql.*;
import java.util.ArrayList;
import java.util.Collection;

import pato.database.Database.Database;
import pato.database.Models.Specialization;

public class SpecializationsManager {

    public Collection<Specialization> readAll(Database db) throws SQLException {
        String sql = "SELECT * FROM specializations";

        try (Connection c = db.getConnection(); Statement s = c.createStatement(); ResultSet r = s.executeQuery(sql)) {
            Collection<Specialization> specializations = new ArrayList<>();
            while (r.next()) {
                specializations.add(new Specialization(
                        r.getInt("id"),
                        r.getString("code"),
                        r.getString("name"),
                        r.getInt("chair_id")));
            }
            return specializations;
        }
    }

    public Specialization readById(Integer id, Database db) throws SQLException {
        String sql = "SELECT * FROM specializations WHERE id = ?";

        try (Connection c = db.getConnection(); PreparedStatement s = c.prepareStatement(sql)) {
            s.setInt(1, id);
            try (ResultSet r = s.executeQuery()) {
                if (r.next()) {
                    return new Specialization(
                            r.getInt("id"),
                            r.getString("code"),
                            r.getString("name"),
                            r.getInt("chair_id"));
                }
                return null;
            }
        }
    }

    public void removeById(Integer id, Database db) throws SQLException {
        String sql = "DELETE FROM specializations WHERE id = ?";

        try (Connection c = db.getConnection(); PreparedStatement s = c.prepareStatement(sql)) {
            s.setInt(1, id);
            s.executeUpdate();
        }
    }

    public void removeAll(Database db) throws SQLException {
        String sql = "DELETE FROM specializations";

        try (Connection c = db.getConnection(); PreparedStatement s = c.prepareStatement(sql)) {
            s.executeUpdate();
        }
    }

    public void addRecord(Specialization specialization, Database db) throws SQLException {
        String sql = "INSERT INTO specializations (code, name, chair_id) VALUES (?, ?, ?)";

        try (Connection c = db.getConnection(); PreparedStatement s = c.prepareStatement(sql)) {
            s.setString(1, specialization.getCode());
            s.setString(2, specialization.getName());
            s.setInt(3, specialization.getChairId());
            s.executeUpdate();
        }
    }

    public void updateRecord(Specialization specialization, Database db) throws SQLException {
        String sql = "UPDATE specializations SET code = ?, name = ?, chair_id = ? WHERE id = ?";

        try (Connection c = db.getConnection(); PreparedStatement s = c.prepareStatement(sql)) {
            s.setString(1, specialization.getCode());
            s.setString(2, specialization.getName());
            s.setInt(3, specialization.getChairId());
            s.setInt(4, specialization.getId());
            s.executeUpdate();
        }
    }
}