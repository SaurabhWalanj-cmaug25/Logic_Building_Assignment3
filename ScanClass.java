import java.util.Scanner;

class ScanClass{
	public static void main(String args[]){
	
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter Your Name:");
	String name = sc.nextLine();
	System.out.println("Enter Your Age:");
	int age = sc.nextInt();
	System.out.println("Enter Your Name:");
	float height = sc.nextFloat();
	
	System.out.println("Hello, " + name + " Your Age is " + age + " and height is " + height);
	
	sc.close();
	}
	
}