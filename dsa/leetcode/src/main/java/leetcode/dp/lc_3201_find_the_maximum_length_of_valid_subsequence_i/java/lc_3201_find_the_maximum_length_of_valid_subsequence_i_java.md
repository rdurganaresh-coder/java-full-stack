<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3201 — Find the Maximum Length of Valid Subsequence I

### *Dynamic Programming · Array, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3201** | 🟡 Medium | Array, Dynamic Programming | [`Solution3201_FindTheMaximumLengthOfValidSubsequenceI_Approach1.java`](./Solution3201_FindTheMaximumLengthOfValidSubsequenceI_Approach1.java) · [`Solution3201_FindTheMaximumLengthOfValidSubsequenceI_Approach2.java`](./Solution3201_FindTheMaximumLengthOfValidSubsequenceI_Approach2.java) · [`Solution3201_FindTheMaximumLengthOfValidSubsequenceI_Approach3.java`](./Solution3201_FindTheMaximumLengthOfValidSubsequenceI_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-the-maximum-length-of-valid-subsequence-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums`. 

A subsequence `sub` of `nums` with length `x` is called **valid** if it satisfies:

  * `(sub[0] + sub[1]) % 2 == (sub[1] + sub[2]) % 2 == ... == (sub[x - 2] + sub[x - 1]) % 2.`



Return the length of the **longest** **valid** subsequence of `nums`.

**Example 1:**

**Input:** nums = [1,2,3,4]

**Output:** 4

**Explanation:**

The longest valid subsequence is `[1, 2, 3, 4]`.

**Example 2:**

**Input:** nums = [1,2,1,1,2,1,2]

**Output:** 6

**Explanation:**

The longest valid subsequence is `[1, 2, 1, 2, 1, 2]`.

**Example 3:**

**Input:** nums = [1,3]

**Output:** 2

**Explanation:**

The longest valid subsequence is `[1, 3]`.

**Constraints:**

  * `2 <= nums.length <= 2 * 10^5`
  * `1 <= nums[i] <= 10^7`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3201_FindTheMaximumLengthOfValidSubsequenceI_Approach1.java`](./Solution3201_FindTheMaximumLengthOfValidSubsequenceI_Approach1.java)

```java
import java.util.*;

public class Solution3201_FindTheMaximumLengthOfValidSubsequenceI_Approach1 {

