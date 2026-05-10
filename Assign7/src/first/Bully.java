package first;
import java.util.*;
public class Bully {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      Scanner sc=new Scanner(System.in);
      
      System.out.println("Enter number of processes:-");
      int n=sc.nextInt();
      
      int []arr=new int[n];
      
      System.out.print("\nEnter process ID:-");
      for(int i=0;i<n;i++) {
    	  arr[i]=sc.nextInt();
      }
      
      System.out.println("\nEnter process that detects failure:-");
      int leader=sc.nextInt();
      
      for(int i=0;i<n;i++) {
    	  if(arr[i]>leader) {
    		  System.out.println("Process " + arr[i] + " responds");
    		  leader=arr[i];
    	  }
      }
      
      System.out.println("\n New Leader is:-"+leader);
      
      sc.close();


	}

}

