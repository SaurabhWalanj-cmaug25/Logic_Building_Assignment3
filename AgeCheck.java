import java.util.Scanner;

class AgeCheck{
	
	static String ageCheckCategory(int a){
		String ageCheck;
		
		if(a<18){
			ageCheck = "Minor";
		}
		else if (a<60){
			ageCheck = "Adult";
		}
		else{
			ageCheck = "Senior Citizen";
		}
		return ageCheck; 
	}
	
	
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Your Age:");
		int age = sc.nextInt();
		String result = ageCheckCategory(age);
		System.out.println("You are :" + result );
	
	}
}