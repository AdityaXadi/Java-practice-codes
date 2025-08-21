package numbers;

import java.util.Scanner;

public class Palindrome_number {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number");
		int num=sc.nextInt();
		int original=num;
		int reversed=0;
		
		while(num !=0) {
			int digit= num % 10;
			reversed=reversed*10 + digit;
			num=num / 10;
		}
		if(original==reversed) {
			System.out.println(original + " " + "Yes it is a Palindrome number");
		}
		else {
			System.out.println(original + " " +"It is not a Palindrome number");
		}
		sc.close();

	}

}
