package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo 
{
	public static void main(String[] args) 
	{
		SessionFactory sf = new Configuration().configure().buildSessionFactory();
		Session session = sf.openSession();
		Transaction tx = session.beginTransaction();

		
		Ticket t = new Ticket();
		t.id=32284;
		t.name="Concert";
		t.date="10-03-2026";
		t.status="Booked";
		
		session.save(t);

		// HQL Update using positional parameters
		String hql = "update Ticket set name=?0, status=?1 where id=?2";

		Query q = session.createQuery(hql);
		q.setParameter(0,"Bus Ticket");
		q.setParameter(1,"Confirmed");
		q.setParameter(2,1);

		q.executeUpdate();

		tx.commit();

		session.close();
		sf.close();

		System.out.println("Record Inserted and Updated Successfully");
	}
}