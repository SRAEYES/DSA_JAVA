package DAY5;
import java.util.Scanner;

// Ques 1 - Check whether a number is even or odd
// public class MS_LPS1 {
//     public static void main(String args[]){
// 	Scanner sc = new Scanner(System.in);
// 	int num = sc.nextInt();
//     // Modulo operator - %
// 	if(num % 2 == 0){
// 		System.out.println("Even");
// 	} else {
// 		System.out.println("Odd");
// 	}
// }}

// Ques 2 - Check whether a number is prime or not
// public class MS_LPS1 {
//    public static void main(String args[]){
// 	Scanner sc = new Scanner(System.in);
// 	int num = sc.nextInt();
// 	for (int i = 2 ; i < num ; i ++){
// 		if (i % num == 0){
// 			System.out.print("Not prime");
// 		} else {
// 			System.out.print("Prime");
// 		}
// 	}
//     }
// }

// check prime number or not
// public class MS_LPS1 {
//    public static void main(String args[]){
// 	Scanner sc = new Scanner(System.in);
// 	int num = sc.nextInt();         
// 	int count = 0;
// 	for (int i = 2 ; i < num ; i ++){
// 		if (num % i == 0){
// 			count++;
// 			break;
// 		}
// 	}
//     if (count == 0){
//         System.out.print("Prime");
//     } else {
//         System.out.print("Not prime");
//     }
//     }
// }

// Check whether a number is prime or not (optimized)

// public class MS_LPS1 {
//    public static void main(String args[]){
//     Scanner sc = new Scanner(System.in);
//     int num = sc.nextInt();         
//     int count = 0;
//     for (int i = 2 ; i <= Math.sqrt(num) ; i ++){
//         if (num % i == 0){
//             count++;
//             break;
//         }
//     }
//     if (count == 0){
//         System.out.print("Prime");
//     } else {
//         System.out.print("Not prime");
//     }
//     }
// }

// check prime number or not (optimized 2)

public class MS_LPS1 {
   public static void main(String args[]){
    Scanner sc = new Scanner(System.in);
    int num = sc.nextInt();         
    int count = 0;
    for (int i = 2 ; i * i <= num ; i ++){
        if (num % i == 0){
            count++;
            break;
        }
    }
    if (count == 0){
        System.out.print("Prime");
    } else {
        System.out.print("Not prime");
    }
}
}

