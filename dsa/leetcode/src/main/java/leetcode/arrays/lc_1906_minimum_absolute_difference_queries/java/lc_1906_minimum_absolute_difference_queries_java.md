<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1906 — Minimum Absolute Difference Queries

### *Arrays, Hashing & Greedy · Array, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1906** | 🟡 Medium | Array, Prefix Sum | [`Solution1906_MinimumAbsoluteDifferenceQueries.java`](./Solution1906_MinimumAbsoluteDifferenceQueries.java) | [Open Problem](https://leetcode.com/problems/minimum-absolute-difference-queries/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

The **minimum absolute difference** of an array `a` is defined as the **minimum value** of `|a[i] - a[j]|`, where `0 <= i < j < a.length` and `a[i] != a[j]`. If all elements of `a` are the **same** , the minimum absolute difference is `-1`.

  * For example, the minimum absolute difference of the array `[5,_2_ ,_3_ ,7,2]` is `|2 - 3| = 1`. Note that it is not `0` because `a[i]` and `a[j]` must be different.



You are given an integer array `nums` and the array `queries` where `queries[i] = [l_i, r_i]`. For each query `i`, compute the **minimum absolute difference** of the **subarray** `nums[l_i...r_i]` containing the elements of `nums` between the **0-based** indices `l_i` and `r_i` (**inclusive**).

Return _an**array** _`ans` _where_ `ans[i]` _is the answer to the_ `i^th` _query_.

A **subarray** is a contiguous sequence of elements in an array.

The value of `|x|` is defined as:

  * `x` if `x >= 0`.
  * `-x` if `x < 0`.



**Example 1:**
    
    
    **Input:** nums = [1,3,4,8], queries = [[0,1],[1,2],[2,3],[0,3]]
    **Output:** [2,1,4,1]
    **Explanation:** The queries are processed as follows:
    - queries[0] = [0,1]: The subarray is [_1_ ,_3_] and the minimum absolute difference is |1-3| = 2.
    - queries[1] = [1,2]: The subarray is [_3_ ,_4_] and the minimum absolute difference is |3-4| = 1.
    - queries[2] = [2,3]: The subarray is [_4_ ,_8_] and the minimum absolute difference is |4-8| = 4.
    - queries[3] = [0,3]: The subarray is [1,_3_ ,_4_ ,8] and the minimum absolute difference is |3-4| = 1.
    

**Example 2:**
    
    
    **Input:** nums = [4,5,2,2,7,10], queries = [[2,3],[0,2],[0,5],[3,5]]
    **Output:** [-1,1,1,3]
    **Explanation:** The queries are processed as follows:
    - queries[0] = [2,3]: The subarray is [2,2] and the minimum absolute difference is -1 because all the
      elements are the same.
    - queries[1] = [0,2]: The subarray is [_4_ ,_5_ ,2] and the minimum absolute difference is |4-5| = 1.
    - queries[2] = [0,5]: The subarray is [_4_ ,_5_ ,2,2,7,10] and the minimum absolute difference is |4-5| = 1.
    - queries[3] = [3,5]: The subarray is [2,_7_ ,_10_] and the minimum absolute difference is |7-10| = 3.
    

**Constraints:**

  * `2 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 100`
  * `1 <= queries.length <= 2 * 10^4`
  * `0 <= l_i < r_i < nums.length`

---

## ☕ Java Solutions

### 💡 Approach 1: My java 42ms solution 100% faster — [`Solution1906_MinimumAbsoluteDifferenceQueries.java`](./Solution1906_MinimumAbsoluteDifferenceQueries.java)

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

_Explanation source: [original post](https://leetcode.com/problems/minimum-absolute-difference-queries/solutions/8420632/)_

```java
import java.util.*;

public class Solution1906_MinimumAbsoluteDifferenceQueries {
    public int[] minDifference(int[] nums, int[][] queries) {
        int n = nums.length;
        int[][] psum = new int[nums.length + 1][];
        psum[0] = new int[101];
        for(int i = 0; i < nums.length; i++){
            psum[i + 1] = psum[i].clone();
            psum[i + 1][nums[i]]++;
        }
        int[] res = new int[queries.length];
        for(int i = 0; i < res.length; i++){
            int l = queries[i][0];
            int r = queries[i][1];
            int prev = -1;
            int min = Integer.MAX_VALUE;
            for(int j = 1; j < 101; j++){
                if(psum[r + 1][j] - psum[l][j] == 0){
                    continue;
                }
                if(prev != -1){
                    min = Math.min(min, j - prev);
                }
                prev = j;
            }
            if(min == Integer.MAX_VALUE){
                res[i] = -1;
            }else{
                res[i] = min;
            }
        }
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1906_MinimumAbsoluteDifferenceQueriesTest.java`](../../../../../../test/java/leetcode/arrays/lc_1906_minimum_absolute_difference_queries/java/Solution1906_MinimumAbsoluteDifferenceQueriesTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
