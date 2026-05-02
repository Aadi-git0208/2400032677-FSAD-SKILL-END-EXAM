package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.boot.Metadata;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;

import java.util.Date;

public class ClientDemo {
    public static void main(String[] args) {

        StandardServiceRegistry ssr =
                new StandardServiceRegistryBuilder().configure("hibernate.cfg.xml").build();

        Metadata md = new MetadataSources(ssr).getMetadataBuilder().build();
        SessionFactory sf = md.getSessionFactoryBuilder().build();

        Session s = sf.openSession();
        Transaction t = s.beginTransaction();

        Product p = new Product("Laptop", "Gaming Laptop", new Date(), "Available");
        s.save(p);

        t.commit();
        s.close();

        System.out.println("Product Inserted Successfully!");

        Session s2 = sf.openSession();
        Transaction t2 = s2.beginTransaction();

        int id = 1; 

        Product prod = s2.get(Product.class, id);

        if (prod != null) {
            prod.setName("Updated Laptop");
            prod.setStatus("Out of Stock");

            System.out.println("Product Updated Successfully!");
        } else {
            System.out.println("Product Not Found!");
        }

        t2.commit();
        s2.close();

        sf.close();
    }
}