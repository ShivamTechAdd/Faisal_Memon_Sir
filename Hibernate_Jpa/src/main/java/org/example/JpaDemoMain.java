package org.example;

import jakarta.persistence.EntityManager;

public class JpaDemoMain {
    public static void main(String[] args) {
        EntityManager entityManager = JpaUtil.getEntityManager();

        try{
            UserClassJpa user = new UserClassJpa("Shivam","shivamojha233@gmail.com");
            entityManager.getTransaction().begin();
            entityManager.persist(user); //save(user)
            entityManager.getTransaction().commit();
            System.out.println("User saved with id:-"+user.getId());
        } catch (Exception e) {
            entityManager.getTransaction().rollback();
            e.printStackTrace();
        }finally {
            JpaUtil.close();
        }
    }
}
