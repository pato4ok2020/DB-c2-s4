package pato.database.Models;

import java.util.LinkedHashMap;
import java.util.Map;

public class Role implements Model {
    private int id;
    private String name;

    public Role(int id, String name) {
        setId(id);
        setName(name);
    }

    public Role(String name) {
        this.id = 0;
        setName(name);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setId(int id) {
        if (id <= 0)
            throw new IllegalArgumentException("id должен быть больше нуля!");
        this.id = id;
    }

    public void setName(String name) {
        if (name == null || name.isBlank())
            throw new IllegalArgumentException("name не может быть пустым");
        this.name = name.trim();
    }

    public Map<String, Object> getMap() {
        Map<String, Object> map = new LinkedHashMap<>();
        map.put("id", id);
        map.put("name", name);
        return map;
    }
}