package exercises.exercise1464;

// Exercise - Maximum Product of Two Elements in an Array

public class Solution {
    // Solutions

    // // The simple one
    // public int maxProduct(int[] nums) {
    //     Arrays.sort(nums);
    //     int product = (nums[nums.length-1] - 1)*(nums[nums.length-2] - 1);
    //     return product;
    // }

    // The hardest one
    public int maxProduct(int[] nums) {
        int product = 0;
        for(int i = 0; i < nums.length; i++){
            for (int j = i + 1; j < nums.length; j++) {
                product = Math.max(product, (nums[i] - 1) * (nums[j] - 1));
            }
        }
        return product;
    }
}