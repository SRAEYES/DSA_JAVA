package DAY1;
import java.util.*;
// public class DataTypes {
//     public static void main(String args[]){
//         int a = 10; // 4 bytes
//         float b = 20.5f; // 4 bytes
//         double c = 30.5; // 8 bytes
//         char d = 'A'; // 2 bytes
//         boolean e = true; // 1 bit
//         String name = "Sraeyes"; // reference type

//         System.out.println("Integer value: " + a);
//         System.out.println("Float value: " + b);
//         System.out.println("Double value: " + c);
//         System.out.println("Character value: " + d);
//         System.out.println("Boolean value: " + e);
//         System.out.println("String value: " + name);
//     }
// }

// public class DataTypes {
//     public static void main(String args[]){
//         int a = 20;
//         float b = 20.5f;
//         double c = 30.5;
//         int sum = a + (int)b + (int)c; // type casting
//         System.out.println("The sum of a, b and c is: " + sum);
//     }
// }

// Input and Output

// public class DataTypes {
//     public static void main(String args[]){
//         System.out.println("Enter your name :");
//         Scanner sc = new Scanner(System.in);
//         String input = sc.nextLine();
//         System.out.println("Your name is: " + input);
//     }
// }


// Q1. Take Input of ur name , age , height , weight and print them
// Q2. Take 2 numbers as input and print their sum , difference , product , quotient and remainder
// Q3. Take 3 numbers as input and print their average
// Q4. Take radius of a circle as input and print its area and circumference
// Q5. Take the length and breadth of a rectangle as input and print its area and perimeter

// Q1
// public class DataTypes {
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         System.out.println("Enter your name :");
//         String name = sc.nextLine();
//         System.out.println("Enter your age :");
//         int age = sc.nextInt();
//         System.out.println("Enter your height (in meters) :");
//         float height = sc.nextFloat();
//         System.out.println("Enter your weight (in kg) :");
//         float weight = sc.nextFloat();

//         System.out.println("Your name is: " + name);
//         System.out.println("Your age is: " + age);
//         System.out.println("Your height is: " + height + " meters");
//         System.out.println("Your weight is: " + weight + " kg");
//     }
// }

// public class DataTypes{
// 	public static void main(String args[]){
// 		Scanner sc = new Scanner(System.in);
// 		System.out.println("Enter Ur name : ");
// 		String name = sc.nextLine();
// 		System.out.println("Enter ur age : ");
// 		int age = sc.nextInt();
// 		System.out.println("Enter heght : ");
// 		Float height = sc.nextFloat();
// 		System.out.println("Ur name is " + name);
// 		System.out.println("Age is " + age);
// 		System.out.println("Height is " + height);
// 	}
// }

import java.util.Scanner;

public class DataTypes {
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Num1 : ");
		int num1 = sc.nextInt();
		System.out.println("Enter Num2 : ");
		int num2 = sc.nextInt();

		int add = num1 + num2;
		System.out.println("Sum : " + add);
	}
}

