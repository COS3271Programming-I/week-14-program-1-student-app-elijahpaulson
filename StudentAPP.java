package TeacherAPP;
import java.util.Scanner;

public class StudentAPP {
	static Scanner userinput = new Scanner(System.in);

	public static void main(String[] args) {
		Student student=new Student();
		// create the student instance and insert all the information
		System.out.print("Enter a person's first name");
		student.firstname=userinput.nextLine();
		System.out.print("Enter their last name");
		student.lastname=userinput.nextLine();
		System.out.print("Enter their gender (male or female)");
		student.gender=userinput.nextLine();
		System.out.print("Enter their age (integer)");
		student.age=userinput.nextInt();
		System.out.print("Enter their weight (lbs)");
		student.weight=userinput.nextDouble();
		System.out.print("Enter their height (in)");
		student.height=userinput.nextDouble();
		userinput.nextLine();
		System.out.print("Enter their ethnicity");
		student.ethnicgroup=userinput.nextLine();
		System.out.print("Enter their religion");
		student.religion=userinput.nextLine();
		System.out.print("Enter their major.");
		student.major=userinput.nextLine();
		System.out.print("Enter their class rank. (Freshman, Sophomore, etc.)");
		student.classrank=userinput.nextLine();
		System.out.print("Enter their student email.");
		student.studentemail=userinput.nextLine();
		// allow the user to choose different actions to take and execute/ display the results
		while (true) {
			System.out.print("\nWould you like to 1: Go to class, \n2: Eat something, "
					+ "3: Get your age, \n4: Get your ethnicity, 5: Get your religion, "
					+ "or \n6: Get your gender?");
			String number=userinput.nextLine();
			if (number.equals("1")) {
				System.out.print(student.gotoclass());
			}
			else if (number.equals("2")) {
				System.out.print(student.eating(student.firstname));
			}
			else if (number.equals("3")) {
				System.out.print("Your age is: "+ student.age+"\n");
			}
			else if (number.equals("4")) {
				System.out.print("Your ethnicity is: "+ student.ethnicgroup+"\n");
			}
			else if (number.equals("5")) {
				System.out.print("Your religion is: "+ student.religion+"\n");
			}
			else if (number.equals("6")) {
				System.out.print("Your gender is: "+ student.gender+"\n");
			}
			else {
				break;
			}
			
		}
	}
}
