<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1191 — K-Concatenation Maximum Sum

### *Dynamic Programming · Array, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1191** | 🟡 Medium | Array, Dynamic Programming | [`Solution1191_KConcatenationMaximumSum.java`](./Solution1191_KConcatenationMaximumSum.java) | [Open Problem](https://leetcode.com/problems/k-concatenation-maximum-sum/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array `arr` and an integer `k`, modify the array by repeating it `k` times.

For example, if `arr = [1, 2]` and `k = 3 `then the modified array will be `[1, 2, 1, 2, 1, 2]`.

Return the maximum sub-array sum in the modified array. Note that the length of the sub-array can be `0` and its sum in that case is `0`.

As the answer can be very large, return the answer **modulo** `10^9 + 7`.

**Example 1:**

**Input:** arr = [1, 2], k = 3

**Output:** 9

**Explanation:**

The concatenated array is `[1, 2, 1, 2, 1, 2]`.

The maximum-sum subarray is the entire array, with sum 1 + 2 + 1 + 2 + 1 + 2 = 9.

**Example 2:**

**Input:** arr = [1, -2, 1], k = 5

**Output:** 2

**Explanation:**

The concatenated array is `[1, -2, 1, 1, -2, 1, 1, -2, 1, 1, -2, 1, 1, -2, 1]`.

The maximum-sum subarray is `[1, 1]`, formed by the last element of one copy and the first element of the next copy, with sum 1 + 1 = 2.

**Example 3:**

**Input:** arr = [-1, -2], k = 7

**Output:** 0

**Explanation:**

Every element in the concatenated array is negative, so no subarray has a positive sum. Therefore, the maximum possible sum is 0.

**Constraints:**

  * `1 <= arr.length <= 10^5`
  * `1 <= k <= 10^5`
  * `-10^4 <= arr[i] <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: Beats 100% — [`Solution1191_KConcatenationMaximumSum.java`](./Solution1191_KConcatenationMaximumSum.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/k-concatenation-maximum-sum/solutions/8610026/)_

```java
import java.util.*;

public class Solution1191_KConcatenationMaximumSum {
    public int kConcatenationMaxSum(int[] arr, int k) {
        int n = arr.length;
        long maxFirst=-(long)1e18;
        long sum=0;
        for(int i=0;i<n;i++){
            sum += arr[i];
            maxFirst = Math.max(maxFirst,sum);
        }

        long sm = 0;
        long max = -(long)1e18;
        long last = -1;
        for(int i=0;i<n;i++){
            sm = Math.max(sm+arr[i],arr[i]);
            max = Math.max(max,sm);

            if(i==n-1) last = sm;
        }

        long mod = (long)1e9+7;
        k--;
        if(max<0) return 0;
        if(k==0) return (int)(max%mod);

        if(sum>0){
            long next = (k-1)*sum + maxFirst;
            max = Math.max(max,last+next);
        }else{
            max = Math.max(max,last+maxFirst);
        }

        
        
        return (int)(max%mod);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1191_KConcatenationMaximumSumTest.java`](../../../../../../test/java/leetcode/dp/lc_1191_k_concatenation_maximum_sum/java/Solution1191_KConcatenationMaximumSumTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
