package DAY4;

import java.util.Scanner;

// Ques 1 - Check whether a number is positive or negative
// public class Pract_Ques1 {
//    public static void main(String args[]){
// 	Scanner sc = new Scanner(System.in);
// 	int num = sc.nextInt();
// 	if (num < 0 ){
// 		System.out.print("Negative");
// 	} else {
// 		System.out.print("Positive");
// 	}
// } 
// }

public class Pract_Ques1 {
  public static void main(String args[]){
	Scanner sc = new Scanner(System.in);
	int num = sc.nextInt();
	if(num % 2 == 0){
		System.out.println("Even");
	} else {
		System.out.println("Odd");
	}
}
} 
