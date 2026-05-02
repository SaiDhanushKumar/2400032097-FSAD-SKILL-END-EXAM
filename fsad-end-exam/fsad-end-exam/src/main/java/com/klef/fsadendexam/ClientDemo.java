package com.klef.fsadendexam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo {

    public static void main(String[] args) {

        SessionFactory sf = new Configuration().configure().buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        Movie m = new Movie(2,"RRR","2022","Released");

        session.persist(m);

        tx.commit();

        Transaction tx1 = session.beginTransaction();

        Query<?> q = session.createQuery(
                "update Movie set name=?1,status=?2 where id=?3");

        q.setParameter(1, "Pushpa");
        q.setParameter(2, "Hit");
        q.setParameter(3, 1);

        q.executeUpdate();

        tx1.commit();

        session.close();
        sf.close();
    }
}