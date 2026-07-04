package pato.database.Selects;

import java.sql.*;
import java.util.*;

import pato.database.Database.Database;

public class SelectDatabase3 {
    public List<Map<String, Object>> select1(Database db) throws SQLException {
        String sql = """
                    SELECT c.name, COUNT(*) AS amount_teachers FROM appointments a
                    JOIN chairs c ON c.id = a.chair_id
                    GROUP BY c.name;
                """;

        try (Connection c = db.getConnection(); Statement s = c.createStatement(); ResultSet r = s.executeQuery(sql)) {
            List<Map<String, Object>> list = new ArrayList<>();
            while (r.next()) {
                Map<String, Object> row = new LinkedHashMap<>();
                row.put("name", r.getString("name"));
                row.put("amount_teachers", r.getInt("amount_teachers"));
                list.add(row);
            }
            return list;
        }
    }

    public List<Map<String, Object>> select2(Database db) throws SQLException {
        String sql = """
                    SELECT c.name, ROUND(AVG(a.rate), 2) AS avg_rate FROM appointments a
                    JOIN chairs c ON c.id = a.chair_id
                    GROUP BY c.name;
                """;

        try (Connection c = db.getConnection(); Statement s = c.createStatement(); ResultSet r = s.executeQuery(sql)) {
            List<Map<String, Object>> list = new ArrayList<>();
            while (r.next()) {
                Map<String, Object> row = new LinkedHashMap<>();
                row.put("name", r.getString("name"));
                row.put("avg_rate", r.getDouble("avg_rate"));
                list.add(row);
            }
            return list;
        }
    }

    public List<Map<String, Object>> select3(Database db) throws SQLException {
        String sql = """
                    SELECT spec.name, ROUND(SUM(g.start_year)::NUMERIC / COUNT(*), 2) AS avg_start_year FROM groups g
                    JOIN specializations spec ON spec.id = g.specialization_id
                    GROUP BY spec.name;
                """;

        try (Connection c = db.getConnection(); Statement s = c.createStatement(); ResultSet r = s.executeQuery(sql)) {
            List<Map<String, Object>> list = new ArrayList<>();
            while (r.next()) {
                Map<String, Object> row = new LinkedHashMap<>();
                row.put("name", r.getString("name"));
                row.put("avg_start_year", r.getDouble("avg_start_year"));
                list.add(row);
            }
            return list;
        }
    }
}
