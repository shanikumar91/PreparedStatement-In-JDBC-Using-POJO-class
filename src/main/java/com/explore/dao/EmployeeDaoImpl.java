package com.explore.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

import com.explore.entity.Employee;
import com.mysql.jdbc.Driver;

public class EmployeeDaoImpl implements EmployeeDao{

	private static final String INSERT_QUERY = "insert into employee values(%d, '%s', '%s', %d)";
	private static final String UPDATE_QUERY = "update employee set name='%s', gender='%s', salary=%d where id=%d";
	private static final String DELETE_QUERY = "delete from employee where id =%d";
	private static final String SELECT_QUERY = "select * from employee";
	private static final String SELECT_EMP_BY_NAME_QUERY = "select * from employee where name='%s'";
	private static final String INSERT_QUERY_BY_PS = "insert into employee values(?,?,?,?)";
	private static Connection con = null;
	
	static {
		try {
//			First Way Connection Creation
			con=DriverManager.getConnection("jdbc:mysql://localhost:3306/testdb","root", "root");
			
//			Second Way Connection Creattion
//			Driver d = new Driver();
//			Properties prop = new Properties();
//			prop.put("user","root");
//			prop.put("password","root");
//			con=d.connect("jdbc:mysql://localhost:3306/testdb", prop);
			
			}catch(SQLException e) {
			e.printStackTrace();
		}
	}
	
	@Override
	public void saveEmp(Employee e) throws SQLException {
		Statement stmt = con.createStatement();
//		stmt.executeUpdate("insert into employee values("+e.getId()+",'"+e.getName()+"','"+e.getGender()+"',"+e.getSalary()+")");
		stmt.executeUpdate(String.format(INSERT_QUERY, e.getId(), e.getName(),e.getGender(), e.getSalary()));
		stmt.close();
		System.out.println("Save Employee");
	}

	@Override
	public void updateEmp(Employee e) {
		try(Statement stmt = con.createStatement();){
			stmt.executeUpdate(String.format(UPDATE_QUERY, e.getName(), e.getGender(), e.getSalary(), e.getId()));
			System.out.println("Update Successfully");
		}catch(SQLException ex) {
			ex.printStackTrace();
		}
	}

	@Override
	public void deleteEmp(int id) {
		try(Statement stmt = con.createStatement();){
			stmt.executeUpdate(String.format(DELETE_QUERY, id));
			System.out.println("Delete Successfully");
		}
		catch(SQLException ex) {
			ex.printStackTrace();
		}
		
		
	}

	@Override
	public void printAllEmp() {
		try(Statement stmt = con.createStatement();){
			ResultSet rs = stmt.executeQuery(SELECT_QUERY);
			while(rs.next()) {
				System.out.println("id= "+rs.getInt(1)+" \t Name=  "+rs.getString(2)+"\t Gender  "+rs.getString(3)+"\t Salary  "+rs.getInt(4));
			}
			
		}catch(SQLException ex) {
			ex.printStackTrace();
		}
		
		
	}

	@Override
	public List<Employee> getAllEmp() {
		List<Employee> list = new ArrayList<Employee>();
		try(Statement stmt = con.createStatement();){
			ResultSet rs = stmt.executeQuery(SELECT_QUERY);
			while(rs.next()) {
				Employee emp = new Employee();
				emp.setId(rs.getInt("id"));
				emp.setName(rs.getString("name"));
				emp.setGender(rs.getString("gender"));
				emp.setSalary(rs.getInt("salary"));
				list.add(emp);
			}
		}
		catch(SQLException ex) {
			ex.printStackTrace();
		}
		return list;
	}

	@Override
	public void getEmpByName(String name) {
		try(Statement stmt = con.createStatement();){
			ResultSet rs = stmt.executeQuery(String.format(SELECT_EMP_BY_NAME_QUERY,name));
			while(rs.next()) {
				System.out.println(rs.getInt(1)+" , "+rs.getString(2)+" , "+rs.getString(3)+" , "+rs.getInt(4));
			}
			
		}
		catch(SQLException ex) {
			ex.printStackTrace();
		}
		
	}

	@Override
	public void saveEmpByPs(Employee e) {
		try(PreparedStatement pstmt = con.prepareStatement(INSERT_QUERY_BY_PS);){
			pstmt.setInt(1, e.getId());
			pstmt.setString(2, e.getName());
			pstmt.setString(3,e.getGender());
			pstmt.setInt(4, e.getSalary());
			
			pstmt.executeUpdate();
			System.out.println("Insert Successfully through the PreparedStatement");
			
		}
		catch(SQLException ex) {
			ex.printStackTrace();
		}
	}

	@Override
	public void insertBatch() throws SQLException {
		con.setAutoCommit(false);
		PreparedStatement pstmt = con.prepareStatement(INSERT_QUERY_BY_PS);
		for(int i=0;i<=100;i++) {
		pstmt.setInt(1, 125+i);
		pstmt.setString(2, "Guest"+i);
		pstmt.setString(3,"m");
		pstmt.setInt(4, 125000);
		pstmt.addBatch();
		
		if(i%100==0) {
			pstmt.executeBatch();
			con.commit();
		}
		}
		System.out.println("Insert Batch Successfully");
	}

}
