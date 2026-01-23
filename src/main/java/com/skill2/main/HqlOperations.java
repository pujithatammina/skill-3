package com.skill2.main;

import org.hibernate.Session;
import org.hibernate.query.Query;

import com.skill2.entity.Product;
import com.skill2.util.Hibernateutil;

import java.util.List;

public class HqlOperations {

    public static void main(String[] args) {

        Session session = Hibernateutil.getSessionFactory().openSession();

        System.out.println("HQL Operations Started");
        session.createQuery(
        	    "FROM Product p WHERE p.name LIKE 'M%'", Product.class)
        	    .list().forEach(p -> System.out.println(p.getName()));

        session.close();
        Hibernateutil.shutdown();
    }
}