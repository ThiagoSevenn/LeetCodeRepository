package exercises.exercise4;

import java.util.Arrays;

// Exercise - Median of Two Sorted Arrays

public class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int length = nums1.length + nums2.length;
        int[] mergedArray = new int[length];
        for (int i = 0; i < mergedArray.length; i++) {
            if (i <= nums1.length - 1) mergedArray[i] = nums1[i] ;
            else mergedArray[i] = nums2[i - nums1.length];
        }
        Arrays.sort(mergedArray);
        return ((length % 2) == 1) ? mergedArray[length / 2] : (mergedArray[(length / 2) - 1] + mergedArray[length / 2]) / 2.0; 
    }
}
