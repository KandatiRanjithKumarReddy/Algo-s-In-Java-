// BUBBLE SORT

import java.util.Arrays;

public class bubblesort {

    public int[] bubbleSort(int[] nums) {
        int n = nums.length;

        for (int i = n - 1; i >= 1; i--) {
            for (int j = 0; j <= i - 1; j++) {
                if (nums[j] > nums[j + 1]) {
                    int temp = nums[j + 1];
                    nums[j + 1] = nums[j];
                    nums[j] = temp;
                }
            }
        }

        return nums;
    }

    public static void main(String[] args) {
        bubblesort obj = new bubblesort();

        int[] nums = {7, 4, 1, 5, 3};

        System.out.println(Arrays.toString(obj.bubbleSort(nums)));
    }
}
