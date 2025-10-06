package com.shivani.hibernate_mapping.one_to_one_controller;

import com.shivani.hibernate_mapping.one_to_one_dao.PersonAdharDao;
import com.shivani.hibernate_mapping.one_to_one_entity.Adhar;
import com.shivani.hibernate_mapping.one_to_one_entity.Person;

public class GetPersonAdharController {
	
	public static void main(String[] args) {
		
		Person person= new PersonAdharDao().getPersonAdharByPersonId(1246);
		
		if(person!=null) {
			System.out.println(person.getId());
			
			Adhar adhar=person.getAdhar();
			
			if(adhar!=null) {
				System.out.println(adhar.getNumber());
			}
			
			
		}
	}

}
