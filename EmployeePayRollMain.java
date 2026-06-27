package com.bridge;

public class EmployeePayRollMain {

	public static void main(String[] args) 
	{
		System.out.println("Welcome to Employee Payroll Service");

        EmployeePayRollService payRollService = new EmployeePayRollService();
        payRollService.readEmployeeData();
        payRollService.readEmployeeData();
        System.out.println("Employee Data From Console:");
        payRollService.writeEmployeeData();
        EmployeePayRollFileIoService fileService =new EmployeePayRollFileIoService();
        fileService.writeData(payRollService.employeeList);

        System.out.println("Employee Data From File:");
        fileService.readData();

        int count = fileService.countEntries();
        System.out.println("Number of Entries: " + count);
	}

}
