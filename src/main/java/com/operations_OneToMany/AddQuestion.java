package com.operations_OneToMany;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import com.entities.OnetoMany.Answer;
import com.entities.OnetoMany.Questions;


public class AddQuestion {
	public static void main(String[] args) {
		
		//configuration
		Configuration cfg = new Configuration();
		cfg.configure("hib.cfg.xml");
		SessionFactory sfs = cfg.buildSessionFactory();
		Session s = sfs.openSession();
		Transaction tan =s.beginTransaction();
		
		List<Answer> anslist = new ArrayList<Answer>();
		
		Answer ans1=new Answer();
		ans1.setAns("is platform indepent lang");
		ans1.setPname("sri");
		
		Answer ans2 = new Answer();
		ans2.setAns("is strit OOp language");
		ans2.setPname("ram");
		
		anslist.add(ans1);
		anslist.add(ans2);
		
		Questions q1 =new Questions();
		q1.setQestion("what is java");
		q1.setAns(anslist);
	
		//just a return type of session.save() so u can ignore the serializable
		Serializable sz =s.save(q1);
		System.out.println("primary key identifier"+ sz );
		Serializable sz1 =s.save(ans1);
		Serializable sz2 =s.save(ans2);
		
		
		tan.commit();
		s.close();
		sfs.close();
		
		System.out.println("question and answer added added");
		
		
		
	}
}
