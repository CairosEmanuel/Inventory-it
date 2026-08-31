package br.com.inventory.dao;

import br.com.inventory.modelo.Equipamento;
import br.com.inventory.util.JPAUtil;
import jakarta.persistence.EntityManager;
import java.util.List;

public class EquipamentoDAO {

    public void salvar(Equipamento equipamento) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(equipamento);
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

    public List<Equipamento> listarTodos() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery("FROM Equipamento", Equipamento.class).getResultList();
        } finally {
            em.close();
        }
    }
}