class PrintEvenNumbers{
	
	
	static void PrintEven(int n){
		int count = 0;
			
			while(count<=50){
				if(count%2==0){
					System.out.print(count + " ");
				}
				count++;
			}
		}
		
	public static void main(String args[]){
		
	 PrintEven(50);
	
		
	}
}