package kaushal1.Lab3HibernateCRUD;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App {

    public static void main(String[] args) {

        SessionFactory factory = new Configuration()
                .configure()
                .addAnnotatedClass(Product.class)
                .buildSessionFactory();

        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        session.persist(new Product(1,"Pen","Stationery",10,50));
        session.persist(new Product(2,"Notebook","Stationery",50,30));

        tx.commit();
        session.close();
        factory.close();

        System.out.println("Data Inserted Successfully!");
    }
}
