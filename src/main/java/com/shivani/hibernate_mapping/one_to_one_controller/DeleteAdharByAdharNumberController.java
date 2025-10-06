package com.shivani.hibernate_mapping.one_to_one_controller;


import com.shivani.hibernate_mapping.one_to_one_dao.PersonAdharDao;

public class DeleteAdharByAdharNumberController {
	
	public static void main(String[] args) {
		
	boolean b=new PersonAdharDao().deleteAdharByAdharNumberDao(9864857867527l);
	String s=b?"deleted":"not deleted";
	System.out.println(s);
		
	}

}
