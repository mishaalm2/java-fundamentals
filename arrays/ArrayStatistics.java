public class ArrayStatistics {

	    public static void main(String[] args) {
	    	
	        int[] numbers = {5, 12, 3, 9, 9, 16, 1, 8, 4};

	        System.out.println("\nAverage: " + getAverage(numbers));
	        System.out.println("\nMin: " + getMin(numbers));
	        System.out.println("\nMax: " + getMax(numbers));
	        System.out.println("\nMode: " + getMode(numbers));
	        System.out.println("\nIndex of 8: " + linearSearch(numbers, 8));
	    }
	    
	    
	    public static double getAverage(int[] arr) {
	        double sum = 0;
	        for (int i = 0; i < arr.length; i++) {
	            sum += arr[i];
	        }
	        return sum / arr.length;
	    }
	    

	    public static int getMin(int[] arr) {
	        int min = arr[0];
	        for (int i = 1; i < arr.length; i++) {
	            if (arr[i] < min) {
	                min = arr[i];
	            }
	        }
	        return min;
	    }

	    public static int getMax(int[] arr) {
	        int max = arr[0];
	        for (int i = 1; i < arr.length; i++) {
	            if (arr[i] > max) {
	                max = arr[i];
	            }
	        }
	        return max;
	    }
	    
	    
	    public static int getMode(int[] arr) {
	        int mode = arr[0];
	        int maxCount = 0;
	        for (int i = 0; i < arr.length; i++) {
	            int count = 0;
	            for (int j = 0; j < arr.length; j++) {
	                if (arr[j] == arr[i]) {
	                    count++;
	                }
	            }
	            if (count > maxCount) {
	                maxCount = count;
	                mode = arr[i];
	            }
	        }
	        return mode;
	        
	        
	    }
	    public static int linearSearch(int[] arr, int target) {
	        for (int i = 0; i < arr.length; i++) {
	            if (arr[i] == target) {
	                return i;
	            }
	        }
	        return -1;
	    }
	}
