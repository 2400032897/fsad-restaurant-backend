package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import java.time.LocalDate;

/**
 * ClientDemo.java
 * ---------------
 * Demonstrates Hibernate HQL operations:
 *   1. Build SessionFactory from hibernate.cfg.xml
 *   2. Open a Session and begin Transaction
 *   3. INSERT two Restaurant records using persistent objects
 *   4. UPDATE name and status using HQL with named parameters
 *   5. Commit transaction and print success messages
 */
public class ClientDemo {

    public static void main(String[] args) {

        // ── Step 1: Build SessionFactory from hibernate.cfg.xml ──────────────
        SessionFactory sessionFactory = new Configuration()
                .configure("hibernate.cfg.xml")   // loads src/main/resources/hibernate.cfg.xml
                .buildSessionFactory();

        System.out.println("==============================================");
        System.out.println("  Restaurant HQL Demo  |  com.klef.fsad.exam ");
        System.out.println("==============================================");

        // ── Step 2: Open Session and begin Transaction ────────────────────────
        Session session = sessionFactory.openSession();
        Transaction tx  = session.beginTransaction();

        try {

            // ── Step 3: INSERT two Restaurant records (persistent objects) ────

            Restaurant r1 = new Restaurant(
                    "Spice Garden",
                    "ACTIVE",
                    LocalDate.of(2022, 3, 15),
                    "Hyderabad"
            );

            Restaurant r2 = new Restaurant(
                    "Ocean Breeze",
                    "ACTIVE",
                    LocalDate.of(2021, 7, 20),
                    "Visakhapatnam"
            );

            session.persist(r1);   // INSERT r1 into restaurant table
            session.persist(r2);   // INSERT r2 into restaurant table
            session.flush();       // flush to DB so IDs are assigned

            System.out.println("\n[INSERT] Record 1 saved: " + r1);
            System.out.println("[INSERT] Record 2 saved: " + r2);
            System.out.println("[SUCCESS] Both records inserted successfully!\n");

            // ── Step 4: UPDATE using HQL with named parameters ────────────────
            //    Exam HQL: update Restaurant set name=:n, status=:s where id=:i

            String hql = "update Restaurant set name=:n, status=:s where id=:i";

            int updatedCount = session
                    .createMutationQuery(hql)
                    .setParameter("n", "Spice Garden - Updated")   // :n
                    .setParameter("s", "INACTIVE")                 // :s
                    .setParameter("i", r1.getId())                 // :i
                    .executeUpdate();

            System.out.println("[HQL UPDATE] Rows updated for id=" + r1.getId()
                    + " => " + updatedCount + " row(s) affected.");
            System.out.println("[SUCCESS] HQL update executed successfully!\n");

            // ── Step 5: Commit the transaction ────────────────────────────────
            tx.commit();
            System.out.println("[COMMIT] Transaction committed.");
            System.out.println("==============================================");

        } catch (Exception e) {

            // Rollback on error
            if (tx != null) tx.rollback();
            System.err.println("[ERROR] Exception occurred: " + e.getMessage());
            e.printStackTrace();

        } finally {

            session.close();
            sessionFactory.close();
            System.out.println("[DONE] Session and SessionFactory closed.");
        }
    }
}
