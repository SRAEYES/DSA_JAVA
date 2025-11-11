package DAY3;

import java.util.Scanner;

public class Calc {
   public static void main(String args[]){
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter two numbers : ");
	int num1 = sc.nextInt();
	int num2 = sc.nextInt();
	System.out.println("Sum : " + (num1 + num2));
	System.out.println("Sub : " + (num1 - num2));
	System.out.println("Mul : " + (num1 * num2));
	System.out.println("Div : " + (num1 / num2));
	System.out.println("Mod : " + (num1 % num2));
} 
}

