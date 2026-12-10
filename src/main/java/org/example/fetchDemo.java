package org.example;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class fetchDemo {
    public static void main(String[] args) throws Exception {
        SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
        Session session = factory.openSession();
        Student student = session.find(Student.class, 1);
        Address address =session.getReference(Address.class,1);
        Address address1 =session.getReference(Address.class,1);

        if (student != null) {
            System.out.println(student);
        }
        System.out.println(address);
        session.close();
        factory.close();
    }
}
