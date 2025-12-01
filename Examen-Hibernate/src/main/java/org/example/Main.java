package org.example;

import org.example.modelo.Opinion;
import org.example.modelo.Pelicula;
import org.example.repositorio.OpinionRepository;
import org.example.repositorio.PeliculaRepository;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Iniciamos hibernate
        System.out.println("Iniciando hibernate");
        SessionFactory sessionFactory = new Configuration()
                .configure("hibernate.cfg.xml")
                .buildSessionFactory();

        // Instanciamos repositorios
        PeliculaRepository peliculaRepo = new PeliculaRepository(sessionFactory);
        OpinionRepository opinionRepo = new OpinionRepository(sessionFactory);

        try {

            // Registramos nuevas peliculas como admin
            System.out.println("Registrando pelis");

            Pelicula peliBuena = new Pelicula("Dune: Parte 2");
            Pelicula peliMala = new Pelicula("Sharknado 4");

            peliculaRepo.guardar(peliBuena);
            peliculaRepo.guardar(peliMala);

            System.out.println("Películas guardadas: " + peliBuena.getTitulo() + " y " + peliMala.getTitulo());


            // Añadir opiniones a peliculas existentes
            System.out.println("Añadiendo opiniones");


            // Simular que buscamos por ID
            Pelicula p1 = peliculaRepo.buscarPorId(peliBuena.getId());
            if (p1 != null) {
                // Helper para añadir la opinion
                p1.addOpinion(new Opinion("Peliculon", "juan90", 10));
                p1.addOpinion(new Opinion("Meh", "otro_user", 8));

                // Cascade para guardar opinones
                peliculaRepo.actualizar(p1);
                System.out.println("Opiniones añadidas a: " + p1.getTitulo());
            }

            // Simular opinones
            Pelicula p2 = peliculaRepo.buscarPorId(peliMala.getId());
            if (p2 != null) {
                p2.addOpinion(new Opinion("Bastante buena", "pedroCesur", 2));
                p2.addOpinion(new Opinion("Tremenda basura", "pablito98", 1));

                peliculaRepo.actualizar(p2);
                System.out.println("-> Opiniones añadidas a: " + p2.getTitulo());
            }

            // Metodo para obtener opiniones de un usuario especifico

            System.out.println("Consultando opinones de usuario");

            List<Opinion> opinionesJuan = opinionRepo.buscarPorUsuario("juan90");

            if (opinionesJuan.isEmpty()) {
                System.out.println("No hay opiniones");
            } else {
                for (Opinion op : opinionesJuan) {
                    System.out.println(" - Película: " + op.getPelicula().getTitulo() +
                            "Nota: " + op.getPuntuacion() +
                            "Comentario: " + op.getDescripcion());
                }
            }

            // Ver titulos con puntuacion baja
            System.out.println("Peliculas con puntuacion baja");

            List<String> titulosMalos = peliculaRepo.buscarTitulosPeliculasPuntuacionBaja(3.0);

            if (titulosMalos.isEmpty()) {
                System.out.println("No se encuentra");
            } else {
                for (String titulo : titulosMalos) {
                    System.out.println("Alerta" + titulo);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // Cerrar la fábrica al terminar
            System.out.println("FIN DEL PROGRAMA");
            sessionFactory.close();
        }
    }
}