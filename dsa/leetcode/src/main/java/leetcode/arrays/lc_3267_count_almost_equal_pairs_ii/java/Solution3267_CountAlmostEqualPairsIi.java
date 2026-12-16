package leetcode.arrays.lc_3267_count_almost_equal_pairs_ii.java;

// Problem: Count Almost Equal Pairs II
// Approach 1/1: A much faster approach that doesn't generate permutations
// Source: https://leetcode.com/problems/count-almost-equal-pairs-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3267 - Count Almost Equal Pairs II (Hard)
 *
 * Attention: In this version, the number of operations that can be performed, has been increased to twice.
 *
 * You are given an array nums consisting of positive integers.
 *
 * We call two integers x and y almost equal if both integers can become equal after performing the
 * following operation at most twice:
 *
 * - Choose either x or y and swap any two digits within the chosen number.
 *
 * Return the number of indices i and j in nums where i < j such that nums[i] and nums[j] are almost equal.
 *
 * Note that it is allowed for an integer to have leading zeros after performing an operation.
 *
 * Example 1:
 *
 * Input: nums = [1023,2310,2130,213]
 *
 * Output: 4
 *
 * Explanation:
 *
 * The almost equal pairs of elements are:
 *
 * - 1023 and 2310. By swapping the digits 1 and 2, and then the digits 0 and 3 in 1023, you get 2310.
 *
 * - 1023 and 213. By swapping the digits 1 and 0, and then the digits 1 and 2 in 1023, you get 0213, which
 * is 213.
 *
 * - 2310 and 213. By swapping the digits 2 and 0, and then the digits 3 and 2 in 2310, you get 0213, which
 * is 213.
 *
 * - 2310 and 2130. By swapping the digits 3 and 1 in 2310, you get 2130.
 *
 * Example 2:
 *
 * Input: nums = [1,10,100]
 *
 * Output: 3
 *
 * Explanation:
 *
 * The almost equal pairs of elements are:
 *
 * - 1 and 10. By swapping the digits 1 and 0 in 10, you get 01 which is 1.
 *
 * - 1 and 100. By swapping the second 0 with the digit 1 in 100, you get 001, which is 1.
 *
 * - 10 and 100. By swapping the first 0 with the digit 1 in 100, you get 010, which is 10.
 *
 * Constraints:
 *
 * - 2 <= nums.length <= 5000
 *
 * - 1 <= nums[i] < 10^7
 */
public class Solution3267_CountAlmostEqualPairsIi {
    static final long CARRY_BITS = 0x80808080808080L;
    static final long DIGIT_BITS = 0x7F7F7F7F7F7F7FL;

    private static Pair<Long, Integer> process(int n) {
        long bcd = 0;
        int offset = 0;
        int counts = 0;
        for (; n >= 10; offset += 8, n /= 10) {
            var digit = n % 10;
            bcd |= (long)digit << offset;
            counts += 1 << digit * 3;
        }
        counts += 1 << n * 3;
        return new Pair<>(bcd | (long)n << offset, counts >>> 3);
    }

    static boolean canMatch(long a, long b, long diffBits) {
        var offset = Long.numberOfTrailingZeros(diffBits) - 7;
        var key = 1 << (int)(a >>> offset) | 1 << (int)(b >>> offset);
        for (diffBits &= diffBits - 1; diffBits != 0; diffBits &= diffBits - 1) {
            offset = Long.numberOfTrailingZeros(diffBits) - 7;
            var curr = 1 << (int)(a >>> offset) | 1 << (int)(b >>> offset);
            if (key == curr)
                return true;
        }
        return false;
    }

    public int countPairs(int[] nums) {
        Map<Integer, Integer> counts = new HashMap<>(nums.length);
        for (var n : nums)
            counts.compute(n, (k, v) -> (v == null ? 0 : v) + 1);

        Map<Integer, List<Pair<Long, Integer>>> groups = new HashMap<>(counts.size());
        var res = 0;
        for (var entry : counts.entrySet()) {
            var pair = process(entry.getKey());
            var bcd = pair.getKey();
            var key = pair.getValue();
            var count = entry.getValue();
            groups.computeIfAbsent(key, _ -> new ArrayList<>()).add(new Pair<>(bcd, count));
            res += count * count - count >>> 1;
        }

        for (var group : groups.values()) {
            for (var l = 0; l < group.size() - 1; ++l) {
                var lPair = group.get(l);
                var lN = lPair.getKey();
                var lC = lPair.getValue();
                for (var r = l + 1; r < group.size(); ++r) {
                    var rPair = group.get(r);
                    var rN = rPair.getKey();
                    var rC = rPair.getValue();
                    var diff = lN ^ rN;
                    var diffBits = DIGIT_BITS + diff & CARRY_BITS;
                    var diffCount = Long.bitCount(diffBits);
                    if (diffCount < 4 || diffCount == 4 && canMatch(lN, rN, diffBits))
                        res += lC * rC;
                }
            }
        }
        return res;
    }
}
