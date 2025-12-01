package org.example.repositorio;

import org.example.modelo.Opinion;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import java.util.List;

public class OpinionRepository {

    private final SessionFactory sessionFactory;

    public OpinionRepository(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    // Obtener opiniones de usuario especifico
    public List<Opinion> buscarPorUsuario(String usuario) {
        Session session = sessionFactory.openSession();
        try {
            return session.createQuery("FROM Opinion o JOIN FETCH o.pelicula WHERE o.usuario = :usuario", Opinion.class)
                    .setParameter("usuario", usuario)
                    .list();
        } finally {
            session.close();
        }
    }
}