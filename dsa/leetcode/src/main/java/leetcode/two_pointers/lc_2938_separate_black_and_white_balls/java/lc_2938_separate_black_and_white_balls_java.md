<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #2938 — Separate Black and White Balls

### *Sliding Window & Two Pointers · Two Pointers, String, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2938** | 🟡 Medium | Two Pointers, String, Greedy | [`Solution2938_SeparateBlackAndWhiteBalls_Approach1.java`](./Solution2938_SeparateBlackAndWhiteBalls_Approach1.java) · [`Solution2938_SeparateBlackAndWhiteBalls_Approach2.java`](./Solution2938_SeparateBlackAndWhiteBalls_Approach2.java) | [Open Problem](https://leetcode.com/problems/separate-black-and-white-balls/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There are `n` balls on a table, each ball has a color black or white.

You are given a **0-indexed** binary string `s` of length `n`, where `1` and `0` represent black and white balls, respectively.

In each step, you can choose two adjacent balls and swap them.

Return _the**minimum** number of steps to group all the black balls to the right and all the white balls to the left_.

**Example 1:**
    
    
    **Input:** s = "101"
    **Output:** 1
    **Explanation:** We can group all the black balls to the right in the following way:
    - Swap s[0] and s[1], s = "011".
    Initially, 1s are not grouped together, requiring at least 1 step to group them to the right.

**Example 2:**
    
    
    **Input:** s = "100"
    **Output:** 2
    **Explanation:** We can group all the black balls to the right in the following way:
    - Swap s[0] and s[1], s = "010".
    - Swap s[1] and s[2], s = "001".
    It can be proven that the minimum number of steps needed is 2.
    

**Example 3:**
    
    
    **Input:** s = "0111"
    **Output:** 0
    **Explanation:** All the black balls are already grouped to the right.
    

**Constraints:**

  * `1 <= n == s.length <= 10^5`
  * `s[i]` is either `'0'` or `'1'`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2938_SeparateBlackAndWhiteBalls_Approach1.java`](./Solution2938_SeparateBlackAndWhiteBalls_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

To minimize the number of swaps, we calculate the number of `swaps` required by counting how many `white balls (0)` we need to skip as we encounter `black balls (1)` that are out of place.

**Every time a** `black ball (1)` **appears before a** `white ball (0)`, **it means we would need to swap that black ball to the right.**

**Approach**

1. We count how many `black balls (1)` we have encountered so far.
2. Every time we encounter a `white ball (0)`, it can be thought of as a **swap opportunity**, where a black ball should have taken that position.
3. The `total number of swaps` == `sum of the "swap opportunities"` for every black ball (1) we encounter.

Initialization of two variables:
- `swap`: This variable tracks the total number of swaps needed.
- `black`: This variable tracks the number of \'1\'s encountered so far as we iterate through the string.

**Complexity**

- Time complexity: $$O(N)$$
    - Traversing the input string `s`

- Space complexity: $$O(1)$$
    - Using two variables and therefore constant

_Explanation source: [original post](https://leetcode.com/problems/separate-black-and-white-balls/solutions/5913694/)_

```java
import java.util.*;

public class Solution2938_SeparateBlackAndWhiteBalls_Approach1 {

    public long minimumSteps(String s) {
        int whitePosition = 0;
        long totalSwaps = 0;

        // Iterate through each ball (character) in the string
        for (int currentPos = 0; currentPos < s.length(); currentPos++) {
            if (s.charAt(currentPos) == '0') {
                // Calculate the number of swaps needed
                // to move it to leftmost available position
                totalSwaps += currentPos - whitePosition;

                // Move the next available position for a white ball one step to the right
                whitePosition++;
            }
        }

        return totalSwaps;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2938_SeparateBlackAndWhiteBalls_Approach2.java`](./Solution2938_SeparateBlackAndWhiteBalls_Approach2.java)

```java
import java.util.*;

public class Solution2938_SeparateBlackAndWhiteBalls_Approach2 {

    public long minimumSteps(String s) {
        long totalSwaps = 0;
        int blackBallCount = 0;

        // Iterate through each ball (character) in the string
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '0') {
                // Swap with all black balls to its left
                totalSwaps += (long) blackBallCount;
            } else {
                // Increment the count
                blackBallCount++;
            }
        }

        return totalSwaps;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2938_SeparateBlackAndWhiteBalls_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_2938_separate_black_and_white_balls/java/Solution2938_SeparateBlackAndWhiteBalls_Approach1Test.java)
- [`Solution2938_SeparateBlackAndWhiteBalls_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_2938_separate_black_and_white_balls/java/Solution2938_SeparateBlackAndWhiteBalls_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
