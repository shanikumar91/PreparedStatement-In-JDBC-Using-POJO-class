package com.explore.entity;

public class Employee {
	private int id, salary;
	private String name, gender;
	
	public Employee() {
		super();
	}
	public Employee(int id, int salary, String name, String gender) {
		this.id=id;
		this.salary= salary;
		this.name = name;
		this.gender = gender;
	}
	public void setId(int id) {
		this.id = id;
	}
	public int getId() {
		return id;
	}
	public void setSalary(int salary) {
		this.salary = salary;
	}
	public int getSalary() {
		return salary;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getName() {
		return name;
	}
	public void setGender(String gender) {
		this.gender=gender;
	}
	public String getGender() {
		return gender;
	}
	@Override
	public String toString() {
		return "Employee[name="+name+", gender="+gender+",id="+id+",salary="+salary+"]";
	}

}
