
public class VariableTypes {

	public static void main(String[] args) {
		
		int age = 25;
		double height = 1.75;
		boolean isStudent = true;
		char grade = 'A';
		
		System.out.println("Age" + age);
		System.out.println("Height" + height);
		System.out.println("Is Student" + isStudent);
		System.out.println("Final Grade" + grade);
		
		int integerTestGrade = 40;
		double doubleTestGrade = integerTestGrade;
		System.out.println("Integer Test Grade" + integerTestGrade);
		System.out.println("Double Test Grade"+ doubleTestGrade);
		
		double doubleAssignment = 5.5;
		int integerAssignment = (int) doubleAssignment;
		System.out.println("Integer Assignment" + integerAssignment);
		System.out.println("Double Assignment" + doubleAssignment);
		
		double mathTest = 35, scienceTest = 42, englishTest = 20;
		int mathAssignment = 20, lateSubmission = 2;
		double mathScore = mathTest + mathAssignment;
		double scienceScore = scienceTest - lateSubmission;
		double englishScore = englishTest * 4;
		
		double averageScore = (mathScore + scienceScore + englishScore) / 3.0;
		
		System.out.println("Math Score: " + mathScore);
        System.out.println("Science Score: " + scienceScore);
        System.out.println("English Score: " + englishScore);
        System.out.println("Average Score: " + averageScore);
		
		double arabicScore = 90;
		arabicScore += 5; // Equivalent to: arabicScore = arabicScore + 5;
		arabicScore -= 3; // Equivalent to: arabicScore = arabicScore - 3;
		arabicScore *= 2; // Equivalent to: arabicScore = arabicScore * 2;
		arabicScore /= 4; // Equivalent to: arabicScore = arabicScore / 4;
		
		 System.out.println("The final value of arabicScore is: " + arabicScore);
    
		 int count = 0;
		 count++; // Equivalent to: count = count + 1;
		 count--; // Equivalent to: count = count - 1;
		 
		 System.out.println("Final value of count: " + count);
	}

}
