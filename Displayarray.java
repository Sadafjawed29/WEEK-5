
public class Displayarray {
    public static void main(String[] args) {
        int[] arr = new int[10]; 
        for (int i = 0; i < arr.length; i++) {
            arr[i] = (i + 1) * 10;
        }
        System.out.println("Array elements are:");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}

    
    

