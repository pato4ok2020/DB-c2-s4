package pato.database.Models;

import java.util.LinkedHashMap;
import java.util.Map;

public class Teacher implements Model {
    private int id;
    private String lastName;
    private String firstName;
    private String middleName;
    private String degree; 
    private String rank; 

    public Teacher(int id, String lastName, String firstName, String middleName,
            String degree, String rank) {
        setId(id);
        setLastName(lastName);
        setFirstName(firstName);
        setMiddleName(middleName);
        setDegree(degree);
        setRank(rank);
    }

    public Teacher(String lastName, String firstName, String middleName,
            String degree, String rank) {
        this.id = 0;
        setLastName(lastName);
        setFirstName(firstName);
        setMiddleName(middleName);
        setDegree(degree);
        setRank(rank);
    }

    public int getId() {
        return id;
    }

    public String getLastName() {
        return lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getMiddleName() {
        return middleName;
    }

    public String getDegree() {
        return degree;
    }

    public String getRank() {
        return rank;
    }

    public void setId(int id) {
        if (id <= 0)
            throw new IllegalArgumentException("id должен быть положительным");
        this.id = id;
    }

    public void setLastName(String lastName) {
        if (lastName == null || lastName.isBlank())
            throw new IllegalArgumentException("lastName не может быть пустым");
        this.lastName = lastName.trim();
    }

    public void setFirstName(String firstName) {
        if (firstName == null || firstName.isBlank())
            throw new IllegalArgumentException("firstName не может быть пустым");
        this.firstName = firstName.trim();
    }

    public void setMiddleName(String middleName) {
        if (middleName == null || middleName.isBlank())
            throw new IllegalArgumentException("middleName не может быть пустым");
        this.middleName = middleName.trim();
    }

    public void setDegree(String degree) {
        this.degree = (degree == null || degree.isBlank()) ? null : degree.trim();
    }

    public void setRank(String rank) {
        this.rank = (rank == null || rank.isBlank()) ? null : rank.trim();
    }

    public Map<String, Object> getMap() {
        Map<String, Object> map = new LinkedHashMap<>();
        map.put("id", id);
        map.put("last_name", lastName);
        map.put("first_name", firstName);
        map.put("middle_name", middleName);
        map.put("degree", degree);
        map.put("rank", rank);
        return map;
    }
}