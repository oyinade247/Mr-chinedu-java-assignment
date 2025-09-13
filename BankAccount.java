import java.util.Scanner;

  public class BankAccount{
     public static void main(String[] args){
         
	Scanner input = new Scanner(System.in);
	
	System.out.print("Enter your account balance: ");
	int number = input.nextInt();


	if(number < 100){
	 System.out.print("Your balance is too low");
	}
	
	else if(number == 100 && number <= 1000 ){
	System.out.print("your balance is medium");

	}

	else {
	System.out.print("your balance is high odogwu");

	}
   }
}

/*
	bank account

    prompt the user to enter their account balance 
  create a variable to  read the user input

check if the user account balance is less than 100 
print"Your balance is too low "

check if the user input is equals to 100 and the user input is  less than 1000
print"Your balance is medium"

else "Your balance is high "
*/

