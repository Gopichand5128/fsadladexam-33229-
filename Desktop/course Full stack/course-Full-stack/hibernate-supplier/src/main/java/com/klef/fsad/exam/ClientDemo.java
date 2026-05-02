package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.time.LocalDate;

public class ClientDemo {

    private static SessionFactory buildSessionFactory() {
        try {
            return new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
        } catch (Throwable ex) {
            System.err.println("Failed to create sessionFactory." + ex);
            throw new ExceptionInInitializerError(ex);
        }
    }

    public static void main(String[] args) {
        SessionFactory sessionFactory = buildSessionFactory();

        int supplierId = insertSupplier(sessionFactory,
                "Klef Supplies",
                "Office stationary and electronics supplier",
                LocalDate.now(),
                "Active",
                "contact@klef.com");

        System.out.println("Inserted Supplier ID: " + supplierId);

        updateSupplierName(sessionFactory, supplierId, "Klef Supplies Pvt Ltd");
        updateSupplierStatus(sessionFactory, supplierId, "Inactive");

        Supplier updatedSupplier = getSupplierById(sessionFactory, supplierId);
        System.out.println("Updated Supplier: " + updatedSupplier);

        sessionFactory.close();
    }

    private static int insertSupplier(SessionFactory sessionFactory, String name, String description, LocalDate date, String status, String contact) {
        Session session = sessionFactory.openSession();
        Transaction tx = session.beginTransaction();

        Supplier supplier = new Supplier(name, description, date, status, contact);
        session.persist(supplier);

        tx.commit();
        session.close();

        return supplier.getId();
    }

    private static void updateSupplierName(SessionFactory sessionFactory, int id, String newName) {
        Session session = sessionFactory.openSession();
        Transaction tx = session.beginTransaction();

        Supplier supplier = session.get(Supplier.class, id);
        if (supplier != null) {
            supplier.setName(newName);
            session.merge(supplier);
            System.out.println("Name updated to: " + newName);
        } else {
            System.out.println("Supplier not found for id: " + id);
        }

        tx.commit();
        session.close();
    }

    private static void updateSupplierStatus(SessionFactory sessionFactory, int id, String newStatus) {
        Session session = sessionFactory.openSession();
        Transaction tx = session.beginTransaction();

        Supplier supplier = session.get(Supplier.class, id);
        if (supplier != null) {
            supplier.setStatus(newStatus);
            session.merge(supplier);
            System.out.println("Status updated to: " + newStatus);
        } else {
            System.out.println("Supplier not found for id: " + id);
        }

        tx.commit();
        session.close();
    }

    private static Supplier getSupplierById(SessionFactory sessionFactory, int id) {
        Session session = sessionFactory.openSession();
        Supplier supplier = session.get(Supplier.class, id);
        session.close();
        return supplier;
    }
}
