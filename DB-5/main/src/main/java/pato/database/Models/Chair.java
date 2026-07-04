package pato.database.Models;

import java.util.LinkedHashMap;
import java.util.Map;

public class Chair implements Model {
    private int id;
    private String name;
    private int officeNumber;

    public Chair(int id, String name, int officeNumber) {
        setId(id);
        setName(name);
        setOfficeNumber(officeNumber);
    }

    public Chair(String name, int officeNumber) {
        this.id = 0;
        setName(name);
        setOfficeNumber(officeNumber);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getOfficeNumber() {
        return officeNumber;
    }

    public void setId(int id) {
        if (id <= 0)
            throw new IllegalArgumentException("id должно быть больше нуля!");
        this.id = id;
    }

    public void setName(String name) {
        if (name == null || name.isBlank())
            throw new IllegalArgumentException("name не может быть пустым!");
        this.name = name.trim();
    }

    public void setOfficeNumber(int officeNumber) {
        if (officeNumber <= 0)
            throw new IllegalArgumentException("officeNumber должно быть больше нуля!");
        this.officeNumber = officeNumber;
    }

    public Map<String, Object> getMap() {
        Map<String, Object> map = new LinkedHashMap<>();
        map.put("id", id);
        map.put("name", name);
        map.put("office_number", officeNumber);
        return map;
    }
}