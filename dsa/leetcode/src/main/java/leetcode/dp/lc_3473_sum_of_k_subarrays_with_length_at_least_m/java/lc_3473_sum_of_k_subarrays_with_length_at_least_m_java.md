<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3473 — Sum of K Subarrays With Length at Least M

### *Dynamic Programming · Array, Dynamic Programming, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3473** | 🟡 Medium | Array, Dynamic Programming, Prefix Sum | [`Solution3473_SumOfKSubarraysWithLengthAtLeastM_Approach1.java`](./Solution3473_SumOfKSubarraysWithLengthAtLeastM_Approach1.java) · [`Solution3473_SumOfKSubarraysWithLengthAtLeastM_Approach2.java`](./Solution3473_SumOfKSubarraysWithLengthAtLeastM_Approach2.java) · [`Solution3473_SumOfKSubarraysWithLengthAtLeastM_Approach3.java`](./Solution3473_SumOfKSubarraysWithLengthAtLeastM_Approach3.java) | [Open Problem](https://leetcode.com/problems/sum-of-k-subarrays-with-length-at-least-m/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums` and two integers, `k` and `m`.

Return the **maximum** sum of `k` non-overlapping subarrays of `nums`, where each subarray has a length of **at least** `m`.

**Example 1:**

**Input:** nums = [1,2,-1,3,3,4], k = 2, m = 2

**Output:** 13

**Explanation:**

The optimal choice is:

  * Subarray `nums[3..5]` with sum `3 + 3 + 4 = 10` (length is `3 >= m`).
  * Subarray `nums[0..1]` with sum `1 + 2 = 3` (length is `2 >= m`).



The total sum is `10 + 3 = 13`.

**Example 2:**

**Input:** nums = [-10,3,-1,-2], k = 4, m = 1

**Output:** -10

**Explanation:**

The optimal choice is choosing each element as a subarray. The output is `(-10) + 3 + (-1) + (-2) = -10`.

**Constraints:**

  * `1 <= nums.length <= 2000`
  * `-10^4 <= nums[i] <= 10^4`
  * `1 <= k <= floor(nums.length / m)`
  * `1 <= m <= 3`

---

## ☕ Java Solutions

### 💡 Approach 1: Dynamic Programming - Easy to Understand - Detailed Explanation - Python/Java/C++ — [`Solution3473_SumOfKSubarraysWithLengthAtLeastM_Approach1.java`](./Solution3473_SumOfKSubarraysWithLengthAtLeastM_Approach1.java)

#### 📝 Explanation

**Approach**

**1. Define the DP function**

`dp[i][j]` : The maximum sum that can be obtained by selecting `j` subarrays from the first `i` elements of the array

**2. Prefix sum array**

Compute the `pre` array, where `pre[i]` is the sum of `nums[0...i-1]` This allows calculating the sum of any subarray in O(1) time

**3. Transition formula**

`dp[i][j] = max(dp[i-1][j], pre[i] + max(dp[x][j-1] - pre[x]))`,
where:
* `x` belongs to `[0, i-m]`
* `dp[i-1][j]` : Case where no subarray is selected ending at `i-1`
* `pre[i] + max(dp[x][j-1] - pre[x])` : Case where a subarray is selected ending at `i-1`, with a length of at least `m`
We need to find x such that `dp[x][j-1] - pre[x]` is maximized

**4. Initialization**

`dp[i][0] = 0` for all `i` (selecting 0 subarrays has a sum of 0)

_Explanation source: [original post](https://leetcode.com/problems/sum-of-k-subarrays-with-length-at-least-m/solutions/6484595/)_

```java
import java.util.*;

public class Solution3473_SumOfKSubarraysWithLengthAtLeastM_Approach1 {
    public int maxSum(int[] nums, int k, int m) {
        int n = nums.length;

        int[] pre = new int[n + 1];
        for (int i = 0; i < n; i++) {
            pre[i + 1] = pre[i] + nums[i];
        }

        int[][] dp = new int[n + 1][k + 1];
        for (int i = 0; i <= n; i++) {
            for(int j=0; j<=k; j++){
                dp[i][j] = -100000000;
            }
            dp[i][0] = 0;
        }

        for (int j = 1; j <= k; j++) {
            int maxPrev = -100000000;
            for (int i = 1; i <= n; i++) {
                if (i >= m) {
                    maxPrev = Math.max(maxPrev, dp[i - m][j - 1] - pre[i - m]);
                    dp[i][j] = Math.max(dp[i - 1][j], pre[i] + maxPrev);
                } else {
                    dp[i][j] = dp[i - 1][j];
                }
            }
        }

        return dp[n][k];
    }
}
```

### 💡 Approach 2: [C++ & Java] DP solution with state transition - Explained — [`Solution3473_SumOfKSubarraysWithLengthAtLeastM_Approach2.java`](./Solution3473_SumOfKSubarraysWithLengthAtLeastM_Approach2.java)

#### 📝 Explanation

**Intuition & Approach**

<!-- Describe your first thoughts on how to solve this problem. -->
- Clearly its a DP problem, as we need to select any possible set of sub array and current selection of subarry is dependent on the next subarray to select
- In DP there are multiple template we have to solve it or approach it. Here we will talk about -> 1. identify states 2. evaluate state transitions 3. base conditions/termination contions

  1. Identify statesThree state to track :
  - i -> iterator track the current item under consideration
  - k -> no of subarray yet to pick
  - status -> if we are continue picking items( value 1) or we have broken last subarray and new subarray need to start ( value 0)

  2. Evaluate state transitions:
  - When we have status == 1 :
     - we can continue picking current item as the last subarry part
     - start a new subarry
     - break current sub array by not picking the current item and setting the status to 0
  - When we have status == 0 :
    - We can start a new sub array
    - We can skip the current item as well
  3. Base conditions:
    - When we reach end and we already found k sub arrays ( i.e. k == 0 -> no subarray to selection remaining). => in this case we consider this as valid case and return 0
    - When we reach the end but the k is not equal to zero that means its a invalid end. so reject this flow by returning very small number so that it will be overriden by valid solution with larger valure.
    - When we have k less than 0 => we have selected more sub array then the required number hence this is also invalid flow and return very small number as mention above.

**Complexity**

- Time complexity: O(N.K.2)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(N.K.2)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/sum-of-k-subarrays-with-length-at-least-m/solutions/6487205/)_

