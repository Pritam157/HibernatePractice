package org.example;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class EmDemo {
    public static void main(String[] args) {
        SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
        Student student = new Student();
//        student.setId(7);
        student.setName("Ankit Tiwari");
        student.setCity("San Francisco");

        student.setCertificate(new Certificate("Andriod","2 Months"));

        Student student2 = new Student();
//        student2.setId(6);
        student2.setName("Ankit Tiwari");
        student2.setCity("San Francisco");

        student2.setCertificate(new Certificate("Hibernate","3 Months"));



        Session session = factory.openSession();
        Transaction transaction=session.beginTransaction();
        session.persist(student);
        session.persist(student2);
        transaction.commit();
        session.close();
        factory.close();
    }
}