    public int maximumLength(int[] nums) {
        int res = 0;
        int[][] patterns = { { 0, 0 }, { 0, 1 }, { 1, 0 }, { 1, 1 } };
        for (int[] pattern : patterns) {
            int cnt = 0;
            for (int num : nums) {
                if (num % 2 == pattern[cnt % 2]) {
                    cnt++;
                }
            }
            res = Math.max(res, cnt);
        }
        return res;
    }
}
```

### 💡 Approach 2: 💥 Find the Max Length of Valid Subsequence I – Full Parity Domination 💻🧠 — [`Solution3201_FindTheMaximumLengthOfValidSubsequenceI_Approach2.java`](./Solution3201_FindTheMaximumLengthOfValidSubsequenceI_Approach2.java)

#### 📝 Explanation

**📘 Problem Understanding (Detailed Theory)**

You're given an array of integers nums.
You need to find the longest subsequence such that the sum of every two adjacent elements has the same parity — either all sums are even or all sums are odd.

**🔑 Definitions**

Even + Even = Even ✅

Odd + Odd = Even ✅

Odd + Even = Odd ✅

Even + Odd = Odd ✅

So for the sums to be consistently even, the subsequence must consist of same parity elements.
For the sums to be consistently odd, the subsequence must be alternating even and odd elements.

**🧪 2 Valid Subsequence Types**

We must explore both strategies:

**1️⃣ Same-Parity Subsequence**

👉 Valid when all adjacent elements have same parity
✔️ All Even or All Odd
➡️ Just count the max number of same-parity elements

Example:
Input: [1, 2, 4, 6]
Valid Same-Parity Subseq: [2, 4, 6] → All even
All sums = even

**2️⃣ Alternating-Parity Subsequence**

👉 Valid when parity alternates, i.e., odd → even → odd...
✔️ All adjacent sums will be odd
➡️ We use dynamic programming here

Build longest sequence where:

Even follows odd, or

Odd follows even

Example:
Input: [1, 2, 1, 2]
Valid Alternating Subseq: [1, 2, 1, 2]
All sums = odd (1+2, 2+1, 1+2)

**💡 Intuition**

We are asked to find the longest subsequence such that the sum of every two consecutive elements has the same parity (either always even or always odd).

This naturally leads to two valid types of subsequences:

Same parity subsequence — All even or all odd numbers.

Alternating parity subsequence — Even, odd, even, odd... (or vice versa), ensuring that (a + b) % 2 is the same throughout.

**🔍 Approach**

Count all even and odd numbers in the array — this gives the max length for same parity subsequences.

Use dynamic tracking (greedy-like) for alternating subsequence:

Use two variables:

**even_dp**: max alternating sequence ending in even

**odd_dp**: max alternating sequence ending in odd

Traverse the array, for each number:

If it's even, update even_dp = max(even_dp, odd_dp + 1)

If it's odd, update odd_dp = max(odd_dp, even_dp + 1)

Return the maximum among:

- count of evens

- count of odds

- even_dp

- odd_dp

**🧮 Complexity**

Time Complexity: O(n)
(One pass for counting, another for building DP tracking)

Space Complexity: O(1)
(Only variables used, no extra data structures)

**🧠 Algorithm Flow**

Count even and odd elements in one pass

Build alternating parity subsequence using 2 DP variables:

even_dp → longest subsequence ending in even

odd_dp → longest subsequence ending in odd

Return the maximum of all 4 values

✅ Efficient

✅ Simple tracking

✅ Covers both "same parity" and "alternating parity" cases.

If this kitten can stand up for my code, maybe you can too 🧡

_Explanation source: [original post](https://leetcode.com/problems/find-the-maximum-length-of-valid-subsequence-i/solutions/6964257/)_

```java
import java.util.*;

