<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #3046 — Split the Array

### *Arrays, Hashing & Greedy · Array, Hash Table, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3046** | 🟢 Easy | Array, Hash Table, Counting | [`Solution3046_SplitTheArray.java`](./Solution3046_SplitTheArray.java) | [Open Problem](https://leetcode.com/problems/split-the-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums` of **even** length. You have to split the array into two parts `nums1` and `nums2` such that:

  * `nums1.length == nums2.length == nums.length / 2`.
  * `nums1` should contain **distinct** elements.
  * `nums2` should also contain **distinct** elements.



Return `true` _if it is possible to split the array, and_`false` _otherwise_ _._

**Example 1:**
    
    
    **Input:** nums = [1,1,2,2,3,4]
    **Output:** true
    **Explanation:** One of the possible ways to split nums is nums1 = [1,2,3] and nums2 = [1,2,4].
    

**Example 2:**
    
    
    **Input:** nums = [1,1,1,1]
    **Output:** false
    **Explanation:** The only possible way to split nums is nums1 = [1,1] and nums2 = [1,1]. Both nums1 and nums2 do not contain distinct elements. Therefore, we return false.
    

**Constraints:**

  * `1 <= nums.length <= 100`
  * `nums.length % 2 == 0 `
  * `1 <= nums[i] <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: 0ms 100% beat in java very easiest code 😊. — [`Solution3046_SplitTheArray.java`](./Solution3046_SplitTheArray.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

We don\'t have to care about length of 2 arrays.

**Solution Video**

**\u2B50\uFE0F\u2B50\uFE0F Don\'t forget to subscribe to my channel! \u2B50\uFE0F\u2B50\uFE0F**

Thank you for your support!

---

**Approach**

In this problem, the task is to determine the conditions under which it\'s not possible to create two arrays satisfying the given conditions, rather than focusing on the lengths of the two arrays, as implied by the description\'s mention of an even length input array.

Based on the description, we can create

Let\'s think about when frequency of numbers is `1`. In this case, we have one `3` and `4`. Since above example is true case, if freqency of numbers is `1`, we can create two arrays with the condition the description says.

How about frequency of numbers is `2`. We have two `1` and `2`. Seems like that is also fine.

I added new numbers, `1` and `5`.

Let\'s think about this case. we can create `[1,2,3]` and `[1,2,4]`. Let\'s add `5` at first. frequency of `5` is `1`, so we can put `5` into `nums1` or `nums2`. Let\'s put `5` into `nums1`

Let\'s try to put `1` into `nums2`

We break the condition the description says, because `1` in `nums2` is duplicate number.

How about swtiching `1` and `5`. It\'s the same result. `1` is duplicate number in `nums1`.

From this example,

---

\u2B50\uFE0F Points

If we have 3 same numbers or more, we should return `false`.

---

Easy!\uD83D\uDE06
Let\'s see solution codes and step by step algorithm!

---

\u2B50\uFE0F I recently created a video on how I\'ve been using LeetCode to learn.

---

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Step by step algorithm**

1. **Initialize a dictionary to count occurrences of each number:**

This dictionary will store the count of occurrences of each number in the `nums` array.

2. **Count occurrences of each number in the array:**

This loop iterates through each number `n` in the `nums` array. It updates the count of `n` in the `count` dictionary by 1, adding 1 to the existing count if `n` is already a key in the dictionary, or initializing the count to 1 if `n` is encountered for the first time.

3. **Check if any number appears more than twice:**

This loop iterates through the values of the `count` dictionary, which represent the counts of each number in the `nums` array. If any count exceeds 2, it means that there are more than two occurrences of some number in the array. In such a case, the function returns `False`, indicating that it\'s not possible to split the array into two parts satisfying the conditions.

4. **Return `True` if no number appears more than twice:**

If the loop completes without finding any number appearing more than twice, it means that the `nums` array can be split into two parts where each part contains distinct elements and has equal lengths. Therefore, the function returns `True`.

This algorithm efficiently determines if it\'s possible to split the array according to the given conditions.

---

Thank you for reading my post.

\u25A0 Twitter
https://twitter.com/CodingNinjaAZ

\u2B50\uFE0F My previous video

_Explanation source: [original post](https://leetcode.com/problems/split-the-array/solutions/4781128/)_

```java
import java.util.*;

public class Solution3046_SplitTheArray {
    public boolean isPossibleToSplit(int[] nums) {
        int[] numbers = new int[101];

        // for (int i: nums) {   It is also valid .
        //    if (++numbers[i] > 2) return false; 
        //  }

        for (int i: nums) { 
            if (numbers[i]++ >= 2) 
                return false; 
        }

        return true;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3046_SplitTheArrayTest.java`](../../../../../../test/java/leetcode/arrays/lc_3046_split_the_array/java/Solution3046_SplitTheArrayTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
