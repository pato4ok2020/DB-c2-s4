package pato.database.ModelManagers;

import java.sql.*;
import java.util.ArrayList;
import java.util.Collection;
import pato.database.Database.Database;
import pato.database.Models.User;

public class UsersManager {

    public Collection<User> readAll(Database db) throws SQLException {
        String sql = "SELECT * FROM users";

        try (Connection c = db.getConnection(); Statement s = c.createStatement(); ResultSet r = s.executeQuery(sql)) {
            Collection<User> users = new ArrayList<>();
            while (r.next()) {
                users.add(new User(
                        r.getInt("id"),
                        r.getString("login"),
                        r.getString("password"),
                        r.getInt("role_id"),
                        r.getInt("teacher_id")));
            }
            return users;
        }
    }

    public User readById(Integer id, Database db) throws SQLException {
        String sql = "SELECT * FROM users WHERE id = ?";

        try (Connection c = db.getConnection(); PreparedStatement s = c.prepareStatement(sql)) {
            s.setInt(1, id);
            try (ResultSet r = s.executeQuery()) {
                if (r.next()) {
                    return new User(
                            r.getInt("id"),
                            r.getString("login"),
                            r.getString("password"),
                            r.getInt("role_id"),
                            r.getInt("teacher_id"));
                }
                return null;
            }
        }
    }

    public void removeById(Integer id, Database db) throws SQLException {
        String sql = "DELETE FROM users WHERE id = ?";

        try (Connection c = db.getConnection(); PreparedStatement s = c.prepareStatement(sql)) {
            s.setInt(1, id);
            s.executeUpdate();
        }
    }

    public void removeAll(Database db) throws SQLException {
        String sql = "DELETE FROM users";

        try (Connection c = db.getConnection(); PreparedStatement s = c.prepareStatement(sql)) {
            s.executeUpdate();
        }
    }

    public void addRecord(User user, Database db) throws SQLException {
        String sql = "INSERT INTO users (login, password, role_id, teacher_id) VALUES (?, ?, ?, ?)";

        try (Connection c = db.getConnection(); PreparedStatement s = c.prepareStatement(sql)) {
            s.setString(1, user.getLogin());
            s.setString(2, user.getPassword());
            s.setInt(3, user.getRoleId());
            s.setInt(4, user.getTeacherId());
            s.executeUpdate();
        }
    }

    public void updateRecord(User user, Database db) throws SQLException {
        String sql = "UPDATE users SET login = ?, password = ?, role_id = ?, teacher_id = ? WHERE id = ?";

        try (Connection c = db.getConnection(); PreparedStatement s = c.prepareStatement(sql)) {
            s.setString(1, user.getLogin());
            s.setString(2, user.getPassword());
            s.setInt(3, user.getRoleId());
            s.setInt(4, user.getTeacherId());
            s.setInt(5, user.getId());
            s.executeUpdate();
        }
    }
}