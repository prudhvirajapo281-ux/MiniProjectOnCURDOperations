package com.nt.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.dao.IEmployeeDao;
import com.nt.model.Employee;
//Business logic layer
@Service("empService")
public class ServiceImpl implements IEmployeeService {
	
	@Autowired
	private IEmployeeDao dao;

	@Override
	public List<Employee> fetchAllEmployeesByDesgs(String desg1, String desg2, String desg3) throws Exception {
	
		List<Employee>list=dao.getemployeeByDesgs(desg1, desg2, desg3);
		
		list.forEach(emp->{emp.getEname().toUpperCase();});
		return list;
	}

	@Override
	public void addEmployees(Integer empNo, String eName, String desg, Double salary, Integer deptNo) throws Exception {
		dao.addEmployees(empNo, eName, desg, salary, deptNo);
		
	}

	@Override
	public void deleteEmployee(Integer Empno) throws Exception {
		dao.deleteEmployee(Empno);
		
	}

	@Override
	public void UpdateTheSalaryOfEmployee(Double newSalary, Integer empno) throws Exception {
		dao.UpdateTheSalaryOfEmployee(newSalary, empno);
		
	}

}
