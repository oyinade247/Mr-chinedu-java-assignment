import java.util.Scanner;

  public class Amount {
     public static void main(String[] args){
         
	Scanner input = new Scanner(System.in);
	
	System.out.print("Enter number of working hours : ");
	int hours = input.nextInt();
	
	System.out.print("Enter your pay per hour : ");
	int pay = input.nextInt();
	
	int totalPay = (hours * pay);

	System.out.printf("Your earning is %d for %d hours", totalPay, hours);
	}
}
	
/*  The total earning of user per day

prompt the user to enter the number of working hours
  create a variable that reads the  users input

prompt the user to enter their pay per hour
  create a variable that reads the  users input

 create a variable to compute the two user input

print"the total earning"



