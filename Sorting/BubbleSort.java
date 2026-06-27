package Sorting;

import java.util.Arrays;

public class BubbleSort {

    public static void sort(int[] nums) {
        for (int i = 0; i < nums.length - 1; i++) {
            boolean swapped = false;

            for (int j = 0; j < nums.length - 1 - i; j++) {
                if (nums[j] > nums[j + 1]) {
                    // Swap adjacent elements if they are out of order.
                    int temp = nums[j];
                    nums[j] = nums[j + 1];
                    nums[j + 1] = temp;
                    swapped = true;
                }
            }

            // Stop early if array is already sorted.
            if (!swapped) {
                break;
            }
        }
    }

    public static void main(String[] args) {
        int[] nums = {5, 1, 4, 2, 8};
        sort(nums);

        System.out.println("Sorted: " + Arrays.toString(nums));
    }
}
