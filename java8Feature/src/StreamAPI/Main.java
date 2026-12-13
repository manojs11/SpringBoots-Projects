package StreamAPI;

import java.util.Arrays;
import java.util.Comparator;

class Employee {

    private int id;
    private String name;
    private double salary;

    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }
}
public class Main {
	
	public static void main(String[] args) {
	Employee[] employee= {
			new Employee(1,"Manoj",35000),
			new Employee(2, "Arun", 45000),
            new Employee(3, "Kumar", 75000),
            new Employee(4, "Raj", 60000),
            new Employee(5, "Suresh", 90000)				
	};
	
	Employee minEmployee=Arrays.stream(employee)
			.min(Comparator.comparing(Employee::getSalary))
			.orElse(null);		
	

	Employee maxEmployee=Arrays.stream(employee)
			.max(Comparator.comparing(Employee::getSalary))
			.orElse(null);
	
	System.out.println("Min Salary Employee:");
	System.out.println("Name:"+minEmployee.getName());
	System.out.println("Salary:"+minEmployee.getSalary());
	
	System.out.println("******************************************");
	System.out.println("Max Salary Employee");
	System.out.println("Name:"+maxEmployee.getName());
	System.out.println("Salary:"+maxEmployee.getSalary());
	
	
	}

}



