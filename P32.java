import java.util.Scanner;

public class P32 {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter the size of an array=");
    int n=sc.nextInt();
    int[] arr=new int[n];
    int sum=0;
    for(int i=0;i<arr.length;i++){
        arr[i]=sc.nextInt();
        sum+=arr[i];
    }
    System.out.println("Average : "+(sum/n));

  }
}
