public class GradePassFail {
    public static void main(String[] args) {
        int[] grades = {75, 59, 102, -5, 88, 45, 60, 100, 61, 77};  // Example grades

        for (int grade : grades) {
            if (grade >= 60 && grade <= 100) {
                System.out.println("GradePassFail " + grade + ": Pass");
            } else if (grade < 60 && grade >= 0) {
                System.out.println("GradePassFail " + grade + ": Fail");
            } else {
                System.out.println("GradePassFail " + grade + ": Invalid");
            }
        }
    }
}
