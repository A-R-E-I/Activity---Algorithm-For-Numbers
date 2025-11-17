package Problems;

import java.util.Scanner;

public class prob3 {

	static Scanner allinput = new Scanner(System.in);
	public static void main(String[] args) {
		
		String num;
		
		System.out.print("Enter a number: ");
		num = allinput.nextLine();
		
		int numEnt = Integer.parseInt(num);
		
		int numlen = num.length();
		
		int count = 0;
		int sum = 0;
		while(count < numlen)
		{
			 int position = numEnt % 10;
			 sum += position;
			 numEnt = numEnt / 10; 
			 count += 1;
		}
		System.out.print("Sum: " + sum);
	}

}
