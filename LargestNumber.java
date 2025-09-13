import java.util.Scanner;

  public class LargestNumber{
     public static void main(String[] args){
         
	Scanner input = new Scanner(System.in);
	
	System.out.print("Enter a number : ");
	int firstNumber = input.nextInt();
	
	System.out.print("Enter a number : ");
	int secondNumber = input.nextInt();
	
	System.out.print("Enter a number : ");
	int thirdNumber = input.nextInt();
	
	int largestNumber = firstNumber;
	if(largestNumber < secondNumber){
	 largestNumber = secondNumber;

	}

	if(largestNumber < thirdNumber){
	 largestNumber = thirdNumber;
	}

	System.out.printf("%d is the largest number", largestNumber);

	}
}

/*
   check the largest number in the user input

prompt the user to enter three  numbers
  create a variable that reads the  users input

create a new variable and assign the first user's input as the value

check if the new variable is less than the second input
  reassign the second input as a value to the new variable

 check again if the new variable is less than the third input
	reassign the new variable to the third input

 print"the largest number"

*/ 


