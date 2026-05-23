// MERGE SORT

import java.util.*;

class Solution {
    public int[] mergeSort(int[] nums) {
        merge_sort(nums, 0, nums.length - 1);

        return nums;
    }

    public static void merge(int[] nums, int low, int mid, int high) {
        int left = low;
        int right = mid + 1;

        ArrayList<Integer> list = new ArrayList<>();

        while (left <= mid && right <= high) {
            if (nums[left] <= nums[right]) {
                list.add(nums[left++]);
            } else {
                list.add(nums[right++]);
            }
        }

        while (left <= mid) {
            list.add(nums[left++]);
        }

        while (right <= high) {
            list.add(nums[right++]);
        }

        for (int i = low; i <= high; i++) {
            nums[i] = list.get(i - low);
        }
    }

    public static void merge_sort(int[] nums, int low, int high) {
        if (low >= high) {
            return;
        }

        int mid = low + (high - low) / 2;

        merge_sort(nums, low, mid);
        merge_sort(nums, mid + 1, high);

        merge(nums, low, mid, high);
    }

    public static void main(String[] args) {
        Solution obj = new Solution();

        int[] nums = {7, 4, 1, 5, 3};

        System.out.println(Arrays.toString(obj.mergeSort(nums)));
    }
}