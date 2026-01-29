package com.kodnest.update.mappingproject;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        Scanner scan = new Scanner(System.in);
        /*System.out.println("Enter the street no, street name, city, state, country, pincode:");
        Address address = new Address(scan.nextInt(), scan.next(), scan.next(), scan.next(), scan.next(), scan.nextInt());
        
        System.out.println("Enter the name, marks and age: ");
        Student student = new Student(scan.next(), scan.nextInt(), scan.nextInt(), address);
        */
        // Hibernate Steps
        SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
        Session session = factory.openSession();
        Transaction transaction = session.beginTransaction();
        // To enter the data session.persist(student)
        //session.persist(student);
        //To get the data store the session.get() in an object of the class and print the object
        Student stu = session.get(Student.class, 1);
        System.out.println(stu);
        transaction.commit();
        session.close();
        factory.close();
        scan.close();
    }
}
