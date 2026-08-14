package application;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Scanner;

import entities.Department;
import entities.HourContract;
import entities.Worker;
import entities.enums.WorkerLevel;

public class Program {

	public static void main(String[] args) throws ParseException {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		SimpleDateFormat sdf = new SimpleDateFormat ("dd/MM/yyyy");
		
		System.out.print("Enter department's name:");
		String departmentsName = sc.nextLine();
		System.out.println("Enter worker data:");
		System.out.print("Name: ");
		String workerName = sc.nextLine();
		System.out.print("Level: ");
		String workerLevel = sc.nextLine();
		System.out.print("Base Salary: ");
		double baseSalary = sc.nextDouble();
		
		Worker worker1 = new Worker(workerName, WorkerLevel.valueOf(workerLevel), baseSalary, new Department(departmentsName));
		
		System.out.print("How many contracts to this worker?");
		int numContracts = sc.nextInt();
		sc.nextLine();
		
		for(int i=0; i<numContracts;i++) {
			System.out.print("Enter contract number "+ i + " data: ");
			System.out.print("Date (DD/MM/YYYY): ");
			Date contractDate= sdf.parse(sc.next());
			System.out.print("Value per hour: ");
			double valuePerHour = sc.nextDouble();
			System.out.print("Duration (hours): ");
			int duration = sc.nextInt();
			
			HourContract contract = new HourContract(contractDate, valuePerHour, duration);
			worker1.addContract(contract);			
		}
		
		System.out.println();
		System.out.print("Enter month and year to calculate income (DD/MM): ");
		String monthAndYear = sc.next();
		int month = Integer.parseInt(monthAndYear.substring(0, 2));
		int year = Integer.parseInt(monthAndYear.substring(3));
		
		
		System.out.println("Name : "+ worker1.getName());
		System.out.println("Department: "+ worker1.getDepartment().getName());
		System.out.println("Income for "+ monthAndYear +" : "+ String.format("%.2f",worker1.income(year, month)));
		
		sc.close();

	}

}
