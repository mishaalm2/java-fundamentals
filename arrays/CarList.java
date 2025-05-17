import java.util.Vector;

public class CarList {
    public static void main(String[] args) {
        Vector<String> cars = new Vector<>();
        cars.add("Toyota");
        cars.add("Honda");
        cars.add("Ford");

        cars.remove("Toyota");
        cars.add(0, "Nissan");

        for (String car : cars) {
            System.out.println(car);
        }
    }
}
