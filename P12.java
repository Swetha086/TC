import java.util.Scanner;

public class P12 {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter a number: ");
    int a=sc.nextInt();
    System.out.println("Enter next number: ");
    int b=sc.nextInt();
    System.out.println("First number : "+a);
    System.out.println("Second number : "+b);
    System.out.println("Sum : "+(a=b));
  }
}
