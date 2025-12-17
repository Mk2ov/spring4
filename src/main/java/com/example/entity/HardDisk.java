package com.example.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "hard_disks")
public class HardDisk {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String brand;
    private int sizeGb;

    @ManyToOne
    @JoinColumn(name = "computer_id")
    private Computer computer;

    public HardDisk() {}
    public HardDisk(String brand, int sizeGb) {
        this.brand = brand;
        this.sizeGb = sizeGb;
    }

    public void setComputer(Computer computer) { this.computer = computer; }

    @Override
    public String toString() { return brand + " " + sizeGb + "GB"; }
}