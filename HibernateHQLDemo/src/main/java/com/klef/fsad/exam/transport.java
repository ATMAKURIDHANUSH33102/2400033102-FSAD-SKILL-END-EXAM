package com.klef.fsad.exam;

import jakarta.persistence.*;

@Entity
@Table(name = "transport")
public class transport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;
    private String date;
    private String status;
    private String priority;

    public transport() {}

    public transport(String name, String date, String status, String priority) {
        this.name = name;
        this.date = date;
        this.status = status;
        this.priority = priority;
    }

    public int getId() { return id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getPriority() { return priority; }
    public void setPriority(String priority) { this.priority = priority; }
}
