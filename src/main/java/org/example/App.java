package org.example;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Date;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );
         SessionFactory sessionFactory = new Configuration()
                        .configure("hibernate.cfg.xml")
                        .buildSessionFactory();

         Student student = new Student();
         student.setId(2);
         student.setName("xyz1");
         student.setCity("city1");

         Address address = new Address();
         address.setStreet("street2 ");
         address.setCity("city1");
         address.setOpen(true);
         address.setAddedDate(new Date());
         address.setX(1234.145);


//        System.out.println(student);
//        Session session = sessionFactory.getCurrentSession();

        Session session = sessionFactory.openSession();
        Transaction transaction= session.beginTransaction();
        session.persist(student);
        session.persist(address);
        session.getTransaction().commit();

        session.close();
        System.out.println("Done");
    }
}
