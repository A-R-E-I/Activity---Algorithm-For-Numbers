package Problems;

import java.util.Scanner;

public class prob2 {

	static Scanner allinput = new Scanner(System.in);
	public static void main(String[] args) {
		
		int num;
		int num2;
		
		System.out.print("Enter a number: ");
		num = allinput.nextInt();
		
		System.out.print("Enter another number: ");
		num2 = allinput.nextInt();
		
		while(num < (num2-1))
		{
			num += 1;
			int isodd = num % 2; 
			if(isodd > 0)
			{
				System.out.print(num + "\n");
			}
		}
	}

}
