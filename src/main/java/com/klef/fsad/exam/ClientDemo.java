package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.Date;

public class ClientDemo {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        // INSERT
        CustomerAccount acc = new CustomerAccount(
                "Sravani123",
                "New Customer",
                new Date(),
                "Active"
        );

        session.save(acc);
        System.out.println("Inserted ID: " + acc.getId());

        // UPDATE
        CustomerAccount obj = session.get(CustomerAccount.class, acc.getId());
        obj.setName("Sravani123");
        obj.setStatus("Inactive");

        session.update(obj);

        tx.commit();
        session.close();

        System.out.println("Update Successful!");
    }
}