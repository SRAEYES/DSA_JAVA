package DAY7;
import java.util.Scanner;

// print square pattern
// public class pattern_print1 {
//     public static void main(String args[]) {
//     Scanner sc = new Scanner(System.in);
//     int n = sc.nextInt();
//     for (int i = 0 ; i < n ; i++){
// 	    for (int j = 0 ; j < n ; j++){
// 		    System.out.print("* ");
// 	    }
// 	System.out.println();
// }
//     sc.close();
// }   
// }

// print right angle triangle pattern

public class pattern_print1 {
    public static void main(String args[]) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    for (int i = 0 ; i < n ; i++){
        for (int j = 0 ; j <= i ; j++){
            System.out.print("* ");
        }
    System.out.println();
}
    sc.close();
}   
}
