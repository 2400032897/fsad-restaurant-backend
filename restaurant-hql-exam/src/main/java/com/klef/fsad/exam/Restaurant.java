package com.klef.fsad.exam;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDate;

/**
 * Restaurant.java
 * ---------------
 * Entity class mapped to the "restaurant" table in MySQL.
 *
 * Fields (as required by exam):
 *   id       - Primary Key (auto-generated)
 *   name     - Restaurant name
 *   status   - Operational status (e.g., "ACTIVE" / "INACTIVE")
 *   date     - Establishment / opening date
 *   location - City / area of the restaurant
 */
@Entity
@Table(name = "restaurant")
public class Restaurant {

    // ─── Primary Key ──────────────────────────────────────────────────────────
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    // ─── Fields ───────────────────────────────────────────────────────────────
    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Column(name = "status", nullable = false, length = 30)
    private String status;

    @Column(name = "date")
    private LocalDate date;

    @Column(name = "location", length = 100)
    private String location;

    // ─── Constructors ─────────────────────────────────────────────────────────

    /** No-arg constructor required by Hibernate */
    public Restaurant() {}

    /** Convenience constructor */
    public Restaurant(String name, String status, LocalDate date, String location) {
        this.name     = name;
        this.status   = status;
        this.date     = date;
        this.location = location;
    }

    // ─── Getters & Setters ────────────────────────────────────────────────────

    public int getId()               { return id; }
    public void setId(int id)        { this.id = id; }

    public String getName()             { return name; }
    public void setName(String name)    { this.name = name; }

    public String getStatus()              { return status; }
    public void setStatus(String status)   { this.status = status; }

    public LocalDate getDate()             { return date; }
    public void setDate(LocalDate date)    { this.date = date; }

    public String getLocation()               { return location; }
    public void setLocation(String location)  { this.location = location; }

    // ─── toString ─────────────────────────────────────────────────────────────

    @Override
    public String toString() {
        return "Restaurant [id=" + id + ", name=" + name +
               ", status=" + status + ", date=" + date +
               ", location=" + location + "]";
    }
}
