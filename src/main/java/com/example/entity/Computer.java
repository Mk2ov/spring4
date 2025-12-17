package com.example.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "computers")
public class Computer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String caseModel;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "processor_id", referencedColumnName = "id")
    private Processor processor;

    @OneToMany(mappedBy = "computer", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<HardDisk> disks = new ArrayList<>();

    @ManyToMany(cascade = CascadeType.ALL)
    @JoinTable(
            name = "computer_game",
            joinColumns = @JoinColumn(name = "computer_id"),
            inverseJoinColumns = @JoinColumn(name = "game_id")
    )
    private List<Game> games = new ArrayList<>();

    public Computer() {}
    public Computer(String caseModel) { this.caseModel = caseModel; }

    public void setProcessor(Processor processor) {
        this.processor = processor;
        processor.setComputer(this);
    }

    public void addDisk(HardDisk disk) {
        disks.add(disk);
        disk.setComputer(this);
    }

    public void addGame(Game game) {
        games.add(game);

    }
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public List<HardDisk> getDisks() { return disks; }
    public Processor getProcessor() { return processor; }

    @Override
    public String toString() { return "Computer: " + caseModel; }
}