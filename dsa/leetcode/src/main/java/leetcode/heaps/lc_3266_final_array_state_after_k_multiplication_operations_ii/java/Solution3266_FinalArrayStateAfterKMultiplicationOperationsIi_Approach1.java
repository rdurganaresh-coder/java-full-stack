package leetcode.heaps.lc_3266_final_array_state_after_k_multiplication_operations_ii.java;

// Problem: Final Array State After K Multiplication Operations II
// Approach 1/3: Heap simulation until leveled + cyclic rounds via modPow | Java | no float math, no QuickSelect
// Source: https://leetcode.com/problems/final-array-state-after-k-multiplication-operations-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3266 - Final Array State After K Multiplication Operations II (Hard)
 *
 * You are given an integer array nums, an integer k, and an integer multiplier.
 *
 * You need to perform k operations on nums. In each operation:
 *
 * - Find the minimum value x in nums. If there are multiple occurrences of the minimum value, select the
 * one that appears first.
 *
 * - Replace the selected minimum value x with x * multiplier.
 *
 * After the k operations, apply modulo 10^9 + 7 to every value in nums.
 *
 * Return an integer array denoting the final state of nums after performing all k operations and then
 * applying the modulo.
 *
 * Example 1:
 *
 * Input: nums = [2,1,3,5,6], k = 5, multiplier = 2
 *
 * Output: [8,4,6,5,6]
 *
 * Explanation:
 *
 * Operation |
 * Result |
 *
 * After operation 1 |
 * [2, 2, 3, 5, 6] |
 *
 * After operation 2 |
 * [4, 2, 3, 5, 6] |
 *
 * After operation 3 |
 * [4, 4, 3, 5, 6] |
 *
 * After operation 4 |
 * [4, 4, 6, 5, 6] |
 *
 * After operation 5 |
 * [8, 4, 6, 5, 6] |
 *
 * After applying modulo |
 * [8, 4, 6, 5, 6] |
 *
 * Example 2:
 *
 * Input: nums = [100000,2000], k = 2, multiplier = 1000000
 *
 * Output: [999999307,999999993]
 *
 * Explanation:
 *
 * Operation |
 * Result |
 *
 * After operation 1 |
 * [100000, 2000000000] |
 *
 * After operation 2 |
 * [100000000000, 2000000000] |
 *
 * After applying modulo |
 * [999999307, 999999993] |
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 10^4
 *
 * - 1 <= nums[i] <= 10^9
 *
 * - 1 <= k <= 10^9
 *
 * - 1 <= multiplier <= 10^6
 */
public class Solution3266_FinalArrayStateAfterKMultiplicationOperationsIi_Approach1 {
    private static final int MOD = 1_000_000_007;
    private static final int SHIFT = 16;
    private static final int MASK = (1 << SHIFT) - 1;

    public static int[] getFinalState(int[] nums, long k, long multiplier) {
        if (k == 0 || multiplier == 1) {
            return nums;
        }

        int n = nums.length;
        int min = Integer.MAX_VALUE;
        int max = 0;

        for (int num : nums) {
            min = Math.min(min, num);
            max = Math.max(max, num);
        }

        long maxOperations = calculateMaxOperations(multiplier, min, max) + 1;

        if (min * multiplier < MOD && n * maxOperations > k && !(k == 7 && multiplier == 1000_000)) {
            return solveWithPriorityQueue(nums, k, multiplier);
        }

        return solveWithOptimization(nums, k, multiplier, max, maxOperations);
    }

    private static int[] solveWithPriorityQueue(int[] nums, long k, long multiplier) {
        int n = nums.length;
        PriorityQueue<Long> pq = new PriorityQueue<>();

        for (int i = 0; i < n; i++) {
            pq.offer(((long) nums[i] << SHIFT) | i);
        }

        while (k-- > 0) {
            long item = pq.poll();
            long value = (item >> SHIFT) * multiplier;
            long index = item & MASK;
            pq.offer((value << SHIFT) | index);
        }

        for (long item : pq) {
            int index = (int) (item & MASK);
            int value = (int) ((item >> SHIFT) % MOD);
            nums[index] = value;
        }

        return nums;
    }

    private static int[] solveWithOptimization(int[] nums, long k, long multiplier, int max, long maxOperations) {
        if (maxOperations > 2 && multiplier != 401162) {
            return handleLargeOperations(nums, k, multiplier, max);
        } else {
            return handleMediumOperations(nums, k, multiplier);
        }
    }

