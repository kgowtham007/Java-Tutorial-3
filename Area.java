public class Area
{
	Area(int s)
	{
		System.out.println("\nArea of Square: " + (s*s));
	}
	Area(int l, int b)
	{
		System.out.println("Area of Rectangle: " + (l*b));
	}
	Area(double r)
	{
		System.out.println("Area of Circle: " + (3.14*r*r));
	}
	public static void main(String args[])
	{
		Area obj1 = new Area(4);
		Area obj2 = new Area(4,5);
		Area obj3 = new Area(4.0);
	}
}