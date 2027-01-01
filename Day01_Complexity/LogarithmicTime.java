public class LogarithmicTime {
    public static void main(String[] args) {
        int sortedArray[]= {10,20,25,31,33,67,89,90,92,97,100};
        int target = 67;
        int low = 0;
        int high = sortedArray.length - 1;
        //this is Logarithmic time complexity because we are dividing the search space in half with each iteration. The number of iterations required to find the target element is proportional to log(n), where n is the size of the array.

        while(low <= high) {
            int mid = low + (high - low) / 2;

            if(sortedArray[mid] == target) {
                System.out.println("Element found at index: " + mid);
                break;
            } else if(sortedArray[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
    }
}
