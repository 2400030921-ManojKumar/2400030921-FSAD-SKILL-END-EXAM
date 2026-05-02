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
        Configuration cfg = new Configuration().configure();
        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();
        Transaction tx = session.beginTransaction();
        CustomerAccount c = new CustomerAccount();
        c.setName("Manoj");
        c.setDescription("Customer Account");
        c.setDate(new Date());
        c.setStatus("Active");
        session.save(c);
        tx.commit();
        System.out.println("Inserted Successfully");
        Transaction tx2 = session.beginTransaction();
        CustomerAccount c1 = session.get(CustomerAccount.class, c.getId());
        if(c1 != null)
        {
            c1.setName("Manoj Updated");
            c1.setStatus("Inactive");
            session.update(c1);
            tx2.commit();
            System.out.println("Updated Successfully");
        }
        else
        {
            System.out.println("Record Not Found");
        }
        session.close();
        sf.close();
    }
}