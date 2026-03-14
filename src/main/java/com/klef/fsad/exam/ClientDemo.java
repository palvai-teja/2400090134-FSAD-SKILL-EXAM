package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo 
{
 public static void main(String[] args) 
 {
  SessionFactory sf = new Configuration().configure().addAnnotatedClass(Ticket.class).buildSessionFactory();
  Session session = sf.openSession();
  Transaction tx = session.beginTransaction();

  Ticket t = new Ticket();
  t.setName("Movie Ticket");
  t.setDate("2026-03-12");
  t.setStatus("Booked");
  session.save(t);

  Query q = session.createQuery("update Ticket set name=?1, status=?2 where id=?3");
  q.setParameter(1,"Bus Ticket");
  q.setParameter(2,"Confirmed");
  q.setParameter(3,1);
  q.executeUpdate();

  tx.commit();
  session.close();
  sf.close();
 }
}