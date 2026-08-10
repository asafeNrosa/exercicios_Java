package application;

import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;

import entities.Employee;
import entities.OutsourcedEmployee;

import java.util.List;

public class Program {
	public static void main (String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		List <Employee> employees = new ArrayList<>();
		
		System.out.println("Employee registration.");
		System.out.print("Enter the number of employees: ");
		int n = sc.nextInt();
		
		for(int i=1; i<=n; i++) {
			System.out.println("Employee #" + i + ":");
			System.out.println("Outsourced? (y/n)");
			char isOutsourced = sc.next().charAt(0);
			sc.nextLine(); 
			System.out.print("Name: ");
			String name = sc.nextLine();
			System.out.print("Hours worked: ");
			Integer hours = sc.nextInt();
			System.out.print("Value per hour: ");
			Double valuePerHour = sc.nextDouble();
			
			if(isOutsourced == 'y') {
				System.out.print("Additional charge: ");
				Double additionalCharge = sc.nextDouble();
				Employee emp = new OutsourcedEmployee(name, hours, valuePerHour, additionalCharge);
				employees.add(emp);
			} else {
				Employee emp = new Employee(name, hours, valuePerHour);
				employees.add(emp);
			
			}
				
		}
		System.out.println();
		System.out.println("PAYMENTS:");
		for(Employee emp : employees) {
			System.out.println(emp.getName() + " - $ " + String.format("%.2f", emp.payment()));
		}
		
		sc.close();

	}
}
