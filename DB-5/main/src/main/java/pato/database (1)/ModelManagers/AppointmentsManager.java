package pato.database.ModelManagers;

import java.sql.*;
import java.util.ArrayList;
import java.util.Collection;

import pato.database.Database.Database;
import pato.database.Models.Appointment;

public class AppointmentsManager {

    public Collection<Appointment> readAll(Database db) throws SQLException {
        String sql = "SELECT * FROM appointments";

        try (Connection c = db.getConnection(); Statement s = c.createStatement(); ResultSet r = s.executeQuery(sql)) {
            Collection<Appointment> appointments = new ArrayList<>();
            while (r.next()) {
                appointments.add(new Appointment(
                        r.getInt("chair_id"),
                        r.getInt("teacher_id"),
                        r.getString("post"),
                        r.getFloat("rate")));
            }
            return appointments;
        }
    }

    public Appointment readByIds(Integer chairId, Integer teacherId, Database db) throws SQLException {
        String sql = "SELECT * FROM appointments WHERE chair_id = ? AND teacher_id = ?";

        try (Connection c = db.getConnection(); PreparedStatement s = c.prepareStatement(sql)) {
            s.setInt(1, chairId);
            s.setInt(2, teacherId);

            try (ResultSet r = s.executeQuery()) {
                if (r.next()) {
                    return new Appointment(
                            r.getInt("chair_id"),
                            r.getInt("teacher_id"),
                            r.getString("post"),
                            r.getFloat("rate"));
                }
                return null;
            }
        }
    }

    public void removeAll(Database db) throws SQLException {
        String sql = "DELETE FROM appointments";

        try (Connection c = db.getConnection(); PreparedStatement s = c.prepareStatement(sql)) {
            s.executeUpdate();
        }
    }

    public void removeByIds(Integer chairId, Integer teacherId, Database db) throws SQLException {
        String sql = "DELETE FROM appointments WHERE chair_id = ? AND teacher_id = ?";

        try (Connection c = db.getConnection(); PreparedStatement s = c.prepareStatement(sql)) {
            s.setInt(1, chairId);
            s.setInt(2, teacherId);
            s.executeUpdate();
        }
    }

    public void updateRecord(Appointment appointment, Database db) throws SQLException {
        String sql = "UPDATE appointments SET post = ?, rate = ? WHERE chair_id = ? AND teacher_id = ?";

        try (Connection c = db.getConnection(); PreparedStatement s = c.prepareStatement(sql)) {
            s.setString(1, appointment.getPost());
            s.setFloat(2, appointment.getRate());
            s.setInt(3, appointment.getChairId());
            s.setInt(4, appointment.getTeacherId());
            s.executeUpdate();
        }
    }

    public void addRecord(Appointment appointment, Database db) throws SQLException {
        String sql = "INSERT INTO appointments (chair_id, teacher_id, post, rate) VALUES (?, ?, ?, ?)";

        try (Connection c = db.getConnection(); PreparedStatement s = c.prepareStatement(sql)) {
            s.setInt(1, appointment.getChairId());
            s.setInt(2, appointment.getTeacherId());
            s.setString(3, appointment.getPost());
            s.setFloat(4, appointment.getRate());
            s.executeUpdate();
        }
    }
}
