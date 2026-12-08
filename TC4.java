import java.util.Scanner;

public class TC4 {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int[] arr=new int[4];
    int even=0;
    int odd=0;
    System.out.println("Enter elements : ");
    for(int i=0;i<arr.length;i++){
        arr[i]=sc.nextInt();
        if(arr[i]%2==0){
        even++;
        }
        else{
          odd++;
        }
    } 
    System.out.println("Even count: "+even);
    System.out.println("Odd count: "+odd);
  }
  
}
