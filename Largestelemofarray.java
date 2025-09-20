
public class Largestelemofarray {
    public static void main(String[] args) {
        int[] arr = {21, 37, 73, 99, 65, 12};
        int largest = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > largest) {
                largest = arr[i];  
            }
        }
        System.out.println("The largest element in the array is: " + largest);
    }
}

