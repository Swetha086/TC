import java.util.Scanner;

public class P33 {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter the size of an array=");
    int n=sc.nextInt();
    int[] arr=new int[n];
    int count=0;
    int i;
    System.out.println("Enter Array Elemrnts: ");
    for(i=0;i<n;i++){
        arr[i]=sc.nextInt();

    }
    System.out.println("Enter number: ");
    int a=sc.nextInt();
    for(i=0;i<n;i++){
      if(arr[i]>a){
        count++;
      }
    }
    System.out.println("Count :"+count);
  }
}
