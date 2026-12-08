import java.util.Scanner;

public class P41 {
public static void main(String[] args) {
  Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of an array1=");
        int n1=sc.nextInt();
        int[] arr1 = new int[n1];
        System.out.println("Enter the size of an array1=");
        int n2=sc.nextInt();
        int[] arr2=new int[n2];
        System.out.println("Enter Array1 Elements:");
        for (int i = 0; i < n1; i++) {
            arr1[i] = sc.nextInt();
          }
        System.out.println("Enter Array2 Elements:");
        for (int i = 0; i < n2; i++) {
            arr2[i] = sc.nextInt();
                 
    }  
    for(int i=0;i<n1;i++){
      for(int j=0;j<n2;j++){
        System.out.println(arr1[i]+","+arr2[j]);
      }
    }
  }
}
