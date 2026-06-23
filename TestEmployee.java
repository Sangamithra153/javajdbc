package in.kce.main;
import in.kce.bean.*;

import java.util.ArrayList;
import java.util.Scanner;

import in.kce.service.EmployeeService;

public class TestEmployee {
public static void main(String[] args) {
	//switch for menu
	System.out.println("Employee Management"
			+ "1. Store Employee"
			+ "2. Update Employee"
			+ "3. Fetch one Employee"
			+ "4. Fetch All Employee"
			+ "5. Delete Employee");
	System.out.println("enter option:");
	int option=new Scanner(System.in).nextInt();
	switch (option) {
	case 1: {
		//Get 3 inputs
		EmployeeService employeeService=new EmployeeService();
		System.out.println("enter id:");
		int empId=new Scanner(System.in).nextInt();
		System.out.println("enter name:");
		String empName=new Scanner(System.in).nextLine();
		System.out.println("enter desgntion:");
		String Desig=new Scanner(System.in).nextLine();
		boolean result=employeeService.saveEmployee( empId, empName,Desig);
		if(result) {
			System.out.println("saved");
		}
		else {
			System.out.println(" not saved");
		}
		
	break;
		
	}
	
      case 2:{  
    	  
    	  EmployeeService employeeService=new EmployeeService(); 
    	  System.out.println("enter id:");
    	  int empId=new Scanner(System.in).nextInt();
    	  System.out.println("enter name:");
  		  String empName=new Scanner(System.in).nextLine();
  		System.out.println("enter desgntion:");
  		  String Desig=new Scanner(System.in).nextLine();
    	  boolean result=employeeService.updateEmployee(empId, empName,Desig);
    	  if(result) {
  			System.out.println("updated");
  		}
  		else {
  			System.out.println(" not updated");
  		}
    	  
		break;
	}
       case 3:{   
     	  
     	  EmployeeService employeeService=new EmployeeService(); 
     	 System.out.println("enter id:");
     	  int empId=new Scanner(System.in).nextInt();
     	  
     	  Employee result=employeeService.getEmployee( empId);
     	   if(result!=null) {
     		   System.out.println(result.getEmpId());
     		  System.out.println(result.getEmpName());
     		 System.out.println(result.getDesignation());
     	   }
     	  break;
 		 }
       case 4 :{  
      	  
      	  EmployeeService employeeService=new EmployeeService();  
   
      	  
      	   ArrayList <Employee> result=employeeService.getAllEmployees();
      	  
      		   for(Employee em:result) {
      		   System.out.println(em.getEmpId());
      		  System.out.println(em.getEmpName());
      		 System.out.println(em.getDesignation());
      	   }
      		 
       }

       case 5:{  
    	  
    	  EmployeeService employeeService=new EmployeeService();
    	  int empId=new Scanner(System.in).nextInt();
    	  boolean result=employeeService.deleteEmployee(empId);
    	  if(result) {
    			System.out.println("deleted");
    		}
    		else {
    			System.out.println(" not deleted");
    		}
      	  
    	  break; 
		
	}
	default:
		throw new IllegalArgumentException("Unexpected value: " + option);
	}
	
}
}
