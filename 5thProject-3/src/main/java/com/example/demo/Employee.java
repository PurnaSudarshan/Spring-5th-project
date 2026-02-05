package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Employee {
		int empid;
		String empname;
		double empsalary;
		
		Department dep;
		
		public void work() {
			System.out.println("Employee is working");
		}
		
		public void details() {
			System.out.println("Employee id: "+ empid );
			System.out.println("Employee name: "+ empname);
			System.out.println("Employee salary: "+ empsalary);
			dep.depm();
		}

		@Autowired
		public Employee(@Value("${Employee.empid}") int empid,
				@Value("${Employee.empname}") String empname,
				@Value("${Employee.empsalary}") double empsalary,Department dep) {
			this.empid = empid;
			this.empname = empname;
			this.empsalary = empsalary;
			this.dep = dep;
		}
			
		
}
