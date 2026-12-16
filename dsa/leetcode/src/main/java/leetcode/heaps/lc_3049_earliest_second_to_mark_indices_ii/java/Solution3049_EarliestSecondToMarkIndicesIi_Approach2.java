package leetcode.heaps.lc_3049_earliest_second_to_mark_indices_ii.java;

// Problem: Earliest Second to Mark Indices II
// Approach 2/2: GreedyProblem
// Source: https://leetcode.com/problems/earliest-second-to-mark-indices-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3049 - Earliest Second to Mark Indices II (Hard)
 *
 * You are given two 1-indexed integer arrays, nums and, changeIndices, having lengths n and m, respectively.
 *
 * Initially, all indices in nums are unmarked. Your task is to mark all indices in nums.
 *
 * In each second, s, in order from 1 to m (inclusive), you can perform one of the following operations:
 *
 * - Choose an index i in the range [1, n] and decrement nums[i] by 1.
 *
 * - Set nums[changeIndices[s]] to any non-negative value.
 *
 * - Choose an index i in the range [1, n], where nums[i] is equal to 0, and mark index i.
 *
 * - Do nothing.
 *
 * Return an integer denoting the earliest second in the range [1, m] when all indices in nums can be marked
 * by choosing operations optimally, or -1 if it is impossible.
 *
 * Example 1:
 *
 * Input: nums = [3,2,3], changeIndices = [1,3,2,2,2,2,3]
 * Output: 6
 * Explanation: In this example, we have 7 seconds. The following operations can be performed to mark all
 * indices:
 * Second 1: Set nums[changeIndices[1]] to 0. nums becomes [0,2,3].
 * Second 2: Set nums[changeIndices[2]] to 0. nums becomes [0,2,0].
 * Second 3: Set nums[changeIndices[3]] to 0. nums becomes [0,0,0].
 * Second 4: Mark index 1, since nums[1] is equal to 0.
 * Second 5: Mark index 2, since nums[2] is equal to 0.
 * Second 6: Mark index 3, since nums[3] is equal to 0.
 * Now all indices have been marked.
 * It can be shown that it is not possible to mark all indices earlier than the 6th second.
 * Hence, the answer is 6.
 *
 * Example 2:
 *
 * Input: nums = [0,0,1,2], changeIndices = [1,2,1,2,1,2,1,2]
 * Output: 7
 * Explanation: In this example, we have 8 seconds. The following operations can be performed to mark all
 * indices:
 * Second 1: Mark index 1, since nums[1] is equal to 0.
 * Second 2: Mark index 2, since nums[2] is equal to 0.
 * Second 3: Decrement index 4 by one. nums becomes [0,0,1,1].
 * Second 4: Decrement index 4 by one. nums becomes [0,0,1,0].
 * Second 5: Decrement index 3 by one. nums becomes [0,0,0,0].
 * Second 6: Mark index 3, since nums[3] is equal to 0.
 * Second 7: Mark index 4, since nums[4] is equal to 0.
 * Now all indices have been marked.
 * It can be shown that it is not possible to mark all indices earlier than the 7th second.
 * Hence, the answer is 7.
 *
 * Example 3:
 *
 * Input: nums = [1,2,3], changeIndices = [1,2,3]
 * Output: -1
 * Explanation: In this example, it can be shown that it is impossible to mark all indices, as we don't have
 * enough seconds.
 * Hence, the answer is -1.
 *
 * Constraints:
 *
 * - 1 <= n == nums.length <= 5000
 *
 * - 0 <= nums[i] <= 10^9
 *
 * - 1 <= m == changeIndices.length <= 5000
 *
 * - 1 <= changeIndices[i] <= n
 */
public class Solution3049_EarliestSecondToMarkIndicesIi_Approach2 {

    int n, m;
    int[] nums;
    int[] change;
public boolean check(int mid){
//Works as min-Heap(Ordered Set)
    TreeSet<int[]> pq = new TreeSet<>(
        (a, b) -> {
            if (a[0] != b[0]) return Integer.compare(a[0], b[0]);
            return Integer.compare(a[1], b[1]);
        }
    );
  //marking first occureneces in changeIndices array for every ele
    HashMap<Integer, Integer> first = new HashMap<>();

    for (int i = 0; i <= mid; i++) {
        if (!first.containsKey(change[i] - 1)) {
            first.put(change[i] - 1, i);
        }
    }
    //it stores the indices of nums array at index = it s first occ in changeindices array.
    int[] arr = new int[mid + 1];
    Arrays.fill(arr, -1); // -1 denotes spaces which will be used to mark the indices which has been already made 0 after 2nd operation.

    for (Map.Entry<Integer, Integer> e : first.entrySet()) {
        arr[e.getValue()] = e.getKey();
    }

    int c = 0;
    for (int i = mid; i >= 0; i--) {
        //Spaces and 0-valued nums element.
        if (arr[i] == -1 || nums[arr[i]] == 0) {
            c++;
            continue;
        }
         // can be marked 0.
        if (c > 0) {
            c--;
            pq.add(new int[]{nums[arr[i]], arr[i]});
        }
        //no spaces in front to mark 0;
         else {
            // check if we should replace the already marked one with the curr index, to form most optimal set of elements in pq.
            if (!pq.isEmpty()) {
                if (nums[arr[i]] <= pq.first()[0]) {
                    c++;
                } else {
                    c++;
                    pq.pollFirst();
                    pq.add(new int[]{nums[arr[i]], arr[i]});
                }
            } else {
                c++;
            }
        }
    }
 // the indices which are marked, through 2nd op.
    boolean[] used = new boolean[n];
    for (int[] p : pq) {
        used[p[1]] = true;
    }
  // all 2nd op one req 2 op to get marked.
    long val = (long) pq.size() * 2;
    for (int i = 0; i < n; i++) {
        if (!used[i]) {
            val += nums[i] + 1;
        }
    }
   // if req cost is <= total places or seconds.
    return val <= mid + 1;
}

    public int earliestSecondToMarkIndices(int[] nums, int[] changeIndices) {
        this.n = nums.length;
        this.m = changeIndices.length;
        this.nums = nums;
        this.change = changeIndices;

        int L = 0;
        int R = m - 1;
        int ans = -1;

        while (L <= R) {
            int mid = (L + R) >>> 1;
            if (check(mid)) {
                ans = mid;
                R = mid - 1;
            } else {
                L = mid + 1;
            }
        }
        if(ans == -1)
        return ans;
        return ans+1;
    }

}
