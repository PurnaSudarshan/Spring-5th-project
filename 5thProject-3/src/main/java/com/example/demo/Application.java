package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		  ApplicationContext  rs= SpringApplication.run(Application.class, args);
		  			Employee emp =  rs.getBean(Employee.class);
		  			emp.work();
		  			emp.details();
		  			
		  			Department dep = rs.getBean(Department.class); 
		  			dep.depm();
	}

}
