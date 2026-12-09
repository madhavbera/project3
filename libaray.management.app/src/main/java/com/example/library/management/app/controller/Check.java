package com.example.library.management.app.controller;

import org.springframework.stereotype.Component;

import com.example.library.management.app.entities.Student;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

@Component
public class Check {
	@PersistenceContext
	EntityManager entityManager;
	
	@Transactional
	public void insertdata()
	{
		Student st =new Student();
		st.setId(101);
		st.setName("Rahul");
		st.setAddress("mango123");
		entityManager.persist(st);
		
	}

}
