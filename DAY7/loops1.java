package DAY7;
import java.util.Scanner ;

// print numbers from 0 to 10 using while loop
// public class loops1 {
//     public static void main(String args[]) {
//         int num = 0 ;
//         while (num <= 10 ) {
// 	    System.out.println(num);
// 	    num++;
//     }
//     }    
// }


// print numbers from 1 to n using while loop

// public class loops1 {
//     public static void main(String args[]) {
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int num = 1 ;
//         while( num <= n){
// 	    System.out.println(num);
// 	    num++;
//         }
//         sc.close();
//     }
// }    


// print sum of n natural numbers

public class loops1 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int num = 1 ;
        int sum = 0;
        while( num <= n){
        sum = sum + num;
        num++;
        }
        System.out.println("Sum of n natural numbers is: " + sum);
        sc.close();
    }
}