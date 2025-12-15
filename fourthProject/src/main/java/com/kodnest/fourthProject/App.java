package com.kodnest.fourthProject;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App {
    public static void main(String[] args) {
    	Configuration configuration = new Configuration();
        configuration.configure("hibernate.cfg.xml");
   	   
   	   
        SessionFactory factory = configuration.buildSessionFactory();
       
        Session session = factory.openSession();
        
        Transaction transaction = session.beginTransaction();
        
        Student obj = session.get(Student.class, 1);
        
        if(obj!=null) {
        	Scanner sc = new Scanner(System.in);
        	System.out.println("Enter new name and marks");
        	String name = sc.next();
        	int marks = sc.nextInt();
        	
        	obj.setName(name);
        	obj.setMarks(marks);
        	session.persist(obj);
        	System.out.println("Updated sucessfull");
        } else {
        	System.out.println("Student doesnot exists");
        }
        
        transaction.commit();
        session.close();
        factory.close();
    }
}
