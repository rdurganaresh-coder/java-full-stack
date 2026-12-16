<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3409 — Longest Subsequence With Decreasing Adjacent Difference

### *Dynamic Programming · Array, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3409** | 🟡 Medium | Array, Dynamic Programming | [`Solution3409_LongestSubsequenceWithDecreasingAdjacentDifference_Approach1.java`](./Solution3409_LongestSubsequenceWithDecreasingAdjacentDifference_Approach1.java) · [`Solution3409_LongestSubsequenceWithDecreasingAdjacentDifference_Approach2.java`](./Solution3409_LongestSubsequenceWithDecreasingAdjacentDifference_Approach2.java) · [`Solution3409_LongestSubsequenceWithDecreasingAdjacentDifference_Approach3.java`](./Solution3409_LongestSubsequenceWithDecreasingAdjacentDifference_Approach3.java) | [Open Problem](https://leetcode.com/problems/longest-subsequence-with-decreasing-adjacent-difference/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array of integers `nums`.

Your task is to find the length of the **longest** subsequence `seq` of `nums`, such that the **absolute differences** between _consecutive_ elements form a **non-increasing sequence** of integers. In other words, for a subsequence `seq_0`, `seq_1`, `seq_2`, ..., `seq_m` of `nums`, `|seq_1 - seq_0| >= |seq_2 - seq_1| >= ... >= |seq_m - seq_m - 1|`.

Return the length of such a subsequence.

**Example 1:**

**Input:** nums = [16,6,3]

**Output:** 3

**Explanation:**

The longest subsequence is `[16, 6, 3]` with the absolute adjacent differences `[10, 3]`.

**Example 2:**

**Input:** nums = [6,5,3,4,2,1]

**Output:** 4

**Explanation:**

The longest subsequence is `[6, 4, 2, 1]` with the absolute adjacent differences `[2, 2, 1]`.

**Example 3:**

**Input:** nums = [10,20,10,19,10,20]

**Output:** 5

**Explanation:**

The longest subsequence is `[10, 20, 10, 19, 10]` with the absolute adjacent differences `[10, 10, 9, 9]`.

**Constraints:**

  * `2 <= nums.length <= 10^4`
  * `1 <= nums[i] <= 300`

---

## ☕ Java Solutions

### 💡 Approach 1: 132 ms !!! 2D DP approach with O(n * (300 + 300)) = O(n) Linear Time Complexity — [`Solution3409_LongestSubsequenceWithDecreasingAdjacentDifference_Approach1.java`](./Solution3409_LongestSubsequenceWithDecreasingAdjacentDifference_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: $$O(n * (maxvalue + maxvalue)) = O(n * (300 + 300)) =$$  $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:$$O((maxvalue + 2) * (maxvalue + 2)) =$$ $$O(302 * 302)= $$   $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/longest-subsequence-with-decreasing-adjacent-difference/solutions/6230234/)_

```java
import java.util.*;

public class Solution3409_LongestSubsequenceWithDecreasingAdjacentDifference_Approach1 {
    public int longestSubsequence(int[] nums) {
         // Create a 2D array for dynamic programming
        int[][] dp = new int[302][302];
        
        // Iterate through the array from right to left
        for (int i = nums.length - 1; i >= 0; --i) {
            int num = nums[i];
            
            // For each possible next number
            for (int next = 1; next <= 300; ++next) {
                int diff = Math.abs(next - num);
                dp[num][diff] = Math.max(dp[num][diff], dp[next][diff] + 1);
            }
            
            // Update dp values for current number
            for (int j = 1; j <= 300; ++j) {
                dp[num][j] = Math.max(dp[num][j], dp[num][j - 1]);
            }
        }
        
        // Find the maximum value in dp array
        int ans = Integer.MIN_VALUE;
        for (int i = 0; i <= 301; ++i) {
            for (int j = 0; j <= 301; ++j) {
                ans = Math.max(ans, dp[i][j]);
            }
        }
        
        return ans;
    }
}
```

### 💡 Approach 2: Fastest JAVA solution. Beats 100% in TC and SC. — [`Solution3409_LongestSubsequenceWithDecreasingAdjacentDifference_Approach2.java`](./Solution3409_LongestSubsequenceWithDecreasingAdjacentDifference_Approach2.java)

#### 📝 Explanation

**Intuition**

See how the hints 1 and 2 are given for question. Once we understand that the we just need to figure out the answer for each index and difference it becomes easy to understand.

**Approach**

Initialization:

Create a 2D DP table, dp[301][301], where dp[g][d] represents the longest subsequence that ends with the value g and difference d between consecutive elements. The size of 301 is chosen because the values of nums[i] are between 1 and 300, and the differences between consecutive elements also range from 0 to 300.
Initially, set all values in the DP table to 0.
First Step:

For the first number in the array, initialize all possible differences (from 0 to 300) as a subsequence of length 1, because any element can start a subsequence by itself.
Main Logic:

For each subsequent element in the array:
Try to extend the subsequences ending at previous elements, considering both increasing and decreasing differences.
For each possible difference, update the DP table to reflect the longest subsequence possible that ends at the current element.
After updating the DP table for each element, propagate the longest subsequences backward to maintain the non-increasing difference condition.
Result:

The result is the maximum value found in the DP table, which represents the length of the longest subsequence where the absolute differences between consecutive elements are non-increasing.

**Complexity**

- Time complexity: O(300 * n) ~ O(kn)

- Space complexity: O(300 * 300) ~ O(kn)

