import java.util.Scanner;


class PositiveNumber{
	
	static int CheckPositive(){
		Scanner sc = new Scanner(System.in);
		int num;
		do{
			System.out.println("Enter The Positive Number: ");
			num = sc.nextInt();
		}
		while(num < 0);
		return num; 
		sc.close();
	}
	
	public static void main(String args[]){
		
		
		int result = CheckPositive();
		System.out.println("You Entered the Positive Num: " + result);
	} 
}