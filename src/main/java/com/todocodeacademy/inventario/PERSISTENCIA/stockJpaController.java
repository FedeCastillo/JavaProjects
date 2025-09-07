/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.todocodeacademy.inventario.PERSISTENCIA;

import com.todocodeacademy.inventario.LOGICA.stock;
import com.todocodeacademy.inventario.PERSISTENCIA.exceptions.NonexistentEntityException;
import com.todocodeacademy.inventario.PERSISTENCIA.exceptions.PreexistingEntityException;
import java.io.Serializable;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Query;
import javax.persistence.EntityNotFoundException;
import javax.persistence.Id;
import javax.persistence.Persistence;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;

/**
 *
 * @author Federico
 */
public class stockJpaController implements Serializable {

    public stockJpaController(EntityManagerFactory emf) {
        this.emf = emf;
    }
    public stockJpaController() {
        emf = Persistence.createEntityManagerFactory("inventarioPU");
    }
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }
  
    

    public void create(stock stock) throws PreexistingEntityException, Exception {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            em.persist(stock);
            em.getTransaction().commit();
        } catch (Exception ex) {
          if (findstock(stock.getId()) != null) {
    throw new PreexistingEntityException("stock " + stock + " already exists.", ex);
}


            throw ex;
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void edit(stock stock) throws NonexistentEntityException, Exception {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            stock = em.merge(stock);
            em.getTransaction().commit();
        } catch (Exception ex) {
            String msg = ex.getLocalizedMessage();
            if (msg == null || msg.length() == 0) {
                int id = stock.getId();
                if (findstock(id) == null) {
                    throw new NonexistentEntityException("The stock with id " + id + " no longer exists.");
                }
            }
            throw ex;
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void destroy(String id) throws NonexistentEntityException {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            stock stock;
            try {
                stock = em.getReference(stock.class, id);
                stock.getSector();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The stock with id " + id + " no longer exists.", enfe);
            }
            em.remove(stock);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public List<stock> findstockEntities() {
        return findstockEntities(true, -1, -1);
    }

    public List<stock> findstockEntities(int maxResults, int firstResult) {
        return findstockEntities(false, maxResults, firstResult);
    }

    private List<stock> findstockEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(stock.class));
            Query q = em.createQuery(cq);
            if (!all) {
                q.setMaxResults(maxResults);
                q.setFirstResult(firstResult);
            }
            return q.getResultList();
        } finally {
            em.close();
        }
    }

public stock findstock(int id) {
    EntityManager em = getEntityManager();
    try {
        return em.find(stock.class, id);
    } finally {
        em.close();
    }
}


    public int getstockCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<stock> rt = cq.from(stock.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
