import java.util.Scanner;

  public class EvenOdd{
     public static void main(String[] args){
         
	Scanner input = new Scanner(System.in);
	
	System.out.print("Enter a number: ");
	int number = input.nextInt();
	
	if(number % 2 == 0){
	   System.out.print("It is an even number");
	}
	
	else if(number % 2 == 1){
	   System.out.print("It is an odd number");
	}

	else{
	  System.out.print("invalid");
	}

	}
}

/*   check if the user input even number or odd number 

prompt the user to enter a number
  create a variable that reads the  users input

check if the user input is divisible by two remainder zero
print"It is an even number"

Check if the user input is divisible by 2 remainder one 
print"it is an odd number"

else"invalid"
*/
