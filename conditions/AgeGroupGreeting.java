public class AgeGroupGreeting {
    public static void main(String[] args) {

        int age = 21;
        String name = "Mishaal";

        if(name.isEmpty()){
            System.out.println("You didn't enter a name! ");
        }else{
            System.out.println("\n"+ "Hello " + name + "\n");
        }
        if (age >= 18) {
            System.out.println("You are an adult! ");
        }else if(age < 0){
            System.out.println("You do not exist! ");
        }else if(age == 0){
            System.out.println("You have just been born!");
        }else if(age > 12 || 17 < age)
            System.out.println("You are a teen! ");
        else {
            System.out.println("You are a child! ");

        }
    }
}
