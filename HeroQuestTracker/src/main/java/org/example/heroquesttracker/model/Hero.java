package org.example.heroquesttracker.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="hero")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Hero {

    @Id
    @Column(name="name", nullable = false)
    private String name;

    @Column(name="classtype", nullable = true)
    private String classType;

    @Column(name="lvl", nullable = false)
    private int nivel;

    @Column(name="xp", nullable = false)
    private float experience;

    @OneToMany(mappedBy = "hero", cascade = CascadeType.ALL, orphanRemoval = false)
    @ToString.Exclude
    private List<Quest> quests = new ArrayList<>();

    public Hero(String name, String classType, int nivel, float experience) {
        this.name = name;
        this.classType = classType;
        this.nivel = nivel;
        this.experience = experience;
        this.quests = new ArrayList<>();
    }
}