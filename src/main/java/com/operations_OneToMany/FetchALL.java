package com.operations_OneToMany;

import java.util.List;

import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.entities.OnetoOne.Employees;

public class FetchALL {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Configuration cfg = new Configuration();
		cfg.configure("hib.cfg.xml");
		
		SessionFactory sfs = cfg.buildSessionFactory();
		Session se = sfs.openSession();
		
		//fetching data using HQL
		Query<Employees> emps = se.createQuery("from Employees",Employees.class);
		List<Employees> list = emps.list();
		
		for(Employees e :list)
		{
			System.out.println(e.getId()+" "+e.getName()+" "+e.getAdrs().getAddress()+" "+e.getAdrs().getPhone());
		}
		se.close();
		sfs.close();
	}

}
