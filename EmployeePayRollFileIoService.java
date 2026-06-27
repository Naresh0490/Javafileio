package com.bridge;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class EmployeePayRollFileIoService 
{
	String fileName="payroll.txt";
	public void writeData(ArrayList<EmployeePayRollData> employeeList)
	{
		try
		{
			BufferedWriter writer = new BufferedWriter(new FileWriter(fileName));
			for(EmployeePayRollData employee:employeeList)
			{
				writer.write(employee.toString());
				writer.newLine();
			}
			writer.close();
		}
		catch(IOException e)
		{
			e.printStackTrace();
		}
		
	}
	public void readData()
	{
		try
		{
			BufferedReader reader = new BufferedReader(new FileReader(fileName));
			String line;
			while((line=reader.readLine())!=null)
			{
				System.out.println(line);
			}
			reader.close();
		}
		catch(IOException e)
		{
			e.printStackTrace();
		}
	}
	public int countEntries()
	{
		int count=0;
		try
		{
			BufferedReader reader = new BufferedReader(new FileReader(fileName));
			while(reader.readLine()!=null)
			{
				count++;
			}
			reader.close();
		}
		catch(IOException e)
		{
			e.printStackTrace();
		}
		return count;
	}
}
