import java.util.Scanner;
public class Car
{
	Car(String model, int price)
	{
		System.out.println("\nModel: " + model);
		System.out.println("Price: " + price);
		System.out.println("Successfully Registered!");
	}
	Car(int price)
	{
		System.out.println("\nPrice: " + price);
		System.out.println("Successfully Registered!");
	}
	Car()
	{
		System.out.println("\nSuccessfully Registered!");
	}
	public static void main(String args[])
	{
		Scanner in = new Scanner(System.in);
		String car_model;
		int car_price;
		System.out.print("\nEnter Car Model: ");
		car_model= in.nextLine();
		System.out.print("Enter Car Price: ");
		car_price= in.nextInt();
		Car obj = new Car();
		Car obj1 = new Car(car_price);
		Car obj2 = new Car(car_model, car_price);
	}
}
	
		
