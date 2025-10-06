package com.shivani.hibernate_mapping.one_to_one_controller;

import com.shivani.hibernate_mapping.one_to_one_dao.PersonAdharDao;


public class DeletePersonByIDController {
	public static void main(String[] args) {
		boolean b=new PersonAdharDao().deletePersonDao(1276);
	    String res=	b?"deleted":"given id not found";
	    System.out.println(res);
	
	}

}
