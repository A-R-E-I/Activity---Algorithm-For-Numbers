package Problems;

import java.util.Scanner;

public class prob4 {

	static Scanner allinput = new Scanner(System.in);
	public static void main(String[] args) {
		
		String num;
		
		System.out.print("Enter a number: ");
		num = allinput.nextLine();
		
		int numEnt = Integer.parseInt(num);
		
		int numlen = num.length();
		
		int count = numlen - 1;
	
		while(count >= 0)
		{
			 int position = numEnt % 10;
			 System.out.print(position);
			 numEnt = numEnt / 10; 
			
			 count -= 1;
		}
		
	}

}
