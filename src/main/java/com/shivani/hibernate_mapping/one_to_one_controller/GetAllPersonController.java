package com.shivani.hibernate_mapping.one_to_one_controller;

import java.util.List;

import com.shivani.hibernate_mapping.one_to_one_dao.PersonAdharDao;
import com.shivani.hibernate_mapping.one_to_one_entity.Adhar;
import com.shivani.hibernate_mapping.one_to_one_entity.Person;

public class GetAllPersonController {
	public static void main(String[] args) {
		
		List<Person> persons=new PersonAdharDao().getAllPersonDao();
		
		if(!persons.isEmpty()) {
			
			for (Person person : persons) {
				
				System.out.println(person);
				
				Adhar adhar=person.getAdhar();
				
				if(adhar!=null) {
					System.out.println("adhar no: "+adhar.getNumber());
				}
				else {
					System.out.println("does not have adhar");
				}
			}
		}
	}

}
