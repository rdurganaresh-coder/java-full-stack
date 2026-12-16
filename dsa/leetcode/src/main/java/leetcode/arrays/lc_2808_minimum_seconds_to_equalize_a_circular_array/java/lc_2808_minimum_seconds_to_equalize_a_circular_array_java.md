<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2808 — Minimum Seconds to Equalize a Circular Array

### *Arrays, Hashing & Greedy · Array, Hash Table*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2808** | 🟡 Medium | Array, Hash Table | [`Solution2808_MinimumSecondsToEqualizeACircularArray.java`](./Solution2808_MinimumSecondsToEqualizeACircularArray.java) | [Open Problem](https://leetcode.com/problems/minimum-seconds-to-equalize-a-circular-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** array `nums` containing `n` integers.

At each second, you perform the following operation on the array:

  * For every index `i` in the range `[0, n - 1]`, replace `nums[i]` with either `nums[i]`, `nums[(i - 1 + n) % n]`, or `nums[(i + 1) % n]`.



**Note** that all the elements get replaced simultaneously.

Return _the**minimum** number of seconds needed to make all elements in the array_ `nums` _equal_.

**Example 1:**
    
    
    **Input:** nums = [1,2,1,2]
    **Output:** 1
    **Explanation:** We can equalize the array in 1 second in the following way:
    - At 1^st second, replace values at each index with [nums[3],nums[1],nums[3],nums[3]]. After replacement, nums = [2,2,2,2].
    It can be proven that 1 second is the minimum amount of seconds needed for equalizing the array.
    

**Example 2:**
    
    
    **Input:** nums = [2,1,3,3,2]
    **Output:** 2
    **Explanation:** We can equalize the array in 2 seconds in the following way:
    - At 1^st second, replace values at each index with [nums[0],nums[2],nums[2],nums[2],nums[3]]. After replacement, nums = [2,3,3,3,3].
    - At 2^nd second, replace values at each index with [nums[1],nums[1],nums[2],nums[3],nums[4]]. After replacement, nums = [3,3,3,3,3].
    It can be proven that 2 seconds is the minimum amount of seconds needed for equalizing the array.
    

**Example 3:**
    
    
    **Input:** nums = [5,5,5,5]
    **Output:** 0
    **Explanation:** We don't need to perform any operations as all elements in the initial array are the same.
    

**Constraints:**

  * `1 <= n == nums.length <= 10^5`
  * `1 <= nums[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2808_MinimumSecondsToEqualizeACircularArray.java`](./Solution2808_MinimumSecondsToEqualizeACircularArray.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition:**
Assume the final values of the modified array `nums` are all `x`s, then `x` must be among the original input array.

Suppose `i < j`, `nums[i] == nums[j] == x` and `nums[k] != x`for all `k` such that `i < k < j`. we can derive following conclusion:

**Since each second we can only change the neighbors of `x`s, we can  at most  change 2 numbers among those between 2 `x`s each second. Therefore, at least `(j - i) / 2` seconds needed to change to `x` all numbers between `i` and `j`.**

----

**Algorithm:**

 1. Use `HashMap/dict` to store the indices of same numbers;
2. Traverse the indices of same numbers to find the longest distance between them and divide it by 2;
3. Find the minimum value among the values in step 2.

For the above python 3 code, we can trade `O(n)` space and time for better readability as follows:

**Analysis:**

Time & space: `O(n)`, where `n = nums.length`.

----

**Q & A:**

*Q1:*  l.append(l[0] + n) --> why is this done?

 (For the following answer, credit to -- **@IndominouS**)
*A1:*  To calculate the circular distance between the 1st and last indices.

As it is circular array the right element of the last element will be first element of the array.

(first,second,last) refers to indices of appearances.

[__first__second _ _ last _ _ _n - 1]

Imagine adding the array two times:

[__first__second _ _ last _ _ _n - 1] + [__first__second _ _ last _ _ _n - 1]

Now to calculate the right partner of last element we need to add the index of first element after rotating.
So after rotating we have traversed over n elements and the first will arrive at (first)th index hence we add ((index of first) + n)
so as to calculate [(index of first after rotation) - last index)]

**Summary**
This is a circular array, and we need to find the right neighbor for the last index, the first index, which need to add the size of the array `n`to compute the correct distance between the two neighbors.

*Q2:* Why is it `O(n)`, as we have the following nested for loops?

*A2:* Suppose we had NOT appended any element for each list `l`. the code would be as follows:

Since all list `l`s are from the indices of input, no more and no less,  we actually traverse all `n` indices of the input and the time cost is `O(n)`.

Let us further suppose we double the sizes of all list `l`s,

then we at most visit `2 * n` elements after completion of the nested for loops, and the time cost `O(2 * n) = O(n)`.

For the original code, each list `l` adds only `1` element, and `len(l) + 1 <= 2 * len(l)`, that is, the increased size of list `l` is still no more than the double size of the original list `l`.

Therefore, the time cost is `O(n + m) <= O(n + n) = O(n)`, where `m` is the number of  list `l`s, of course `m <= n`.

**End of Q & A**

----

Please
**Upvote**

if the post is helpful for you.

_Explanation source: [original post](https://leetcode.com/problems/minimum-seconds-to-equalize-a-circular-array/solutions/3867958/)_

```java
import java.util.*;

public class Solution2808_MinimumSecondsToEqualizeACircularArray {
    public int minimumSeconds(List<Integer> nums) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2808_MinimumSecondsToEqualizeACircularArrayTest.java`](../../../../../../test/java/leetcode/arrays/lc_2808_minimum_seconds_to_equalize_a_circular_array/java/Solution2808_MinimumSecondsToEqualizeACircularArrayTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
