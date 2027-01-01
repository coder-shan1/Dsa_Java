public class ConstantTime {
    public static void main(String[] args) {
        int[] a = {1,2,3,4,5,6,7,8,9,10};

       //accessing the first element of array
        int first = a[0]; 
        System.out.println("First element: " + first);
        int last = a[a.length - 1];
        System.out.println("Last element: " + last);
    }
}
