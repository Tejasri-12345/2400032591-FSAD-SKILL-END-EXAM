package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class ClientDemo {

    public static void main(String[] args) {

        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory factory = cfg.buildSessionFactory();
        Session session = factory.openSession();

        Transaction tx = session.beginTransaction();

        Product p = new Product();
        p.setName("Laptop");
        p.setDescription("Dell Laptop");
        p.setStatus("Available");

        session.save(p);
        System.out.println("Inserted Successfully");

        Product p2 = session.get(Product.class, p.getId());
        p2.setName("Updated Laptop");
        p2.setStatus("Out of Stock");

        session.update(p2);
        System.out.println("Updated Successfully");

        tx.commit();

        session.close();
        factory.close();
    }
}