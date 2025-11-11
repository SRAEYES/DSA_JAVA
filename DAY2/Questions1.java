package DAY2;

import java.util.Scanner;

// public class Questions1 {
// 	public static void main(String args[]){
// 		Scanner sc = new Scanner(System.in);
// 		int num1 = sc.nextInt();
// 		int num2 = sc.nextInt();
// 		int num3 = sc.nextInt();
// 		int avg = ( num1 + num2 + num3 ) / 3;
// 		System.out.println("Average of all three numbers is " + avg);
// 	}
// }

// public class Questions1 { 
// 	public static void main(String args[]){
// 		Scanner sc = new Scanner(System.in);
// 		System.out.println("Enter Side of square : ");
// 		int side = sc.nextInt();
// 		System.out.println("Area is " + side * side);
// 	}
// }

public class Questions1 {
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Cost of pencil : ");
		float pencil = sc.nextFloat();

		System.out.println("Enter Cost of pen : ");
		float pen = sc.nextFloat();

		System.out.println("Enter Cost of eraser : ");
		float eraser = sc.nextFloat();
		
		System.out.println("Total cost is : " + (pencil + pen + eraser));
		System.out.println("Total cost with GST : "+ (pencil + pen + eraser) * 0.18 + (pencil + pen + eraser));
	}
}