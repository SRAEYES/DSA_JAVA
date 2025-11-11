package DAY2;
import java.util.*;

// public class BasicsOp {
//     public static void main(String args[]){
//         int a = 10;
//         int b = 20;

//         // Arithmetic Operators
//         System.out.println("a + b = " + (a + b)); // Addition
//         System.out.println("a - b = " + (a - b)); // Subtraction
//         System.out.println("a * b = " + (a * b)); // Multiplication
//         System.out.println("a / b = " + (a / b)); // Division
//         System.out.println("a % b = " + (a % b)); // Modulus

//         // Increment and Decrement Operators
//         System.out.println("++a = " + (++a)); // Pre-increment
//         System.out.println("b-- = " + (b--)); // Post-decrement
//         System.out.println("After post-decrement, b = " + b);

//         // Relational Operators
//         System.out.println("a == b: " + (a == b)); // Equal to
//         System.out.println("a != b: " + (a != b)); // Not equal to
//         System.out.println("a > b: " + (a > b));   // Greater than
//         System.out.println("a < b: " + (a < b));   // Less than
//         System.out.println("a >= b: " + (a >= b)); // Greater than or equal to
//         System.out.println("a <= b: " + (a <= b)); // Less than or equal to

//         // Logical Operators
//         boolean x = true;
//         boolean y = false;
//         System.out.println("x && y: " + (x && y)); // Logical AND
//         System.out.println("x || y: " + (x || y)); // Logical OR
//         System.out.println("!x: " + (!x));           // Logical NOT

//         // Bitwise Operators
//         int p = 5;  // 0101 in binary
//         int q = 3;  // 0011 in binary
//         System.out.println("p & q: " + (p & q));   // Bitwise AND
//         System.out.println("p | q: " + (p | q));   // Bitwise OR
//         System.out.println("p ^ q: " + (p ^ q));   // Bitwise XOR   
// }
// }

public class BasicOp {
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter two number : ");
		int a = sc.nextInt();
		int b = sc.nextInt();

		// Basic Arithmatics 
		System.out.println("Sum : " + (a + b));
		System.out.println("Sub : " + (b - a));
		System.out.println("Mul : " + (a * b));
		System.out.println("Div : " + (a / b));
		System.out.println("Rem : " + (a % b));

		// Logical Operators
		System.out.println("a = b : " + (a == b));
		System.out.println("a != b : " + (a != b));
		System.out.println(a + " is Greater " + (a > b));
		System.out.println(b + " is Greater "+ (a < b));
	}
}