package com.jsp.customeraddcascade;

import java.beans.PersistenceDelegate;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import com.jsp.customeraddcascade.entity.Address;
import com.jsp.customeraddcascade.entity.Customer;

public class CustomerDriver {
	
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("jsp");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et=em.getTransaction();
		
		
		
		Address a1 = new Address(301,"MG rode","pune","Maharastra",4210);
		Address a2 = new Address(302,"MG rode","pune","gujrat",289);
		Address a3 = new Address(303,"MG rode","pune","karnataka",54897);
		Customer c1 = new Customer(01,"Neha","neha@gmail.com",7319,"301",a1);
		Customer c2 = new Customer(02,"amar","amar@gmail.com",7319,"301",a2);
		Customer c3 = new Customer(03,"gore","gore@gmail.com",7319,"301",a3);
		
//		et.begin();
//		em.persist(c1);
//		em.persist(c2);
//		em.persist(c3);
//		et.commit();
//		
		
//		et.begin();
//		Customer cu1 = em.find(Customer.class, 03);	
//		em.remove(cu1);
//		et.commit();
		
//		a2.setAddress("jugjmyihy");
		
	
		
		
		
		
}
}
