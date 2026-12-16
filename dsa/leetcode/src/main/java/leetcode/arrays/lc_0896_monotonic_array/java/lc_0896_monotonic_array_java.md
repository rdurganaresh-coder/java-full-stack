<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #896 — Monotonic Array

### *Arrays, Hashing & Greedy · Array*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#896** | 🟢 Easy | Array | [`Solution0896_MonotonicArray.java`](./Solution0896_MonotonicArray.java) | [Open Problem](https://leetcode.com/problems/monotonic-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

An array is **monotonic** if it is either monotone increasing or monotone decreasing.

An array `nums` is monotone increasing if for all `i <= j`, `nums[i] <= nums[j]`. An array `nums` is monotone decreasing if for all `i <= j`, `nums[i] >= nums[j]`.

Given an integer array `nums`, return `true` _if the given array is monotonic, or_`false` _otherwise_.

**Example 1:**
    
    
    **Input:** nums = [1,2,2,3]
    **Output:** true
    

**Example 2:**
    
    
    **Input:** nums = [6,5,4,4]
    **Output:** true
    

**Example 3:**
    
    
    **Input:** nums = [1,3,2]
    **Output:** false
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `-10^5 <= nums[i] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: NeetCode Optimal Java — [`Solution0896_MonotonicArray.java`](./Solution0896_MonotonicArray.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Welcome to my article! This artcle starts with "How we think about a solution". In other words, that is my thought process to solve the question. This article explains how I get to my solution instead of just posting solution codes or out of blue algorithms. I hope this aricle is helpful for someone.

**Intuition**

Use two flags to check this is increasing or decreasing.

---

**Solution Video**

**\u2B50\uFE0F\u2B50\uFE0F Don\'t forget to subscribe to my channel! \u2B50\uFE0F\u2B50\uFE0F**

Thank you for your support!

---

**Approach**

**How we think about a solution.**

At first, I solved this question with two loops simply like this.

This solution passed all test cases and beated about 60%... not bad. but I realized that we can check both simultaneously if we have `two flags`.

---

**The `two flags` indicates that input is increasing or decreasing.**

---

The both flags start with `True`

First of all, check length of input and if length of input is `1` return `true`.

Next, we start from `index 1`. Compare two numbers at `index 1` and `index 0`

This is increasing case, so in the end the `two flags` should be above.

We can consider the same numbers as both cases, so this is increasing case because `is_dec` was already `false`, so in the end the `two flags` should be the same.

This is increasing case, the `both flag` should be the same. Then finish looping.

After that, check both flags and if one of them is still `true`, that means we have `Monotonic Array`, so return `true`.

Of course, during looping, if both flags are `false`, we can immediately return `false`.

And one more thing

I use `or` at the last step in the codes. It covers cases like `[1,3,2]`. In this case, loop 2 times and `is_dec` turn into `false` in the first loop and `is_inc` turn into `false` in the second loop.

So now both flags are `false` and finish looping.

What I\'m trying to say is that

---

Finishing loop is not always true case.

---

That\'s why I check `both flags` with `or`.

Be careful.

Let\'s see a real algorithm!

Algorithm Overview:
1. Initialize variables `is_inc` and `is_dec` to `True` to track whether the sequence is increasing or decreasing.
2. Iterate through the input list `nums` starting from the second element.
3. Update `is_inc` to `False` if the current element is less than the previous element.
4. Update `is_dec` to `False` if the current element is greater than the previous element.
5. If both `is_inc` and `is_dec` are `False`, return `False` as the sequence is neither strictly increasing nor strictly decreasing.
6. Return `True` if either `is_inc` or `is_dec` is `True`, indicating that the sequence is either strictly increasing or strictly decreasing.

Detailed Explanation:
1. Initialize variables `is_inc` and `is_dec` to `True` to indicate that the sequence is initially assumed to be both increasing and decreasing.
2. Iterate through the input list `nums` starting from the second element (index 1).
3. Check if the sequence is not both increasing and decreasing (i.e., both `is_inc` and `is_dec` are `False`). If so, return `False` since the sequence is neither strictly increasing nor strictly decreasing.
4. Check if the current element (`nums[i]`) is less than the previous element (`nums[i-1]`). If true, update `is_inc` to `False` since the sequence is no longer strictly increasing.
5. Check if the current element (`nums[i]`) is greater than the previous element (`nums[i-1]`). If true, update `is_dec` to `False` since the sequence is no longer strictly decreasing.
6. After iterating through the entire list, if either `is_inc` or `is_dec` is `True`, return `True` indicating that the sequence is either strictly increasing or strictly decreasing. If both are `False`, return `False`.

---

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

---

Thank you for reading my post.

My previous post for daily coding challenge on Sep 30th, 2023
https://leetcode.com/problems/132-pattern/solutions/4107495/video-how-we-think-about-a-solution-stack-python-javascript-java-c/

_Explanation source: [original post](https://leetcode.com/problems/monotonic-array/solutions/6097952/)_

```java
import java.util.*;

public class Solution0896_MonotonicArray {
    public boolean isMonotonic(int[] nums) {
        boolean inc = true, dec = true;

        for (int i = 0; i < nums.length - 1; i++) {
            if (nums[i] > nums[i + 1])
                inc = false;
            if (nums[i] < nums[i + 1])
                dec = false;
        }

        return inc || dec;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0896_MonotonicArrayTest.java`](../../../../../../test/java/leetcode/arrays/lc_0896_monotonic_array/java/Solution0896_MonotonicArrayTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
