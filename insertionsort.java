// INSERTION SORT

import java.util.Arrays;

class Solution {
    public int[] insertionSort(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            int j = i;

            while (j > 0 && nums[j - 1] > nums[j]) {
                int temp = nums[j - 1];
                nums[j - 1] = nums[j];
                nums[j] = temp;

                j--;
            }
        }

        return nums;
    }

    public static void main(String[] args) {
        Solution obj = new Solution();

        int[] nums = {7, 4, 1, 5, 3};

        System.out.println(Arrays.toString(obj.insertionSort(nums)));
    }
}