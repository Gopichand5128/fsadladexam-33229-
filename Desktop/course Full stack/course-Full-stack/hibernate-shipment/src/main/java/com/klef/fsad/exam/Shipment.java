package com.klef.fsad.exam;

import javax.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "shipment")
public class Shipment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false, length = 120)
    private String name;

    @Column(length = 255)
    private String status;

    @Column(name = "shipment_date")
    private LocalDate date;

    @Column(length = 120)
    private String origin;

    @Column(length = 120)
    private String destination;

    @Column
    private double weight;

    public Shipment() {
    }

    public Shipment(String name, String status, LocalDate date, String origin, String destination, double weight) {
        this.name = name;
        this.status = status;
        this.date = date;
        this.origin = origin;
        this.destination = destination;
        this.weight = weight;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getOrigin() {
        return origin;
    }

    public void setOrigin(String origin) {
        this.origin = origin;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    @Override
    public String toString() {
        return "Shipment{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", status='" + status + '\'' +
                ", date=" + date +
                ", origin='" + origin + '\'' +
                ", destination='" + destination + '\'' +
                ", weight=" + weight +
                '}';
    }
}
