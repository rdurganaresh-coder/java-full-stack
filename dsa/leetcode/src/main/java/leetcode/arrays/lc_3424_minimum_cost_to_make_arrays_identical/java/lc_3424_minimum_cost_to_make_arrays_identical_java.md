<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #3424 — Minimum Cost to Make Arrays Identical

### *Arrays, Hashing & Greedy · Array, Greedy, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3424** | 🟡 Medium | Array, Greedy, Sorting | [`Solution3424_MinimumCostToMakeArraysIdentical_Approach1.java`](./Solution3424_MinimumCostToMakeArraysIdentical_Approach1.java) · [`Solution3424_MinimumCostToMakeArraysIdentical_Approach2.java`](./Solution3424_MinimumCostToMakeArraysIdentical_Approach2.java) · [`Solution3424_MinimumCostToMakeArraysIdentical_Approach3.java`](./Solution3424_MinimumCostToMakeArraysIdentical_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-cost-to-make-arrays-identical/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two integer arrays `arr` and `brr` of length `n`, and an integer `k`. You can perform the following operations on `arr` _any_ number of times:

  * Split `arr` into _any_ number of **contiguous** subarrays and rearrange these subarrays in _any order_. This operation has a fixed cost of `k`.
  * Choose any element in `arr` and add or subtract a positive integer `x` to it. The cost of this operation is `x`.




Return the **minimum** total cost to make `arr` **equal** to `brr`.

**Example 1:**

**Input:** arr = [-7,9,5], brr = [7,-2,-5], k = 2

**Output:** 13

**Explanation:**

  * Split `arr` into two contiguous subarrays: `[-7]` and `[9, 5]` and rearrange them as `[9, 5, -7]`, with a cost of 2.
  * Subtract 2 from element `arr[0]`. The array becomes `[7, 5, -7]`. The cost of this operation is 2.
  * Subtract 7 from element `arr[1]`. The array becomes `[7, -2, -7]`. The cost of this operation is 7.
  * Add 2 to element `arr[2]`. The array becomes `[7, -2, -5]`. The cost of this operation is 2.



The total cost to make the arrays equal is `2 + 2 + 7 + 2 = 13`.

**Example 2:**

**Input:** arr = [2,1], brr = [2,1], k = 0

**Output:** 0

**Explanation:**

Since the arrays are already equal, no operations are needed, and the total cost is 0.

**Constraints:**

  * `1 <= arr.length == brr.length <= 10^5`
  * `0 <= k <= 2 * 10^10`
  * `-10^5 <= arr[i] <= 10^5`
  * `-10^5 <= brr[i] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: [Java/C++/Python] Sort — [`Solution3424_MinimumCostToMakeArraysIdentical_Approach1.java`](./Solution3424_MinimumCostToMakeArraysIdentical_Approach1.java)

#### 📝 Explanation

**Intuition**

Option 1: don't swap
Option 2: Swap once

**Explanation**

If we swap, the order of `arr` and `brr` doesn't matter,
we can sort `arr` and `brr`,
and that's the order how we will match elements in `arr` and `brr`.

**Complexity**

Time `O(sort)`
Space `O(sort)`
<br>

_Explanation source: [original post](https://leetcode.com/problems/minimum-cost-to-make-arrays-identical/solutions/6299204/)_

```java
import java.util.*;

public class Solution3424_MinimumCostToMakeArraysIdentical_Approach1 {
    public long minCost(int[] a, int[] b, long k) {
            long res1 = 0, res2 = 0;
            for (int i = 0; i < a.length; ++i) {
                res1 += Math.abs(a[i] - b[i]);
            }
            Arrays.sort(a);
            Arrays.sort(b);
            for (int i = 0; i < a.length; ++i) {
                res2 += Math.abs(a[i] - b[i]);
            }
            return Math.min(res1, res2 + k);
        }
}
```

### 💡 Approach 2: Python3 ||  7 lines,  sort or don't sort     || T/S: 90% / 77% — [`Solution3424_MinimumCostToMakeArraysIdentical_Approach2.java`](./Solution3424_MinimumCostToMakeArraysIdentical_Approach2.java)

#### 📝 Explanation

[https://leetcode.com/problems/minimum-cost-to-make-arrays-identical/submissions/1515251965/](https://leetcode.com/problems/minimum-cost-to-make-arrays-identical/submissions/1515251965/)

I could be wrong, but I think that time complexity is *O*(*N* log*N*) and space complexity is *O*(*N*), in which *N* ~ `len(arr)`.

_Explanation source: [original post](https://leetcode.com/problems/minimum-cost-to-make-arrays-identical/solutions/6299595/)_

```java
import java.util.*;

