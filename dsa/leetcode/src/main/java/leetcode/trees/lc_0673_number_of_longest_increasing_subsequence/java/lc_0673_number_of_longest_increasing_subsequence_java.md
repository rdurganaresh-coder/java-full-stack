<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #673 — Number of Longest Increasing Subsequence

### *Trees & Tries · Array, Dynamic Programming, Binary Indexed Tree, Segment Tree, Longest Increasing Subsequence*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#673** | 🟡 Medium | Array, Dynamic Programming, Binary Indexed Tree, Segment Tree, Longest Increasing Subsequence | [`Solution0673_NumberOfLongestIncreasingSubsequence_Approach1.java`](./Solution0673_NumberOfLongestIncreasingSubsequence_Approach1.java) · [`Solution0673_NumberOfLongestIncreasingSubsequence_Approach2.java`](./Solution0673_NumberOfLongestIncreasingSubsequence_Approach2.java) · [`Solution0673_NumberOfLongestIncreasingSubsequence_Approach3.java`](./Solution0673_NumberOfLongestIncreasingSubsequence_Approach3.java) | [Open Problem](https://leetcode.com/problems/number-of-longest-increasing-subsequence/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array `nums`, return _the number of longest increasing subsequences._

**Notice** that the sequence has to be **strictly** increasing.

**Example 1:**
    
    
    **Input:** nums = [1,3,5,4,7]
    **Output:** 2
    **Explanation:** The two longest increasing subsequences are [1, 3, 4, 7] and [1, 3, 5, 7].
    

**Example 2:**
    
    
    **Input:** nums = [2,2,2,2,2]
    **Output:** 5
    **Explanation:** The length of the longest increasing subsequence is 1, and there are 5 increasing subsequences of length 1, so output 5.
    

**Constraints:**

  * `1 <= nums.length <= 2000`
  * `-10^6 <= nums[i] <= 10^6`
  * The answer is guaranteed to fit inside a 32-bit integer.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0673_NumberOfLongestIncreasingSubsequence_Approach1.java`](./Solution0673_NumberOfLongestIncreasingSubsequence_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

The given problem can be efficiently solved using a dynamic programming approach. We maintain two arrays, dp and count, to keep track of the length of the longest increasing subsequence and the count of such subsequences, respectively. The idea is to iterate through the input array, updating these arrays as we go along.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Initialize the dp and count arrays with all elements set to 1, as each element is a valid subsequence of length 1.
2. For each element at index i in the input array, iterate through all elements before it (index j from 0 to i-1).
3. Compare the values of nums[i] and nums[j]:
    - If nums[i] is greater than nums[j], we have a potential increasing subsequence.
    - Check if dp[j] + 1 (the length of the LIS ending at index j plus the current element) is greater than dp[i] (the current length of the LIS ending at index i). If so, update dp[i] to dp[j] + 1, and set count[i] to count[j] since we have found a new longer subsequence ending at i.
    - If dp[j] + 1 is equal to dp[i], it means we have found another subsequence with the same length as the one ending at i. In this case, we add count[j] to the existing count[i], as we have multiple ways to form subsequences with the same length.
4. Keep track of the maxLength of the LIS encountered during the process.
5. Finally, iterate through the dp array again, and for each index i, if dp[i] equals maxLength, add the corresponding count[i] to the result.

**Complexity**

- Time complexity: O(n^2)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(n)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/number-of-longest-increasing-subsequence/solutions/3794723/)_

```java
import java.util.*;

public class Solution0673_NumberOfLongestIncreasingSubsequence_Approach1 {
    public int findNumberOfLIS(int[] nums) {
        int n = nums.length;
        int[] length = new int[n];
        int[] count = new int[n];
        
        Arrays.fill(length, 1);
        Arrays.fill(count, 1);
        
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (nums[j] < nums[i]) {
                    if (length[j] + 1 > length[i]) {
                        length[i] = length[j] + 1;
                        count[i] = 0;
                    }
                    if (length[j] + 1 == length[i]) {
                        count[i] += count[j];
                    }
                }
            }
        }
        
        int maxLength = 0;
        int result = 0;

        for (int len : length) {
            maxLength = Math.max(maxLength, len);
        }

        for (int i = 0; i < n; i++) {
            if (length[i] == maxLength) {
                result += count[i];
            }
        }
        
        return result;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0673_NumberOfLongestIncreasingSubsequence_Approach2.java`](./Solution0673_NumberOfLongestIncreasingSubsequence_Approach2.java)

```java
import java.util.*;

public class Solution0673_NumberOfLongestIncreasingSubsequence_Approach2 {
    public int findNumberOfLIS(int[] nums) {
        int n = nums.length;
        int[] length = new int[n];
        int[] count = new int[n];
        int maxLength = 0;
        int result = 0;
        for (int i = 0; i < n; i++) {
            calculateDP(i, nums, length, count);
            maxLength = Math.max(maxLength, length[i]);
        }

        for (int i = 0; i < n; i++) {
            if (length[i] == maxLength) {
                result += count[i];
            }
        }

        return result;
    }

    private void calculateDP(int i, int[] nums, int[] length, int[] count) {
        if (length[i] != 0) {
            return;
        }

        length[i] = 1;
        count[i] = 1;

        for (int j = 0; j < i; j++) {
            if (nums[j] < nums[i]) {
                calculateDP(j, nums, length, count);
                if (length[j] + 1 > length[i]) {
                    length[i] = length[j] + 1;
                    count[i] = 0;
                }
                if (length[j] + 1 == length[i]) {
                    count[i] += count[j];
                }
            }
        }
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution0673_NumberOfLongestIncreasingSubsequence_Approach3.java`](./Solution0673_NumberOfLongestIncreasingSubsequence_Approach3.java)

```java
import java.util.*;

public class Solution0673_NumberOfLongestIncreasingSubsequence_Approach3 {
    public int findNumberOfLIS(int[] nums) {
        int[][] dp = new int[nums.length][2];
        int LISLength = 0;
        int LISCount = 0;
        for (int i = nums.length - 1; i >= 0; i--) {
            int maxLength = 1;
            int maxCount = 1;
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[j] > nums[i]) {
                    int length = dp[j][0];
                    int count = dp[j][1];
                    if (length + 1 > maxLength) {
                        maxLength = length + 1;
                        maxCount = count;
                    } else if (length + 1 == maxLength) {
                        maxCount += count;
                    }
                }
            }
            if (maxLength > LISLength) {
                LISLength = maxLength;
                LISCount = maxCount;
            } else if (maxLength == LISLength) {
                LISCount += maxCount;
            }
            dp[i] = new int[] { maxLength, maxCount };
        }
        return LISCount;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0673_NumberOfLongestIncreasingSubsequence_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_0673_number_of_longest_increasing_subsequence/java/Solution0673_NumberOfLongestIncreasingSubsequence_Approach1Test.java)
- [`Solution0673_NumberOfLongestIncreasingSubsequence_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_0673_number_of_longest_increasing_subsequence/java/Solution0673_NumberOfLongestIncreasingSubsequence_Approach2Test.java)
- [`Solution0673_NumberOfLongestIncreasingSubsequence_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_0673_number_of_longest_increasing_subsequence/java/Solution0673_NumberOfLongestIncreasingSubsequence_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
