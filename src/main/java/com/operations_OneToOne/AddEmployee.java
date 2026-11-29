package com.operations_OneToOne;

import java.io.Serializable;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.entities.OnetoOne.Address;
import com.entities.OnetoOne.Employees;

public class AddEmployee {
	public static void main(String[] args) {
		
		//configuration
		Configuration cfg = new Configuration();
		cfg.configure("hib.cfg.xml");
		SessionFactory sfs = cfg.buildSessionFactory();
		Session s = sfs.openSession();
		Transaction tan =s.beginTransaction();
		Employees emp =new Employees();
		Address adrs = new Address();
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter emp name: ");
		emp.setName(sc.next());
		
		System.out.println("Enter Address");
		adrs.setAddress(sc.next());
		
		System.out.println("Enter phone number");
		adrs.setPhone(8870024758L);
		
		emp.setAdrs(adrs);
		
		Serializable sz =s.save(emp);
		Serializable sz1 =s.save(adrs);
		
		tan.commit();
		s.close();
		sfs.close();
		
		System.out.println("Employee added");
		
		
		
	}
}
