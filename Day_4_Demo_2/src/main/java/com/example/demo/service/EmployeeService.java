package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.entity.Employee;

@Service
public class EmployeeService {

	private static List<Employee> list = new ArrayList<>();

	static {
		list.add(new Employee(1, "Shariq", 25000));
		list.add(new Employee(2, "Dev bhai", 25455));
		list.add(new Employee(3, "Deepak bhai", 250989));
	}
	
	public List<Employee> getEmployee() {
		return list;
	}
	
	public Employee addEmp(Employee emp){
		list.add(emp);
		return emp;
	}
}
