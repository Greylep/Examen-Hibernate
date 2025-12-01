package org.example.modelo;

import jakarta.persistence.*;
import lombok.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "pelicula")
@Getter
@Setter
@NoArgsConstructor
@ToString
public class Pelicula {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String titulo;


    @ToString.Exclude
    @OneToMany(mappedBy = "pelicula", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<Opinion> opiniones = new ArrayList<>();


    public Pelicula(String titulo) {
        this.titulo = titulo;
    }

    // Helpers de logica de negocio
    public void addOpinion(Opinion opinion) {
        opiniones.add(opinion);
        opinion.setPelicula(this);
    }

    public void removeOpinion(Opinion opinion) {
        opiniones.remove(opinion);
        opinion.setPelicula(null);
    }
}