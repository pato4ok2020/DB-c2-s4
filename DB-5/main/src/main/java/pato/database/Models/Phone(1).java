package pato.database.Models;

import java.util.LinkedHashMap;
import java.util.Map;

public class Phone implements Model {
    private int teacherId;
    private String phone;

    public Phone(int teacherId, String phone) {
        setTeacherId(teacherId);
        setPhone(phone);
    }

    public int getTeacherId() {
        return teacherId;
    }

    public String getPhone() {
        return phone;
    }

    public void setTeacherId(int teacherId) {
        if (teacherId <= 0)
            throw new IllegalArgumentException("teacherId должен быть больше нуля!");
        this.teacherId = teacherId;
    }

    public void setPhone(String phone) {
        if (phone == null || phone.isBlank())
            throw new IllegalArgumentException("phone не может быть пустым!");
        this.phone = phone.trim();
    }

    public Map<String, Object> getMap() {
        Map<String, Object> map = new LinkedHashMap<>();
        map.put("teacher_id", teacherId);
        map.put("phone", phone);
        return map;
    }
}
