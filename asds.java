import java.util.Scanner;
public class asds {
public static void main(String[]args) {
	  Scanner input = new Scanner(System.in);
	  

	  int num1;
	  int num2;
	  int choice;
	  

	  do {
		  System.out.println("........................................");
	  System.out.println("Calculator");
	  System.out.println("1. Addition");
	  System.out.println("2. Subtraction");
	  System.out.println("3. Multiplication");
	  System.out.println("4. Division");
	  System.out.println("5. Exit Calculator");
	  System.out.println("........................................");
	  
	
	  System.out.println("Input Choice Here:");
	  choice = input.nextInt();
	  System.out.println("........................................");
if (choice == 5) {
    System.out.println("Exiting Calculator........");
}
    else if (choice != 1 && choice != 2 && choice != 3 && choice != 4 ) {
	    System.out.println("Invalid Keyword, Restarting calculator......");
    }
    else {
	    System.out.println("Input Two Numbers: ");
	    num1 = input.nextInt();
	    num2 = input.nextInt();
	  
	  switch(choice)
	  {
	  case 1 :
		  System.out.println("-ADDITION-");
	    System.out.println("Result: " + (num1 + num2));  
	    break;
	  case 2 :
		  System.out.println("-SUBTRACTION-");
	    System.out.println("Result: " + (num1 - num2));
	    break;
	  case 3 :
		  System.out.println("-MULTIPLICATION-");
	    System.out.println("Result: " + (num1 * num2));
	    break;
	  case 4 :
		  System.out.println("-DIVISION-");
	    if (num2 == 0) {
	    	System.out.println("Cannot Divide, Please try again........");
	    }
	    else {
	    System.out.println("Result: " + (num1 / num2));
	    System.out.println("Remainder: " + (num1 % num2));
	    }
	    break;

	  }
    }
		  
	  } while(choice != 5);
		  }	
}
	  

	  
	  
	  





	
	

