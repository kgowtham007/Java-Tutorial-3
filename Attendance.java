import java.util.Scanner;
public class Attendance
{
	public static void main(String args[])
	{
		Scanner in = new Scanner(System.in);
		int attendance[] = new int [7];
		int tot=0, present =0, absent =0; 
		double avg= 0.0;
		System.out.println("\nEnter 1 if Present \nEnter 0 if Absent");
		for(int i=0; i<7; i++)
		{
			System.out.println("\nPresent or Absent on Day " + (i+1) + " : ");
			attendance[i]= in.nextInt();
			tot= tot + attendance[i];
			if(attendance[i] == 1) present++;
			else absent++;
		}
		avg = (tot/7.0)*100.0;
		System.out.println("\nTotal days Present: " + present);
		System.out.println("Total days Absent: " + absent);
		System.out.println((avg>75.0) ? "Eligible for Exam!" : "Not Eligible for Exam!");
	}
}
	
		
