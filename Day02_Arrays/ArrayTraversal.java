public class  ArrayTraversal {
    public static void main(String[] args) {
        int[] array = {5,15, 25, 35, 45, 55};
        for(int i = 0; i < array.length; i++) {
            System.out.println( "Index " + i + ", Value: " + array[i] );
        }
        //The time complexity of this code is O(n) because we are traversing the entire array using a for loop that runs n times, 
        // where n is the length of the array. Each iteration of the loop takes constant time, so the overall time complexity is linear, O(n).
      
    }
 
}