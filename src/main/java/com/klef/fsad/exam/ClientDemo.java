package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class ClientDemo
{
    public static void main(String[] args)
    {
        Configuration cfg = new Configuration();
        cfg.configure();

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        CustomerAccount ca = new CustomerAccount();
        ca.setName("Valli");
        ca.setDescription("Customer Account");
        ca.setDate(new Date());
        ca.setStatus("Active");

        session.save(ca);

        System.out.println("Record Inserted");

        CustomerAccount c = session.get(CustomerAccount.class,1);
        c.setStatus("Inactive");

        session.update(c);

        System.out.println("Record Updated");

        tx.commit();

        session.close();
        sf.close();
    }
}