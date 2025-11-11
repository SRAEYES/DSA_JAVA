package DAY6;
import java.util.Scanner;

// Program to calculate area of circle
// public class F_P8 {
//     public static void main(String args[]) {
//         Scanner sc = new Scanner(System.in);
        
//         System.out.print("Enter radius: ");
//         int rad = sc.nextInt();   
        
//         double pi = 3.141;        
//         double area = pi * rad * rad; 
        
//         System.out.println("Area of circle for radius " + rad + " is: " + area);
        
//         sc.close(); 
//     }
// }

// print even numbers from 9 to 60

// public class F_P8 {
//     public static void main(String args[]) {
//         for (int i = 9; i <= 60; i++) {
//             if (i % 2 == 0) {
//                 System.out.println(i);
//             }
//         }
//     }
// }

// Calculate percentage of 3 exam scores

public class F_P8 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        float sub1 = sc.nextFloat();
        float sub2 = sc.nextFloat();
        float sub3 = sc.nextFloat();

        float percentage = (sub1 + sub2 + sub3 / 300) * 100 ;
        System.out.println(percentage);
        
        System.out.println("Percentage: " + percentage + "%");
    }
}
