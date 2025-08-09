package org.example;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Main {
    public static void main(String[] args) {
//        Alien a1 = new Alien();
//        a1.setAid(102);
//        a1.setAname("Jhon");
//        a1.setTech("JS");



        Configuration config = new Configuration();
        config.addAnnotatedClass(org.example.Alien.class);
        config.configure("hibernate.cfg.xml");

        SessionFactory factory = config.buildSessionFactory();
        Session session = factory.openSession();
        Transaction transaction = session.beginTransaction();
        //session.persist(a1);
        //Alien a1 = session.find(Alien.class, 101);
        //session.merge(a1);
        Alien a1 = session.find(Alien.class,102);

        session.remove(a1);
        transaction.commit();
        System.out.println(a1);

        session.close();
        factory.close();
    }
}