import java.util.Scanner;

public class P43 {
  public static void main(String[] args) {
   Scanner sc=new Scanner(System.in);
    System.out.println("Enter n value:");
    int n=sc.nextInt(); 
    int target=sc.nextInt();
    int count=0;
    int [] arr=new int[n];
    System.out.println("Enter Array1 Elements:");
      for (int i = 0; i < n; i++) {
        arr[i] = sc.nextInt();
     }
    for(int i=0;i<n;i++){
      for(int j=i;j<n;j++){
        if(arr[i]+arr[j]==target){
          count++;
        }
      }
    }
    System.out.println("Count : "+count);
  }
}
