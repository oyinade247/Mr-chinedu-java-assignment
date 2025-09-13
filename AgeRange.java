import java.util.Scanner;

  public class AgeRange{
     public static void main(String[] args){
         
	Scanner input = new Scanner(System.in);
	
	System.out.print("Enter your age: ");
	int age = input.nextInt();

	if(age <= 12){
	 System.out.print("You are a child");
	}

	else if(age == 13 || age <= 19 ){
	 System.out.print("You are a teenager");
	}

	else if(age == 20 || age <= 59 ){
	 System.out.print("You are an adult");
	}


	else if(age == 20 || age <= 59 ){
	 System.out.print("You are an adult");
	}

	else{
	  System.out.print("you are senior");
	}
    }
}

/*
prompt the user to enter their age
  create a variable that reads the  users input

check if the user age is less than or equals to 12
print"You are a child"

check if the user age is equals to 13 or  less than  or equals to 19
print"You are a teenager"

check if the user age is equals to 20 or  less than  or equals to 59
print"You are an adult"

else" you are a senior"
*/





