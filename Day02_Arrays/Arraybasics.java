
public class Arraybasics {
    public static void main(String[]args){
        int Array[]= {10,20,30,40,50};
        int l = Array.length;
        int firstElement = Array[0];
        int thirdElement = Array[2];
        int lastElement = Array[Array.length-1];
        System.out.println("First Element of the array is: "+firstElement);
        System.out.println("Third Element of the array is: "+thirdElement);
        System.out.println("Length of the array is: "+l);
        System.out.println("Last Element of the array is: "+lastElement);
    }
    // The time complexity of this code is O(1) because we are accessing specific elements of the array using their indices, which takes constant time regardless of the size of the array.
    // The length of the array is also accessed in constant time. Therefore, the overall time complexity is O(1).
    
}
