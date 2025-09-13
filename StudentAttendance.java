import java.util.Scanner;

  public class StudentAttendance{
     public static void main(String[] args){
         
	Scanner input = new Scanner(System.in);
	
	System.out.print("Enter your attendance percentage : ");
	int attend = input.nextInt();
	
	System.out.print("Enter your average score : ");
	int score = input.nextInt();


	if(attend >= 75 && score >= 75){
	 System.out.print("Eligible");
	}

	else{
	 System.out.print("Not Eligible");
	}
    }
}

/* Student record
   prompt the user to enter their attendance percentage
  create a variable that reads the  users input

prompt the user to enter their average score
  create a variable that reads the  users input

 check if their attendance record and aaverage score  is greater than or equals to 75 
  print "Eligible"

else"not eligible"

*/