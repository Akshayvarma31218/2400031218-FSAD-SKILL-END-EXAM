package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Date;
import java.util.Scanner;

public class ClientDemo
{
    public static void main(String[] args)
    {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        cfg.addAnnotatedClass(Vehicle.class);

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();
        Transaction tx = null;

        Scanner sc = new Scanner(System.in);

        try
        {
            tx = session.beginTransaction();

            System.out.println("1. Insert Vehicle");
            System.out.println("2. Update Vehicle");
            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            if(choice == 1)
            {
                Vehicle v = new Vehicle();

                System.out.print("Enter Vehicle Name: ");
                v.setName(sc.nextLine());

                System.out.print("Enter Description: ");
                v.setDescription(sc.nextLine());

                v.setDate(new Date());

                System.out.print("Enter Status: ");
                v.setStatus(sc.nextLine());

                session.save(v);
                System.out.println("Vehicle Inserted Successfully...");
            }
            else if(choice == 2)
            {
                System.out.print("Enter Vehicle ID: ");
                int id = sc.nextInt();
                sc.nextLine();

                Vehicle v = session.get(Vehicle.class, id);

                if(v != null)
                {
                    System.out.print("Enter New Name: ");
                    v.setName(sc.nextLine());

                    System.out.print("Enter New Status: ");
                    v.setStatus(sc.nextLine());

                    session.update(v);
                    System.out.println("Vehicle Updated Successfully...");
                }
                else
                {
                    System.out.println("Vehicle Not Found...");
                }
            }
            else
            {
                System.out.println("Invalid Choice...");
            }

            tx.commit();
        }
        catch (Exception e)
        {
            if(tx != null) tx.rollback();
            e.printStackTrace();
        }
        finally
        {
            session.close();
            sf.close();
            sc.close();
        }
    }
}
