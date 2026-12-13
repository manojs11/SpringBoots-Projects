package Manoj;

import java.util.Scanner;



public class Engine {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		while (true) {
			System.out.println("Enter Crud operation");

			System.out.println("1) create \n2) read \n3) update \n4) delete \n5) check db connection \n6) Exit");
			int key = sc.nextInt();

			if (key == 5) {

				DbconnectionData con = new DbconnectionData();

				con.DbconnectionImpl();

			}

			else if (key == 6) {
				System.out.println("Thank you");
				break;
			}
			
			else {
				System.out.println("***********************************");
				System.out.println("Enter Valid key");
				System.out.println("***********************************");
			}

		}
	}
}
