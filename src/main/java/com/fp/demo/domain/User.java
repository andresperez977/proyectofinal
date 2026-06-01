package com.fp.demo.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
//annotation @Entity associates a class with a table in the database
@Entity
//@Data annotation indicates lombok library tht generates getters and setters for this class
@Data
@Table(name = "users")
public class User {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
	//field 
	private Long id;
	private String name;
	private String password;
	private double balance;
	private String email;
	private int phone;
	private String age;
	private String gender;
	private String city;
	
	

	public User(long id2) {
		// TODO Auto-generated constructor stub
	}



	public User() {
		// TODO Auto-generated constructor stub
	}


}
