import java.util.Scanner;

  public class Weather{
     public static void main(String[] args){
         
	Scanner input = new Scanner(System.in);
	
	System.out.print("Enter temperature: ");
	int celsius = input.nextInt();

	if(celsius < 0){
	 System.out.print("it is freezing");
	}

	else if(celsius == 0 || celsius <= 15 ){
	 System.out.print("It is cold");
	}

	else if(celsius == 16 || celsius <= 25 ){
	 System.out.print("It is warm");
	}

	else{
	 System.out.print("It is hot");
	}

	}
}

/*
prompt the user to enter their temperature
  create a variable that reads the  users input

check if their temperature is less than zero
print"it is freezing"

Check if the user temperature is equal to zero or it is less than or equals to 15
  print"It is cold"

check again if the user temperature is equals to 16 or it is less than or equals to 25
print "It is warm "

else "it is hot"
*/ 
