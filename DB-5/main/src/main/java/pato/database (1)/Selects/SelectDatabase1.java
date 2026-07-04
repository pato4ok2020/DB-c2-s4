package pato.database.Selects;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import pato.database.Database.Database;

public class SelectDatabase1 {
    /*
     * Выбрать все телефоны указанного преподавателя
     * (по первичному ключу преподавателя).
     */
    public List<Map<String, Object>> select1(int teacherId, Database db) throws SQLException {
        String sql = "SELECT phone FROM phones WHERE teacher_id = ?";

        try (Connection c = db.getConnection(); PreparedStatement s = c.prepareStatement(sql)) {
            s.setInt(1, teacherId);

            try (ResultSet r = s.executeQuery()) {
                List<Map<String, Object>> phones = new ArrayList<>();
                while (r.next()) {
                    Map<String, Object> row = new HashMap<>();
                    row.put("phone", r.getString("phone"));
                    phones.add(row);
                }
                return phones;
            }
        }
    }

    /*
     * Выбрать все назначения преподавателей
     * (выводить только должность и ставку) указанной кафедры
     * (по первичному ключу кафедры).
     */
    public List<Map<String, Object>> select2(int chairId, Database db) throws SQLException {
        String sql = "SELECT post, rate FROM appointments WHERE chair_id = ?";

        try (Connection c = db.getConnection(); PreparedStatement s = c.prepareStatement(sql)) {
            s.setInt(1, chairId);

            try (ResultSet r = s.executeQuery()) {
                List<Map<String, Object>> posts = new ArrayList<>();
                while (r.next()) {
                    Map<String, Object> row = new LinkedHashMap<>();
                    row.put("post", r.getString("post"));
                    row.put("rate", r.getFloat("rate"));
                    posts.add(row);
                }
                return posts;
            }
        }
    }

    /*
     * Выбрать все специальности,
     * по которым указанная кафедра является выпускающей
     * (по первичному ключу кафедры).
     */
    public List<Map<String, Object>> select3(int chairId, Database db) throws SQLException {
        String sql = "SELECT * FROM specializations WHERE chair_id = ?";

        try (Connection c = db.getConnection(); PreparedStatement s = c.prepareStatement(sql)) {
            s.setInt(1, chairId);

            try (ResultSet r = s.executeQuery()) {
                List<Map<String, Object>> specializations = new ArrayList<>();
                while (r.next()) {
                    Map<String, Object> row = new LinkedHashMap<>();
                    row.put("id", r.getInt("id"));
                    row.put("code", r.getString("code"));
                    row.put("name", r.getString("name"));
                    row.put("chair_id", r.getInt("chair_id"));
                    specializations.add(row);
                }
                return specializations;
            }
        }
    }

    /*
     * Выбрать все группы указанной специальности
     * (по первичному ключу специальности) с сортировкой групп по форме обучения,
     * а затем в рамках одной формы обучения по году набора.
     */
    public List<Map<String, Object>> select4(int specId, Database db) throws SQLException {
        String sql = "SELECT * FROM groups WHERE specialization_id = ? " +
                "ORDER BY form, start_year;";

        try (Connection c = db.getConnection(); PreparedStatement s = c.prepareStatement(sql)) {
            s.setInt(1, specId);

            try (ResultSet r = s.executeQuery()) {
                List<Map<String, Object>> groups = new ArrayList<>();
                while (r.next()) {
                    Map<String, Object> row = new LinkedHashMap<>();
                    row.put("id", r.getInt("id"));
                    row.put("number", r.getString("number"));
                    row.put("form", r.getString("form"));
                    row.put("start_year", r.getInt("start_year"));
                    row.put("specialization_id", r.getInt("specialization_id"));
                    groups.add(row);
                }
                return groups;
            }
        }
    }

    /*
     * Выбрать всех преподавателей, имеющий учёную степень
     * (у которых поле «учёная степень» не равна NULL).
     */
    public List<Map<String, Object>> select5(Database db) throws SQLException {
        String sql = "SELECT * FROM teachers WHERE degree IS NOT NULL;";

        try (Connection c = db.getConnection(); Statement s = c.createStatement(); ResultSet r = s.executeQuery(sql)) {
            List<Map<String, Object>> teacherWithDegrees = new ArrayList<>();
            while (r.next()) {
                Map<String, Object> row = new LinkedHashMap<>();
                row.put("id", r.getInt("id"));
                row.put("last_name", r.getString("last_name"));
                row.put("first_name", r.getString("first_name"));
                row.put("middle_name", r.getString("middle_name"));
                row.put("degree", r.getString("degree"));
                row.put("rank", r.getString("rank"));
                teacherWithDegrees.add(row);
            }
            return teacherWithDegrees;
        }
    }
}
