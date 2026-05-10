package first;


import java.util.*;

class TokenRing {

    public static void main(String[] args) {

    	Scanner sc=new Scanner(System.in);
    	System.out.println("Enter number of nodes:- ");
    	int n=sc.nextInt();
    	int token=0;
    	
    	while(true) {
    		System.out.println("Token is at node "+token);
    		
    		
    		System.out.println("Choose to enter in critical section(0/1)");
    		int choise=sc.nextInt();
    		
    		if(choise==1) {
    			System.out.println("Entering into the critical section ");
    			System.out.println("Exiting from critical section");
   
    		}
    		token=(token+1)%n;
    		
    		
    		System.out.println("\nDo you want to continue(1/0)");
    		int conti=sc.nextInt();
    		if(conti==0) {
    			System.out.println("\nExiting from Critical section");
    			break;
    		}
    	}
    	
    	sc.close();
       
    }
}

