<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #650 — 2 Keys Keyboard

### *Dynamic Programming · Math, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#650** | 🟡 Medium | Math, Dynamic Programming | [`Solution0650_Problem2KeysKeyboard_Approach1.java`](./Solution0650_Problem2KeysKeyboard_Approach1.java) · [`Solution0650_Problem2KeysKeyboard_Approach2.java`](./Solution0650_Problem2KeysKeyboard_Approach2.java) · [`Solution0650_Problem2KeysKeyboard_Approach3.java`](./Solution0650_Problem2KeysKeyboard_Approach3.java) | [Open Problem](https://leetcode.com/problems/2-keys-keyboard/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is only one character `'A'` on the screen of a notepad. You can perform one of two operations on this notepad for each step:

  * Copy All: You can copy all the characters present on the screen (a partial copy is not allowed).
  * Paste: You can paste the characters which are copied last time.



Given an integer `n`, return _the minimum number of operations to get the character_ `'A'` _exactly_ `n` _times on the screen_.

**Example 1:**
    
    
    **Input:** n = 3
    **Output:** 3
    **Explanation:** Initially, we have one character 'A'.
    In step 1, we use Copy All operation.
    In step 2, we use Paste operation to get 'AA'.
    In step 3, we use Paste operation to get 'AAA'.
    

**Example 2:**
    
    
    **Input:** n = 1
    **Output:** 0
    

**Constraints:**

  * `1 <= n <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0650_Problem2KeysKeyboard_Approach1.java`](./Solution0650_Problem2KeysKeyboard_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition \u2712\uFE0F**

**When we look at the problem, the main challenge is to minimize the number of operations required to produce exactly `n` characters \'A\' using only "Copy All" and "Paste" operations. Since "Copy All" copies everything on the screen, it suggests that we should think in terms of copying when we have a beneficial number of \'A\'s that will allow us to reach `n` through multiple pastes. This leads us to consider the factors of `n` because these represent meaningful points at which we can perform a "Copy All" to maximize efficiency.**

---
**Approach \uD83D\uDE80**

**1.*`Factorization Insight`*: To minimize the number of operations, break down the number `n` into its prime factors. Each factor corresponds to a sequence where you repeatedly paste after a "Copy All" operation.**

**2.*`Iterative Process`**

- #### Start with the smallest factor (beginning with 2).
- #### Divide `n` by this factor as long as possible, adding the factor to the total steps each time you divide.
- #### Move to the next larger factor and repeat until `n` is reduced to 1.
**3. *`Sum of Factors`*: The sum of these factors will give the minimum number of operations required.**

---
**Example Execution**

 - ### For `n = 9`:
 - - We start with factor 2: doesn\'t divide 9.
 - - Factor 3 divides 9, so we add 3 to steps and reduce n to 3.
 - - Factor 3 again divides 3, so we add 3 to steps and reduce n to 1.
 - - Total steps = 3 + 3 = 6.
**For `n = 3`, the result will be `3`, as shown in the problem statement.**

**For `n = 1`, the result will be `0`, as you already have one \'`A`\'.**

---

_Explanation source: [original post](https://leetcode.com/problems/2-keys-keyboard/solutions/5657975/)_

```java
import java.util.*;

public class Solution0650_Problem2KeysKeyboard_Approach1 {

    int n;

    public int minSteps(int n) {
        if (n == 1) return 0;
        this.n = n;
        // first step is always a Copy All operation
        return 1 + minStepsHelper(1, 1);
    }

    private int minStepsHelper(int currLen, int pasteLen) {
        // base case: reached n A's, don't need more operations
        if (currLen == n) return 0;
        // base case: exceeded n `A`s, not a valid sequence, so
        // return max value
        if (currLen > n) return 1000;

        // copy all + paste
        int opt1 = 2 + minStepsHelper(currLen * 2, currLen);
        // paste
        int opt2 = 1 + minStepsHelper(currLen + pasteLen, pasteLen);

        return Math.min(opt1, opt2);
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0650_Problem2KeysKeyboard_Approach2.java`](./Solution0650_Problem2KeysKeyboard_Approach2.java)

```java
import java.util.*;

public class Solution0650_Problem2KeysKeyboard_Approach2 {

    int n;

    public int minSteps(int n) {
        if (n == 1) return 0;
        this.n = n;

        int[][] memo = new int[n + 1][n / 2 + 1];
        return 1 + minStepsHelper(1, 1, memo);
    }

    private int minStepsHelper(int currLen, int pasteLen, int[][] memo) {
        if (currLen == n) return 0;
        if (currLen > n) return 1000;

        // return result if it has been calculated already
        if (memo[currLen][pasteLen] != 0) return memo[currLen][pasteLen];

        int opt1 = 1 + minStepsHelper(currLen + pasteLen, pasteLen, memo);
        int opt2 = 2 + minStepsHelper(currLen * 2, currLen, memo);
        memo[currLen][pasteLen] = Math.min(opt1, opt2);
        return memo[currLen][pasteLen];
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution0650_Problem2KeysKeyboard_Approach3.java`](./Solution0650_Problem2KeysKeyboard_Approach3.java)

```java
import java.util.*;

public class Solution0650_Problem2KeysKeyboard_Approach3 {

    public int minSteps(int n) {
        int[] dp = new int[n + 1];
        Arrays.fill(dp, 1000);

        // Base case
        dp[1] = 0;
        for (int i = 2; i <= n; i++) {
            for (int j = 1; j <= i / 2; j++) {
                // Copy All and Paste (i-j) / j times
                // for all valid j's
                if (i % j == 0) {
                    dp[i] = Math.min(dp[i], dp[j] + i / j);
                }
            }
        }

        return dp[n];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0650_Problem2KeysKeyboard_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0650_2_keys_keyboard/java/Solution0650_Problem2KeysKeyboard_Approach1Test.java)
- [`Solution0650_Problem2KeysKeyboard_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0650_2_keys_keyboard/java/Solution0650_Problem2KeysKeyboard_Approach2Test.java)
- [`Solution0650_Problem2KeysKeyboard_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_0650_2_keys_keyboard/java/Solution0650_Problem2KeysKeyboard_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
