package com.bridge;

import java.util.ArrayList;
import java.util.Scanner;

public class EmployeePayRollService 
{
	ArrayList<EmployeePayRollData> employeeList =new ArrayList<>();
	public void readEmployeeData()
	{
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter Emoloyee Id");
		int id=scanner.nextInt();
		scanner.nextLine();
		System.out.println("Enter Employee Name");
		String name=scanner.nextLine();
		System.out.println("Enter Employee salary");
		double salary=scanner.nextDouble();
		EmployeePayRollData employee = new EmployeePayRollData(id, name, salary);
		employeeList.add(employee);
	}
	public void writeEmployeeData()
	{
		for(EmployeePayRollData employee:employeeList)
		{
			System.out.println(employee);
		}
	
	}
	public int countEntries()
	{
		return employeeList.size();
	}
}
