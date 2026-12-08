import java.util.Scanner;

public class P31 {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter the size of an array=");
    int n=sc.nextInt();
    int[] arr=new int[n];
    for(int i=0;i<arr.length;i++){
        arr[i]=sc.nextInt();
    }
    System.out.println("Elements of the array in reverse order:");
    for(int i=n-1;i>=0;i--){
         System.out.print(arr[i]+" ");

  }
}
}
