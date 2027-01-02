public class ArrayInsert {
    public static void main(String[] args) {
        int[] arr = new int[6];

        arr[0] = 10;
        arr[1] = 20;
        arr[2] = 30;
        arr[3] = 40;
        arr[4] = 50;
        int position = 2;
        int value = 25;

        for (int i = arr.length-1 ; i > position; i--) {
            arr[i] = arr[i - 1];



        }
           arr[position] = value;

        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
        //the time complexity of this code is O(n) because we are shifting elements in the array to make space for the new element. In the worst case, we may need to shift all elements in the array, which takes linear time proportional to the size of the array. Therefore, the overall time complexity is O(n).
    }
}
