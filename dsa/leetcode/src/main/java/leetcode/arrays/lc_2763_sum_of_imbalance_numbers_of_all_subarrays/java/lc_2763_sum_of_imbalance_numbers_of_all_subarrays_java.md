<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2763 — Sum of Imbalance Numbers of All Subarrays

### *Arrays, Hashing & Greedy · Array, Hash Table, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2763** | 🔴 Hard | Array, Hash Table, Enumeration | [`Solution2763_SumOfImbalanceNumbersOfAllSubarrays.java`](./Solution2763_SumOfImbalanceNumbersOfAllSubarrays.java) | [Open Problem](https://leetcode.com/problems/sum-of-imbalance-numbers-of-all-subarrays/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

The **imbalance number** of a **0-indexed** integer array `arr` of length `n` is defined as the number of indices in `sarr = sorted(arr)` such that:

  * `0 <= i < n - 1`, and
  * `sarr[i+1] - sarr[i] > 1`



Here, `sorted(arr)` is the function that returns the sorted version of `arr`.

Given a **0-indexed** integer array `nums`, return _the**sum of imbalance numbers** of all its **subarrays**_.

A **subarray** is a contiguous **non-empty** sequence of elements within an array.

**Example 1:**
    
    
    **Input:** nums = [2,3,1,4]
    **Output:** 3
    **Explanation:** There are 3 subarrays with non-zero**** imbalance numbers:
    - Subarray [3, 1] with an imbalance number of 1.
    - Subarray [3, 1, 4] with an imbalance number of 1.
    - Subarray [1, 4] with an imbalance number of 1.
    The imbalance number of all other subarrays is 0. Hence, the sum of imbalance numbers of all the subarrays of nums is 3. 
    

**Example 2:**
    
    
    **Input:** nums = [1,3,3,3,5]
    **Output:** 8
    **Explanation:** There are 7 subarrays with non-zero imbalance numbers:
    - Subarray [1, 3] with an imbalance number of 1.
    - Subarray [1, 3, 3] with an imbalance number of 1.
    - Subarray [1, 3, 3, 3] with an imbalance number of 1.
    - Subarray [1, 3, 3, 3, 5] with an imbalance number of 2. 
    - Subarray [3, 3, 3, 5] with an imbalance number of 1. 
    - Subarray [3, 3, 5] with an imbalance number of 1.
    - Subarray [3, 5] with an imbalance number of 1.
    The imbalance number of all other subarrays is 0. Hence, the sum of imbalance numbers of all the subarrays of nums is 8. 

**Constraints:**

  * `1 <= nums.length <= 1000`
  * `1 <= nums[i] <= nums.length`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2763_SumOfImbalanceNumbersOfAllSubarrays.java`](./Solution2763_SumOfImbalanceNumbersOfAllSubarrays.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Solution 1**

Each time, check the array start at `A[i]`,
and add `A[i + 1], A[i + 2] ...` one by one.
At first, the current imbalance number `cur = 0`,
when add `A[j]`,
check if `A[j] + 1` and `A[j] - 1` already in the subarray.

If `A[j] + 1` not in `seen` and `A[j] - 1` not in `seen`,
`A[j]` will make imbalance number increment `cur += 1`.

If `A[j] + 1` in `seen` and `A[j] - 1` in `seen`,
`A[j]` will make imbalance number decrement `cur -= 1`.

Then update result with current imbalance number `res += cur`.
<br>

**Complexity**
Time `O(n^2)`
Space `O(n)`
<br>

**Java**

**C++**

**Python**

<br>

**Solution 2**

From solution 1, we know that,
for each `A[i]`,
we focus if `A[i] + 1` and `A[i] - 1` in the subarray.

If `A[i]` in the subarray and `A[i] + 1` not,
it means `A[i]` can contribute one point to imbalance number.

On this kind of problem,
we can check the contribution of each A[i].
Usually need to find some information,
like next bigger on left and right,
which can be solved in O(n).

So in the first loop,
we go through from `A[0]` to `A[n - 1]`,
and find out the position of `A[i]` or `A[i] + 1` on `A[i]` left.

Then in the second loop,
we go through from `A[n - 1]` to `A[0]`,
and find out the position of `A[i] - 1` on `A[i]` right.

The valid number of subarray with `A[i]` and without `A[i] + 1`,
is `(distance on left) * (distance on right)`.

Finally return the sum of contribution for all `A[i]`.
In each subarray, the biggest `A[i]` won\'t count score,
but we counted its contribution.
There are `n * (n + 1) / 2` subarrays,
so we return `res - n * (n + 1) / 2`.
<br>

**Complexity**
Time `O(n)`
Space `O(n)`
<br>

**Java**

**C++**

**Python**

_Explanation source: [original post](https://leetcode.com/problems/sum-of-imbalance-numbers-of-all-subarrays/solutions/3706561/)_

```java
import java.util.*;

public class Solution2763_SumOfImbalanceNumbersOfAllSubarrays {
    public int sumImbalanceNumbers(int[] nums) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2763_SumOfImbalanceNumbersOfAllSubarraysTest.java`](../../../../../../test/java/leetcode/arrays/lc_2763_sum_of_imbalance_numbers_of_all_subarrays/java/Solution2763_SumOfImbalanceNumbersOfAllSubarraysTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
