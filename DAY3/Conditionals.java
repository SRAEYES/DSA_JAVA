package DAY3;

import java.util.Scanner;

// public class Conditionals {

// // Q1 . Age drive or not 
// 	public static void main(String args[]){

// 		Scanner sc = new Scanner(System.in);
// 		System.out.println("Enter age : ");
// 		int age = sc.nextInt();
// 		if (age < 18){
// 			System.out.println("Not eligible to vote");
// 		} else {
// 			System.out.println("Eligible to vote");
// 		}

// 	}
// }

// // Q2 . Find the greatest number among 3 numbers

// public class Conditionals {
//     public static void main(String args[]){

//         Scanner sc = new Scanner(System.in);
//         System.out.println("Enter 3 numbers : ");
//         int a = sc.nextInt();
//         int b = sc.nextInt();
//         int c = sc.nextInt();

//         if (a >= b && a >= c){
//             System.out.println(a + " is the greatest number");
//         } else if (b >= a && b >= c){
//             System.out.println(b + " is the greatest number");
//         } else {
//             System.out.println(c + " is the greatest number");
//         }

//     }
// }

// Q3 . Check whether a number is even or odd

// public class Conditionals {
// 	public static void main(String args[]){
// 		Scanner sc = new Scanner(System.in);
// 		int num = sc.nextInt();
// 		if (num % 2 == 0){
// 			System.out.println("Even number");
// 		} else {
// 			System.out.println("Odd number");
// 		}
// 	}
// }

// public class Conditionals{
// 	public static void main(String args[]){
// 		Scanner sc = new Scanner(System.in);
// 		int income = sc.nextInt();
// 		if (income < 500000){
// 			System.out.println("0% TAX");
// 		} else if (income >= 500000 && income <= 1000000){
// 			System.out.println("20% TAX");
// 			System.out.println("Ur TAX amount is " + income * 0.20);
// 		} else {
// 			System.out.println("30% TAX and amount is " + income * 0.30);
// 		}
// 	}}

// Student pass or fail normal and tertinary operator

// public class Conditionals {
// 	public static void main(String args[]){
// 		Scanner sc = new Scanner(System.in);
// 		int marks = sc.nextInt();
// 		if (marks < 35){
// 			System.out.println("FAIL");
// 		} else {
// 			System.out.println("PASS");
// 		}
// 	}
// }

public class Conditionals {
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		int marks = sc.nextInt();
		String decision = (marks < 35)? ("FAIL"):("PASS");
		System.out.println(decision);
	}
}

