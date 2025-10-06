package com.shivani.hibernate_mapping.one_to_one_controller;

import java.time.LocalDate;

import com.shivani.hibernate_mapping.one_to_one_dao.PersonAdharDao;
import com.shivani.hibernate_mapping.one_to_one_entity.Adhar;
import com.shivani.hibernate_mapping.one_to_one_entity.Person;

public class InsertPersonAdharController {
	
	public static void main(String[] args) {
		
		PersonAdharDao adharDao= new PersonAdharDao();
		
		Adhar adhar=new Adhar(988798766752l, "Noida sector 16","Mohan" ,LocalDate.parse("1998-09-05"));
		Person person= new Person(1276,"Anuj", "anuj@gmail.com", adhar);
		
		adharDao.savePersonAdharDao(person, adhar);
		
	}
	
	
	

}
