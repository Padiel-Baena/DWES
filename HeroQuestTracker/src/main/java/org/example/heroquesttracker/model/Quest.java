package org.example.heroquesttracker.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "quest")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Quest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "title", nullable = false)
    private String title;

    @Column(name = "solved", nullable = false)
    private Boolean solved;

    @Column(name = "experience", nullable = false)
    private float experience;

    @ManyToOne
    @JoinColumn(name = "hero_name")
    private Hero hero;
}