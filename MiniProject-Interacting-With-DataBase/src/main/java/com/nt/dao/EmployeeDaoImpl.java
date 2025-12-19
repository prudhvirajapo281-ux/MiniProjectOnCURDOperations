package com.nt.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.nt.model.Employee;

@Repository("employeeDao")
public class EmployeeDaoImpl implements IEmployeeDao {

    
	
	private static final String GET_EMPS_QUERY="SELECT EMPNO,ENAME,JOB,SAL,DEPTNO FROM EMP WHERE JOB IN (?,?,?)";
	private static final String ADD_EMPLOYEES_DATA="INSERT INTO EMP(EMPNO,ENAME,JOB,SAL,DEPTNO)VALUES(?,?,?,?,?)";
	private static final String DELETE_DATA="DELETE FROM EMP WHERE EMPNO=?";
	private static final String UPDATE_DATA="UPDATE EMP SET SAL=? WHERE EMPNO=?";
	@Autowired
	private DataSource ds;

   

	@Override
	public List<Employee> getemployeeByDesgs(String desg1, String desg2, String desg3) throws Exception {
		
		List<Employee> list=new ArrayList<>();
		
		try(Connection con=ds.getConnection();PreparedStatement ps=con.prepareStatement(GET_EMPS_QUERY);)
		{
			ps.setString(1, desg1);
			ps.setString(2, desg2);
			ps.setString(3, desg3);
			
			try(ResultSet rs=ps.executeQuery())
			{
				while(rs.next())
				{
					Employee emp=new Employee();
					emp.setEmpno(rs.getInt(1));
					emp.setEname(rs.getString(2));
					emp.setDesg(rs.getString(3));
					emp.setSalary(rs.getDouble(4));
					emp.setDeptno(rs.getInt(5));
					list.add(emp);					
				}
			}//try2
		}//try1
		catch(SQLException se)
		{
			se.printStackTrace();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
		return list;
	}

	@Override
	public void addEmployees(Integer empNo, String eName, String desg, Double salary, Integer deptNo) throws Exception {
		
		
		try(Connection con=ds.getConnection();PreparedStatement ps=con.prepareStatement(ADD_EMPLOYEES_DATA);)
		{
		   ps.setInt(1, empNo);
		   ps.setString(2, eName);
		   ps.setString(3, desg);
		   ps.setDouble(4, salary);
		   ps.setInt(5, deptNo);
		   int res=ps.executeUpdate();
		   if(res>0)
		   {
			  System.out.println("Record Inserted Successfully");
		   }
		   else
		   {
			   System.out.println("Record Not Inserted");
		   }
		   
		}
		
	}

	@Override
	public void deleteEmployee(Integer empno) throws Exception {
		try(Connection con=ds.getConnection();PreparedStatement ps=con.prepareStatement(DELETE_DATA);)
		{
			ps.setInt(1, empno);
			
			int res=ps.executeUpdate();
			if(res>0)
			   {
				  System.out.println("Record Deleted Successfully");
			   }
			   else
			   {
				   System.out.println("Record Not Deleted");
			   }
			
		}
		
	}

	@Override
	public void UpdateTheSalaryOfEmployee(Double newSalary, Integer empno) throws Exception {
		try(Connection con=ds.getConnection();PreparedStatement ps=con.prepareStatement(UPDATE_DATA);)
		{
			ps.setDouble(1, newSalary);
			ps.setInt(2, empno);
			int res=ps.executeUpdate();
		   
			
			if(res>0)
			   {
				  System.out.println("Record Updated Successfully");
			   }
			   else
			   {
				   System.out.println("Record Not Updated");
			   }
		}
		
	}

	
	
	
	

}
