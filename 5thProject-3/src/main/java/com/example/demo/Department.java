package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Department {
	
	int depid;
	String depname;
	
	public void depm() {
		System.out.println("department id: "+ depid);
		System.out.println("department name: " + depname);
	}
	
	@Autowired
	public Department(@Value("${depid}")  int depid,@Value("${depname}") String depname) {
		super();
		this.depid = depid;
		this.depname = depname;		
	}
	
}
