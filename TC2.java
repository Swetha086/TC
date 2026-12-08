import java.util.Scanner;

public class TC2 {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int[] arr=new int[4];
    int sum=0;
    System.out.println("Enter elements : ");
    for(int i=0;i<arr.length;i++){
        arr[i]=sc.nextInt();
        sum+=arr[i];
    } 
    System.out.println("Sum : "+sum);
  }
  
}
