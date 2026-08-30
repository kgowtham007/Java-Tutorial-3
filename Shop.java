import java.util.Scanner;
public class Shop
{
	public static void main(String args[])
	{
		Scanner in = new Scanner(System.in);
		int prod_price[] = new int [5];
		double tot=0.0; 
		for(int i=0; i<5; i++)
		{
			System.out.println("\nEnter product Price of " + (i+1) + " product: ");
			prod_price[i]= in.nextInt();
			tot= tot + prod_price[i];
		}	
		System.out.println("\nTotal price: " + tot);
		if(tot>5000) System.out.println("Discount Applicable!");
		else System.out.println("Discount Not Applicable!");
	}
}
	
		