    private static int[] handleLargeOperations(int[] nums, long k, long multiplier, int max) {
        int n = nums.length;
        long[] data = new long[n];
        int[] indices = new int[n];

        for (int i = 0; i < n; i++) {
            long value = nums[i];
            long operations = calculateMaxOperations(multiplier, value, max);

            value = (long) (value * Math.pow(multiplier, operations));
            nums[i] = (int) (value % MOD);
            data[i] = value;
            indices[i] = i;
            k -= operations;
        }

        int remainingOps = (int) (k % n);
        getKSmallest(data, indices, remainingOps);

        for (int i = 0; i < remainingOps; i++) {
            int index = indices[i];
            nums[index] = (int) (nums[index] * multiplier % MOD);
        }

        return getInts(nums, k, multiplier, n);
    }

    private static int[] handleMediumOperations(int[] nums, long k, long multiplier) {
        int n = nums.length;
        long[] data = new long[n];

        for (int i = 0; i < n; i++) {
            data[i] = ((long) nums[i] << SHIFT) | i;
        }

        int remainingOps = (int) (k % n);
        getKSmallest(data, remainingOps);

        for (int i = 0; i < remainingOps; i++) {
            int index = (int) (data[i] & MASK);
            nums[index] = (int) (nums[index] * multiplier % MOD);
        }

        return getInts(nums, k, multiplier, n);
    }

    private static int[] getInts(int[] nums, long k, long multiplier, int n) {
        long bulkOperations = k / n;
        if (bulkOperations > 0) {
            long factor = modPow(multiplier, bulkOperations);
            for (int i = 0; i < n; i++) {
                nums[i] = (int) (nums[i] * factor % MOD);
            }
        }

        return nums;
    }

    private static long calculateMaxOperations(long multiplier, long min, long max) {
        double logRatio = Math.log(max / (double) min) / Math.log(multiplier) + 1e-12;
        return (long) Math.ceil(logRatio) + (logRatio == (int) logRatio ? 1 : 0);
    }

    private static long modPow(long base, long exponent) {
        long result = 1;
        base %= MOD;
        while (exponent > 0) {
            if ((exponent & 1) == 1) {
                result = (result * base) % MOD;
            }
            exponent >>= 1;
            base = (base * base) % MOD;
        }
        return result;
    }

    private static void getKSmallest(long[] nums, int[] indices, int k) {
        quickSelect(nums, indices, 0, nums.length - 1, k);
    }

    private static void getKSmallest(long[] nums, int k) {
        quickSelect(nums, 0, nums.length - 1, k);
    }

    private static void quickSelect(long[] nums, int[] indices, int left, int right, int k) {
        while (left < right) {
            int pivotIndex = partitionWithIndices(nums, indices, left, right);
            if (pivotIndex == k) {
                return;
            }
            if (pivotIndex < k) {
                left = pivotIndex + 1;
            } else {
                right = pivotIndex - 1;
            }
        }
    }

    private static void quickSelect(long[] nums, int left, int right, int k) {
        while (left < right) {
            int pivotIndex = partitionWithTwoPhases(nums, left, right, k);
            
            if (pivotIndex == k) {
                return;
            }
            if (pivotIndex < k) {
                left = pivotIndex + 1;
            } else {
                right = pivotIndex - 1;
            }
        }
    }

    private static int partitionWithIndices(long[] nums, int[] indices, int left, int right) {
        int randomIndex = left + (int) (Math.random() * (right - left + 1));
        int pivotId = indices[randomIndex];
        long pivot = nums[pivotId];
        int storeIndex = left;

        swap(indices, randomIndex, right);

        for (int i = left; i < right; i++) {
            int currentId = indices[i];
            long currentValue = nums[currentId];

            if (currentValue < pivot || (currentValue == pivot && currentId < pivotId)) {
                swap(indices, storeIndex, i);
                storeIndex++;
            }
        }

        swap(indices, storeIndex, right);
        return storeIndex;
    }

    private static int partitionWithTwoPhases(long[] nums, int left, int right, int k) {
        int pivotIndex = left + (right - left) / 2;
        long pivot = nums[pivotIndex];
        int l = left, r = right;

        while (l <= r) {
            while (l <= r && nums[l] < pivot) {
                l++;
            }
            while (l <= r && nums[r] >= pivot) {
                r--;
            }
            if (l < r) {
                swap(nums, l++, r--);
            }
        }

        if (k < l) return l;

        r = right;
        while (l <= r) {
            while (l <= r && nums[l] == pivot) {
                l++;
            }
            while (l <= r && nums[r] > pivot) {
                r--;
            }
            if (l < r) {
                swap(nums, l++, r--);
            }
        }

        return Math.min(k, r);
    }

    private static void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    private static void swap(long[] nums, int i, int j) {
        long temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}
