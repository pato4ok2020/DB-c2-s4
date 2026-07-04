package pato.database.Models;

import java.util.LinkedHashMap;
import java.util.Map;

public class Group implements Model {
    private int id;
    private String number;
    private String form;
    private int startYear;
    private int specializationId;

    public Group(int id, String number, String form, int startYear, int specializationId) {
        setId(id);
        setNumber(number);
        setForm(form);
        setStartYear(startYear);
        setSpecializationId(specializationId);
    }

    public Group(String number, String form, int startYear, int specializationId) {
        this.id = 0;
        setNumber(number);
        setForm(form);
        setStartYear(startYear);
        setSpecializationId(specializationId);
    }

    public int getId() {
        return id;
    }

    public String getNumber() {
        return number;
    }

    public String getForm() {
        return form;
    }

    public int getStartYear() {
        return startYear;
    }

    public int getSpecializationId() {
        return specializationId;
    }

    public void setId(int id) {
        if (id <= 0)
            throw new IllegalArgumentException("id должен быть больше нуля!");
        this.id = id;
    }

    public void setNumber(String number) {
        if (number == null || number.isBlank())
            throw new IllegalArgumentException("number не может быть пустым");
        this.number = number.trim();
    }

    public void setForm(String form) {
        if (form == null || form.isBlank())
            throw new IllegalArgumentException("form не может быть пустой");
        String s = form.strip().toLowerCase();
        if (!s.equals("заочная") && !s.equals("очная"))
            throw new IllegalArgumentException("form должна быть 'заочная' или 'очная'");
        this.form = s;
    }

    public void setStartYear(int startYear) {
        if (startYear < 2000 || startYear > 2026)
            throw new IllegalArgumentException("startYear должен быть от 2000 до 2026!");
        this.startYear = startYear;
    }

    public void setSpecializationId(int specializationId) {
        if (specializationId <= 0)
            throw new IllegalArgumentException("specializationId должен быть больше нуля!");
        this.specializationId = specializationId;
    }

    public Map<String, Object> getMap() {
        Map<String, Object> map = new LinkedHashMap<>();
        map.put("id", id);
        map.put("number", number);
        map.put("form", form);
        map.put("start_year", startYear);
        map.put("specialization_id", specializationId);
        return map;
    }
}