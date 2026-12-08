import java.util.Scanner;

public class P24 {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter n value : ");
    int n=sc.nextInt();
    int largest=0;
    while (n>0) {
      int digit=n%10;
      if(largest<digit){
        largest=digit;
      }
      n=n/10;
    }
    System.out.println("Largest of the digits: "+largest);
  }
}