```java
import java.util.*;

public class Solution3473_SumOfKSubarraysWithLengthAtLeastM_Approach2 {
    int[][][] dp;
    
    int solve(int[] nums, int m, int k, int i, int status){ 
        if(i >= nums.length && k == 0) return 0;          // when reach end with k == 0 means we found all blocks and return 0 as valid sub array sets
        if(i >= nums.length || k < 0) return -20000000;   // we reach end with out k == 0 or we got k less than 0 which is invalid selection, so return a smallest value so that this flow is considered as invalid and don't consider as the answer.
        if(dp[i][k][status] != -1) return dp[i][k][status];
        int res = -20000000;
        if(status == 1 ) res = Math.max(res, nums[i] + solve(nums, m, k, i+1, 1));  // continue taking sum of current item 
    
        if(i+m <= nums.length){         // start a new sub array -> so take sum of m items and cont recursion
            int sum = 0;
            for(int t = i; t < i+m; ++t) sum += nums[t];
            res = Math.max(res, sum + solve(nums, m, k-1, i+m, 1));
        }
        return dp[i][k][status] = Math.max(res, solve(nums, m, k, i+1, 0));  // skip the current item and set status to zero as we are breaking the last sub array.
    }
    
    public int maxSum(int[] nums, int k, int m) {
        dp = new int[2001][k+1][2];
        Arrays.stream(dp).forEach(grid -> Arrays.stream(grid).forEach(row -> Arrays.fill(row, -1)));
        return solve(nums, m, k, 0, 0);
    }
}
```

### 💡 Approach 3: Java || DP Optimisation using suffix max and prefix sum|| Space Optimised — [`Solution3473_SumOfKSubarraysWithLengthAtLeastM_Approach3.java`](./Solution3473_SumOfKSubarraysWithLengthAtLeastM_Approach3.java)

#### 📝 Explanation

**Complexity**

- Time complexity:
O(N*K)

- Space complexity:
O(N)

_Explanation source: [original post](https://leetcode.com/problems/sum-of-k-subarrays-with-length-at-least-m/solutions/6487237/)_

```java
import java.util.*;

public class Solution3473_SumOfKSubarraysWithLengthAtLeastM_Approach3 {
    static int l = Integer.MIN_VALUE;
    public int maxSum(int[] nums, int K, int m) {
        int n = nums.length;
        int[] pre = new int[n];
        for (int i = 0; i < n; i++) pre[i] = (i == 0 ? 0 : pre[i - 1]) + nums[i];
        int[][] dp = new int[2][n + 1];
        for (int k = 0; k <= K; k++) {
            int sMax = l;
            for (int i = n; i >= 0; i--) {
                if (i == n) dp[k & 1][i] = (k == 0 ? 0 : l);
                else dp[k & 1][i] = dp[k & 1][i + 1];
                if (i <= n - m && k > 0 && dp[(k - 1) & 1][i + m] != l) {
                    sMax = Math.max(sMax, dp[(k - 1) & 1][i + m] + pre[i + m - 1]);
                    dp[k & 1][i] = Math.max(dp[k & 1][i], sMax - (i == 0 ? 0 : pre[i - 1]));
                }
            }
        }
        return dp[K & 1][0];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3473_SumOfKSubarraysWithLengthAtLeastM_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_3473_sum_of_k_subarrays_with_length_at_least_m/java/Solution3473_SumOfKSubarraysWithLengthAtLeastM_Approach1Test.java)
- [`Solution3473_SumOfKSubarraysWithLengthAtLeastM_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_3473_sum_of_k_subarrays_with_length_at_least_m/java/Solution3473_SumOfKSubarraysWithLengthAtLeastM_Approach2Test.java)
- [`Solution3473_SumOfKSubarraysWithLengthAtLeastM_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_3473_sum_of_k_subarrays_with_length_at_least_m/java/Solution3473_SumOfKSubarraysWithLengthAtLeastM_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
