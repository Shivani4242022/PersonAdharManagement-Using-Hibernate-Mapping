package com.shivani.hibernate_mapping.one_to_one_dao;

import java.util.List;

import com.shivani.hibernate_mapping.one_to_one_entity.Adhar;
import com.shivani.hibernate_mapping.one_to_one_entity.Person;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class PersonAdharDao {
	EntityManager em=Persistence.createEntityManagerFactory("hibernate-jpa").createEntityManager();
	EntityTransaction et=em.getTransaction();
	
	public Person savePersonAdharDao(Person person, Adhar adhar) {
		
		 try {
			 
			 et.begin();
			// em.persist(adhar);
			// person.setAdhar(adhar);
			 em.persist(person);
			 et.commit();
			 return person;
			
			
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
		
	}
	
	
	public Person getPersonAdharByPersonId(int personId) {
		return em.find(Person.class, personId);
	}
	
	
	public boolean deleteAdharByAdharNumberDao(long adharNumber) {
		
     Adhar adhar=em.find(Adhar.class, adharNumber);
		if(adhar!=null) {
			
			String selectpersonquery="select * from person where number=?1";
			
			Query query=em.createNativeQuery(selectpersonquery, Person.class);
			
			query.setParameter(1, adhar.getNumber());
			Person person= (Person )query.getSingleResult();
			
			person.setAdhar(null);
			
			et.begin();
			em.merge(person);
			em.remove(adhar);
			et.commit();
			return true;
		}
		else {
			return false;
		}
	}
	
	public List<Person> getAllPersonDao(){
		return em.createQuery("From Person").getResultList();
	}
	
	public boolean deletePersonDao(int id) {
		
		Person person=em.find(Person.class, id);  
		
		if(person!=null) {
			et.begin();
		    em.remove(person);
		    et.commit();
		return true;
		}
		else {
		  	return false;
		}
	}

}
