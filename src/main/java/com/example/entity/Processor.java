package com.example.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "processors")
public class Processor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String model;

    @OneToOne(mappedBy = "processor")
    private Computer computer;

    public Processor() {}
    public Processor(String model) { this.model = model; }

    public String getModel() { return model; }
    public void setComputer(Computer computer) { this.computer = computer; }
}