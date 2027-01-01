public class LinearTime {
    public static void main(String[] args) {
        int[] a = {1,2,3,4,5,6,7,8,9,10};
        int sum = 0;

        //iterating through the array
        for(int i = 0; i < a.length; i++) {
            System.out.println("Element at index " + i + ": " + a[i]);
            sum += a[i];
        }
        System.out.println("Sum of all elements: " + sum);
    }
}
