package com.klef.fsad.exam;

import com.klef.fsad.exam.Restaurant.Status;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.time.LocalDate;

/**
 * ClientDemo class as required by the task.
 *
 * It demonstrates:
 * 1) Open Hibernate session
 * 2) Insert operation using persistent objects
 * 3) Execute HQL update query using named parameters
 * 4) Commit transactions
 * 5) Display success messages
 *
 * Note:
 * - This demo uses hibernate.cfg.xml as requested.
 * - It is independent from Spring Boot runtime.
 */
public class ClientDemo {

    public static void main(String[] args) {
        // Build SessionFactory from hibernate.cfg.xml
        Configuration configuration = new Configuration().configure("hibernate.cfg.xml");
        configuration.addAnnotatedClass(Restaurant.class);
        try (SessionFactory sessionFactory = configuration.buildSessionFactory()) {
            runDemo(sessionFactory);
        }
    }

    private static void runDemo(SessionFactory sessionFactory) {
        Session session = sessionFactory.openSession();
        Transaction tx = null;

        try {
            tx = session.beginTransaction();

            // 1) Insert using persistent object
            Restaurant r = new Restaurant();
            r.setName("ClientDemo Restaurant");
            r.setDate(LocalDate.now());
            r.setStatus(Status.ACTIVE);
            r.setLocation("ClientDemo Location");

            session.persist(r);
            session.flush(); // ensure id populated

            Long insertedId = r.getId();

            // 2) HQL update with named parameters
            String hql = "update Restaurant r " +
                    "set r.name = :name, r.status = :status " +
                    "where r.id = :id";

            int updatedRows = session.createQuery(hql)
                    .setParameter("name", "Updated by HQL")
                    .setParameter("status", Status.INACTIVE)
                    .setParameter("id", insertedId)
                    .executeUpdate();

            tx.commit();

            // 3) Display success messages
            System.out.println("--- Hibernate ClientDemo ---");
            System.out.println("Insert successful. id=" + insertedId);
            System.out.println("HQL update successful. rowsUpdated=" + updatedRows);

        } catch (Exception ex) {
            if (tx != null) tx.rollback();
            ex.printStackTrace();
        } finally {
            session.close();
        }
    }
}

