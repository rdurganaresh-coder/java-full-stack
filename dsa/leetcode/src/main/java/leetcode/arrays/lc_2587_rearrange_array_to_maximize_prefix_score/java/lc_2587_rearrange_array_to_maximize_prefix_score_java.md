<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2587 — Rearrange Array to Maximize Prefix Score

### *Arrays, Hashing & Greedy · Array, Greedy, Sorting, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2587** | 🟡 Medium | Array, Greedy, Sorting, Prefix Sum | [`Solution2587_RearrangeArrayToMaximizePrefixScore.java`](./Solution2587_RearrangeArrayToMaximizePrefixScore.java) | [Open Problem](https://leetcode.com/problems/rearrange-array-to-maximize-prefix-score/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums`. You can rearrange the elements of `nums` to **any order** (including the given order).

Let `prefix` be the array containing the prefix sums of `nums` after rearranging it. In other words, `prefix[i]` is the sum of the elements from `0` to `i` in `nums` after rearranging it. The **score** of `nums` is the number of positive integers in the array `prefix`.

Return _the maximum score you can achieve_.

**Example 1:**
    
    
    **Input:** nums = [2,-1,0,1,-3,3,-3]
    **Output:** 6
    **Explanation:** We can rearrange the array into nums = [2,3,1,-1,-3,0,-3].
    prefix = [2,5,6,5,2,2,-1], so the score is 6.
    It can be shown that 6 is the maximum score we can obtain.
    

**Example 2:**
    
    
    **Input:** nums = [-2,-3,0]
    **Output:** 0
    **Explanation:** Any rearrangement of the array will result in a score of 0.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `-10^6 <= nums[i] <= 10^6`

---

## ☕ Java Solutions

### 💡 Approach 1: Java Beats 100%/93% Highly/Micro-Optimized Solution — [`Solution2587_RearrangeArrayToMaximizePrefixScore.java`](./Solution2587_RearrangeArrayToMaximizePrefixScore.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The order of positive numbers in our array does not matter. We only care that they come first, and that negative numbers are sorted after zeroes, and in decreasing order. Instead of sorting the entire array, we can just sort the negatives.

**Approach**

<!-- Describe your approach to solving the problem. -->
The initial approach is to count the number of positives, zeroes, and negatives. Since we are using a primitive array, we cannot rely on dynamic resizing, so we must either choose to initialize the array with nums.length space and fill as we count, or count and initialize/fill the array in a separate loop.

Here, since initialzing the array early could introduce extra zeroes, I chose to do a separate loop instead. I also check for an early return here when no positive numbers exist first to avoid wasted compute.

After we have filled the negative array, we can sort to get the numbers in decreasing order. There is no need to reverse here as we can iterate backwards through the array.

Since we've already handled the case of no positive numbers, we can count all zeroes towards our resultant score, along with the number of positives. Now, we just need to iterate through the negatives until our sum is no longer positive, adding to the score each iteration.

This algorithm still has the same time complexity as the simple solution, but I quite enjoy making these small optimization for the LeetCode 100%. If you have any suggested improvements, please leave a comment!

**Complexity**

- Time complexity: O(n log n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(n)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/rearrange-array-to-maximize-prefix-score/solutions/7065978/)_

```java
import java.util.*;

public class Solution2587_RearrangeArrayToMaximizePrefixScore {
    public int maxScore(int[] nums) {
        long sum = 0;
        int positives = 0, zeroes = 0, negatives = 0;

        for (int num : nums) {
            if (num > 0) {
                sum += num;
                positives++;
            } else if (num == 0) {
                zeroes++;
            } else {
                negatives++;
            }
        }

        if (positives <= 0) return 0;

        int[] negativeArr = new int[negatives];
        int k = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] < 0) {
                negativeArr[k] = nums[i];
                k++;
            }
        }
        int score = zeroes + positives;
        Arrays.sort(negativeArr);

        for (int i = negativeArr.length - 1; i >= 0; i--) {
            sum += negativeArr[i];
            if (sum <= 0) break;
            score++;
        }
        return score;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2587_RearrangeArrayToMaximizePrefixScoreTest.java`](../../../../../../test/java/leetcode/arrays/lc_2587_rearrange_array_to_maximize_prefix_score/java/Solution2587_RearrangeArrayToMaximizePrefixScoreTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
