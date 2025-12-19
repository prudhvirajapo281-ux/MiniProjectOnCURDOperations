package com.nt.dao;

import java.util.List;

import com.nt.model.Employee;

public interface IEmployeeDao {

	public List<Employee>getemployeeByDesgs(String desg1,String desg2,String desg3)throws Exception;
	public void addEmployees(Integer empNo,String eName,String desg,Double salary,Integer deptNo)throws Exception;
	public void deleteEmployee(Integer Empno)throws Exception;
	public void UpdateTheSalaryOfEmployee(Double newSalary,Integer empno)throws Exception;
	}

