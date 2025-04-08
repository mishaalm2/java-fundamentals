public class PrintRange {
    public static void main(String[] args) {
        int start = 1; 
        int end = 10;  
        System.out.println("Printing numbers from " + start + " to " + end + ":");
        printRange(start, end);
    }

    public static void printRange(int current, int end) {
        if (current > end) {
            return; 
        }
        System.out.println(current); 
        printRange(current + 1, end); 
    }
}
