import java.util.Scanner;

public class P35 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of an array=");
        int n=sc.nextInt();
        int[] arr = new int[n];
        boolean positive=true;
        System.out.println("Enter Array Elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            if(arr[i]<0){
              positive=false;
            }
        }
        if(positive){
          System.out.println("All elements are positive");
        }
        else{
          System.out.println("All elements are not positive");
        }
      }
  
}
