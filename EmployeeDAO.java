package in.kce.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import in.kce.bean.Employee;
import in.kce.util.DBUtil;

public class EmployeeDAO {
	//Store Employee
	public boolean saveEmployee(Employee employee) {
		//
		Connection connection=DBUtil.getConnection();
		String query="insert into employee2 values(?,?,?)";
		try {
			PreparedStatement ps=connection.prepareStatement(query);
			ps.setInt(1, employee.getEmpId());
			ps.setString(2, employee.getEmpName());
			ps.setString(3, employee.getDesignation());
			int row=ps.executeUpdate();
			if(row>=1) {
				return true;
			}
				
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		return false;
		
				
		
	}
	//update Employee
	 public boolean updateEmployee(Employee employee) {
		Connection connection=DBUtil.getConnection();
	    String updatequery = "UPDATE employee2 SET empName = ? WHERE empId = ?";
	    try
	    {
	    PreparedStatement ps1=connection.prepareStatement(updatequery);
	    ps1.setString(1,employee.getEmpName());
	    ps1.setInt(2,employee.getEmpId());
	     int row=ps1.executeUpdate();
	     if(row>0) {
	    	 return true;
	     }
	    
	    }
      catch (SQLException e) {
			
			e.printStackTrace();
		}
	    return false;
		
		
		
	}
	//delete Employee
	 public boolean deleteEmployee(int empId) {
		Connection connection=DBUtil.getConnection();
		String delquery=" delete  from emplyee2 where empId=?";
		try {
			PreparedStatement ps2=connection.prepareStatement(delquery);
			ps2.setInt(1, empId);
			
		}
          catch (SQLException e) {
			
			e.printStackTrace();
		}
		
		return true;
		
	}
	//fetch one employee
	 public Employee getEmployee(int empId) {
	    Connection con =DBUtil.getConnection();
	    String fetchquery="select * from employee2 where empId=?";
	    try {
			PreparedStatement ps3=con.prepareStatement(fetchquery);
			 ps3.setInt(1, empId);
			 ResultSet rs=ps3.executeQuery();
			 if(rs.next()) {
				 Employee emp =new Employee ();
				 emp.setEmpId(rs.getInt(1));
				 emp.setEmpName(rs.getString(2));
				 emp.setDesignation(rs.getString(3));
				 return emp;
			 }
			 
			 
	    }
        catch (SQLException e) {
			
			e.printStackTrace();
		}
		return null;
	    
		
		
	}
	//fetch all employees
	 public ArrayList<Employee> getAllEmployees(){
		Connection con =DBUtil.getConnection();
		String all ="select * from employee2";
		ArrayList<Employee> arr=new ArrayList<Employee>(); 
		try {
			
			PreparedStatement ps3=con.prepareStatement(all);
			ResultSet rs=ps3.executeQuery();
			while(rs.next()) {
				Employee emp =new Employee();
				emp.setEmpId(rs.getInt(1));
				emp.setEmpName(rs.getString(2));
				emp.setDesignation(rs.getString(3));
				arr.add(emp);
				
				
			}
			
		}
		
		catch (SQLException e) {
			
			e.printStackTrace();
		}
		return arr;
		
	}
}
