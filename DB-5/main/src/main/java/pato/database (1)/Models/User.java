package pato.database.Models;

import java.util.LinkedHashMap;
import java.util.Map;

public class User implements Model {
    private int id;
    private String login;
    private String password;
    private int roleId;
    private int teacherId;

    public User(int id, String login, String password, int roleId, int teacherId) {
        setId(id);
        setLogin(login);
        setPassword(password);
        setRoleId(roleId);
        setTeacherId(teacherId);
    }

    public User(String login, String password, int roleId, int teacherId) {
        this.id = 0;
        setLogin(login);
        setPassword(password);
        setRoleId(roleId);
        setTeacherId(teacherId);
    }

    public int getId() {
        return id;
    }

    public String getLogin() {
        return login;
    }

    public String getPassword() {
        return password;
    }

    public int getRoleId() {
        return roleId;
    }

    public int getTeacherId() {
        return teacherId;
    }

    public void setId(int id) {
        if (id <= 0)
            throw new IllegalArgumentException("id должен быть положительным!");
        this.id = id;
    }

    public void setLogin(String login) {
        if (login == null || login.isBlank())
            throw new IllegalArgumentException("login не может быть пустым!");
        this.login = login.trim();
    }

    public void setPassword(String password) {
        if (password == null || password.length() < 4)
            throw new IllegalArgumentException("password не может быть короче 4 символов!");
        this.password = password;
    }

    public void setRoleId(int roleId) {
        if (roleId <= 0)
            throw new IllegalArgumentException("roleId должен быть больше нуля!");
        this.roleId = roleId;
    }

    public void setTeacherId(int teacherId) {
        if (teacherId <= 0)
            throw new IllegalArgumentException("teacherId должен быть положительным!");
        this.teacherId = teacherId;
    }

    public Map<String, Object> getMap() {
        Map<String, Object> map = new LinkedHashMap<>();
        map.put("id", id);
        map.put("login", login);
        map.put("password", password);
        map.put("role_id", roleId);
        map.put("teacher_id", teacherId);
        return map;
    }
}