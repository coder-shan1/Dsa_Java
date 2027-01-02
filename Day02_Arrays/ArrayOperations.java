public class ArrayOperations {
    public static void main(String[] args) {
        int[] arr = {25, 10, 45, 5, 30, 60};
        int sum = arr[0];
        int max = arr[0];
        int min = arr[0];
        for(int i = 1; i < arr.length; i++) {
          sum += arr[i];
          if (arr[i] > max){
            max = arr[i];
          }
          if (arr[i]<min){
            min  = arr[i];
          }
          
        }
        System.out.println("Sum: " + sum);
        System.out.println("Maximum: " + max);
        System.out.println("Minimum: " + min);
    }
    
}
