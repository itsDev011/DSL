package first;

import java.util.*;
public class TokenRing {
//	         Berkey Clock
	
    public static void main(String[] args) {
   
    	Scanner sc=new Scanner(System.in);
    	System.out.println("Enter number of Nodes");
    	int n=sc.nextInt();
    	
    	int []arr=new int[n];
    	
    	
    	int total=0;
    	for(int i=0;i<n;i++) {
    		System.out.println("Enter time for clock"+i);
    		arr[i]=sc.nextInt();
    		total+=arr[i];
    	}
    	
    	int avg=total/n;
    	
    	System.out.println("\n\n Average time is:-"+avg);
    	
    	System.out.println("\nAdjustment of clocks will like:-");
    	
    	for(int i=0;i<n;i++) {
    		int diff=avg-arr[i];
    		System.out.println("Node "+i+" adjust by "+diff);
    		arr[i]+=diff;
    	}
    	

    	System.out.println("\nSynchronized times:");
    	for (int i = 0; i < n; i++) {
    	System.out.println("Node " + i + ": " + arr[i]);
    	}
    	sc.close();
    	
  
   }
}
