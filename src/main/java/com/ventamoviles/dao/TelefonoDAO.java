package com.ventamoviles.dao;

import com.ventamoviles.model.Telefono;
import com.ventamoviles.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;

public class TelefonoDAO {

    // CREAR
    public void guardar(Telefono telefono) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.persist(telefono);
            tx.commit();
            System.out.println("\n✔ Teléfono guardado correctamente.");
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            System.err.println("Error al guardar: " + e.getMessage());
        }
    }

    // LEER TODOS
    public List<Telefono> listarTodos() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Telefono", Telefono.class).list();
        } catch (Exception e) {
            System.err.println("Error al listar: " + e.getMessage());
            return List.of();
        }
    }

    // LEER POR ID
    public Telefono buscarPorId(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Telefono.class, id);
        } catch (Exception e) {
            System.err.println("Error al buscar: " + e.getMessage());
            return null;
        }
    }

    // ACTUALIZAR
    public void actualizar(Telefono telefono) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.merge(telefono);
            tx.commit();
            System.out.println("\n✔ Teléfono actualizado correctamente.");
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            System.err.println("Error al actualizar: " + e.getMessage());
        }
    }

    // BORRAR
    public void eliminar(int id) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            Telefono telefono = session.get(Telefono.class, id);
            if (telefono != null) {
                session.remove(telefono);
                tx.commit();
                System.out.println("\n✔ Teléfono eliminado correctamente.");
            } else {
                System.out.println("\n✘ No se encontró un teléfono con ID " + id);
            }
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            System.err.println("Error al eliminar: " + e.getMessage());
        }
    }
}