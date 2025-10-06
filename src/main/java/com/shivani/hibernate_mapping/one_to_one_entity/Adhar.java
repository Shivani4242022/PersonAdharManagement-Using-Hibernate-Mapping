package com.shivani.hibernate_mapping.one_to_one_entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Adhar {
	@Id
	private long number;
	private String address;
	private String fathername;
	private LocalDate dob;
	

}
