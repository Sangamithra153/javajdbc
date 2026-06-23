package in.kce.service;

import java.util.ArrayList;

import in.kce.bean.Employee;
import in.kce.dao.EmployeeDAO;

public class EmployeeService {
	EmployeeDAO empdao;	
	public boolean saveEmployee(int empId,String empName,String desig) {
		Employee emp=new Employee();
		emp.setEmpId(empId);
		emp.setEmpName(empName);
		emp.setDesignation(desig);
		boolean result=new EmployeeDAO().saveEmployee(emp);
		return result;
	}
	
	
	public boolean updateEmployee( int empId,String empName,String desig ) {
		
		Employee emp1=new Employee();
		emp1.setEmpId(empId);
		emp1.setEmpName(empName);
		emp1.setDesignation(desig);
		boolean  result =new EmployeeDAO().updateEmployee(emp1);
		return result;
	
		
	}
	  
	public boolean deleteEmployee( int empId) {
		Employee emp=new Employee();
		emp.setEmpId(empId);
		boolean result=new EmployeeDAO().deleteEmployee( empId);
		return result;
		
		
	}
	 public Employee getEmployee(int empId) {
		Employee emp=new Employee();
		emp.setEmpId(empId);
	    Employee result=new EmployeeDAO().getEmployee(empId);
	    return result;
	    	
	}
	 public  ArrayList<Employee> getAllEmployees() {
			
			ArrayList<Employee> result = new EmployeeDAO().getAllEmployees();			
			
		 return result;
		 
	 }
	 
	 
	 
	 
}
