<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2318 — Number of Distinct Roll Sequences

### *Dynamic Programming · Dynamic Programming, Memoization*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2318** | 🔴 Hard | Dynamic Programming, Memoization | [`Solution2318_NumberOfDistinctRollSequences.java`](./Solution2318_NumberOfDistinctRollSequences.java) | [Open Problem](https://leetcode.com/problems/number-of-distinct-roll-sequences/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer `n`. You roll a fair 6-sided dice `n` times. Determine the total number of **distinct** sequences of rolls possible such that the following conditions are satisfied:

  1. The **greatest common divisor** of any **adjacent** values in the sequence is equal to `1`.
  2. There is **at least** a gap of `2` rolls between **equal** valued rolls. More formally, if the value of the `i^th` roll is **equal** to the value of the `j^th` roll, then `abs(i - j) > 2`.



Return _the**total number** of distinct sequences possible_. Since the answer may be very large, return it **modulo** `10^9 + 7`.

Two sequences are considered distinct if at least one element is different.

**Example 1:**
    
    
    **Input:** n = 4
    **Output:** 184
    **Explanation:** Some of the possible sequences are (1, 2, 3, 4), (6, 1, 2, 3), (1, 2, 3, 1), etc.
    Some invalid sequences are (1, 2, 1, 3), (1, 2, 3, 6).
    (1, 2, 1, 3) is invalid since the first and third roll have an equal value and abs(1 - 3) = 2 (i and j are 1-indexed).
    (1, 2, 3, 6) is invalid since the greatest common divisor of 3 and 6 = 3.
    There are a total of 184 distinct sequences possible, so we return 184.

**Example 2:**
    
    
    **Input:** n = 2
    **Output:** 22
    **Explanation:** Some of the possible sequences are (1, 2), (2, 1), (3, 2).
    Some invalid sequences are (3, 6), (2, 4) since the greatest common divisor is not equal to 1.
    There are a total of 22 distinct sequences possible, so we return 22.
    

**Constraints:**

  * `1 <= n <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: Easy Approach and Easy to Understand (Beginner Friendly) 😊😊 — [`Solution2318_NumberOfDistinctRollSequences.java`](./Solution2318_NumberOfDistinctRollSequences.java)

#### 📝 Explanation

**💡 Intuition**

We are building the dice sequence one roll at a time.

At every step, the choice of the current number depends only on:
1. The previous number → for the GCD condition
2. The second previous number → to maintain a gap of at least 2 for repeats

👉 That means we don’t need the whole sequence history — just the last two values.

So instead of brute force, we can use DP to store states and avoid recomputation.

---

🧠 Key Idea
Define a function:

* i → current position (0 to n-1)
* prev → value at position i-1
* secPrev → value at position i-2

👉 This function returns the number of valid sequences from index i onward

---
**⚙️ Transition (How choices are made)**

At each position, we try all dice values from 1 to 6:

We only pick a value dc if:

✅ Condition 1: No repetition within 2 distance

✅ Condition 2: Adjacent GCD = 1

👉 If both are satisfied, we move forward:

---
**🧩 Base Case**

👉 A complete valid sequence is formed → count it as 1

---
**🔁 Memoization (Optimization)**

We store results in:

* Avoids recomputation
* Reduces complexity from exponential → manageable

---
**🚀 Starting Point**

We start with:

👉 0 means no previous values yet (dummy values)

---
**⏱️ Complexity**

* States: n * 6 * 6
* Transitions: 6 choices per state

👉 Time Complexity: O(n * 6 * 6 * 6) ≈ O(n)
👉 Space Complexity: O(n * 6 * 6)

---
**✨ Important Observations**

* Only last two values matter, not full history
* GCD condition only applies to adjacent elements
* Gap condition is handled by tracking prev and secPrev
* Using 0 as initial dummy simplifies logic

---
**🧾 One-line Summary**

>Use DP with state (index, prev, secondPrev) to build sequences while enforcing GCD and gap constraints, and memoize results to avoid recomputation.

_Explanation source: [original post](https://leetcode.com/problems/number-of-distinct-roll-sequences/solutions/7812928/)_

```java
import java.util.*;

public class Solution2318_NumberOfDistinctRollSequences {
    int n;
    int MOD;
    long[][][] dp;
    public int distinctSequences(int n) {
        this.n = n;
        dp = new long[n][7][7];
        for(long[][] ele1: dp){
            for(long[] ele: ele1) Arrays.fill(ele, -1);
        }

        MOD = (int) Math.pow(10, 9) + 7;
        return (int) allPossCnt(0, 0, 0);
    }
    public long allPossCnt(int i, int prev, int secPrev){
        if(i >= n) return 1;
        if(dp[i][prev][secPrev] != -1) return dp[i][prev][secPrev];

        long ans = 0;
        for(int dc = 1;dc < 7;dc++){
            if(dc != prev && dc != secPrev){
                int gcd = gcdFnd(prev, dc);
                if(gcd == 1){
                    ans = (ans+allPossCnt(i+1, dc, prev))%MOD;
                }
            }
        }

        return dp[i][prev][secPrev] = ans;
    }
    public int gcdFnd(int a, int b){
        int i = Math.min(a, b);

        for(i = i; i > 1; i--) {
            if(a % i == 0 && b % i == 0) return i;
        }

        return 1;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2318_NumberOfDistinctRollSequencesTest.java`](../../../../../../test/java/leetcode/dp/lc_2318_number_of_distinct_roll_sequences/java/Solution2318_NumberOfDistinctRollSequencesTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
