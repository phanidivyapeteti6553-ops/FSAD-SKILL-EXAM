package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.MutationQuery;

public class ClientDemo {

    public static void main(String[] args) {

        // Build SessionFactory from hibernate.cfg.xml
        SessionFactory sessionFactory = new Configuration()
                .configure("hibernate.cfg.xml")
                .buildSessionFactory();

        // ========================
        // 1. INSERT RECORD
        // ========================
        Session session1 = sessionFactory.openSession();
        Transaction tx1 = session1.beginTransaction();

        Payment p1 = new Payment(101, "Jagadeesh", "2026-03-11", "SUCCESS", 2500.00);
        Payment p2 = new Payment(102, "Ravi Kumar", "2026-03-10", "PENDING", 1800.50);
        Payment p3 = new Payment(103, "Sita Devi", "2026-03-09", "SUCCESS", 3200.75);

        session1.persist(p1);
        session1.persist(p2);
        session1.persist(p3);

        tx1.commit();
        session1.close();

        System.out.println("=============================================");
        System.out.println("INSERT OPERATION:");
        System.out.println("Records inserted successfully!");
        System.out.println("  -> " + p1);
        System.out.println("  -> " + p2);
        System.out.println("  -> " + p3);
        System.out.println("=============================================");

        // ========================
        // 2. DELETE RECORD USING HQL (Named Parameter)
        // ========================
        Session session2 = sessionFactory.openSession();
        Transaction tx2 = session2.beginTransaction();

        int deleteId = 102;

        MutationQuery deleteQuery = session2.createMutationQuery(
                "DELETE FROM Payment WHERE id = :pid");
        deleteQuery.setParameter("pid", deleteId);
        int rowsDeleted = deleteQuery.executeUpdate();

        tx2.commit();
        session2.close();

        System.out.println();
        System.out.println("=============================================");
        System.out.println("DELETE OPERATION (HQL with Named Parameter):");
        System.out.println("  Query: DELETE FROM Payment WHERE id = :pid");
        System.out.println("  Parameter :pid = " + deleteId);
        System.out.println("  Rows deleted: " + rowsDeleted);
        System.out.println("=============================================");

        // Close SessionFactory
        sessionFactory.close();

        System.out.println();
        System.out.println("All operations completed successfully!");
    }
}
