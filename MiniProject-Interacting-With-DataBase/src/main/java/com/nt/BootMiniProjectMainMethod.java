package com.nt;

import java.util.List;
import java.util.Scanner;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.nt.controller.EmployeeController;
import com.nt.model.Employee;

@SpringBootApplication(scanBasePackages = "com.nt")
public class BootMiniProjectMainMethod {
 public static void main(String[] args)  {
	 Scanner sc=new Scanner(System.in);
	ApplicationContext con=SpringApplication.run(BootMiniProjectMainMethod.class, args);
	EmployeeController employeeController = con.getBean(EmployeeController.class);
	Boolean ch=false;
	
	
	do 
	{
		System.out.println("====Menu====");
		System.out.println("1.show the employees by their deesignation");
		System.out.println("2.Add a new employee to Data base");
		System.out.println("3.Delete a row from Data base");
		System.out.println("4.Update salary");
		int choice=Integer.parseInt(sc.nextLine());
		
		
		switch(choice)
		{
		case 1:
			try {
				System.out.print("Enter the des1:");
				String desg1=sc.next().toUpperCase();
				System.out.print("Enter the des2:");
				String desg2=sc.next().toUpperCase();
				System.out.print("Enter the des3:");
				String desg3=sc.next().toUpperCase();
				
				List<Employee>list=employeeController.showAllEmployeesByDesgs(desg1,desg2,desg3);
				list.forEach(emp->System.out.println(emp));
			}
			catch(Exception e)
			{
				System.out.println("internal problem please try after some time");
			}
			break;
			
		case 2:
			try {
				
				System.out.print("Enter the EmpNo:");
				Integer empno=Integer.parseInt(sc.nextLine());
				System.out.print("Enter Employee Name:");
				String name=sc.nextLine();
				System.out.print("enter the Job:");
				String desg=sc.nextLine();
				System.out.print("enter salary:");
				Double salary=Double.parseDouble(sc.nextLine());
				System.out.print("Enter employee Department Number:");
				Integer deptno=Integer.parseInt(sc.nextLine());
				employeeController.addEmployees(empno, name, desg, salary, deptno);
			}
			catch(Exception e)
			{
				e.printStackTrace();
				System.out.println("Somenthing went Wrong please try again");
			}
			break;
		case 3:
			try {
				System.out.print("Enter the Empno:");
				Integer empno=Integer.parseInt(sc.nextLine());
				employeeController.deleteEmployeeFromDataBase(empno);
				
			}
			catch(Exception e)
			{
				System.out.println("Record not deleted please try again ");
			}
			break;
			
		case 4:
			try {
				System.out.print("enter the Updated salary");
				Double updatedSal=Double.parseDouble(sc.nextLine());
				System.out.print("enter the Empno:");
				Integer empno=Integer.parseInt(sc.nextLine());
				employeeController.updateSalaryOfEmployee(updatedSal, empno);
						
			}
			catch(Exception e)
			{
				e.printStackTrace();
				System.out.println("record not updated try again");
			}
			break;
			default:System.out.println("Enter the Valid option");
		}
		
		System.out.print("Do u Want to Continue  [y/n]");
		String wantToContinue=sc.nextLine();
		if(wantToContinue.equalsIgnoreCase("y"))
		{
			ch=true;
		}
		else
		{
			ch=false;
		}
		
	}while(ch);
	
	
	
}
}
