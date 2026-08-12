import java.util.Scanner;
public class ActivityOne2 {
	
	public static final int PASSING_GRADE = 75;

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);

		
		String Name;
		int age;
		String Course;
		Double Height;
		int Midterm;
		int Final;

		
		System.out.println("==============================================");
		System.out.println("|\t     Student Information\t     |");
		System.out.println("|\t     Input Information here\t     |");
		System.out.println("==============================================");
		System.out.print("|Name of The student:");
		Name = input.nextLine();
		System.out.print("|Student's Course: ");
		Course = input.nextLine();
		System.out.print("|Student's Age: ");
		age = input.nextInt();
		System.out.print("|Student's Height: ");
		Height = input.nextDouble();
		System.out.print("|Student's Midterm Grade: ");
		Midterm = input.nextInt();
		System.out.print("|Student's Final Grade: ");
		Final = input.nextInt();
		System.out.println("==============================================");
		
		double Average = ((Midterm + Final)) / 2;

		System.out.println("==============================================");
		System.out.println("|\t     Student Information\t     |");
		System.out.println("==============================================");
		System.out.println("|Name of The student: " + Name);
		System.out.println("|Student's Age: " + age + " Years Old");
		System.out.println("|Student's Course: " + Course);
		System.out.println("|Student's Height: " + Height + "m");
		System.out.println("|Student's Midterm Grade: " + Midterm);
		System.out.println("|Student's Final Grade: " + Final);
		System.out.println("==============================================");
		
		if (Average >= PASSING_GRADE ) {
			
			System.out.println("|Grade: " + Average);
			System.out.println("|Remarks: Passed");
		}
		else {
			System.out.println("|Grade: " + Average);
			System.out.println("|Remarks: Failed");
			
		}
	System.out.println("==============================================");	


		
		
		
		
	}

}
