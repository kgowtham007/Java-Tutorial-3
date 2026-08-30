import java.util.Scanner;
public class Employee
{
	Employee(int id, String name, int salary)
	{
		System.out.println("\nEmployee Id: " + id);
		System.out.println("Employee Name: " + name);
		System.out.println("Employee Salary: " + salary);
	}
	public static void main(String args[])
	{
		Scanner in = new Scanner(System.in);
		int emp_id, emp_sal;
		String emp_name; 
		System.out.print("\nEnter Employee ID: ");
		emp_id= in.nextInt();
		in.nextLine();
		System.out.print("\nEnter Employee Name: ");
		emp_name= in.nextLine();
		System.out.print("\nEnter Employee Salary: ");
		emp_sal= in.nextInt();
		Employee obj = new Employee(emp_id, emp_name, emp_sal);
		
	}
}
	
		
