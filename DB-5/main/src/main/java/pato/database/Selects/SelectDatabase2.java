package pato.database.Selects;

import java.sql.*;
import java.util.*;

import pato.database.Database.Database;

public class SelectDatabase2 {
    public List<Map<String, Object>> select1(Database db) throws SQLException {
        String sql = "SELECT g.number, spec.name FROM groups g " +
                "JOIN specializations spec ON g.specialization_id = spec.id;";

        try (Connection c = db.getConnection(); Statement s = c.createStatement(); ResultSet r = s.executeQuery(sql)) {
            List<Map<String, Object>> list = new ArrayList<>();
            while (r.next()) {
                Map<String, Object> row = new LinkedHashMap<>();
                row.put("number", r.getString("number"));
                row.put("specialization", r.getString("name"));
                list.add(row);
            }
            return list;
        }
    }

    public List<Map<String, Object>> select2(Database db) throws SQLException {
        String sql = "SELECT t.last_name, t.first_name, t.middle_name, p.phone FROM phones p " +
                "RIGHT JOIN teachers t ON t.id = p.teacher_id;";

        try (Connection c = db.getConnection(); Statement s = c.createStatement(); ResultSet r = s.executeQuery(sql)) {
            List<Map<String, Object>> list = new ArrayList<>();
            while (r.next()) {
                Map<String, Object> row = new LinkedHashMap<>();
                row.put("last_name", r.getString("last_name"));
                row.put("first_name", r.getString("first_name"));
                row.put("middle_name", r.getString("middle_name"));
                row.put("phone", r.getString("phone"));
                list.add(row);
            }
            return list;
        }
    }

    public List<Map<String, Object>> select3(Database db) throws SQLException {
        String sql = """
                    SELECT u.teacher_id, t.last_name, t.first_name, t.middle_name, u.login, r.name FROM teachers t
                    LEFT JOIN users u ON t.id = u.teacher_id
                    LEFT JOIN roles r ON r.id = u.role_id;
                """;

        try (Connection c = db.getConnection(); Statement s = c.createStatement(); ResultSet r = s.executeQuery(sql)) {
            List<Map<String, Object>> list = new ArrayList<>();
            while (r.next()) {
                Map<String, Object> row = new LinkedHashMap<>();
                row.put("teacher_id", r.getInt("teacher_id"));
                row.put("last_name", r.getString("last_name"));
                row.put("first_name", r.getString("first_name"));
                row.put("middle_name", r.getString("middle_name"));
                row.put("login", r.getString("login"));
                row.put("name", r.getString("name"));
                list.add(row);
            }
            return list;
        }
    }
}
