import java.util.Scanner;

class SumOfTwoNumbers{
	
	static int Sum(int a,int b){
		int c = a+b ;
		return c;
	}
	

	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter First Num:");
		int num1 = sc.nextInt();
		
		System.out.println("Enter Second Num:");
		int num2 = sc.nextInt();
		
		int result = Sum(num1,num2);
		System.out.println("The sum of" + num1 + "and" + num2 + "is" + result);
	}
	
}