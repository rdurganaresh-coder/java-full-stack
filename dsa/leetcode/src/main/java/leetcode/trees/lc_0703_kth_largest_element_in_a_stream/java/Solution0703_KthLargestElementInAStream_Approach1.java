package leetcode.trees.lc_0703_kth_largest_element_in_a_stream.java;

// Problem: Kth Largest Element in a Stream
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/kth-largest-element-in-a-stream/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #703 - Kth Largest Element in a Stream (Easy)
 *
 * You are part of a university admissions office and need to keep track of the kth highest test score from
 * applicants in real-time. This helps to determine cut-off marks for interviews and admissions dynamically
 * as new applicants submit their scores.
 *
 * You are tasked to implement a class which, for a given integer k, maintains a stream of test scores and
 * continuously returns the kth highest test score after a new score has been submitted. More specifically,
 * we are looking for the kth highest score in the sorted list of all scores.
 *
 * Implement the KthLargest class:
 *
 * - KthLargest(int k, int[] nums) Initializes the object with the integer k and the stream of test scores nums.
 *
 * - int add(int val) Adds a new test score val to the stream and returns the element representing the k^th
 * largest element in the pool of test scores so far.
 *
 * Example 1:
 *
 * Input:
 *
 * ["KthLargest", "add", "add", "add", "add", "add"]
 *
 * [[3, [4, 5, 8, 2]], [3], [5], [10], [9], [4]]
 *
 * Output: [null, 4, 5, 5, 8, 8]
 *
 * Explanation:
 *
 * KthLargest kthLargest = new KthLargest(3, [4, 5, 8, 2]);
 *
 * kthLargest.add(3); // return 4
 *
 * kthLargest.add(5); // return 5
 *
 * kthLargest.add(10); // return 5
 *
 * kthLargest.add(9); // return 8
 *
 * kthLargest.add(4); // return 8
 *
 * Example 2:
 *
 * Input:
 *
 * ["KthLargest", "add", "add", "add", "add"]
 *
 * [[4, [7, 7, 7, 7, 8, 3]], [2], [10], [9], [9]]
 *
 * Output: [null, 7, 7, 7, 8]
 *
 * Explanation:
 *
 * KthLargest kthLargest = new KthLargest(4, [7, 7, 7, 7, 8, 3]);
 *
 * kthLargest.add(2); // return 7
 *
 * kthLargest.add(10); // return 7
 *
 * kthLargest.add(9); // return 7
 *
 * kthLargest.add(9); // return 8
 *
 * Constraints:
 *
 * - 0 <= nums.length <= 10^4
 *
 * - 1 <= k <= nums.length + 1
 *
 * - -10^4 <= nums[i] <= 10^4
 *
 * - -10^4 <= val <= 10^4
 *
 * - At most 10^4 calls will be made to add.
 */
public class Solution0703_KthLargestElementInAStream_Approach1 {
    class KthLargest {
    
        List<Integer> stream;
        int k;
    
        public KthLargest(int k, int[] nums) {
            stream = new ArrayList<Integer>(nums.length);
            this.k = k;
    
            for (int num : nums) {
                stream.add(num);
            }
    
            Collections.sort(stream);
        }
    
        public int add(int val) {
            int index = getIndex(val);
            // Add val to correct position
            stream.add(index, val);
            return stream.get(stream.size() - k);
        }
    
        private int getIndex(int val) {
            int left = 0;
            int right = stream.size() - 1;
            while (left <= right) {
                int mid = (left + right) / 2;
                int midElement = stream.get(mid);
                if (midElement == val) return mid;
                if (midElement > val) {
                    // Go to left half
                    right = mid - 1;
                } else {
                    // Go to right half
                    left = mid + 1;
                }
            }
            return left;
        }
    }
}
