package pato.database.ModelManagers;

import java.sql.*;
import java.util.ArrayList;
import java.util.Collection;

import pato.database.Database.Database;
import pato.database.Models.Group;

public class GroupsManager {

    public Collection<Group> readAll(Database db) throws SQLException {
        String sql = "SELECT * FROM groups";

        try (Connection c = db.getConnection(); Statement s = c.createStatement(); ResultSet r = s.executeQuery(sql)) {
            Collection<Group> groups = new ArrayList<>();
            while (r.next()) {
                groups.add(new Group(
                        r.getInt("id"),
                        r.getString("number"),
                        r.getString("form"),
                        r.getInt("start_year"),
                        r.getInt("specialization_id")));
            }
            return groups;
        }
    }

    public Group readById(Integer id, Database db) throws SQLException {
        String sql = "SELECT * FROM groups WHERE id = ?";

        try (Connection c = db.getConnection(); PreparedStatement s = c.prepareStatement(sql)) {
            s.setInt(1, id);
            try (ResultSet r = s.executeQuery()) {
                if (r.next()) {
                    return new Group(
                            r.getInt("id"),
                            r.getString("number"),
                            r.getString("form"),
                            r.getInt("start_year"),
                            r.getInt("specialization_id"));
                }
                return null;
            }
        }
    }

    public void removeById(Integer id, Database db) throws SQLException {
        String sql = "DELETE FROM groups WHERE id = ?";

        try (Connection c = db.getConnection(); PreparedStatement s = c.prepareStatement(sql)) {
            s.setInt(1, id);
            s.executeUpdate();
        }
    }

    public void removeAll(Database db) throws SQLException {
        String sql = "DELETE FROM groups";

        try (Connection c = db.getConnection(); PreparedStatement s = c.prepareStatement(sql)) {
            s.executeUpdate();
        }
    }

    public void addRecord(Group group, Database db) throws SQLException {
        String sql = "INSERT INTO groups (number, form, start_year, specialization_id) VALUES (?, ?, ?, ?)";

        try (Connection c = db.getConnection(); PreparedStatement s = c.prepareStatement(sql)) {
            s.setString(1, group.getNumber());
            s.setString(2, group.getForm());
            s.setInt(3, group.getStartYear());
            s.setInt(4, group.getSpecializationId());
            s.executeUpdate();
        }
    }

    public void updateRecord(Group group, Database db) throws SQLException {
        String sql = "UPDATE groups SET number = ?, form = ?, start_year = ?, specialization_id = ? WHERE id = ?";

        try (Connection c = db.getConnection(); PreparedStatement s = c.prepareStatement(sql)) {
            s.setString(1, group.getNumber());
            s.setString(2, group.getForm());
            s.setInt(3, group.getStartYear());
            s.setInt(4, group.getSpecializationId());
            s.setInt(5, group.getId());
            s.executeUpdate();
        }
    }
}