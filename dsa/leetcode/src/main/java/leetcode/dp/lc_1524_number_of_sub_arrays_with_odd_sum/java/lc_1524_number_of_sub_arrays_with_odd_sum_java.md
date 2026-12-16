<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1524 — Number of Sub-arrays With Odd Sum

### *Dynamic Programming · Array, Math, Dynamic Programming, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1524** | 🟡 Medium | Array, Math, Dynamic Programming, Prefix Sum | [`Solution1524_NumberOfSubArraysWithOddSum_Approach1.java`](./Solution1524_NumberOfSubArraysWithOddSum_Approach1.java) · [`Solution1524_NumberOfSubArraysWithOddSum_Approach2.java`](./Solution1524_NumberOfSubArraysWithOddSum_Approach2.java) · [`Solution1524_NumberOfSubArraysWithOddSum_Approach3.java`](./Solution1524_NumberOfSubArraysWithOddSum_Approach3.java) | [Open Problem](https://leetcode.com/problems/number-of-sub-arrays-with-odd-sum/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array of integers `arr`, return _the number of subarrays with an**odd** sum_.

Since the answer can be very large, return it modulo `10^9 + 7`.

**Example 1:**
    
    
    **Input:** arr = [1,3,5]
    **Output:** 4
    **Explanation:** All subarrays are [[1],[1,3],[1,3,5],[3],[3,5],[5]]
    All sub-arrays sum are [1,4,9,3,8,5].
    Odd sums are [1,9,3,5] so the answer is 4.
    

**Example 2:**
    
    
    **Input:** arr = [2,4,6]
    **Output:** 0
    **Explanation:** All subarrays are [[2],[2,4],[2,4,6],[4],[4,6],[6]]
    All sub-arrays sum are [2,6,12,4,10,6].
    All sub-arrays have even sum and the answer is 0.
    

**Example 3:**
    
    
    **Input:** arr = [1,2,3,4,5,6,7]
    **Output:** 16
    

**Constraints:**

  * `1 <= arr.length <= 10^5`
  * `1 <= arr[i] <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1524_NumberOfSubArraysWithOddSum_Approach1.java`](./Solution1524_NumberOfSubArraysWithOddSum_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Youtube**

---

**🚀 **Beats 100% | Number of Sub-arrays With Odd Sum | Optimized Approach**

---

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

---

**💡 Problem Breakdown**

We are given an array of integers, and we need to count the **number of subarrays** that have an **odd sum**.

- Since the count can be large, we return the result **modulo** \(10^9 + 7\).
- A **subarray** is a contiguous part of the array.
- **Example:**

---

**🚀 Approach Overview**

**🔹 **Key Observations**

1. **Prefix Sum** helps in quickly determining the sum of any subarray.
2. Instead of checking **all possible subarrays** (which is too slow), we track **odd and even prefix sums**.
3. If the **current prefix sum** is **odd**, it means there are subarrays ending here with odd sums.

**🔹 **Strategy**

- Maintain a **prefix sum** while traversing the array.
- Count how many times the **prefix sum was odd** and use it to count valid subarrays efficiently.

---

**⏳ Complexity Analysis**

- **Time Complexity:** `O(N)`, as we traverse the array once.
- **Space Complexity:** `O(1)`, as we use only a few variables.

---

**📝 Code Implementation**

**🔵 Java Solution**

---

**🟢 C++ Solution**

---

**🟣 Python3 Solution**

---

**🔴 C Solution**

---

**🟠 JavaScript Solution**

---

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

_Explanation source: [original post](https://leetcode.com/problems/number-of-sub-arrays-with-odd-sum/solutions/6464951/)_

```java
import java.util.*;

public class Solution1524_NumberOfSubArraysWithOddSum_Approach1 {

    public int numOfSubarrays(int[] arr) {
        final int MOD = (int) (1e9 + 7);
        int n = arr.length;
        int count = 0;

        // Generate all possible subarrays
        for (int startIndex = 0; startIndex < n; startIndex++) {
            int currentSum = 0;
            // Iterate through each subarray starting at startIndex
            for (int endIndex = startIndex; endIndex < n; endIndex++) {
                currentSum += arr[endIndex];
                // Check if the sum is odd
                if (currentSum % 2 != 0) {
                    count++;
                }
            }
        }

        return count % MOD;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1524_NumberOfSubArraysWithOddSum_Approach2.java`](./Solution1524_NumberOfSubArraysWithOddSum_Approach2.java)

```java
import java.util.*;

public class Solution1524_NumberOfSubArraysWithOddSum_Approach2 {

    public int numOfSubarrays(int[] arr) {
        final int MOD = 1_000_000_007;
        int n = arr.length;
        
        // dp to track counts for even and odd sum subarrays
        int[][] dp = new int[2][2];
        
        // Stores the final count of subarrays with an odd sum
        int count = dp[1][0];
        
        for (int i = 0; i < n; i++) {
            // Alternates between 0 and 1 for even/odd index tracking
            int idx = i & 1;
            // Determines if the current element is odd (1) or even (0)
            int parity = arr[i] & 1;
            
            // If the current element is odd, it contributes to odd subarrays
            // If the current element is even, it contributes to even subarrays
            dp[parity][idx] = (1 + dp[0][1 - idx]) % MOD;
            dp[1 - parity][idx] = dp[1][1 - idx] % MOD;
            
            // Accumulate the count of odd subarrays
            count = (count + dp[1][idx]) % MOD;
        }
        return count;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1524_NumberOfSubArraysWithOddSum_Approach3.java`](./Solution1524_NumberOfSubArraysWithOddSum_Approach3.java)

```java
import java.util.*;

public class Solution1524_NumberOfSubArraysWithOddSum_Approach3 {

    public int numOfSubarrays(int[] arr) {
        final int MOD = 1_000_000_007;
        int count = 0, prefixSum = 0;
        // evenCount starts as one since the initial sum (0) is even
        int oddCount = 0, evenCount = 1;

        for (int num : arr) {
            prefixSum += num;
            // If current prefix sum is even, add the number of odd subarrays
            if (prefixSum % 2 == 0) {
                count += oddCount;
                evenCount++;
            } else {
                // If current prefix sum is odd, add the number of even
                // subarrays
                count += evenCount;
                oddCount++;
            }

            count %= MOD; // To handle large results
        }

        return count;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1524_NumberOfSubArraysWithOddSum_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_1524_number_of_sub_arrays_with_odd_sum/java/Solution1524_NumberOfSubArraysWithOddSum_Approach1Test.java)
- [`Solution1524_NumberOfSubArraysWithOddSum_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_1524_number_of_sub_arrays_with_odd_sum/java/Solution1524_NumberOfSubArraysWithOddSum_Approach2Test.java)
- [`Solution1524_NumberOfSubArraysWithOddSum_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_1524_number_of_sub_arrays_with_odd_sum/java/Solution1524_NumberOfSubArraysWithOddSum_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
