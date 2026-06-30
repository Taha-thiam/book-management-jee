package sn.iage.isi.bookmanagmentjee.repositories;

import jakarta.persistence.EntityManager;
import sn.iage.isi.bookmanagmentjee.config.JpaUtil;
import sn.iage.isi.bookmanagmentjee.models.Category;

import java.util.List;

public class CategoryRepository {

    EntityManager em = JpaUtil.getEntityManager();

    public List<Category> findAll() {
        return em.createQuery("SELECT c FROM Category c ORDER BY c.name", Category.class)
                .getResultList();
    }

    public Category findById(int id) {
        return em.find(Category.class, id);
    }

    public void save(Category category) {
        try {
            em.getTransaction().begin();
            em.persist(category);
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    public void update(Category category) {
        try {
            em.getTransaction().begin();
            em.merge(category);
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    public void delete(int id) {
        try {
            em.getTransaction().begin();
            Category category = em.find(Category.class, id);
            if (category != null) {
                em.remove(category);
            }
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }
    public List<Category> listActiveCategories() {
        return em.createQuery(
                        "SELECT c FROM Category c WHERE c.state = true ORDER BY c.name",
                        Category.class)
                .getResultList();
    }
}

