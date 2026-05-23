import java.util.Arrays;
class Solution {
    public int[] selectionSort(int[] nums) {
        int n = nums.length;

        for (int i = 0; i <= n - 2; i++) {
            int min = i;

            for (int j = i + 1; j <= n - 1; j++) {
                if (nums[j] < nums[min]) {
                    min = j;
                }
            }

            int temp = nums[min];
            nums[min] = nums[i];
            nums[i] = temp;
        }

        return nums;
    }

    public static void main(String[] args) {
        Solution obj = new Solution();

        int[] nums = {7, 4, 1, 5, 3};

        System.out.println(Arrays.toString(obj.selectionSort(nums)));
    }
}