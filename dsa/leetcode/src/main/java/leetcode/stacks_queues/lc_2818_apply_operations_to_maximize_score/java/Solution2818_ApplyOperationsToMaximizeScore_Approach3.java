package leetcode.stacks_queues.lc_2818_apply_operations_to_maximize_score.java;

// Problem: Apply Operations to Maximize Score
// Approach 3/3: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART 
// Source: https://leetcode.com/problems/apply-operations-to-maximize-score/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2818 - Apply Operations to Maximize Score (Hard)
 *
 * You are given an array nums of n positive integers and an integer k.
 *
 * Initially, you start with a score of 1. You have to maximize your score by applying the following
 * operation at most k times:
 *
 * - Choose any non-empty subarray nums[l, ..., r] that you haven't chosen previously.
 *
 * - Choose an element x of nums[l, ..., r] with the highest prime score. If multiple such elements exist,
 * choose the one with the smallest index.
 *
 * - Multiply your score by x.
 *
 * Here, nums[l, ..., r] denotes the subarray of nums starting at index l and ending at the index r, both
 * ends being inclusive.
 *
 * The prime score of an integer x is equal to the number of distinct prime factors of x. For example, the
 * prime score of 300 is 3 since 300 = 2 * 2 * 3 * 5 * 5.
 *
 * Return the maximum possible score after applying at most k operations.
 *
 * Since the answer may be large, return it modulo 10^9 + 7.
 *
 * Example 1:
 *
 * Input: nums = [8,3,9,3,8], k = 2
 * Output: 81
 * Explanation: To get a score of 81, we can apply the following operations:
 * - Choose subarray nums[2, ..., 2]. nums[2] is the only element in this subarray. Hence, we multiply the
 * score by nums[2]. The score becomes 1 * 9 = 9.
 * - Choose subarray nums[2, ..., 3]. Both nums[2] and nums[3] have a prime score of 1, but nums[2] has the
 * smaller index. Hence, we multiply the score by nums[2]. The score becomes 9 * 9 = 81.
 * It can be proven that 81 is the highest score one can obtain.
 *
 * Example 2:
 *
 * Input: nums = [19,12,14,6,10,18], k = 3
 * Output: 4788
 * Explanation: To get a score of 4788, we can apply the following operations:
 * - Choose subarray nums[0, ..., 0]. nums[0] is the only element in this subarray. Hence, we multiply the
 * score by nums[0]. The score becomes 1 * 19 = 19.
 * - Choose subarray nums[5, ..., 5]. nums[5] is the only element in this subarray. Hence, we multiply the
 * score by nums[5]. The score becomes 19 * 18 = 342.
 * - Choose subarray nums[2, ..., 3]. Both nums[2] and nums[3] have a prime score of 2, but nums[2] has the
 * smaller index. Hence, we multipy the score by nums[2]. The score becomes 342 * 14 = 4788.
 * It can be proven that 4788 is the highest score one can obtain.
 *
 * Constraints:
 *
 * - 1 <= nums.length == n <= 10^5
 *
 * - 1 <= nums[i] <= 10^5
 *
 * - 1 <= k <= min(n * (n + 1) / 2, 10^9)
 */
public class Solution2818_ApplyOperationsToMaximizeScore_Approach3 {
    static final int MOD = 1000000007;
    static final int MX = 100001;
    int[] primeFactors = new int[MX];

    public Solution2818_ApplyOperationsToMaximizeScore_Approach3() {
        precomputePrimeFactors();
    }

    private void precomputePrimeFactors() {
        for (int i = 2; i < MX; i++) {
            if (primeFactors[i] == 0) {
                for (int j = i; j < MX; j += i) {
                    primeFactors[j]++;
                }
            }
        }
    }

    public int maximumScore(int[] nums, int k) {
        int n = nums.length;
        int[] left = new int[n];
        int[] right = new int[n];
        Arrays.fill(left, -1);
        Arrays.fill(right, n);
        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && primeFactors[nums[stack.peek()]] < primeFactors[nums[i]]) {
                right[stack.pop()] = i;
            }
            if (!stack.isEmpty()) {
                left[i] = stack.peek();
            }
            stack.push(i);
        }

        List<int[]> elements = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            elements.add(new int[]{nums[i], left[i], right[i], i});
        }
        elements.sort((a, b) -> b[0] - a[0]);

        int ans = 1;
        for (int[] element : elements) {
            int v = element[0], l = element[1], r = element[2], i = element[3];
            int total = (i - l) * (r - i);
            if (total >= k) {
                ans = (int)((long) ans * pow(v, k) % MOD);
                break;
            }
            ans = (int)((long) ans * pow(v, total) % MOD);
            k -= total;
        }

        return ans;
    }

    private int pow(int base, int exp) {
        long result = 1, x = base;
        while (exp > 0) {
            if (exp % 2 == 1) result = (result * x) % MOD;
            x = (x * x) % MOD;
            exp /= 2;
        }
        return (int) result;
    }
}
