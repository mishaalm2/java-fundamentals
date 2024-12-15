public class StudentGrades {
    public static void main(String[] args) {
        
        double Math = 80.5;
        double Computer = 90.0;
        double Arabic = 77.8;
        char Grade = 'B';
        boolean Student = true;

        
        double average = (Math + Computer + Arabic) / 3;

       
        System.out.println("Math Grade: " + Math);
        System.out.println("Computer Grade: " + Computer);
        System.out.println("Arabic Grade: " + Arabic);
        System.out.println("Average Grade: " + average);
        System.out.println("Character Grade: " + Grade);
        System.out.println("Is Student: " + Student);
    }
}
