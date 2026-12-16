<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3130 — Find All Possible Stable Binary Arrays II

### *Dynamic Programming · Dynamic Programming, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3130** | 🔴 Hard | Dynamic Programming, Prefix Sum | [`Solution3130_FindAllPossibleStableBinaryArraysIi_Approach1.java`](./Solution3130_FindAllPossibleStableBinaryArraysIi_Approach1.java) · [`Solution3130_FindAllPossibleStableBinaryArraysIi_Approach2.java`](./Solution3130_FindAllPossibleStableBinaryArraysIi_Approach2.java) · [`Solution3130_FindAllPossibleStableBinaryArraysIi_Approach3.java`](./Solution3130_FindAllPossibleStableBinaryArraysIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-all-possible-stable-binary-arrays-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given 3 positive integers `num_zeros`, `num_ones`, and `limit`.

A binary array `arr` is called **stable** if:

  * The number of occurrences of 0 in `arr` is **exactly**`num_zeros`.
  * The number of occurrences of 1 in `arr` is **exactly** `num_ones`.
  * Each subarray of `arr` with a size greater than `limit` must contain **at least** one occurrence of **both** 0 and 1.



Return an integer denoting the _total_ number of **stable** binary arrays.

Since the answer may be very large, return it **modulo** `10^9 + 7`.

**Example 1:**

**Input:** zero = 1, one = 1, limit = 2

**Output:** 2

**Explanation:**

The two possible stable binary arrays are `[1,0]` and `[0,1]`.

**Example 2:**

**Input:** zero = 1, one = 2, limit = 1

**Output:** 1

**Explanation:**

The only possible stable binary array is `[1,0,1]`.

**Example 3:**

**Input:** zero = 3, one = 3, limit = 2

**Output:** 14

**Explanation:**

All the possible stable binary arrays are `[0,0,1,0,1,1]`, `[0,0,1,1,0,1]`, `[0,1,0,0,1,1]`, `[0,1,0,1,0,1]`, `[0,1,0,1,1,0]`, `[0,1,1,0,0,1]`, `[0,1,1,0,1,0]`, `[1,0,0,1,0,1]`, `[1,0,0,1,1,0]`, `[1,0,1,0,0,1]`, `[1,0,1,0,1,0]`, `[1,0,1,1,0,0]`, `[1,1,0,0,1,0]`, and `[1,1,0,1,0,0]`.

**Constraints:**

  * `1 <= zero, one, limit <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3130_FindAllPossibleStableBinaryArraysIi_Approach1.java`](./Solution3130_FindAllPossibleStableBinaryArraysIi_Approach1.java)

```java
import java.util.*;

public class Solution3130_FindAllPossibleStableBinaryArraysIi_Approach1 {

    static final int MOD = 1000000007;
    int[][][] memo;
    int limit;

    public int numberOfStableArrays(int zero, int one, int limit) {
        this.memo = new int[zero + 1][one + 1][2];
        for (int i = 0; i <= zero; i++) {
            for (int j = 0; j <= one; j++) {
                Arrays.fill(memo[i][j], -1);
            }
        }
        this.limit = limit;
        return (dp(zero, one, 0) + dp(zero, one, 1)) % MOD;
    }

    public int dp(int zero, int one, int lastBit) {
        if (zero == 0) {
            return (lastBit == 0 || one > limit) ? 0 : 1;
        } else if (one == 0) {
            return (lastBit == 1 || zero > limit) ? 0 : 1;
        }

        if (memo[zero][one][lastBit] == -1) {
            int res = 0;
            if (lastBit == 0) {
                res = (dp(zero - 1, one, 0) + dp(zero - 1, one, 1)) % MOD;
                if (zero > limit) {
                    res = (res - dp(zero - limit - 1, one, 1) + MOD) % MOD;
                }
            } else {
                res = (dp(zero, one - 1, 0) + dp(zero, one - 1, 1)) % MOD;
                if (one > limit) {
                    res = (res - dp(zero, one - limit - 1, 0) + MOD) % MOD;
                }
            }
            memo[zero][one][lastBit] = res % MOD;
        }
        return memo[zero][one][lastBit];
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution3130_FindAllPossibleStableBinaryArraysIi_Approach2.java`](./Solution3130_FindAllPossibleStableBinaryArraysIi_Approach2.java)

```java
import java.util.*;

public class Solution3130_FindAllPossibleStableBinaryArraysIi_Approach2 {

    public int numberOfStableArrays(int zero, int one, int limit) {
        final int MOD = 1000000007;
        int[][][] dp = new int[zero + 1][one + 1][2];
        for (int i = 0; i <= zero; i++) {
            for (int j = 0; j <= one; j++) {
                for (int lastBit = 0; lastBit <= 1; lastBit++) {
                    if (i == 0) {
                        if (lastBit == 0 || j > limit) {
                            dp[i][j][lastBit] = 0;
                        } else {
                            dp[i][j][lastBit] = 1;
                        }
                    } else if (j == 0) {
                        if (lastBit == 1 || i > limit) {
                            dp[i][j][lastBit] = 0;
                        } else {
                            dp[i][j][lastBit] = 1;
                        }
                    } else if (lastBit == 0) {
                        dp[i][j][lastBit] = dp[i - 1][j][0] + dp[i - 1][j][1];
                        if (i > limit) {
                            dp[i][j][lastBit] -= dp[i - limit - 1][j][1];
                        }
                    } else {
                        dp[i][j][lastBit] = dp[i][j - 1][0] + dp[i][j - 1][1];
                        if (j > limit) {
                            dp[i][j][lastBit] -= dp[i][j - limit - 1][0];
                        }
                    }
                    dp[i][j][lastBit] %= MOD;
                    if (dp[i][j][lastBit] < 0) {
                        dp[i][j][lastBit] += MOD;
                    }
                }
            }
        }
        return (dp[zero][one][0] + dp[zero][one][1]) % MOD;
    }
}
```

