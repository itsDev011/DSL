package first;

 import java.util.*;
public class Ring {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc=new Scanner(System.in);
	      
	      System.out.println("Enter number of processes:-");
	      int n=sc.nextInt();
	      
	      int []arr=new int[n];
	      
	      System.out.println("\nEnter process ID:-");
	      for(int i=0;i<n;i++) {
	    	  arr[i]=sc.nextInt();
	      }
	      System.out.println("\nEnter Initiator Index:-");

	      int initiator=sc.nextInt();
	      int max=arr[initiator];
	      System.out.print("\n\nElection message: " + arr[initiator]);
	      int i=(initiator+1)%n;
	      while(i!=initiator) {
	    	  System.out.print(" -> " + arr[i]);
	    	  if(arr[i]>max) {
	    		  max=arr[i];
	    	  }
	    	  i=(i+1)%n;
	      }
	      System.out.println("");
	      System.out.println("\nNew Leader is:-"+max);
	      sc.close();

	      
	      
	}

}

