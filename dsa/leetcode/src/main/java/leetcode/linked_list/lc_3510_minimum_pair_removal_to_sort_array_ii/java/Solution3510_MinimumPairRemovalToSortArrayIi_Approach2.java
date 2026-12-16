package leetcode.linked_list.lc_3510_minimum_pair_removal_to_sort_array_ii.java;

// Problem: Minimum Pair Removal to Sort Array II
// Approach 2/3: Tired of Scrolling Solutions? Read This One Last Time 😎
// Source: https://leetcode.com/problems/minimum-pair-removal-to-sort-array-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3510 - Minimum Pair Removal to Sort Array II (Hard)
 *
 * Given an array nums, you can perform the following operation any number of times:
 *
 * - Select the adjacent pair with the minimum sum in nums. If multiple such pairs exist, choose the
 * leftmost one.
 *
 * - Replace the pair with their sum.
 *
 * Return the minimum number of operations needed to make the array non-decreasing.
 *
 * An array is said to be non-decreasing if each element is greater than or equal to its previous element
 * (if it exists).
 *
 * Example 1:
 *
 * Input: nums = [5,2,3,1]
 *
 * Output: 2
 *
 * Explanation:
 *
 * - The pair (3,1) has the minimum sum of 4. After replacement, nums = [5,2,4].
 *
 * - The pair (2,4) has the minimum sum of 6. After replacement, nums = [5,6].
 *
 * The array nums became non-decreasing in two operations.
 *
 * Example 2:
 *
 * Input: nums = [1,2,2]
 *
 * Output: 0
 *
 * Explanation:
 *
 * The array nums is already sorted.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 10^5
 *
 * - -10^9 <= nums[i] <= 10^9
 */
public class Solution3510_MinimumPairRemovalToSortArrayIi_Approach2 {

    private static class Segment implements Comparable<Segment> {
        int index;
        long value;
        long mergeCost;
        Segment left;
        Segment right;

        Segment(int idx, long val) {
            index = idx;
            value = val;
        }

        @Override
        public int compareTo(Segment o) {
            if (right == null || o.right == null) {
                return right == null ? 1 : -1;
            }
            long diff = mergeCost - o.mergeCost;
            if (diff != 0) return diff < 0 ? -1 : 1;
            return index - o.index;
        }
    }

    public int minimumPairRemoval(int[] nums) {
        TreeSet<Segment> heap = new TreeSet<>();
        int violations = 0;

        Segment current = null;

        for (int i = 0; i < nums.length; i++) {
            Segment node = new Segment(i, nums[i]);

            if (current != null) {
                if (node.value < current.value) violations++;

                current.right = node;
                node.left = current;

                current.mergeCost = current.value + node.value;
                heap.add(current);
            }
            current = node;
        }

        heap.add(current);

        int operations = 0;

        while (violations > 0) {
            operations++;

            Segment best = heap.pollFirst();
            Segment next = best.right;

            if (next.value < best.value) violations--;

            best.value += next.value;
            best.mergeCost = best.value + (next.right != null ? next.right.value : 0);

            best.right = next.right;
            if (next.right != null) {
                if (next.right.value < next.value) violations--;
                next.right.left = best;
                if (best.value > next.right.value) violations++;
            }

            heap.remove(next);
            heap.add(best);

            Segment prev = best.left;
            if (prev != null) {
                heap.remove(prev);

                if (prev.value > prev.mergeCost - prev.value) violations--;
                if (prev.value > best.value) violations++;

                prev.mergeCost = prev.value + best.value;
                prev.right = best;

                heap.add(prev);
            }
        }

        return operations;
    }
}
