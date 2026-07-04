package pato.database.ModelManagers;

import java.sql.*;
import java.util.ArrayList;
import java.util.Collection;

import pato.database.Database.Database;
import pato.database.Models.Chair;

public class ChairsManager {

    public Collection<Chair> readAll(Database db) throws SQLException {
        String sql = "SELECT * FROM chairs";

        try (Connection c = db.getConnection(); Statement s = c.createStatement(); ResultSet r = s.executeQuery(sql)) {
            Collection<Chair> chairs = new ArrayList<>();
            while (r.next()) {
                chairs.add(new Chair(
                        r.getInt("id"),
                        r.getString("name"),
                        r.getInt("office_number")));
            }
            return chairs;
        }
    }

    public Chair readById(Integer id, Database db) throws SQLException {
        String sql = "SELECT * FROM chairs WHERE id = ?";

        try (Connection c = db.getConnection(); PreparedStatement s = c.prepareStatement(sql)) {
            s.setInt(1, id);
            try (ResultSet r = s.executeQuery()) {
                if (r.next()) {
                    return new Chair(
                            r.getInt("id"),
                            r.getString("name"),
                            r.getInt("office_number"));
                }
                return null;
            }
        }
    }

    public void removeById(Integer id, Database db) throws SQLException {
        String sql = "DELETE FROM chairs WHERE id = ?";

        try (Connection c = db.getConnection(); PreparedStatement s = c.prepareStatement(sql)) {
            s.setInt(1, id);
            s.executeUpdate();
        }
    }

    public void removeAll(Database db) throws SQLException {
        String sql = "DELETE FROM chairs";

        try (Connection c = db.getConnection(); PreparedStatement s = c.prepareStatement(sql)) {
            s.executeUpdate();
        }
    }

    public void addRecord(Chair chair, Database db) throws SQLException {
        String sql = "INSERT INTO chairs (name, office_number) VALUES (?, ?)";

        try (Connection c = db.getConnection(); PreparedStatement s = c.prepareStatement(sql)) {
            s.setString(1, chair.getName());
            s.setInt(2, chair.getOfficeNumber());
            s.executeUpdate();
        }
    }

    public void updateRecord(Chair chair, Database db) throws SQLException {
        String sql = "UPDATE chairs SET name = ?, office_number = ? WHERE id = ?";

        try (Connection c = db.getConnection(); PreparedStatement s = c.prepareStatement(sql)) {
            s.setString(1, chair.getName());
            s.setInt(2, chair.getOfficeNumber());
            s.setInt(3, chair.getId());
            s.executeUpdate();
        }
    }
}