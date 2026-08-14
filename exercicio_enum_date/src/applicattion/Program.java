package applicattion;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Scanner;

import entities.Client;
import entities.Order;
import entities.OrderItem;
import entities.Product;
import entities.enums.OrderStatus;

public class Program {

	public static void main(String[] args) throws ParseException {

		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		
		System.out.println("Enter Client data:");
		System.out.print("Name: ");
		String nameClient = sc.nextLine();
		System.out.print("Email: ");
		String emailClient = sc.nextLine();
		System.out.print("Birth Date: (DD/MM/YYYY) ");
		String birth = sc.nextLine();
		Date birthDate = sdf.parse(birth);
		
		//Cadastro do cliente e criação obj Client
		Client client = new Client (nameClient, emailClient, birthDate);
		
		System.out.println("Enter order data: ");
		System.out.print("Status: ");
		String statusOrder = sc.nextLine();
		OrderStatus status = OrderStatus.valueOf(statusOrder);
		
		//Criação do pedido
		Order order = new Order(new Date(),status, client);
		
		System.out.print("How many items to this order? ");
		int num = sc.nextInt();
		sc.nextLine();
		for(int i=1; i<=num; i++) {
		System.out.println("Enter #" + i +" item data: ");
		
		System.out.print("Product name: ");
		String nameProduct = sc.nextLine();
		System.out.print("Product price: ");
		double priceProduct = sc.nextDouble();
		System.out.print("Quantity: ");
		int quantityProduct = sc.nextInt();
		sc.nextLine();
		
		//Cria Produtos e OrderItem
		Product product = new Product(nameProduct, priceProduct);
        OrderItem item = new OrderItem(quantityProduct, priceProduct, product);
        
        //Adiciona Item no OrderItem
        order.addItem(item);
        
		}
				
		System.out.println();
        System.out.println(order);	
		
		
		sc.close();

	}

}
