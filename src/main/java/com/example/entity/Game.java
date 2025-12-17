package com.example.entity;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "games")
public class Game {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;

    @ManyToMany(mappedBy = "games")
    private List<Computer> computers;

    public Game() {}
    public Game(String title) { this.title = title; }
}