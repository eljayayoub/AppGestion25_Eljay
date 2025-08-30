
package com.example.appgestion25.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data @NoArgsConstructor @AllArgsConstructor
public class Formation {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titre;
    private int duree;

    @ManyToOne
    private Formateur formateur;

    @OneToMany(mappedBy = "formation", cascade = CascadeType.ALL)
    private List<Etudiant> etudiants = new ArrayList<>();
}
