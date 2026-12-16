<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2567 — Minimum Score by Changing Two Elements

### *Arrays, Hashing & Greedy · Array, Greedy, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2567** | 🟡 Medium | Array, Greedy, Sorting | [`Solution2567_MinimumScoreByChangingTwoElements_Approach1.java`](./Solution2567_MinimumScoreByChangingTwoElements_Approach1.java) · [`Solution2567_MinimumScoreByChangingTwoElements_Approach2.java`](./Solution2567_MinimumScoreByChangingTwoElements_Approach2.java) · [`Solution2567_MinimumScoreByChangingTwoElements_Approach3.java`](./Solution2567_MinimumScoreByChangingTwoElements_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-score-by-changing-two-elements/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums`.

  * The **low** score of `nums` is the **minimum** absolute difference between elements at two different indices in `nums`.
  * The **high** score of `nums` is the **maximum** absolute difference between elements at two different indices in `nums`.
  * The **score** of `nums` is the sum of the **high** and **low** scores.



Return the **minimum score** after **changing two elements** of `nums`.

**Example 1:**

**Input:** nums = [1,4,7,8,5]

**Output:** 3

**Explanation:**

  * Change `nums[0]` and `nums[1]` to be 6 so that `nums` becomes [6,6,7,8,5].
  * The low score is the minimum absolute difference: |6 - 6| = 0.
  * The high score is the maximum absolute difference: |8 - 5| = 3.
  * The sum of high and low score is 3.



**Example 2:**

**Input:** nums = [1,4,3]

**Output:** 0

**Explanation:**

  * Change `nums[1]` and `nums[2]` to 1 so that `nums` becomes [1,1,1].
  * The sum of maximum absolute difference and minimum absolute difference is 0.



**Constraints:**

  * `3 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2567_MinimumScoreByChangingTwoElements_Approach1.java`](./Solution2567_MinimumScoreByChangingTwoElements_Approach1.java)

```java
import java.util.*;

public class Solution2567_MinimumScoreByChangingTwoElements_Approach1 {

    public int minimizeSum(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        return Math.min(
            Math.min(nums[n - 3] - nums[0], nums[n - 2] - nums[1]),
            nums[n - 1] - nums[2]
        );
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2567_MinimumScoreByChangingTwoElements_Approach2.java`](./Solution2567_MinimumScoreByChangingTwoElements_Approach2.java)

```java
import java.util.*;

public class Solution2567_MinimumScoreByChangingTwoElements_Approach2 {

    public int minimizeSum(int[] nums) {
        int mn1 = Integer.MAX_VALUE,
            mn2 = Integer.MAX_VALUE,
            mn3 = Integer.MAX_VALUE;
        int mx1 = Integer.MIN_VALUE,
            mx2 = Integer.MIN_VALUE,
            mx3 = Integer.MIN_VALUE;

        for (int x : nums) {
            if (x < mn1) {
                mn3 = mn2;
                mn2 = mn1;
                mn1 = x;
            } else if (x < mn2) {
                mn3 = mn2;
                mn2 = x;
            } else if (x < mn3) {
                mn3 = x;
            }

            if (x > mx1) {
                mx3 = mx2;
                mx2 = mx1;
                mx1 = x;
            } else if (x > mx2) {
                mx3 = mx2;
                mx2 = x;
            } else if (x > mx3) {
                mx3 = x;
            }
        }

        return Math.min(mx1 - mn3, Math.min(mx2 - mn2, mx3 - mn1));
    }
}
```

### 💡 Approach 3: ✅ Trim the Ends: Left, Right or Both | O(n) | Beats 100% — [`Solution2567_MinimumScoreByChangingTwoElements_Approach3.java`](./Solution2567_MinimumScoreByChangingTwoElements_Approach3.java)

#### 📝 Explanation

**Intuition**

**Two scores.**
The low score is the smallest difference between two numbers. The high score is the largest one, which is always . Example 1:

For the initial array  and , so .

**Shrink the high score.**
Changing a middle number moves neither  nor , so both changes go to the ends. That leaves three options: the 2 smallest, 1 of each, or the 2 largest:

**The low score is 0 by construction.**
Give each changed number the value of a number we keep. That makes a duplicate, so the low score is , and the changed numbers stay inside the range:

**Pair the ends.**
Each option is one of the 3 largest values minus one of the 3 smallest:

The question is how to find them. We can always sort the array:

But there is a better way.

**Approach | O(n)**

**Only 6 numbers matter.**
The answer needs just the 3 smallest and the 3 largest values, so there's no need to sort. One pass finds them in $$O(n)$$.

**Python and C++ have it built in.**
Python's  and  keep a heap of 3 values as they scan, and C++'s  into a 3-element array does the same:

**Elsewhere, keep 3 by hand.**
Keep the 3 smallest values so far in a sorted array. A new value below the last one pushes it out and slides into place:

**The largest are the smallest negatives.**
The 3 smallest values of  are minus the 3 largest of , so one helper handles both ends:

**Complexity**

**Time** $$O(n)$$: one pass for the 3 smallest and one for the 3 largest.
**Space** $$O(1)$$: two arrays of 3.

**Bonus: One Line | Beats 100%**

Reverse the 3 smallest and subtract them from the 3 largest, position by position:

_Explanation source: [original post](https://leetcode.com/problems/minimum-score-by-changing-two-elements/solutions/8617338/)_

```java
import java.util.*;

public class Solution2567_MinimumScoreByChangingTwoElements_Approach3 {
    public int minimizeSum(int[] nums) {
        int[] small = new int[3], neg = new int[3];  // the 3 smallest values, and the 3 smallest negated ones: minus the 3 largest
        Arrays.fill(small, Integer.MAX_VALUE);
        Arrays.fill(neg, Integer.MAX_VALUE);
        for (int x : nums) {
            keep(small, x);
            keep(neg, -x);
        }
        return Math.min(-neg[0] - small[2], Math.min(-neg[1] - small[1], -neg[2] - small[0]));
    }

    private void keep(int[] three, int x) {  // three: the 3 smallest values so far, ascending
        if (x >= three[2])
            return;
        int i = 2;
        for (; i > 0 && three[i - 1] > x; i--)
            three[i] = three[i - 1];
        three[i] = x;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2567_MinimumScoreByChangingTwoElements_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_2567_minimum_score_by_changing_two_elements/java/Solution2567_MinimumScoreByChangingTwoElements_Approach1Test.java)
- [`Solution2567_MinimumScoreByChangingTwoElements_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_2567_minimum_score_by_changing_two_elements/java/Solution2567_MinimumScoreByChangingTwoElements_Approach2Test.java)
- [`Solution2567_MinimumScoreByChangingTwoElements_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_2567_minimum_score_by_changing_two_elements/java/Solution2567_MinimumScoreByChangingTwoElements_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
