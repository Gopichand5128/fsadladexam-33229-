package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.time.LocalDate;
import java.util.List;

public class ClientDemo {

    public static void main(String[] args) {
        SessionFactory sessionFactory = buildSessionFactory();

        int firstShipmentId = insertShipment(sessionFactory,
                "Electronics Batch A",
                "Dispatched",
                LocalDate.now(),
                "Chennai",
                "Bangalore",
                1200.50);

        insertShipment(sessionFactory,
                "Furniture Load",
                "In Transit",
                LocalDate.now().minusDays(1),
                "Hyderabad",
                "Mumbai",
                2300.00);

        printAllShipments(sessionFactory, "After insertions");

        deleteShipmentByIdHql(sessionFactory, firstShipmentId);

        printAllShipments(sessionFactory, "After HQL delete");

        sessionFactory.close();
    }

    private static SessionFactory buildSessionFactory() {
        try {
            return new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
        } catch (Throwable ex) {
            System.err.println("Failed to create SessionFactory: " + ex);
            throw new ExceptionInInitializerError(ex);
        }
    }

    private static int insertShipment(SessionFactory sessionFactory,
                                      String name,
                                      String status,
                                      LocalDate date,
                                      String origin,
                                      String destination,
                                      double weight) {
        Session session = sessionFactory.openSession();
        Transaction tx = session.beginTransaction();

        Shipment shipment = new Shipment(name, status, date, origin, destination, weight);
        session.persist(shipment);

        tx.commit();
        session.close();

        System.out.println("Inserted shipment: " + shipment);
        return shipment.getId();
    }

    private static void deleteShipmentByIdHql(SessionFactory sessionFactory, int id) {
        Session session = sessionFactory.openSession();
        Transaction tx = session.beginTransaction();

        String hql = "delete from Shipment where id = :shipmentId";
        int deletedCount = session.createQuery(hql)
                .setParameter("shipmentId", id)
                .executeUpdate();

        tx.commit();
        session.close();

        System.out.println("Deleted shipment count: " + deletedCount + " for id=" + id);
    }

    private static void printAllShipments(SessionFactory sessionFactory, String header) {
        Session session = sessionFactory.openSession();
        List<Shipment> shipments = session.createQuery("from Shipment", Shipment.class).list();
        session.close();

        System.out.println("\n" + header + " (count=" + shipments.size() + ")");
        shipments.forEach(System.out::println);
    }
}
