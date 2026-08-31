package br.com.inventory.util;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class JPAUtil {

    private static final EntityManagerFactory EMF = Persistence.createEntityManagerFactory("inventory-it");

    public static EntityManager getEntityManager() {
        return EMF.createEntityManager();
    }
}