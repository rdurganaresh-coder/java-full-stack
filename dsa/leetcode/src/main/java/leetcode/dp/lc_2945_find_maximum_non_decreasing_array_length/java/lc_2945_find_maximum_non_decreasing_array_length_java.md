<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2945 — Find Maximum Non-decreasing Array Length

### *Dynamic Programming · Array, Binary Search, Dynamic Programming, Stack, Queue, Monotonic Stack, Prefix Sum, Monotonic Queue*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2945** | 🔴 Hard | Array, Binary Search, Dynamic Programming, Stack, Queue, Monotonic Stack, Prefix Sum, Monotonic Queue | [`Solution2945_FindMaximumNonDecreasingArrayLength.java`](./Solution2945_FindMaximumNonDecreasingArrayLength.java) | [Open Problem](https://leetcode.com/problems/find-maximum-non-decreasing-array-length/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums`.

You can perform any number of operations, where each operation involves selecting a **subarray** of the array and replacing it with the **sum** of its elements. For example, if the given array is `[1,3,5,6]` and you select subarray `[3,5]` the array will convert to `[1,8,6]`.

Return _the_** _maximum_** _length of a_** _non-decreasing_** _array that can be made after applying operations._

A **subarray** is a contiguous **non-empty** sequence of elements within an array.

**Example 1:**
    
    
    **Input:** nums = [5,2,2]
    **Output:** 1
    **Explanation:** This array with length 3 is not non-decreasing.
    We have two ways to make the array length two.
    First, choosing subarray [2,2] converts the array to [5,4].
    Second, choosing subarray [5,2] converts the array to [7,2].
    In these two ways the array is not non-decreasing.
    And if we choose subarray [5,2,2] and replace it with [9] it becomes non-decreasing. 
    So the answer is 1.
    

**Example 2:**
    
    
    **Input:** nums = [1,2,3,4]
    **Output:** 4
    **Explanation:** The array is non-decreasing. So the answer is 4.
    

**Example 3:**
    
    
    **Input:** nums = [4,3,2,6]
    **Output:** 3
    **Explanation:** Replacing [3,2] with [5] converts the given array to [4,5,6] that is non-decreasing.
    Because the given array is not non-decreasing, the maximum possible answer is 3.

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: 🚀 [Java/C++/Python] Optimal O(N) Greedy Monotonic Deque DP | 100% Beat Rate — [`Solution2945_FindMaximumNonDecreasingArrayLength.java`](./Solution2945_FindMaximumNonDecreasingArrayLength.java)

#### 📝 Explanation

**Intuition**

To maximize the number of elements in the non-decreasing array, we must greedily minimize the value of the last merged block.

If the last partition cut was made at index $j$, the last block's sum is:
$$\text{block\_sum} = S[i] - S[j]$$
For the array to remain non-decreasing, this block must be $\ge \text{last}[j]$:
$$S[i] - S[j] \ge \text{last}[j] \iff S[i] \ge S[j] + \text{last}[j]$$

Because $S[j] + \text{last}[j]$ is strictly non-decreasing with $j$, finding the largest valid $j$ can be maintained using a **Monotonic Deque** in amortized $\mathcal{O}(1)$ time.

**Approach**

1. **Prefix Sums**: Compute $S[i] = \sum_{k=0}^{i-1} \text{nums}[k]$ in `long`.
2. **DP Arrays**:
   - `dp[i]`: Maximum length achievable from prefix `nums[0..i-1]`.
   - `last[i]`: Smallest possible value of the last element in that partition.
3. **Monotonic Deque**:
   - Pop elements from the front as long as $S[\text{next}] + \text{last}[\text{next}] \le S[i]$.
   - The front of the deque is our optimal split index $j$.
   - Set $\text{dp}[i] = \text{dp}[j] + 1$ and $\text{last}[i] = S[i] - S[j]$.
   - Before inserting $i$ at the back, maintain monotonicity by popping back elements where $S[\text{back}] + \text{last}[\text{back}] \ge S[i] + \text{last}[i]$.

**Complexity**

- Time complexity: $$\mathcal{O}(N)$$ — Each element enters and leaves the deque at most once. (~25ms in Java).
- Space complexity: $$\mathcal{O}(N)$$ for state arrays.

**Comparison of All Approaches**

| Approach | Time Complexity | Space Complexity | Status |
| :--- | :--- | :--- | :--- |
| Standard DP Search | $\mathcal{O}(N^2)$ | $\mathcal{O}(N)$ | TLE ($10^{10}$ ops) |
| Binary Search + DP | $\mathcal{O}(N \log N)$ | $\mathcal{O}(N)$ | Accepted (~90ms) |
| Monotonic Deque DP | $\mathcal{O}(N)$ | $\mathcal{O}(N)$ | **Accepted (~25ms)** |

**Code (C++)**

**Code (Java)**

**Code (Python)**

**Upvote CTA**

_Explanation source: [original post](https://leetcode.com/problems/find-maximum-non-decreasing-array-length/solutions/8513547/)_

```java
import java.util.*;

public class Solution2945_FindMaximumNonDecreasingArrayLength {
    public int findMaximumLength(int[] nums) {
        int n = nums.length;
        long[] prefix = new long[n + 1];
        for (int i = 0; i < n; i++) prefix[i + 1] = prefix[i] + nums[i];

        int[] dp = new int[n + 1];
        long[] last = new long[n + 1];

        int[] deque = new int[n + 1];
        int head = 0, tail = 0;
        deque[tail++] = 0;

        for (int i = 1; i <= n; i++) {
            while (head + 1 < tail && prefix[deque[head + 1]] + last[deque[head + 1]] <= prefix[i]) {
                head++;
            }

            int j = deque[head];
            dp[i] = dp[j] + 1;
            last[i] = prefix[i] - prefix[j];

            long curVal = prefix[i] + last[i];
            while (head < tail && prefix[deque[tail - 1]] + last[deque[tail - 1]] >= curVal) {
                tail--;
            }
            deque[tail++] = i;
        }

        return dp[n];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2945_FindMaximumNonDecreasingArrayLengthTest.java`](../../../../../../test/java/leetcode/dp/lc_2945_find_maximum_non_decreasing_array_length/java/Solution2945_FindMaximumNonDecreasingArrayLengthTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
