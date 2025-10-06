package com.shivani.hibernate_mapping.one_to_one_entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Person {
	
	@Id
	private int id;
	private String name;
	private String email;
	
	@OneToOne(cascade= { CascadeType.PERSIST,CascadeType.REMOVE})
	@JoinColumn(name="number")
	private Adhar adhar;

	@Override
	public String toString() {
		return "Person [id=" + id + ", name=" + name + ", email=" + email + "]";
	}
	

}
