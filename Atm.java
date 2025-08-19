package cse;
import java.util.Scanner;
public class Atm 
{
	public static void main(String[] args) 
	{
      Scanner sc=new Scanner(System.in);
      int pass=2003;
      for(int i=1;i<=3;i++) {
    	  System.out.print("Enter The Password:");
    	  int open_ps=sc.nextInt();
    	  if(pass==open_ps) {
    		  System.out.println("Welcome to the ATM");
    		  break;
    	  }
    	  else
    		  if(i!=3) {
    			  System.out.println("wrong password Try again:  " + i);
    		  }
    		  else
    		  {
    			  System.out.println("Try after 24 Hours:");
    		  }
    	  
    	  
      }
	}
}
