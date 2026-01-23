package com.skill2.main;

import org.hibernate.Session;
import org.hibernate.Transaction;
import com.skill2.entity.Product;
import com.skill2.util.Hibernateutil;

public class InsertProduct {

    public static void main(String[] args) {

        Session session = Hibernateutil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Product p1 = new Product("Laptop", "Dell Laptop", 55000, 10);
        Product p2 = new Product("Keyboard", "Mechanical", 2500, 20);

        session.save(p1);
        session.save(p2);

        tx.commit();
        session.close();

        System.out.println("Products inserted successfully");
    }
}