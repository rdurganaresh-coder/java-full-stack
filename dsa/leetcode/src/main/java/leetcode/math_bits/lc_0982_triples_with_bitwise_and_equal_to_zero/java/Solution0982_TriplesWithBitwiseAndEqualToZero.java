package leetcode.math_bits.lc_0982_triples_with_bitwise_and_equal_to_zero.java;

// Problem: Triples with Bitwise AND Equal To Zero
// Approach 1/1: 21/11/26 - DP
// Source: https://leetcode.com/problems/triples-with-bitwise-and-equal-to-zero/

import java.util.*;

/*
INTUITION:
-----------
We need to count the number of triplets (i, j, k) such that:

    nums[i] & nums[j] & nums[k] == 0

Instead of generating every possible triplet (O(n^3)),
we use Dynamic Programming to keep track of how many tuples
produce each possible AND value.

Since nums[i] is at most 2^16 - 1, there are only 2^16
possible AND values (from 0 to 65535).


DP STATE:
---------
dp[len][j] = Number of ordered tuples of length 'len'
             whose bitwise AND is equal to j.

For example:

    dp[1][5] = Number of individual elements equal to 5.

    dp[2][5] = Number of ordered pairs whose AND is 5.

    dp[3][0] = Number of ordered triplets whose AND is 0.

Our final answer is dp[3][0].


INITIALIZATION:
---------------
Initially, we consider tuples of length 1.

For every element num in nums:

    dp[1][num]++

This counts the frequency of every possible value in the array.

At this point, we have information about all single-element
tuples and their corresponding AND values.


TRANSITION:
-----------
We build longer tuples by extending existing tuples with
one additional element.

Suppose:

    dp[len - 1][j]

represents the number of tuples of length len - 1
whose AND value is j.

Now, append an element num from nums to every such tuple.

The AND of the new tuple becomes:

    j & num

Therefore:

    dp[len][j & num] += dp[len - 1][j]

We add the previous count because every existing tuple
can be extended with the current element.

We repeat this for every possible AND value j and
every element num in nums.


WHY DO WE NEED A 2D DP ARRAY?
------------------------------
We need to preserve the previous DP state while calculating
the next state.

For example:

    dp[1] -> dp[2] -> dp[3]

While calculating dp[2], we must only read from dp[1].

While calculating dp[3], we must only read from dp[2].

If we update the same row that we are reading from,
newly generated tuples could be reused within the same
iteration, resulting in incorrect counts.

Using separate rows ensures that every transition uses
only the previous tuple length.


APPROACH:
---------
1. There are only 2^16 possible AND values, so we use
   an array of size 2^16 to represent all possible states.

2. Initialize dp[1] by counting the frequency of each
   element in nums.

3. Build tuples of length 2:
   - Iterate through every element in nums.
   - Iterate through every possible previous AND value.
   - Extend the previous tuple by applying bitwise AND.
   - Update the corresponding state in dp[2].

4. Repeat the same process to build tuples of length 3,
   using dp[2] to populate dp[3].

5. Return dp[3][0], which contains the number of ordered
   triplets whose bitwise AND is zero.


COMPLEXITY:
-----------
Let:
    N = nums.length
    M = 2^16

Time Complexity:
    O(3 * N * M) = O(N * 2^16)

    We perform 2 DP transitions, each iterating through
    N array elements and M possible AND values.

Space Complexity:
    O(4 * 2^16) = O(2^16)

    We maintain 4 DP rows for tuple lengths 0 through 3.
*/
/**
 * [PROBLEM STATEMENT]
 * #982 - Triples with Bitwise AND Equal To Zero (Hard)
 *
 * Given an integer array nums, return the number of AND triples.
 *
 * An AND triple is a triple of indices (i, j, k) such that:
 *
 * - 0 <= i < nums.length
 *
 * - 0 <= j < nums.length
 *
 * - 0 <= k < nums.length
 *
 * - nums[i] & nums[j] & nums[k] == 0, where & represents the bitwise-AND operator.
 *
 * Example 1:
 *
 * Input: nums = [2,1,3]
 * Output: 12
 * Explanation: We could choose the following i, j, k triples:
 * (i=0, j=0, k=1) : 2 & 2 & 1
 * (i=0, j=1, k=0) : 2 & 1 & 2
 * (i=0, j=1, k=1) : 2 & 1 & 1
 * (i=0, j=1, k=2) : 2 & 1 & 3
 * (i=0, j=2, k=1) : 2 & 3 & 1
 * (i=1, j=0, k=0) : 1 & 2 & 2
 * (i=1, j=0, k=1) : 1 & 2 & 1
 * (i=1, j=0, k=2) : 1 & 2 & 3
 * (i=1, j=1, k=0) : 1 & 1 & 2
 * (i=1, j=2, k=0) : 1 & 3 & 2
 * (i=2, j=0, k=1) : 3 & 2 & 1
 * (i=2, j=1, k=0) : 3 & 1 & 2
 *
 * Example 2:
 *
 * Input: nums = [0,0,0]
 * Output: 27
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 1000
 *
 * - 0 <= nums[i] < 2^16
 */
public class Solution0982_TriplesWithBitwiseAndEqualToZero {
    public int countTriplets(int[] nums) {  
        int n = 1 << 16;
        int dp[][] = new int[4][n];

        for(int num : nums)
            dp[1][num]++;
        
        for(int len=2;len<=3;len++){
            for(int num : nums) {
                for(int j=0;j<n;j++) {
                    dp[len][num & j] += dp[len-1][j];
                }
            }
        }

        return dp[3][0];
    }
}
