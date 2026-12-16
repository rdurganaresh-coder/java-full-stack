<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1746 — Maximum Subarray Sum After One Operation

### *Dynamic Programming · Array, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1746** | 🟡 Medium | Array, Dynamic Programming | [`Solution1746_MaximumSubarraySumAfterOneOperation_Approach1.java`](./Solution1746_MaximumSubarraySumAfterOneOperation_Approach1.java) · [`Solution1746_MaximumSubarraySumAfterOneOperation_Approach2.java`](./Solution1746_MaximumSubarraySumAfterOneOperation_Approach2.java) · [`Solution1746_MaximumSubarraySumAfterOneOperation_Approach3.java`](./Solution1746_MaximumSubarraySumAfterOneOperation_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-subarray-sum-after-one-operation/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/maximum-subarray-sum-after-one-operation/)._

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1746_MaximumSubarraySumAfterOneOperation_Approach1.java`](./Solution1746_MaximumSubarraySumAfterOneOperation_Approach1.java)

```java
import java.util.*;

public class Solution1746_MaximumSubarraySumAfterOneOperation_Approach1 {

    public int maxSumAfterOperation(int[] nums) {
        int n = nums.length;

        // Arrays to store the maximum sum of subarrays ending before and starting after each element
        int[] maxLeft = new int[n];
        int[] maxRight = new int[n];

        // No subarray ends before the first element, so set maxLeft[0] to 0
        maxLeft[0] = 0;
        for (int i = 1; i < n; i++) {
            // Compute maxLeft[i]: the maximum subarray sum ending just before nums[i]
            maxLeft[i] = Math.max(maxLeft[i - 1] + nums[i - 1], 0);
        }

        // No subarray starts after the last element, so set maxRight[n - 1] to 0
        maxRight[n - 1] = 0;
        for (int i = n - 2; i >= 0; i--) {
            // Compute maxRight[i]: the maximum subarray sum starting just after nums[i]
            maxRight[i] = Math.max(maxRight[i + 1] + nums[i + 1], 0);
        }

        // Initialize the maximum sum as 0
        int maxSum = 0;

        // Iterate over each element in the array
        for (int i = 0; i < n; i++) {
            // Calculate the maximum sum by combining the best left and right subarrays found for each element
            maxSum = Math.max(
                maxSum,
                maxLeft[i] + nums[i] * nums[i] + maxRight[i]
            );
        }

        return maxSum;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1746_MaximumSubarraySumAfterOneOperation_Approach2.java`](./Solution1746_MaximumSubarraySumAfterOneOperation_Approach2.java)

```java
import java.util.*;

public class Solution1746_MaximumSubarraySumAfterOneOperation_Approach2 {

    public int maxSumAfterOperation(int[] nums) {
        int n = nums.length;
        // Initialize a DP table to store results of subproblems.
        int[][] dp = new int[n][2];
        for (int i = 0; i < n; i++) {
            Arrays.fill(dp[i], -1); // Initialize all entries to -1.
        }

        // Create array to pass be reference
        int maxSum[] = new int[1];
        maxSum[0] = 0;

        // Call the recursive helper function to compute the result.
        getMaxSumHelper(0, nums, true, dp, maxSum);
        return maxSum[0];
    }

    private int getMaxSumHelper(
        int index,
        int[] nums,
        boolean canSquare,
        int[][] dp,
        int[] maxSum
    ) {
        if (index == nums.length) {
            return 0; // Base case: if we reach the end of the array, return 0.
        }

        // If the result is already computed for this state, return it.
        if (dp[index][canSquare ? 1 : 0] != -1) {
            return dp[index][canSquare ? 1 : 0];
        }

        // Case 1: Skip squaring the current element.
        int nextSumWithoutSquare = getMaxSumHelper(
            index + 1,
            nums,
            canSquare,
            dp,
            maxSum
        );
        int maxSumWithoutSquare = nums[index]; // The value itself if we don't square it.
        if (nextSumWithoutSquare > 0) {
            maxSumWithoutSquare += nextSumWithoutSquare; // Accumulate if positive.
        }

        // Case 2: Square the current element if allowed.
        int maxSumWithSquare = 0;
        if (canSquare) {
            maxSumWithSquare = nums[index] * nums[index]; // Square the current element.
            int nextSumWithSquare = getMaxSumHelper(
                index + 1,
                nums,
                false,
                dp,
                maxSum
            ); // Don't square further.
            if (nextSumWithSquare > 0) {
                maxSumWithSquare += nextSumWithSquare; // Accumulate if positive.
            }
        }

        // Update the global maxSum if we find a better one.
        maxSum[0] = Math.max(
            maxSum[0],
            Math.max(maxSumWithSquare, maxSumWithoutSquare)
        );

        // Store the result in dp table and return the maximum of the two options.
        dp[index][canSquare ? 1 : 0] = Math.max(
            maxSumWithSquare,
            maxSumWithoutSquare
        );
        return dp[index][canSquare ? 1 : 0];
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1746_MaximumSubarraySumAfterOneOperation_Approach3.java`](./Solution1746_MaximumSubarraySumAfterOneOperation_Approach3.java)

```java
import java.util.*;

public class Solution1746_MaximumSubarraySumAfterOneOperation_Approach3 {

    public int maxSumAfterOperation(int[] nums) {
        int n = nums.length; // Get the size of the input array.

        // Initialize a DP table
        int[][] dp = new int[n][2];

        // Base case
        dp[0][0] = nums[0]; // Maximum sum with no squared element is just the first element.
        dp[0][1] = nums[0] * nums[0]; // Maximum sum with the first element squared.

        int maxSum = dp[0][1];

        for (int index = 1; index < n; index++) {
            // Option 1: Start a new subarray.
            // Option 2: Continue the previous subarray.
            dp[index][0] = Math.max(
                nums[index],
                dp[index - 1][0] + nums[index]
            );

            // Option 1: Start a new subarray.
            // Option 2: Square the current element.
            // Option 3: Do not square the element.
            dp[index][1] = Math.max(
                Math.max(
                    nums[index] * nums[index],
                    dp[index - 1][0] + nums[index] * nums[index]
                ),
                dp[index - 1][1] + nums[index]
            );

            // Update maxSum
            maxSum = Math.max(maxSum, dp[index][1]);
        }

        return maxSum;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1746_MaximumSubarraySumAfterOneOperation_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_1746_maximum_subarray_sum_after_one_operation/java/Solution1746_MaximumSubarraySumAfterOneOperation_Approach1Test.java)
- [`Solution1746_MaximumSubarraySumAfterOneOperation_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_1746_maximum_subarray_sum_after_one_operation/java/Solution1746_MaximumSubarraySumAfterOneOperation_Approach2Test.java)
- [`Solution1746_MaximumSubarraySumAfterOneOperation_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_1746_maximum_subarray_sum_after_one_operation/java/Solution1746_MaximumSubarraySumAfterOneOperation_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
