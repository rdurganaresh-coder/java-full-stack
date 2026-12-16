<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #72 — Edit Distance

### *Dynamic Programming · String, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#72** | 🟡 Medium | String, Dynamic Programming | [`Solution0072_EditDistance_Approach1.java`](./Solution0072_EditDistance_Approach1.java) · [`Solution0072_EditDistance_Approach2.java`](./Solution0072_EditDistance_Approach2.java) | [Open Problem](https://leetcode.com/problems/edit-distance/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given two strings `word1` and `word2`, return _the minimum number of operations required to convert`word1` to `word2`_.

You have the following three operations permitted on a word:

  * Insert a character
  * Delete a character
  * Replace a character



**Example 1:**
    
    
    **Input:** word1 = "horse", word2 = "ros"
    **Output:** 3
    **Explanation:** 
    horse -> rorse (replace 'h' with 'r')
    rorse -> rose (remove 'r')
    rose -> ros (remove 'e')
    

**Example 2:**
    
    
    **Input:** word1 = "intention", word2 = "execution"
    **Output:** 5
    **Explanation:** 
    intention -> inention (remove 't')
    inention -> enention (replace 'i' with 'e')
    enention -> exention (replace 'n' with 'x')
    exention -> exection (replace 'n' with 'c')
    exection -> execution (insert 'u')
    

**Constraints:**

  * `0 <= word1.length, word2.length <= 500`
  * `word1` and `word2` consist of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】Edit Distance Explained: Insert, Delete, or Replace? — [`Solution0072_EditDistance_Approach1.java`](./Solution0072_EditDistance_Approach1.java)

#### 📝 Explanation

**Solution Video**

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Approach**

Given two strings, word1 and word2, the goal is to transform word1 into word2 using the minimum number of operations, where each operation is one of the following:

Insert a character
Delete a character
Replace a character

**1. The Naive Approach: Brute-force Recursion**

**The problem is that we don't know whether the next action to get the optimal solution should be an insert, a delete, or a replace.**

A natural first approach is to compare characters at the current position and recursively try all valid operations if they don’t match.

This leads to a full search of the decision tree. However, because each step has three branches, the number of recursive calls grows exponentially: O(3^(m+n))

This quickly becomes infeasible for even modest string lengths.

**2. Discovery of Overlapping Subproblems**

As we trace the recursive tree, we notice the same subproblems being solved repeatedly, just via different paths.

Here, the subproblem edit("orse", "os") appears multiple times.

This redundancy signals that the problem has overlapping subproblems, making it an ideal candidate for memoization or dynamic programming.

**3. Dynamic Programming Approach**

**4.1 Why Use DP?**

Since the same subproblems recur in different branches, storing their results allows us to avoid redundant computation — the essence of dynamic programming.

**4.2 State Definition**

We define the DP state as:

**4.3 Three Transitions and Their Meaning**

Now let’s break down each possible operation and understand why the transition goes in the direction it does.

① Delete

・Why remove from word1?
Our goal is to edit word1 to become word2, so if there’s an extra character in word1, it must be removed.

② Insert

・Why insert word2[j-1] into word1?
We're building word1 up to match word2, so if word2 has a character missing in word1, we need to add it.

③ Replace

・Why move both pointers?
Whether characters match or are replaced, we consume one character from each string.

**4.4 Base Cases**

→ Convert empty string to first j characters of word2 via j insertions

→ Convert first i characters of word1 to empty string via i deletions

---

**Complexity**

Based on Python. Other languages might be different.

- Time complexity: $$O(m * n)$$
・Where m = len(word1) and n = len(word2)
・Each unique subproblem (i, j) is computed only once due to memoization
・There are (m+1) × (n+1) possible states for (i, j) where 0 ≤ i ≤ m and 0 ≤ j ≤ n
Each subproblem takes O(1) time to compute (after memoization)

- Space complexity: $$O(m * n)$$
・Memoization cache: Stores up to (m+1) × (n+1) entries in the cache dictionary
・Recursive call stack: In the worst case, the recursion depth can go up to O(m + n) when we keep deleting from one string and inserting into another
・Total space: O(m × n) + O(m + n) = O(m × n)

_Explanation source: [original post](https://leetcode.com/problems/edit-distance/solutions/7017810/)_

```java
import java.util.*;

public class Solution0072_EditDistance_Approach1 {
    public int minDistance(String word1, String word2) {
        int[][] cache = new int[word1.length() + 1][word2.length() + 1];

        for (int i = 0; i <= word1.length(); i++) {
            for (int j = 0; j <= word2.length(); j++) {
                cache[i][j] = -1;
            }
        }

        return dp(word1, word2, word1.length(), word2.length(), cache);      
    }

    private int dp(String word1, String word2, int i, int j, int[][] cache) {
        if (i == 0) return j;
        if (j == 0) return i;
        if (cache[i][j] != -1) return cache[i][j];

        if (word1.charAt(i - 1) == word2.charAt(j - 1)) {
            cache[i][j] = dp(word1, word2, i - 1, j - 1, cache);
        } else {
            cache[i][j] = 1 + Math.min(
                dp(word1, word2, i - 1, j, cache),        // Delete
                Math.min(
                    dp(word1, word2, i, j - 1, cache),    // Insert
                    dp(word1, word2, i - 1, j - 1, cache) // Replace
                )
            );
        }

        return cache[i][j];
    }   
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0072_EditDistance_Approach2.java`](./Solution0072_EditDistance_Approach2.java)

```java
import java.util.*;

//Refer to neetcode's video

//Memoized code

public class Solution0072_EditDistance_Approach2 {

    public int minDistance(String word1, String word2) {
        int m = word1.length() - 1;
        int n = word2.length() - 1;
        int[][] dp = new int[m + 2][n + 2];
        for (int[] d : dp) {
            Arrays.fill(d, -1);
        }
        return helper(word1, word2, m, n, dp);
    }

    public int helper(String word1, String word2, int m, int n, int[][] dp) {
        //the strings are null
        if (m + 1 == 0 && n + 1 == 0) {
            return 0;
        }
        //one of the strings are null
        if (m + 1 == 0 || n + 1 == 0) {
            return Math.max(m + 1, n + 1);
        }
        //both values at the index are equal
        if (dp[m][n] != -1) return dp[m][n];
        if (word1.charAt(m) == word2.charAt(n)) {
            dp[m][n] = helper(word1, word2, m - 1, n - 1, dp);
            return dp[m][n];
        } else {
            //try deletion
            int delete = 1 + helper(word1, word2, m - 1, n, dp);
            //try insertion
            int insert = 1 + helper(word1, word2, m, n - 1, dp);
            //try replacing
            int replace = 1 + helper(word1, word2, m - 1, n - 1, dp);
            //now we'll choose the minimum out of these 3 and add 1 for the operation cost
            dp[m][n] = Math.min(Math.min(delete, insert), replace);
            return dp[m][n];
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0072_EditDistance_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0072_edit_distance/java/Solution0072_EditDistance_Approach1Test.java)
- [`Solution0072_EditDistance_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0072_edit_distance/java/Solution0072_EditDistance_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
