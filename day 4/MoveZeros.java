import java.util.Arrays;

public class MoveZeros {

    
    public static void moveZerosToRight(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }

        
        int insertPos = 0; 
        
        
        for (int element : arr) {
            if (element != 0) {
                arr[insertPos] = element;
                insertPos++;
            }
        }
        
        
        while (insertPos < arr.length) {
            arr[insertPos] = 0;
            insertPos++;
        }
    }

    public static void main(String[] args) {
        int[] nums1 = {0, 1, 0, 3, 12};
        System.out.println("Original Array 1: " + Arrays.toString(nums1));
        moveZerosToRight(nums1);
        System.out.println("Array 1 after moving zeros: " + Arrays.toString(nums1)); 

        System.out.println("---");

        int[] nums2 = {4, 2, 4, 0, 0, 3, 0, 5, 1, 0};
        System.out.println("Original Array 2: " + Arrays.toString(nums2));
        moveZerosToRight(nums2);
        System.out.println("Array 2 after moving zeros: " + Arrays.toString(nums2)); 
    }
}
