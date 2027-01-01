public class ComplexityAnalysis {
    public static void main(String[] args) {
        int n = 5;
        for (int i = 0; i < n; i++) {
            System.out.print(i+" ");
          }
          
          System.out.println();
        for (int j = 0; j < n; j++) {
                System.out.print(j+" ");
            }
            //  its time complexity will be o(n) its two separate loops that run n times each, 
            // but they are not nested, so the overall time complexity is still linear, O(n).
 
         System.out.println();
        for(int i = 0; i < n; i++) {
          for(int j = 0; j < i; j++) {
             System.out.print(i + j); }
          }
          // its o(n^2) because we have a nested loop. The outer loop runs n times and for each iteration of the outer loop, the inner loop runs i times, where i is the current iteration of the outer loop.
          //  Therefore, the total number of iterations is proportional to n * (n-1)/2, which simplifies to O(n^2).
   

          for(int i = 1; i < n; i = i * 2) {
           System.out.println(i);
           // its o(log n) because we are doubling the value of i in each iteration, which means that the number of iterations required to reach n is proportional to log(n).
}
      }

}