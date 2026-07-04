package pato.database.Models;

import java.util.LinkedHashMap;
import java.util.Map;

public class Specialization implements Model {
    private int id;
    private String code;
    private String name;
    private int chairId;

    public Specialization(int id, String code, String name, int chairId) {
        setId(id);
        setCode(code);
        setName(name);
        setChairId(chairId);
    }

    public Specialization(String code, String name, int chairId) {
        this.id = 0;
        setCode(code);
        setName(name);
        setChairId(chairId);
    }

    public int getId() {
        return id;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getChairId() {
        return chairId;
    }

    public void setId(int id) {
        if (id <= 0)
            throw new IllegalArgumentException("id должен быть положительным");
        this.id = id;
    }

    public void setCode(String code) {
        if (code == null || code.isBlank())
            throw new IllegalArgumentException("code не может быть пустым");
        this.code = code.trim();
    }

    public void setName(String name) {
        if (name == null || name.isBlank())
            throw new IllegalArgumentException("name не может быть пустым");
        this.name = name.trim();
    }

    public void setChairId(int chairId) {
        if (chairId <= 0)
            throw new IllegalArgumentException("chairId должен быть положительным");
        this.chairId = chairId;
    }

    public Map<String, Object> getMap() {
        Map<String, Object> map = new LinkedHashMap<>();
        map.put("id", id);
        map.put("code", code);
        map.put("name", name);
        map.put("chair_id", chairId);
        return map;
    }
}