package org.example;

import org.hibernate.Session;

public class HibernateDemoMain {
    public static void main(String[] args) {
        Session session = HibernateUtil.getSession();

        try{
            UserClassHibernate user = new UserClassHibernate("Adarsh","adarsh233@gmail.com");
            session.beginTransaction();
            session.persist(user);
            session.getTransaction().commit();
            System.out.println("User saved with id:-"+user.getId());
        } catch (Exception e) {
            session.getTransaction().rollback();
            e.printStackTrace();
        }finally {
            HibernateUtil.close();
        }
    }
}
