<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #3113 — Find the Number of Subarrays Where Boundary Elements Are Maximum

### *Stacks & Queues · Array, Binary Search, Stack, Monotonic Stack*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3113** | 🔴 Hard | Array, Binary Search, Stack, Monotonic Stack | [`Solution3113_FindTheNumberOfSubarraysWhereBoundaryElementsAreMaximum.java`](./Solution3113_FindTheNumberOfSubarraysWhereBoundaryElementsAreMaximum.java) | [Open Problem](https://leetcode.com/problems/find-the-number-of-subarrays-where-boundary-elements-are-maximum/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array of **positive** integers `nums`.

Return the number of subarrays of `nums`, where the **first** and the **last** elements of the subarray are _equal_ to the **largest** element in the subarray.

**Example 1:**

**Input:** nums = [1,4,3,3,2]

**Output:** 6

**Explanation:**

There are 6 subarrays which have the first and the last elements equal to the largest element of the subarray:

  * subarray `[**_1_** ,4,3,3,2]`, with its largest element 1. The first element is 1 and the last element is also 1.
  * subarray `[1,_**4**_ ,3,3,2]`, with its largest element 4. The first element is 4 and the last element is also 4.
  * subarray `[1,4,_**3**_ ,3,2]`, with its largest element 3. The first element is 3 and the last element is also 3.
  * subarray `[1,4,3,_**3**_ ,2]`, with its largest element 3. The first element is 3 and the last element is also 3.
  * subarray `[1,4,3,3,_**2**_]`, with its largest element 2. The first element is 2 and the last element is also 2.
  * subarray `[1,4,_**3,3**_ ,2]`, with its largest element 3. The first element is 3 and the last element is also 3.



Hence, we return 6.

**Example 2:**

**Input:** nums = [3,3,3]

**Output:** 6

**Explanation:**

There are 6 subarrays which have the first and the last elements equal to the largest element of the subarray:

  * subarray `[_**3**_ ,3,3]`, with its largest element 3. The first element is 3 and the last element is also 3.
  * subarray `[3,**_3_** ,3]`, with its largest element 3. The first element is 3 and the last element is also 3.
  * subarray `[3,3,_**3**_]`, with its largest element 3. The first element is 3 and the last element is also 3.
  * subarray `[**_3,3_** ,3]`, with its largest element 3. The first element is 3 and the last element is also 3.
  * subarray `[3,_**3,3**_]`, with its largest element 3. The first element is 3 and the last element is also 3.
  * subarray `[_**3,3,3**_]`, with its largest element 3. The first element is 3 and the last element is also 3.



Hence, we return 6.

**Example 3:**

**Input:** nums = [1]

**Output:** 1

**Explanation:**

There is a single subarray of `nums` which is `[**_1_**]`, with its largest element 1. The first element is 1 and the last element is also 1.

Hence, we return 1.

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution3113_FindTheNumberOfSubarraysWhereBoundaryElementsAreMaximum.java`](./Solution3113_FindTheNumberOfSubarraysWhereBoundaryElementsAreMaximum.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

For each subarray ending at `A[i]`,
we need to find next bigger element on its left,
so use a stack to solve this problem.
<br>

**Explanation**

Each element in the `stack` holds:
The value of the element itself.
The count of subarrays where this element is the minimum thus far.

For each `a` in `A`,
we try to find the subarray ending at `a`,
firstly pop all element smaller than `a`,
This ensures that the stack maintains monotonically decreasing.

If stack doesn\'t end,
we push `a` to the stack.
then we update the occurence of `a`,
finally increment the occurence to result `res`.
<br>

**Example**

Let\'s illustrate with Example 1:

Input: [1, 4, 3, 3, 2]
Iteration 1: a = 1, stack: [{1, 1}]
Iteration 2: a = 4, stack: [{4, 1}]
Iteration 3: a = 3, stack: [{4, 1}, {3, 1}]
Iteration 4: a = 3, stack: [{4, 1}, {3, 2}]
Iteration 5: a = 2, stack: [{4, 1}, {3, 2}, {2, 1}]
<br>

**Complexity**

Time `O(n)`
Space `O(n)`
<br>

**Java**

**C++**

**Python**

_Explanation source: [original post](https://leetcode.com/problems/find-the-number-of-subarrays-where-boundary-elements-are-maximum/solutions/5017056/)_

```java
import java.util.*;

public class Solution3113_FindTheNumberOfSubarraysWhereBoundaryElementsAreMaximum {
    public long numberOfSubarrays(int[] nums) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3113_FindTheNumberOfSubarraysWhereBoundaryElementsAreMaximumTest.java`](../../../../../../test/java/leetcode/stacks_queues/lc_3113_find_the_number_of_subarrays_where_boundary_elements_are_maxim/java/Solution3113_FindTheNumberOfSubarraysWhereBoundaryElementsAreMaximumTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
