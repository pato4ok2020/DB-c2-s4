package pato.database.ModelManagers;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Collection;

import pato.database.Database.Database;
import pato.database.Models.Role;

public class RolesManager {
    public Collection<Role> readAll(Database db) throws SQLException {
        String sql = "SELECT * FROM roles";

        try (Connection c = db.getConnection(); Statement s = c.createStatement(); ResultSet r = s.executeQuery(sql)) {
            Collection<Role> roles = new ArrayList<>();
            while (r.next()) {
                roles.add(new Role(
                        r.getInt("id"),
                        r.getString("name")));
            }
            return roles;
        }
    }

    public Role readById(Integer id, Database db) throws SQLException {
        String sql = "SELECT * FROM roles WHERE id = ?";

        try (Connection c = db.getConnection(); PreparedStatement s = c.prepareStatement(sql)) {
            s.setInt(1, id);
            try (ResultSet r = s.executeQuery()) {
                if (r.next()) {
                    return new Role(
                            r.getInt("id"),
                            r.getString("name"));
                }
                return null;
            }
        }
    }

    public void removeById(Integer id, Database db) throws SQLException {
        String sql = "DELETE FROM roles WHERE id = ?";

        try (Connection c = db.getConnection(); PreparedStatement s = c.prepareStatement(sql)) {
            s.setInt(1, id);
            s.executeUpdate();
        }
    }

    public void removeAll(Database db) throws SQLException {
        String sql = "DELETE FROM roles";

        try (Connection c = db.getConnection(); PreparedStatement s = c.prepareStatement(sql)) {
            s.executeUpdate();
        }
    }

    public void addRecord(Role role, Database db) throws SQLException {
        String sql = "INSERT INTO roles (name) VALUES (?)";

        try (Connection c = db.getConnection(); PreparedStatement s = c.prepareStatement(sql)) {
            s.setString(1, role.getName());
            s.executeUpdate();
        }
    }

    public void updateRecord(Role role, Database db) throws SQLException {
        String sql = "UPDATE roles SET name = ? WHERE id = ?";

        try (Connection c = db.getConnection(); PreparedStatement s = c.prepareStatement(sql)) {
            s.setString(1, role.getName());
            s.setInt(2, role.getId());
            s.executeUpdate();
        }
    }
}