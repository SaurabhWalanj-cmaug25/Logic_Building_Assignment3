import java.util.Scanner;

class PrintTable{
	
	static void Print(int n){
		
		for(int i=1;i<11;i++){
			System.out.println(n + " X " + i + " = " + n * i);
		}
	}

	
	public static void main(String args[]){
		
		Print(5);
		
	}
}