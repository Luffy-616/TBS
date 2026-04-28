package com.example.demo.model;

import jakarta.persistence.*;

@Entity
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String place;
    private String date;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getplace() { return place; }
    public void setplace(String place) { this.place = place; }

    public String getdate() { return date; }
    public void setdate(String date) { this.date = date; }
}