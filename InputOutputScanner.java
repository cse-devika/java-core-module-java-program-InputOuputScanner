import java.util.Scanner;
public class InputOutputScanner
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number :");
		int n=sc.nextInt();
		int a=n*n;
		System.out.println("square of " +n+ " is " +a);
	}
}