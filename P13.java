import java.util.Scanner;

public class P13 {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter  number: ");
    int n=sc.nextInt();
    if(n>0){
      System.out.println("Positive number");
    }
    else if(n<0){
      System.out.println("Negitive number");
    }
    else{
      System.out.println("Zero");
    }
  }
}