### 💡 Approach 3: 🔥 Naruto BEATS 100% | SEE IT IN ACTION 🔥 — [`Solution3130_FindAllPossibleStableBinaryArraysIi_Approach3.java`](./Solution3130_FindAllPossibleStableBinaryArraysIi_Approach3.java)

#### 📝 Explanation

<!-- Site -->
> [Tap to SEE IT IN ACTION](https://code-crusaders-leetcode.vercel.app/potd/3130-find-all-possible-stable-binary-arrays-ii) 👇🔗

I built a live interactive version of this problem on my website so you can follow the steps while the video plays.
Open it here and watch both together:
https://code-crusaders-leetcode.vercel.app/potd/3130-find-all-possible-stable-binary-arrays-ii

[](https://code-crusaders-leetcode.vercel.app/potd/3130-find-all-possible-stable-binary-arrays-ii)

---

**🍥 [Naruto Analogy - For People Who Like It]()**

<!-- >[Tap the title to understand quickly]() 👆 -->

> Skip if not interested!

**Shadow Clone Formation 🌀**

<details>
<summary> 👈 Tap to open </summary>

<br>

During a training exercise, **Naruto** creates formations of **shadow clones**.

But **Kakashi** adds a rule:

> No more than **limit clones of the same type in a row**.

Example rule

Valid formation

Invalid

Naruto builds formations **step by step**.

Track

If Naruto accidentally creates **limit+1 clones**, Kakashi removes it.

That is exactly what our algorithm does

The only difference in this problem:

So the algorithm must stay **very efficient**.

</details>

---

**[What Are We Actually Doing?]()**

<!-- >Tap the title to understand quickly 👆 -->

We must build binary arrays containing

Rule

Example

Valid

Invalid

Goal

---

**[Key Insight]()**

While building the array we track

State

Meaning

| State | Meaning |
|---|---|
| dp[i][j][0] | i zeros, j ones, ending with 0 |
| dp[i][j][1] | i zeros, j ones, ending with 1 |

Example

Possible array

---

**[Pattern]()**

| Signal | Technique |
|---|---|
count sequences | DP
consecutive constraint | track last digit
limit on runs | subtract overflow
large answer | modulo

Pattern → **3-D Dynamic Programming**

---

**[Example + DP Idea]()**

**[SEE IT IN ACTION](https://code-crusaders-leetcode.vercel.app/potd/3130-find-all-possible-stable-binary-arrays-ii)**

Input

| Array | Valid | Reason |
|---|---|---|
101 | ✅ | no run >1
110 | ❌ | two 1s
011 | ❌ | two 1s

**DP Table Idea**

We maintain **two tables**

Ending with **0**

| i\j | 0 | 1 | 2 |
|---|---|---|---|
0 | 0 | 0 | 0 |
1 | 1 | ? | ? |

Ending with **1**

| i\j | 0 | 1 | 2 |
|---|---|---|---|
0 | 1 | 1 | 0 |
1 | 0 | ? | ? |

Each cell represents

---

**Why the Subtract Trick Is Important**

Naive idea

Cost per cell

Total complexity

Worst case in this problem

Too slow.

Instead we compute the same value using subtraction

Similarly for 1

Now each cell becomes

So total complexity becomes

Which works even when

---

**[Code]()**

<!-- >Tap the title to understand quickly 👆 -->

---

**[Complexity]()**

| Metric | Value |
|------|------|
| Time | **O(z × o)** |
| Space | **O(z × o)** |

DP table size

Worst case

Each state computed in

Without the subtract trick

---

**[Recap]()**

Core idea

Pattern name

---

|---|
|  |

_Explanation source: [original post](https://leetcode.com/problems/find-all-possible-stable-binary-arrays-ii/solutions/7637974/)_

```java
import java.util.*;

public class Solution3130_FindAllPossibleStableBinaryArraysIi_Approach3 {

    public int numberOfStableArrays(int zero, int one, int limit) {

        int MOD = 1_000_000_007;

        long[][][] dp = new long[zero+1][one+1][2];

        for(int i=1;i<=Math.min(zero,limit);i++)
            dp[i][0][0]=1;

        for(int j=1;j<=Math.min(one,limit);j++)
            dp[0][j][1]=1;

        for(int i=1;i<=zero;i++)
        for(int j=1;j<=one;j++){

            long over0 = (i-limit>=1)?dp[i-limit-1][j][1]:0;
            long over1 = (j-limit>=1)?dp[i][j-limit-1][0]:0;

            dp[i][j][0] =
            (dp[i-1][j][0]+dp[i-1][j][1]-over0+MOD)%MOD;

            dp[i][j][1] =
            (dp[i][j-1][0]+dp[i][j-1][1]-over1+MOD)%MOD;
        }

        return (int)((dp[zero][one][0]+dp[zero][one][1])%MOD);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3130_FindAllPossibleStableBinaryArraysIi_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_3130_find_all_possible_stable_binary_arrays_ii/java/Solution3130_FindAllPossibleStableBinaryArraysIi_Approach1Test.java)
- [`Solution3130_FindAllPossibleStableBinaryArraysIi_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_3130_find_all_possible_stable_binary_arrays_ii/java/Solution3130_FindAllPossibleStableBinaryArraysIi_Approach2Test.java)
- [`Solution3130_FindAllPossibleStableBinaryArraysIi_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_3130_find_all_possible_stable_binary_arrays_ii/java/Solution3130_FindAllPossibleStableBinaryArraysIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
