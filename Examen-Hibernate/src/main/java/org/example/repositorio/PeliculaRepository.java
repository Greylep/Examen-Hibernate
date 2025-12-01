package org.example.repositorio;

import org.example.modelo.Pelicula;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import java.util.List;

public class PeliculaRepository {

    private final SessionFactory sessionFactory;

    public PeliculaRepository(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public void guardar(Pelicula pelicula) {
        Session session = sessionFactory.openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            session.persist(pelicula);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    public void actualizar(Pelicula pelicula) {
        Session session = sessionFactory.openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            session.merge(pelicula);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    public Pelicula buscarPorId(Long id) {
        Session session = sessionFactory.openSession();
        try {
            return session.createQuery("SELECT p FROM Pelicula p LEFT JOIN FETCH p.opiniones WHERE p.id = :id", Pelicula.class)
                    .setParameter("id", id)
                    .uniqueResult();
        } finally {
            session.close();
        }
    }

    // Metodo para ver como admin peliculas de puntuacion baja
    public List<String> buscarTitulosPeliculasPuntuacionBaja(double corte) {
        Session session = sessionFactory.openSession();
        try {
            String hql = "SELECT p.titulo FROM Pelicula p JOIN p.opiniones o " +
                    "GROUP BY p.titulo " +
                    "HAVING AVG(o.puntuacion) <= :corte";
            return session.createQuery(hql, String.class)
                    .setParameter("corte", corte)
                    .list();
        } finally {
            session.close();
        }
    }
}