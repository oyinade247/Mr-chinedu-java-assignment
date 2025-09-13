import java.util.Scanner;

  public class DivisibleNumber{
     public static void main(String[] args){
         
	Scanner input = new Scanner(System.in);
	
	System.out.print("Enter a number: ");
	int number = input.nextInt();


	if(number % 3 == 0 && number % 5 == 0){
	 System.out.print("number is divisible by 3 and 5");
	}
	
	else{
	System.out.print("number is not divisible by 3 and 5");

	}
    }
}

/*
	pseudocode
 prompt user to enter a number
    create a variable to read the user input
     
      check if the user input is a multiple of 3 and 5 
	"if the user input is divisible by 3 and 5 and the remainder is zero " 
          print"number is  divisible by 3 and 5" 

	 else print" number is not divisible by 3 and 5" 
*/     