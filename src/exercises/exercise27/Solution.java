package exercises.exercise27;

// Exercise - Remove Element

public class Solution {
    public int removeElement(int[] nums, int val) {
        int length = 0;
        int valRepeat = 0;
        for (int i : nums) {
            if(i == val) valRepeat ++; length++;
        }
        if (valRepeat != 0) {
            for (int i = 0; i < nums.length; i++) {
                if(valRepeat == 0) break;
                else if (nums[i] == val){
                    repositionRight(nums, i--);
                    valRepeat--;
                }
            }
        }
        return length;
    }
    public void repositionRight(int[] nums, int index){
        for (int i = index; i < nums.length - 1; i++) {
            int aux = nums[i];
            nums[i] = nums[i + 1];
            nums[i + 1] = aux;
        }
    }
}
