package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.Date;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        Configuration cfg = new Configuration();
        cfg.configure();
        cfg.addAnnotatedClass(Movie.class);

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx1 = session.beginTransaction();

        Movie m = new Movie();
        m.setName("Conjuring1");
        m.setDate(new Date());
        m.setStatus("Hit");
        m.setLanguage("English");
        m.setRating(9.0);

        session.persist(m);

        tx1.commit();
        System.out.println("Inserted Successfully");

        Transaction tx2 = session.beginTransaction();

        String hql = "update Movie set name=?1, status=?2 where id=?3";
        Query<?> query = session.createQuery(hql);

        query.setParameter(1, "RRR Updated");
        query.setParameter(2, "Blockbuster");
        query.setParameter(3, 1); 

        int result = query.executeUpdate();

        tx2.commit();
        System.out.println("Rows Updated: " + result);

        session.close();
        sf.close();
    }
}