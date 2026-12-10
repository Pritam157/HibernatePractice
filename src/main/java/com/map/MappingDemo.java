package com.map;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class MappingDemo {
    public static void main(String[] args) {
        SessionFactory factory=new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
        Answer answer=new Answer();
        answer.setAnswerId(344);
        answer.setAnswer("Java is programming language");
        Quations q=new Quations();
        q.setQuationId(323);
        q.setString("What is Java");
        q.setAnswer(answer);
        answer.setQuations(q);

        Quations q1=new Quations();
        Answer answer1=new Answer();
        answer1.setAnswerId(345);
        answer1.setAnswer("API is Application Protocol Interface");
        q1.setQuationId(324);
        q1.setString("What is API");
        q1.setAnswer(answer1);
        answer.setQuations(q1);




        Session session=factory.openSession();
        Transaction transaction=session.beginTransaction();
        session.persist(answer);
        session.persist(answer1);
        session.persist(q);
        session.persist(q1);
        transaction.commit();
        factory.close();

    }
}
