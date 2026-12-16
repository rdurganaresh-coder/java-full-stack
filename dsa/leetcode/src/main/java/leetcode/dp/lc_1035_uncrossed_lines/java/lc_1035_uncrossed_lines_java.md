<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1035 — Uncrossed Lines

### *Dynamic Programming · Array, Dynamic Programming, Longest Common Subsequence*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1035** | 🟡 Medium | Array, Dynamic Programming, Longest Common Subsequence | [`Solution1035_UncrossedLines_Approach1.java`](./Solution1035_UncrossedLines_Approach1.java) · [`Solution1035_UncrossedLines_Approach2.java`](./Solution1035_UncrossedLines_Approach2.java) · [`Solution1035_UncrossedLines_Approach3.java`](./Solution1035_UncrossedLines_Approach3.java) | [Open Problem](https://leetcode.com/problems/uncrossed-lines/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two integer arrays `nums1` and `nums2`. We write the integers of `nums1` and `nums2` (in the order they are given) on two separate horizontal lines.

We may draw connecting lines: a straight line connecting two numbers `nums1[i]` and `nums2[j]` such that:

  * `nums1[i] == nums2[j]`, and
  * the line we draw does not intersect any other connecting (non-horizontal) line.



Note that a connecting line cannot intersect even at the endpoints (i.e., each number can only belong to one connecting line).

Return _the maximum number of connecting lines we can draw in this way_.

**Example 1:**

![](./images/lc_1035_uncrossed_lines_img1.png)
    
    
    **Input:** nums1 = [1,4,2], nums2 = [1,2,4]
    **Output:** 2
    **Explanation:** We can draw 2 uncrossed lines as in the diagram.
    We cannot draw 3 uncrossed lines, because the line from nums1[1] = 4 to nums2[2] = 4 will intersect the line from nums1[2]=2 to nums2[1]=2.
    

**Example 2:**
    
    
    **Input:** nums1 = [2,5,1,2,5], nums2 = [10,5,2,1,5,2]
    **Output:** 3
    

**Example 3:**
    
    
    **Input:** nums1 = [1,3,7,1,7,5], nums2 = [1,9,2,5,1]
    **Output:** 2
    

**Constraints:**

  * `1 <= nums1.length, nums2.length <= 500`
  * `1 <= nums1[i], nums2[j] <= 2000`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1035_UncrossedLines_Approach1.java`](./Solution1035_UncrossedLines_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**!! BIG ANNOUNCEMENT !!**

**Search \uD83D\uDC49 `Tech Wired Leetcode` to Subscribe**

**Search \uD83D\uDC49 `Uncrossed Lines by Tech Wired`**

**or**

**Click the Link in my Profile**

**Approach**

- The problem can be solved using dynamic programming. We can define a two-dimensional array dp, where dp[i][j] represents the maximum number of uncrossed lines between the first i elements of nums1 and the first j elements of nums2. The base case is dp[0][j] = 0 and dp[i][0] = 0, since there are no elements in either array.

- For each element nums1[i-1] in nums1 and each element nums2[j-1] in nums2, we can either include or exclude the current element. If nums1[i-1] is equal to nums2[j-1], then we can include it in the uncrossed lines, and the maximum number of uncrossed lines is dp[i-1][j-1] + 1. Otherwise, we can exclude it, and the maximum number of uncrossed lines is the maximum of dp[i-1][j] and dp[i][j-1].

- The final answer is dp[m][n], where m and n are the lengths of nums1 and nums2 respectively.

**Intuition**

- The problem asks us to find the maximum number of uncrossed lines between two arrays. We can think of the elements in nums1 and nums2 as points on two parallel lines, and the uncrossed lines as line segments connecting these points. If two points have the same value, then we can draw a line segment between them, indicating that they are uncrossed. The goal is to find the maximum number of such line segments.

- To find the maximum number of uncrossed lines, we can use dynamic programming. We can start with the base case of zero elements, and then gradually build up the solution by adding elements one by one. At each step, we consider whether to include or exclude the current element, and update the maximum number of uncrossed lines accordingly.

- By considering all possible combinations of elements from both arrays, we can find the maximum number of uncrossed lines between the two arrays. The dynamic programming approach allows us to avoid redundant calculations and find the optimal solution efficiently.

**An Upvote will be encouraging \uD83D\uDC4D**

_Explanation source: [original post](https://leetcode.com/problems/uncrossed-lines/solutions/3510371/)_

```java
import java.util.*;

public class Solution1035_UncrossedLines_Approach1 {
    private int solve(int i, int j, int[] nums1, int[] nums2, int[][] memo) {
        if (i <= 0 || j <= 0) {
            return 0;
        }

        if (memo[i][j] != -1) {
            return memo[i][j];
        }

        if (nums1[i - 1] == nums2[j - 1]) {
            memo[i][j] = 1 + solve(i - 1, j - 1, nums1, nums2, memo);
        } else {
            memo[i][j] =
                Math.max(solve(i, j - 1, nums1, nums2, memo), solve(i - 1, j, nums1, nums2, memo));
        }
        return memo[i][j];
    }

    public int maxUncrossedLines(int[] nums1, int[] nums2) {
        int n1 = nums1.length;
        int n2 = nums2.length;

        int[][] memo = new int[n1 + 1][n2 + 1];
        for (int[] row : memo) {
            Arrays.fill(row, -1);
        }

        return solve(n1, n2, nums1, nums2, memo);
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1035_UncrossedLines_Approach2.java`](./Solution1035_UncrossedLines_Approach2.java)

```java
import java.util.*;

public class Solution1035_UncrossedLines_Approach2 {
    public int maxUncrossedLines(int[] nums1, int[] nums2) {
        int n1 = nums1.length;
        int n2 = nums2.length;

        int[][] dp = new int[n1+1][n2+1];

         for (int i = 1; i <= n1; i++) {
            for (int j = 1; j <= n2; j++) {
                if (nums1[i - 1] == nums2[j - 1]) {
                    dp[i][j] = 1 + dp[i - 1][j - 1];
                } else {
                    dp[i][j] = Math.max(dp[i][j - 1], dp[i - 1][j]);
                }
            }
        }

        return dp[n1][n2];
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1035_UncrossedLines_Approach3.java`](./Solution1035_UncrossedLines_Approach3.java)

```java
import java.util.*;

public class Solution1035_UncrossedLines_Approach3 {
    public int maxUncrossedLines(int[] nums1, int[] nums2) {
        int n1 = nums1.length;
        int n2 = nums2.length;

        int[] dp = new int[n2 + 1];
        int[] dpPrev = new int[n2 + 1];

         for (int i = 1; i <= n1; i++) {
            for (int j = 1; j <= n2; j++) {
                if (nums1[i - 1] == nums2[j - 1]) {
                    dp[j] = 1 + dpPrev[j - 1];
                } else {
                    dp[j] = Math.max(dp[j - 1], dpPrev[j]);
                }
            }
            dpPrev = dp.clone();
        }

        return dp[n2];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1035_UncrossedLines_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_1035_uncrossed_lines/java/Solution1035_UncrossedLines_Approach1Test.java)
- [`Solution1035_UncrossedLines_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_1035_uncrossed_lines/java/Solution1035_UncrossedLines_Approach2Test.java)
- [`Solution1035_UncrossedLines_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_1035_uncrossed_lines/java/Solution1035_UncrossedLines_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
