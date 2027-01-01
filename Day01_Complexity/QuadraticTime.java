public class QuadraticTime {
    public static void main(String[] args) {
        int[] numbers = {1,2,3};

    // Its n^2 complexity because we have a nested loop. The outer loop runs n times and for each iteration of the outer loop, the inner loop runs n times as well. Therefore, the total number of iterations is n * n = n^2.
     System.err.println("All pairs are");
    for(int i = 0; i < numbers.length; i++) {
            for(int j = 0; j < numbers.length; j++) {
               
                System.out.println( numbers[i] + ", " + numbers[j]);
            }
        }

    
}}
