package org.example.modelo;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "opinion")
@Getter
@Setter
@NoArgsConstructor
@ToString
public class Opinion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(columnDefinition = "TEXT")
    private String descripcion;

    @Column(nullable = false)
    private String usuario;

    private Integer puntuacion;

    @ToString.Exclude
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "pelicula_id")
    private Pelicula pelicula;

    public Opinion(String descripcion, String usuario, Integer puntuacion) {
        this.descripcion = descripcion;
        this.usuario = usuario;
        this.puntuacion = puntuacion;
    }
}