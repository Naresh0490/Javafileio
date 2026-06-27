package com.bridge;

public class EmployeePayRollData 
{
	private int id;
	private String name;
	private double salary;
	public EmployeePayRollData(int id,String name,double salary)
	{
		this.id=id;
		this.name=name;
		this.salary=salary;
	}
	public int getId()
	{
		return id;
	}
	public String getName()
	{
		return name;
	}
	public double getSalary()
	{
		return salary;
	}
	public String toString()
	{
		return "Id: "+id+" Name: "+name+" Salary: "+salary;
	}
}
