package javaProject101;

import java.util.Scanner;

public class Engin {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		while (true) {
			System.out.println("Enter Crud operation");

			System.out.println("1) create \n2) read \n3) update \n4) delete \n5) check db connection \n6) Exit");
			int key = sc.nextInt();

			if (key == 5) {

				DbConnectionData con = new DbConnectionData();

				con.dbConnectionImpl();

			}

			else if (key == 1) {
				System.out.println("Enter id");
				int id = sc.nextInt();
				System.out.println("Enter name");
				String name = sc.next();

				String query = "insert into employee(id,name)values(?,?)";

				SaveUser user = new SaveUser();

				user.userSave(id, name, query);
			}
			else if(key==2) {
				getuser get = new getuser();
                get.getuser();
			}
			else if(key==3) {
				 	System.out.print("Enter id: ");
	                int updateId = sc.nextInt();

	                System.out.print("Enter new name: ");
	                String updateName = sc.next();

	                UpdateUser update = new UpdateUser();
	                update.updateUser(updateId, updateName);
			}

			else if(key==4) {
				System.out.print("Enter id: ");
                int deleteId = sc.nextInt();

                DeleteUser delete = new DeleteUser();
                delete.deleteUser(deleteId);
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
