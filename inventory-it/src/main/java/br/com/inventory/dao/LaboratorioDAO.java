package br.com.inventory.dao;

import br.com.inventory.modelo.Laboratorio;
import br.com.inventory.util.JPAUtil;
import jakarta.persistence.EntityManager;
import java.util.List;

public class LaboratorioDAO {

    public void salvar(Laboratorio laboratorio) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(laboratorio);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }

    public List<Laboratorio> listarTodos() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery("FROM Laboratorio", Laboratorio.class).getResultList();
        } finally {
            em.close();
        }
    }

    public Laboratorio buscarPorId(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.find(Laboratorio.class, id);
        } finally {
            em.close();
        }
    }
}