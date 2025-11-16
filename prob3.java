package Problems;

import java.util.Scanner;

public class prob3 {

	static Scanner allinput = new Scanner(System.in);
	public static void main(String[] args) {
		
		String num;
		
		System.out.print("Enter a number: ");
		num = allinput.nextLine();
		
		int numlen = num.length();
		
		int count = 0;
		int sum = 0;
		while(count < numlen)
		{
			 int position = num.charAt(count) - '0';
			 sum += position;
			 
			 count += 1;
		}
		System.out.print("Sum: " + sum);
	}

}
