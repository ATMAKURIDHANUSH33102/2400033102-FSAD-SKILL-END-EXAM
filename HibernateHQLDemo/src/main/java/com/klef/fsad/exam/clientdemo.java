package com.klef.fsad.exam;


import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class clientdemo {

    public static void main(String[] args) {

        SessionFactory sf = new Configuration().configure().buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        transport t = new transport("Login Issue", "2026-05-02", "Open", "High");
        session.persist(t);

        tx.commit();

        session.beginTransaction();

        String hql = "update transport set name = ?1, status = ?2 where id = ?3";
        Query query = session.createQuery(hql);

        query.setParameter(1, "Payment Issue");
        query.setParameter(2, "Closed");
        query.setParameter(3, 1);

        int rows = query.executeUpdate();

        System.out.println("Rows Updated: " + rows);

        session.getTransaction().commit();

        session.close();
        sf.close();
    }
}