_Explanation source: [original post](https://leetcode.com/problems/longest-subsequence-with-decreasing-adjacent-difference/solutions/6230784/)_

```java
import java.util.*;

public class Solution3409_LongestSubsequenceWithDecreasingAdjacentDifference_Approach2 {
    public int longestSubsequence(int[] nums) {
        int[][] dp=new int[301][301];
        int max=0;
        for(int i=0;i<=300;i++)dp[nums[0]][i]=1;
        for(int i=1;i<nums.length;i++){
            int g=nums[i];
            for(int j=0;j<=300;j++){
                int curr=0;
             if(g-j>0){
                curr=Math.max(dp[g-j][j]+1,curr);
             }
             if(g+j<=300){
               curr=Math.max(dp[g+j][j]+1,curr);
             }
             dp[g][j]=Math.max(curr,dp[g][j]);
            }
            for(int j=299;j>=0;j--){
               dp[g][j]=Math.max(dp[g][j],dp[g][j+1]);
               max=Math.max(max,dp[g][j]);
            }
            
        }
        return max;
        
    }

    
}
```

### 💡 Approach 3: Detailed explained dp approach -> tabulation [C++/Java/Python/Javascript] || Beats 100% — [`Solution3409_LongestSubsequenceWithDecreasingAdjacentDifference_Approach3.java`](./Solution3409_LongestSubsequenceWithDecreasingAdjacentDifference_Approach3.java)

#### 📝 Explanation

**Approach**

**Dynamic Programming (DP)**

1. dp[num][diff] represents the length of the longest subsequence that ends at number num with a fixed difference diff between consecutive elements.
**Suff array (Suffix Maximums)**

1. suff[num][diff] stores the maximum length of subsequences ending at num with differences greater than or equal to diff. It helps optimize the lookup when updating dp.
**Goal**

1. Find the longest subsequence such that for every pair of adjacent elements in the subsequence, the absolute difference is constant (or has been chosen from the range).

**Step-by-Step Logic**

**Initialization**

1. Create two 2D arrays:

2. dp[301][301]: Initialized to 0. Stores the longest subsequence ending with a given number and a specific difference.
3. suff[301][301]: Initialized to 0. Maintains suffix maximums for optimization.
4. ans: Keeps track of the overall maximum subsequence length. Initially set to 1.

**Iterating Through nums**

 For each number num in nums:

**Initialize Base Case**

1.  If dp[num][0] is less than 1, set it to 1. This ensures that any number can start its own subsequence of length 1.
2. Update dp[num][diff]:

3.  Iterate over all possible preceding numbers preNum (from 1 to 300).
Calculate the absolute difference, diff = |num - preNum|.
4.  For each diff, determine the best previous subsequence that can be extended:

**Case 1: bestNum > 0**

1. If there is a valid subsequence ending at preNum with difference diff (bestNum = suff[preNum][diff]),
2. extend it:dp[num][diff]=max(dp[num][diff],bestNum+1)
**Case 2: Default case**

1. If no valid subsequence with diff exists but there is at least one valid subsequence starting with preNum:dp[num][diff]=max(dp[num][diff],2)
2. This initializes a subsequence of length 2 (just preNum and num).

3. Update the global maximum:ans=max(ans,dp[num][diff])
**Update suff Array**

1. After processing all differences for the current num, update suff[num][diff] to store the maximum subsequence lengths for num for all differences:
2. Start from the largest possible difference (d = 299) and move downward:suff[num][d]=max(suff[num][d+1],dp[num][d])
3. This ensures suff[num][d] contains the best subsequence length for num with differences ≥ d.
**Final Return**

After iterating through all numbers in nums, return the value of ans, which holds the length of the longest subsequence.
**Complexity**

- Time complexity:
O(N* 300*300)

- Space complexity:
O(300*300)

_Explanation source: [original post](https://leetcode.com/problems/longest-subsequence-with-decreasing-adjacent-difference/solutions/6306965/)_

```java
import java.util.*;

public class Solution3409_LongestSubsequenceWithDecreasingAdjacentDifference_Approach3 {
    public int longestSubsequence(int[] nums) {
        int[][] dp = new int[301][301];
        int[][] suff = new int[301][301];

        int ans = 1;

        for (int num : nums) {
            if (dp[num][0] < 1) {
                dp[num][0] = 1;
            }

            for (int preNum = 1; preNum <= 300; preNum++) {
                int diff = Math.abs(num - preNum);

                int newNum = suff[preNum][diff];

                if (newNum > 0) {
                    dp[num][diff] = Math.max(dp[num][diff], newNum + 1);
                } else {
                    if (suff[preNum][0] > 0) {
                        dp[num][diff] = Math.max(dp[num][diff], 2);
                    }
                }

                ans = Math.max(ans, dp[num][diff]);
            }

            suff[num][299] = dp[num][299];

            for (int i = 298; i >= 0; i--) {
                suff[num][i] = Math.max(suff[num][i + 1], dp[num][i]);
            }
        }

        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3409_LongestSubsequenceWithDecreasingAdjacentDifference_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_3409_longest_subsequence_with_decreasing_adjacent_difference/java/Solution3409_LongestSubsequenceWithDecreasingAdjacentDifference_Approach1Test.java)
- [`Solution3409_LongestSubsequenceWithDecreasingAdjacentDifference_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_3409_longest_subsequence_with_decreasing_adjacent_difference/java/Solution3409_LongestSubsequenceWithDecreasingAdjacentDifference_Approach2Test.java)
- [`Solution3409_LongestSubsequenceWithDecreasingAdjacentDifference_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_3409_longest_subsequence_with_decreasing_adjacent_difference/java/Solution3409_LongestSubsequenceWithDecreasingAdjacentDifference_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
