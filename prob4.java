package Problems;

import java.util.Scanner;

public class prob4 {

	static Scanner allinput = new Scanner(System.in);
	public static void main(String[] args) {
		
		String num;
		
		System.out.print("Enter a number: ");
		num = allinput.nextLine();
		
		int numlen = num.length();
		
		int count = numlen - 1;
	
		while(count >= 0)
		{
			 int position = num.charAt(count) - '0';
			 System.out.print(position);
			
			 count -= 1;
		}
		
	}

}
