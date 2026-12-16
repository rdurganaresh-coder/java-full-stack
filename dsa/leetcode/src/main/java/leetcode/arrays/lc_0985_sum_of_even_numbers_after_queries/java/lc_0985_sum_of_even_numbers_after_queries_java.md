<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #985 — Sum of Even Numbers After Queries

### *Arrays, Hashing & Greedy · Array, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#985** | 🟡 Medium | Array, Simulation | [`Solution0985_SumOfEvenNumbersAfterQueries.java`](./Solution0985_SumOfEvenNumbersAfterQueries.java) | [Open Problem](https://leetcode.com/problems/sum-of-even-numbers-after-queries/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums` and an array `queries` where `queries[i] = [val_i, index_i]`.

For each query `i`, first, apply `nums[index_i] = nums[index_i] + val_i`, then print the sum of the even values of `nums`.

Return _an integer array_`answer` _where_`answer[i]`_is the answer to the_`i^th` _query_.

**Example 1:**
    
    
    **Input:** nums = [1,2,3,4], queries = [[1,0],[-3,1],[-4,0],[2,3]]
    **Output:** [8,6,2,4]
    **Explanation:** At the beginning, the array is [1,2,3,4].
    After adding 1 to nums[0], the array is [2,2,3,4], and the sum of even values is 2 + 2 + 4 = 8.
    After adding -3 to nums[1], the array is [2,-1,3,4], and the sum of even values is 2 + 4 = 6.
    After adding -4 to nums[0], the array is [-2,-1,3,4], and the sum of even values is -2 + 4 = 2.
    After adding 2 to nums[3], the array is [-2,-1,3,6], and the sum of even values is -2 + 6 = 4.
    

**Example 2:**
    
    
    **Input:** nums = [1], queries = [[4,0]]
    **Output:** [0]
    

**Constraints:**

  * `1 <= nums.length <= 10^4`
  * `-10^4 <= nums[i] <= 10^4`
  * `1 <= queries.length <= 10^4`
  * `-10^4 <= val_i <= 10^4`
  * `0 <= index_i < nums.length`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0985_SumOfEvenNumbersAfterQueries.java`](./Solution0985_SumOfEvenNumbersAfterQueries.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

I do my best everyday to give a clear explanation, so to help everyone improve their skills.

Thank you for reading! \uD83D\uDE04 Comment if you have any questions or feedback.

---

**Java - With Explanation**

**Java - Clean Code**

_Explanation source: [original post](https://leetcode.com/problems/sum-of-even-numbers-after-queries/solutions/2603267/)_

```java
import java.util.*;

public class Solution0985_SumOfEvenNumbersAfterQueries {
    public int[] sumEvenAfterQueries(int[] A, int[][] queries) {
        int S = 0;
        for (int x: A)
            if (x % 2 == 0)
                S += x;

        int[] ans = new int[queries.length];

        for (int i = 0; i < queries.length; ++i) {
            int val = queries[i][0], index = queries[i][1];
            if (A[index] % 2 == 0) S -= A[index];
            A[index] += val;
            if (A[index] % 2 == 0) S += A[index];
            ans[i] = S;
        }

        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0985_SumOfEvenNumbersAfterQueriesTest.java`](../../../../../../test/java/leetcode/arrays/lc_0985_sum_of_even_numbers_after_queries/java/Solution0985_SumOfEvenNumbersAfterQueriesTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
