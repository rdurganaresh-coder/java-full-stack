<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #3468 — Find the Number of Copy Arrays

### *Bit Manipulation & Math · Array, Math*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3468** | 🟡 Medium | Array, Math | [`Solution3468_FindTheNumberOfCopyArrays_Approach1.java`](./Solution3468_FindTheNumberOfCopyArrays_Approach1.java) · [`Solution3468_FindTheNumberOfCopyArrays_Approach2.java`](./Solution3468_FindTheNumberOfCopyArrays_Approach2.java) · [`Solution3468_FindTheNumberOfCopyArrays_Approach3.java`](./Solution3468_FindTheNumberOfCopyArrays_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-the-number-of-copy-arrays/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array `original` of length `n` and a 2D array `bounds` of length `n x 2`, where `bounds[i] = [u_i, v_i]`.

You need to find the number of **possible** arrays `copy` of length `n` such that:

  1. `(copy[i] - copy[i - 1]) == (original[i] - original[i - 1])` for `1 <= i <= n - 1`.
  2. `u_i <= copy[i] <= v_i` for `0 <= i <= n - 1`.



Return the number of such arrays.

**Example 1:**

**Input:** original = [1,2,3,4], bounds = [[1,2],[2,3],[3,4],[4,5]]

**Output:** 2

**Explanation:**

The possible arrays are:

  * `[1, 2, 3, 4]`
  * `[2, 3, 4, 5]`



**Example 2:**

**Input:** original = [1,2,3,4], bounds = [[1,10],[2,9],[3,8],[4,7]]

**Output:** 4

**Explanation:**

The possible arrays are:

  * `[1, 2, 3, 4]`
  * `[2, 3, 4, 5]`
  * `[3, 4, 5, 6]`
  * `[4, 5, 6, 7]`



**Example 3:**

**Input:** original = [1,2,1,2], bounds = [[1,1],[2,3],[3,3],[2,3]]

**Output:** 0

**Explanation:**

No array is possible.

**Constraints:**

  * `2 <= n == original.length <= 10^5`
  * `1 <= original[i] <= 10^9`
  * `bounds.length == n`
  * `bounds[i].length == 2`
  * `1 <= bounds[i][0] <= bounds[i][1] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: [Python, Java, C++] Elegant & Short | O(n) | Greedy — [`Solution3468_FindTheNumberOfCopyArrays_Approach1.java`](./Solution3468_FindTheNumberOfCopyArrays_Approach1.java)

#### 📝 Explanation

**Complexity**

- Time complexity: $$O(n)$$
- Space complexity: $$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/find-the-number-of-copy-arrays/solutions/6482076/)_

```java
import java.util.*;

public class Solution3468_FindTheNumberOfCopyArrays_Approach1 {
    public int countArrays(int[] original, int[][] bounds) {
        int left = bounds[0][0];
        int right = bounds[0][1];

        for (int i = 1; i < original.length; i++) {
            int diff = original[i] - original[i - 1];

            left = Math.max(left + diff, bounds[i][0]);
            right = Math.min(right + diff, bounds[i][1]);

            if (left > right) {
                return 0;
            }
        }

        return right - left + 1;
    }
}
```

### 💡 Approach 2: ✅EASY 100% BEATS🔥||💡EXPLAIN FOR BEGINNERS || 🌟JAVA | 🌟C++ | 🌟C | 🌟Python | 🌟Python3 — [`Solution3468_FindTheNumberOfCopyArrays_Approach2.java`](./Solution3468_FindTheNumberOfCopyArrays_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/find-the-number-of-copy-arrays/solutions/6482293/)_

```java
import java.util.*;

public class Solution3468_FindTheNumberOfCopyArrays_Approach2 {
    public int countArrays(int[] org, int[][] bnds) {
        int n = org.length;
        
        // Initialize the range of possible values for copy[0]
        int left = bnds[0][0]; // Minimum possible value for copy[0]
        int right = bnds[0][1]; // Maximum possible value for copy[0]

        // Iterate over the array and adjust the valid range based on constraints
        for (int i = 1; i < n; i++) {
            int diff = org[i] - org[0]; // Compute difference relative to original[0]
            
            // Update left bound: copy[i] = copy[0] + diff must be at least bnds[i][0]
            left = Math.max(left, bnds[i][0] - diff);
            
            // Update right bound: copy[i] = copy[0] + diff must be at most bnds[i][1]
            right = Math.min(right, bnds[i][1] - diff);
        }

        // If left is greater than right, no valid array exists
        return (left <= right) ? right - left + 1 : 0;
    }
}
```

### 💡 Approach 3: Easy to understand - O(N) TC O(1) SC - Python/Java/C++ — [`Solution3468_FindTheNumberOfCopyArrays_Approach3.java`](./Solution3468_FindTheNumberOfCopyArrays_Approach3.java)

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

_Explanation source: [original post](https://leetcode.com/problems/find-the-number-of-copy-arrays/solutions/6482213/)_

```java
import java.util.*;

public class Solution3468_FindTheNumberOfCopyArrays_Approach3 {
    public int countArrays(int[] original, int[][] bounds) {
        int n = original.length;
        int l = bounds[0][0];
        int r = bounds[0][1];

        for (int i = 1; i < n; i++) {
            int delta = original[i] - original[0];
            int lower = bounds[i][0] - delta;
            int upper = bounds[i][1] - delta;

            l = Math.max(l, lower);
            r = Math.min(r, upper);
        }

        return Math.max(0, r - l + 1);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3468_FindTheNumberOfCopyArrays_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3468_find_the_number_of_copy_arrays/java/Solution3468_FindTheNumberOfCopyArrays_Approach1Test.java)
- [`Solution3468_FindTheNumberOfCopyArrays_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3468_find_the_number_of_copy_arrays/java/Solution3468_FindTheNumberOfCopyArrays_Approach2Test.java)
- [`Solution3468_FindTheNumberOfCopyArrays_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3468_find_the_number_of_copy_arrays/java/Solution3468_FindTheNumberOfCopyArrays_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