import java.util.Arrays;

public class Solution3424_MinimumCostToMakeArraysIdentical_Approach2 {
    private long score(int[] a_list, int[] b_list) {
        long res = 0;
        for (int i = 0; i < a_list.length; i++) {
            res += Math.abs((long) a_list[i] - (long) b_list[i]);}
        return res; }

    public long minCost(int[] arr, int[] brr, long k) {
        long originalScore = score(arr, brr);

        int[] sorted_arr = arr.clone();
        int[] sorted_brr = brr.clone();
        Arrays.sort(sorted_arr);
        Arrays.sort(sorted_brr);
        long sortedScore = score(sorted_arr, sorted_brr) + k;

        return Math.min(originalScore, sortedScore);}
}
```

### 💡 Approach 3: Most Optimal Solution ✅Beats 100% | C++| Java | Python | JavaScript — [`Solution3424_MinimumCostToMakeArraysIdentical_Approach3.java`](./Solution3424_MinimumCostToMakeArraysIdentical_Approach3.java)

#### 📝 Explanation

**⬆️Upvote if it helps ⬆️**

---

**Connect with me on Linkedin [Bijoy Sing]**

---

---

**Intuition 🧠**

The goal is to transform the array `arr` into `brr` by minimizing the cost of transformation. There are two possible approaches:
1. **Raw Cost**: Direct transformation without rearranging.
2. **Rearranged Cost**: Transformation after rearranging `arr`.

We aim to choose the method that gives the minimum cost.

**Approach 🔄**

1. **Raw Transformation** 🌱:
   - First, calculate the cost of transforming `arr` directly into `brr` by calculating the absolute difference between corresponding elements.

2. **Rearranged Transformation** 🔀:
   - Sort both `arr` and `brr`.
   - Then, calculate the cost of transforming the sorted `arr` into the sorted `brr`.
   - The rearrangement operation has a fixed cost `k`.

3. **Return Minimum** 🎯:
   - Return the minimum of the two costs (`raw` and `srt`).

**Complexity ⏱️**

- **Time Complexity**:
   - Sorting the arrays takes `O(n log n)`. Thus, the overall time complexity is $$O(n \log n)$$.

- **Space Complexity**:
   - We use extra space for temporary arrays, so the space complexity is $$O(n)$$.

**Example 🔍**

- **Example 1**:
   - `arr = [1, 5, 6]`, `brr = [3, 2, 7]`, and `k = 10`
   - **Raw Cost**: Transform `arr` into `brr` directly: the cost is `abs(1-3) + abs(5-2) + abs(6-7) = 2 + 3 + 1 = 6`.
   - **Rearranged Cost**: Sort both arrays: `arr = [1, 5, 6]` and `brr = [2, 3, 7]`. The cost is `k + abs(1-2) + abs(5-3) + abs(6-7) = 10 + 1 + 2 + 1 = 14`.
   - **Final Answer**: The minimum cost is `min(6, 14) = 6`.

**If you have any questions or need further clarification, feel free to drop a comment! 😊**

_Explanation source: [original post](https://leetcode.com/problems/minimum-cost-to-make-arrays-identical/solutions/6299552/)_

```java
import java.util.*;

public class Solution3424_MinimumCostToMakeArraysIdentical_Approach3 {
    public long minCost(int[] arr, int[] brr, long k) {
        int len = arr.length;
        
        long raw = 0;
        for (int i = 0; i < len; i++) {
            raw += Math.abs((long) arr[i] - brr[i]);
        }
        
        int[] tmp = arr.clone();
        int[] dst = brr.clone();
        
        Arrays.sort(tmp);
        Arrays.sort(dst);
        
        long srt = k;
        for (int i = 0; i < len; i++) {
            srt += Math.abs((long) tmp[i] - dst[i]);
        }
        
        return Math.min(raw, srt);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3424_MinimumCostToMakeArraysIdentical_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_3424_minimum_cost_to_make_arrays_identical/java/Solution3424_MinimumCostToMakeArraysIdentical_Approach1Test.java)
- [`Solution3424_MinimumCostToMakeArraysIdentical_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_3424_minimum_cost_to_make_arrays_identical/java/Solution3424_MinimumCostToMakeArraysIdentical_Approach2Test.java)
- [`Solution3424_MinimumCostToMakeArraysIdentical_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_3424_minimum_cost_to_make_arrays_identical/java/Solution3424_MinimumCostToMakeArraysIdentical_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
