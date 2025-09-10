import java.util.Scanner;

class MenuDriven{
	
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.println("Problem 1: Grade Evaluation System ");
		System.out.println("Problem 2: Leap Year Check");
		System.out.println("Problem 3: Day of the week ");
		System.out.println("Problem 4: Identify Default Values of Variables");
		System.out.println("Problem 5: Exit ");
		
		System.out.println("Enter Problem Number: ");
		int problemNum = sc.nextInt();
		
		switch(problemNum){
			case 1:
			System.out.println("Enter Maths Marks: ");
			int mathsMarks = sc.nextInt();
			System.out.println("Enter Science Marks: ");
			int sciMarks = sc.nextInt();
			System.out.println("Enter History Number: ");
			int historyMarks = sc.nextInt();
			int avgMarks = (mathsMarks + sciMarks + historyMarks)/3;
		
			System.out.println("Your avg marks are " + avgMarks);
		
			if(avgMarks >= 90){
				System.out.println("Grade A");
			}
			else if (avgMarks>=70)
			{
				System.out.println("Grade B");
			}
			else if(avgMarks>=50)
			{
				System.out.println("Garde C");
			}
			else if(avgMarks>=30)
			{
				System.out.println("Garde D");
			}
			else{
				System.out.println("Fail");
			}
			break;
			
			case 2:
			System.out.println("Enter Year");
			int year = sc.nextInt();;
			if((year%4==0 && year%100 != 0)|| (year%400==0)){
				System.out.println( year+ " Its Leap Year");
			}
			else {
				System.out.println(year+ " Its not Leap Year");
			}
			break;
			
			case 3:
			System.out.println("Enter DayNum");
			int day = sc.nextInt();
			switch (day){
				case 1:
				System.out.println("Monday");
				break; 
		
				case 2 :
				System.out.println("Tuesday");
				break;
		
				case 3 :
				System.out.println("Wednesday");
				break;
		
				case 4 :
				System.out.println("Thursday");
				break;
			
				case 5 :
				System.out.println("Friday");
				break;
		
				case 6 :
				System.out.println("Saturday");
				break;
		
				case 7 :
				System.out.println("Sunday");
				break;
		
				default :
				System.out.println("Invalid day number");
			
			}
			break;
			
			case 4:
			byte a = 20; 
			short b =1145; 
			int c = 10; 
			long d=1145862; 
			float e =1145.2f; 
			double f=1145883154d;
			char g ='A'; 
			boolean h = true;
		
		
			System.out.println(a);
			System.out.println(b);
			System.out.println(c);
			System.out.println(d);
			System.out.println(e);
			System.out.println(f);
			System.out.println(g);
			System.out.println(h);
			break;
			
			case 5 :
			System.out.println("You Have Exited...");
			break;
			
			
		}
		sc.close();
	}
}