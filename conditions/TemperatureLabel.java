public class TemperatureLabel {
    public static void main(String[] args) {
        int[] temperatures = {5, 12, 35, 28, 9, 40, 15};
        for (int temp : temperatures) {
            if (temp >= 35) {
                System.out.println(temp + " is hot");
            } else if (temp < 10) {
                System.out.println(temp + " is cold");
            } else {
                System.out.println(temp + " is moderate");
            }
        }
    }
}
