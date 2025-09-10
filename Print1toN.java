import java.util.Scanner;

class Print1toN{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Num: ");
		int num = sc.nextInt();
	
		for(int i=1 ; i<=num;i++){
			System.out.print(i + " " );
		}
		
			
		
	}
}