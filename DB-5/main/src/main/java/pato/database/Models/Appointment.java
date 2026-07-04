package pato.database.Models;

import java.util.LinkedHashMap;
import java.util.Map;

public class Appointment implements Model {
    private int chairId;
    private int teacherId;
    private String post;
    private float rate;

    public Appointment(int chairId, int teacherId, String post, float rate) {
        setChairId(chairId);
        setTeacherId(teacherId);
        setPost(post);
        setRate(rate);
    }

    public int getChairId() {
        return chairId;
    }

    public int getTeacherId() {
        return teacherId;
    }

    public String getPost() {
        return post;
    }

    public float getRate() {
        return rate;
    }

    public void setChairId(int chairId) {
        if (chairId <= 0) {
            throw new IllegalArgumentException("chairId должен быть больше нуля!");
        }
        this.chairId = chairId;
    }

    public void setTeacherId(int teacherId) {
        if (teacherId <= 0) {
            throw new IllegalArgumentException("teacherId должен быть больше нуля");
        }
        this.teacherId = teacherId;
    }

    public void setPost(String post) {
        if (post == null || post.isBlank()) {
            throw new IllegalArgumentException("post не может быть пустым");
        }
        this.post = post.trim();
    }

    public void setRate(float rate) {
        if (rate <= 0 || rate > 2) {
            throw new IllegalArgumentException("rate должно быть больше нуля и меньше либо равно 2!");
        }
        this.rate = rate;
    }

    public Map<String, Object> getMap() {
        Map<String, Object> map = new LinkedHashMap<>();

        map.put("chair_id", chairId);
        map.put("teacher_id", teacherId);
        map.put("post", post);
        map.put("rate", rate);

        return map;
    }
}