public class Solution3201_FindTheMaximumLengthOfValidSubsequenceI_Approach2 {
    public int maximumLength(int[] nums) {
        int countEven = 0;
        int countOdd = 0;
        for (int num : nums) {
            if (num % 2 == 0) {
                countEven++;
            } else {
                countOdd++;
            }
        }

        int evenDp = 0;
        int oddDp = 0;
        for (int num : nums) {
            if (num % 2 == 0) {
                evenDp = Math.max(evenDp, oddDp + 1);
            } else {
                oddDp = Math.max(oddDp, evenDp + 1);
            }
        }

        return Math.max(Math.max(countEven, countOdd), Math.max(evenDp, oddDp));
    }
}
```

### 💡 Approach 3: Easy Solution || beats 100% || example walkthrough  — [`Solution3201_FindTheMaximumLengthOfValidSubsequenceI_Approach3.java`](./Solution3201_FindTheMaximumLengthOfValidSubsequenceI_Approach3.java)

#### 📝 Explanation

**LeetCode Solution: Maximum Alternating Parity Subsequence**

**Problem Overview**

Given an array `nums`, we need to find the **maximum length of a subsequence** such that the **parity** (evenness or oddness) of the sum of every pair of consecutive elements in the subsequence remains consistent.

More specifically:

* Either all adjacent sums should be **even** `(x = 0)`
* Or all adjacent sums should be **odd** `(x = 1)`

Return the maximum length of such a valid subsequence.

---

**🧠 Intuition**

This is a variation of the **Longest Alternating Subsequence** problem, with the twist being based on the **sum parity** of adjacent elements instead of the elements themselves.

For any two adjacent elements in the selected subsequence:

* `(nums[i] + nums[j]) % 2` should be the same for all adjacent pairs.

We explore multiple methods: memoization, bottom-up DP, and greedy.

---

**❌ Memoization Approach (Gives MLE)**

We define `solve(ind, prev, x)` as the maximum subsequence length starting from `ind`, with last selected index `prev` and target sum parity `x`.

**Why it fails**

* `O(n^2)` state space due to `(ind, prev)` with memoization.
* Causes **Memory Limit Exceeded** for large input sizes.

---

**❌ Bottom-Up DP Approach (Gives TLE)**

Use two DP arrays:

* `dp0[i]`: Max length ending at `i` with even sum constraint.
* `dp1[i]`: Max length ending at `i` with odd sum constraint.

**Why it fails**

* `O(n^2)` time due to nested loops.
* Causes **Time Limit Exceeded** on large arrays.

---

**🙌 Found this helpful?**

**Give it an upvote!**

**✅ Optimized Greedy Approach (AC Solution)**

Instead of trying all subsequences, we can keep track of how long we can alternate starting from either even or odd.

**Intuition**

* There are two possible strategies:

  1. Count maximum number of elements with same parity.
  2. Alternate odd → even → odd → even... to maintain parity of `(odd + even) % 2 = 1` (odd sum) or `(even + even)` or `(odd + odd)` for even sum.
* This greedy strategy ensures the valid subsequence condition without storing DP states.

**Example Walkthrough**

**Input**

**Step-by-step**

We try to form a subsequence with consistent adjacent sum parity.

* Greedy alternating parity:

  * Start with odd (1)
  * Next even (6), valid pair: 1+6 = 7 (odd)
  * Next odd (3), 6+3 = 9 (odd)
  * Next even (2), 3+2 = 5 (odd)
  * Subsequence: \[1,6,3,2] of length 4

Also:

* Count of evens = 3 (6, 8, 2)
* Count of odds = 4 (1, 3, 5, ...)

So, longest valid subsequence = max(4, 3, 4) = **4**

**Output**

---

**Time Complexity**

* **Memoization:** O(n²) → MLE
* **Bottom-Up DP:** O(n²) → TLE
* **Greedy Solution:** O(n)

**Space Complexity**

* **Memoization:** O(n²)
* **Bottom-Up:** O(n)
* **Greedy:** O(1)

---

**✅ Summary**

This problem teaches the importance of choosing the right method for large constraints. While memoization and DP can solve smaller inputs, greedy optimization provides the only feasible linear-time solution here.

---
**🙌 Found this helpful?**

**Give it an upvote!**

---

> Happy coding! 🚀

_Explanation source: [original post](https://leetcode.com/problems/find-the-maximum-length-of-valid-subsequence-i/solutions/6964649/)_

```java
import java.util.*;

public class Solution3201_FindTheMaximumLengthOfValidSubsequenceI_Approach3 {
    public int maximumLength(int[] nums) {
        int cnt1 = 0, cnt2 = 0;
        for (int num : nums) {
            if (num % 2 == 0) cnt1++;
            else cnt2++;
        }

        int eve = 0, odd = 0;
        for (int num : nums) {
            if (num % 2 == 0)
                eve = Math.max(eve, odd + 1);
            else
                odd = Math.max(odd, eve + 1);
        }

        return Math.max(Math.max(cnt1, cnt2), Math.max(eve, odd));
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3201_FindTheMaximumLengthOfValidSubsequenceI_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_3201_find_the_maximum_length_of_valid_subsequence_i/java/Solution3201_FindTheMaximumLengthOfValidSubsequenceI_Approach1Test.java)
- [`Solution3201_FindTheMaximumLengthOfValidSubsequenceI_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_3201_find_the_maximum_length_of_valid_subsequence_i/java/Solution3201_FindTheMaximumLengthOfValidSubsequenceI_Approach2Test.java)
- [`Solution3201_FindTheMaximumLengthOfValidSubsequenceI_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_3201_find_the_maximum_length_of_valid_subsequence_i/java/Solution3201_FindTheMaximumLengthOfValidSubsequenceI_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
