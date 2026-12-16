<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1043 — Partition Array for Maximum Sum

### *Dynamic Programming · Array, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1043** | 🟡 Medium | Array, Dynamic Programming | [`Solution1043_PartitionArrayForMaximumSum_Approach1.java`](./Solution1043_PartitionArrayForMaximumSum_Approach1.java) · [`Solution1043_PartitionArrayForMaximumSum_Approach2.java`](./Solution1043_PartitionArrayForMaximumSum_Approach2.java) · [`Solution1043_PartitionArrayForMaximumSum_Approach3.java`](./Solution1043_PartitionArrayForMaximumSum_Approach3.java) | [Open Problem](https://leetcode.com/problems/partition-array-for-maximum-sum/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array `arr`, partition the array into (contiguous) subarrays of length **at most** `k`. After partitioning, each subarray has their values changed to become the maximum value of that subarray.

Return _the largest sum of the given array after partitioning. Test cases are generated so that the answer fits in a**32-bit** integer._

**Example 1:**
    
    
    **Input:** arr = [1,15,7,9,2,5,10], k = 3
    **Output:** 84
    **Explanation:** arr becomes [15,15,15,9,10,10,10]
    

**Example 2:**
    
    
    **Input:** arr = [1,4,1,5,7,3,6,1,9,9,3], k = 4
    **Output:** 83
    

**Example 3:**
    
    
    **Input:** arr = [1], k = 1
    **Output:** 1
    

**Constraints:**

  * `1 <= arr.length <= 500`
  * `0 <= arr[i] <= 10^9`
  * `1 <= k <= arr.length`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1043_PartitionArrayForMaximumSum_Approach1.java`](./Solution1043_PartitionArrayForMaximumSum_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**PLEASE UPVOTE IF IT HELPED**

---

---

**Approaches**

(Also explained in the code)

1.  Uses dynamic programming to find the maximum sum after partitioning an array.

1.  Initializing an array `dp` to store the maximum sum at each position.

1.  Iterating through the array from the end to the beginning. For each position,  considering all possible partitions of the array.

1.  Within each partition, we calculates the maximum value and updates the dynamic programming array `dp` to store the maximum sum.

1.  The final result is stored in `dp[0]`, representing the maximum sum after partitioning the entire array.

**Complexity**

- Time complexity:
   $$O(n*k)$$
*(where N is the size of the input array and K is the given parameter.)*

- Space complexity:
   $$O(k)$$

**PLEASE UPVOTE IF IT HELPED**

---
---

---

_Explanation source: [original post](https://leetcode.com/problems/partition-array-for-maximum-sum/solutions/4668560/)_

```java
import java.util.*;

public class Solution1043_PartitionArrayForMaximumSum_Approach1 {
    private int maxSum(int[] arr, int k, int[] dp, int start) {
        int N = arr.length;

        if (start >= N) {
            return 0;
        }

        // Return the already calculated answer.
        if (dp[start] != -1) {
            return dp[start];
        }

        int currMax = 0, ans = 0;
        int end = Math.min(N, start + k);
        for (int i = start; i < end; i++) {
            currMax = Math.max(currMax, arr[i]);
            // Store the maximum of all options for the current subarray.
            ans = Math.max(ans, currMax * (i - start + 1) + maxSum(arr, k, dp, i + 1));
        }

        // Store the answer to be reused.
        return dp[start] = ans;
    }

    public int maxSumAfterPartitioning(int[] arr, int k) {
        int[] dp = new int[arr.length];
        Arrays.fill(dp, -1);

        return maxSum(arr, k, dp, 0);
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1043_PartitionArrayForMaximumSum_Approach2.java`](./Solution1043_PartitionArrayForMaximumSum_Approach2.java)

```java
import java.util.*;

public class Solution1043_PartitionArrayForMaximumSum_Approach2 {
    public int maxSumAfterPartitioning(int[] arr, int k) {
        int N = arr.length;

        int[] dp = new int[N + 1];
        Arrays.fill(dp, 0);

        for (int start = N - 1; start >= 0; start--) {
            int currMax = 0;
            int end = Math.min(N, start + k);

            for (int i = start; i < end; i++) {
                currMax = Math.max(currMax, arr[i]);
                // Store the maximum of all options for the current subarray.
                dp[start] = Math.max(dp[start], dp[i + 1] + currMax * (i - start + 1));
            }
        }
        return dp[0];
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1043_PartitionArrayForMaximumSum_Approach3.java`](./Solution1043_PartitionArrayForMaximumSum_Approach3.java)

```java
import java.util.*;

public class Solution1043_PartitionArrayForMaximumSum_Approach3 {
    public int maxSumAfterPartitioning(int[] arr, int k) {
        int N = arr.length;
        int K = k + 1;

        int[] dp = new int[K];
        Arrays.fill(dp, 0);

        for (int start = N - 1; start >= 0; start--) {
            int currMax = 0;
            int end = Math.min(N, start + k);

            for (int i = start; i < end; i++) {
                currMax = Math.max(currMax, arr[i]);
                dp[start % K] = Math.max(dp[start % K], dp[(i + 1) % K] + currMax * (i - start + 1));
            }
        }
        return dp[0];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1043_PartitionArrayForMaximumSum_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_1043_partition_array_for_maximum_sum/java/Solution1043_PartitionArrayForMaximumSum_Approach1Test.java)
- [`Solution1043_PartitionArrayForMaximumSum_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_1043_partition_array_for_maximum_sum/java/Solution1043_PartitionArrayForMaximumSum_Approach2Test.java)
- [`Solution1043_PartitionArrayForMaximumSum_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_1043_partition_array_for_maximum_sum/java/Solution1043_PartitionArrayForMaximumSum_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
