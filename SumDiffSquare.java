import java.util.Scanner;
public class SumDiffSquare {
public static void main(String[] args) {
 Scanner input = new Scanner(System.in);
 int numberA;
 int numberB;
 int sum;
 int difference;
 int squareA;
 int squareB;
  System.out.print("Enter number one");
  numberA = input.nextInt();
  System.out.print("Enter number two");
  numberB = input.nextInt();
  squareA = numberA * numberA;
  squareB = numberB * numberB;
  sum = suqareA + squareB;
  difference = squareA - squareB;
System.out.print("The sum of A and B square is " + sum);
System.out.print("The difference of A and B is " + difference);
System.out.print("The square of A and B are " + squareA " and " + squareB);




  }
}
