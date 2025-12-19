package com.nt.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import com.nt.model.Employee;
import com.nt.service.IEmployeeService;

@Controller("controller")
public class EmployeeController {

	@Autowired
	private IEmployeeService  service;
	


	public List<Employee> showAllEmployeesByDesgs(String desg1,String desg2,String desg3)throws Exception
	{
		List<Employee> list=service.fetchAllEmployeesByDesgs(desg1, desg2, desg3);
		return list;
	}
	
	public void addEmployees(Integer empNo,String eName,String desg,Double salary,Integer deptNo)throws Exception
	{
		service.addEmployees(empNo, eName, desg, salary, deptNo);
	}
	
	
	public void deleteEmployeeFromDataBase(Integer empno)throws Exception
	{
		service.deleteEmployee(empno);
	}
	
	public void updateSalaryOfEmployee(Double newSalary,Integer empno)throws Exception
	{
		service.UpdateTheSalaryOfEmployee(newSalary, empno);
	}
}
