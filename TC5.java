import java.util.Scanner;

public class TC5 {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int[] arr=new int[4];
    int i;
    System.out.println("Enter elements : ");
    for(i=0;i<arr.length;i++){
        arr[i]=sc.nextInt();
        }
     System.out.println("Enter element to be searched: ");
    int key=sc.nextInt();
    for(i=0;i<arr.length;i++){
      if(arr[i]==key){
        System.out.println("Key Value Found");
        return;
      }
      
      
    }
    System.out.println("Not found");
    
    } 
    
  }
  

