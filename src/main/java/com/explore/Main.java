package com.explore;

import java.sql.SQLException;
import java.util.List;

import com.explore.dao.EmployeeDao;
import com.explore.dao.EmployeeDaoImpl;
import com.explore.entity.Employee;

public class Main {

	public static void main(String[] args) throws SQLException {
		Employee emp = new Employee(10,850000,"Khanhiya","m");
		System.out.println(emp);
		EmployeeDao edao =  new EmployeeDaoImpl();
//		edao.saveEmp(emp);
//		edao.updateEmp(emp);
//		edao.deleteEmp(7);
//		edao.printAllEmp();
		
//		List<Employee> allEmp = edao.getAllEmp();
//		for(Employee e :allEmp) {
//			System.out.println(e);
//	}
		
//	edao.getEmpByName("Bakebihari");
		
//		edao.saveEmpByPs(emp);
		edao.insertBatch();
		
//		Show all data of the database through this String
//		edao.getEmpByName("abc ' or ' 1=1");
		System.out.println("hare Krishna");

	}

}
