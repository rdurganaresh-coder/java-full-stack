<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3129 — Find All Possible Stable Binary Arrays I

### *Dynamic Programming · Dynamic Programming, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3129** | 🟡 Medium | Dynamic Programming, Prefix Sum | [`Solution3129_FindAllPossibleStableBinaryArraysI_Approach1.java`](./Solution3129_FindAllPossibleStableBinaryArraysI_Approach1.java) · [`Solution3129_FindAllPossibleStableBinaryArraysI_Approach2.java`](./Solution3129_FindAllPossibleStableBinaryArraysI_Approach2.java) · [`Solution3129_FindAllPossibleStableBinaryArraysI_Approach3.java`](./Solution3129_FindAllPossibleStableBinaryArraysI_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-all-possible-stable-binary-arrays-i/) |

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

The two possible stable binary arrays are `[1,0]` and `[0,1]`, as both arrays have a single 0 and a single 1, and no subarray has a length greater than 2.

**Example 2:**

**Input:** zero = 1, one = 2, limit = 1

**Output:** 1

**Explanation:**

The only possible stable binary array is `[1,0,1]`.

Note that the binary arrays `[1,1,0]` and `[0,1,1]` have subarrays of length 2 with identical elements, hence, they are not stable.

**Example 3:**

**Input:** zero = 3, one = 3, limit = 2

**Output:** 14

**Explanation:**

All the possible stable binary arrays are `[0,0,1,0,1,1]`, `[0,0,1,1,0,1]`, `[0,1,0,0,1,1]`, `[0,1,0,1,0,1]`, `[0,1,0,1,1,0]`, `[0,1,1,0,0,1]`, `[0,1,1,0,1,0]`, `[1,0,0,1,0,1]`, `[1,0,0,1,1,0]`, `[1,0,1,0,0,1]`, `[1,0,1,0,1,0]`, `[1,0,1,1,0,0]`, `[1,1,0,0,1,0]`, and `[1,1,0,1,0,0]`.

**Constraints:**

  * `1 <= zero, one, limit <= 200`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3129_FindAllPossibleStableBinaryArraysI_Approach1.java`](./Solution3129_FindAllPossibleStableBinaryArraysI_Approach1.java)

```java
import java.util.*;

public class Solution3129_FindAllPossibleStableBinaryArraysI_Approach1 {

    public int numberOfStableArrays(int zero, int one, int limit) {
        final long MOD = 1000000007;
        long[][][] dp = new long[zero + 1][one + 1][2];
        for (int i = 0; i <= Math.min(zero, limit); i++) {
            dp[i][0][0] = 1;
        }
        for (int j = 0; j <= Math.min(one, limit); j++) {
            dp[0][j][1] = 1;
        }
        for (int i = 1; i <= zero; i++) {
            for (int j = 1; j <= one; j++) {
                if (i > limit) {
                    dp[i][j][0] =
                        dp[i - 1][j][0] +
                        dp[i - 1][j][1] -
                        dp[i - limit - 1][j][1];
                } else {
                    dp[i][j][0] = dp[i - 1][j][0] + dp[i - 1][j][1];
                }
                dp[i][j][0] = ((dp[i][j][0] % MOD) + MOD) % MOD;
                if (j > limit) {
                    dp[i][j][1] =
                        dp[i][j - 1][1] +
                        dp[i][j - 1][0] -
                        dp[i][j - limit - 1][0];
                } else {
                    dp[i][j][1] = dp[i][j - 1][1] + dp[i][j - 1][0];
                }
                dp[i][j][1] = ((dp[i][j][1] % MOD) + MOD) % MOD;
            }
        }
        return (int) ((dp[zero][one][0] + dp[zero][one][1]) % MOD);
    }
}
```

### 💡 Approach 2: Dynamic Programming Approach to Count Stable Binary Arrays — [`Solution3129_FindAllPossibleStableBinaryArraysI_Approach2.java`](./Solution3129_FindAllPossibleStableBinaryArraysI_Approach2.java)

#### 📝 Explanation

Approach

In this problem, we need to construct binary arrays using exactly zero number of 0s and one number of 1s such that no more than limit identical elements appear consecutively.

To handle this constraint efficiently, we use dynamic programming.

Let:

dp[z][o][0] represent the number of valid arrays that use z zeros and o ones and end with 0.

dp[z][o][1] represent the number of valid arrays that use z zeros and o ones and end with 1.

Base Cases

If we only use zeros, we can place at most limit zeros consecutively, so those cases are initialized.
Similarly, if we only use ones, we can place at most limit ones consecutively.

Transition

While filling the DP table:

If we append 0, the previous element could be 0 or 1.
However, if this creates more than limit consecutive zeros, those invalid cases are removed.

If we append 1, the same logic applies for consecutive ones.

By iterating through all combinations of zeros and ones, we build the DP table while maintaining the constraint on consecutive elements.

Finally, the answer is the sum of arrays ending with 0 and arrays ending with 1 that use all the given zeros and ones.

Complexity

Time Complexity: O(zero × one)
Space Complexity: O(zero × one)

_Explanation source: [original post](https://leetcode.com/problems/find-all-possible-stable-binary-arrays-i/solutions/7635866/)_

```java
import java.util.*;

public class Solution3129_FindAllPossibleStableBinaryArraysI_Approach2 {

    public int numberOfStableArrays(int zero, int one, int limit) {
        int MOD = 1000000007;
        // dp[z][o][0] -> ways where last element is 0
        // dp[z][o][1] -> ways where last element is 1
        long[][][] dp = new long[zero + 1][one + 1][2];
        // base cases: only zeros
        for(int i = 1; i <= Math.min(zero, limit); i++) {
            dp[i][0][0] = 1;
        }
        // base cases: only ones
        for(int j = 1; j <= Math.min(one, limit); j++) {
            dp[0][j][1] = 1;
        }
        for(int z = 1; z <= zero; z++) {
            for(int o = 1; o <= one; o++) {
                // place 0 at the end
                dp[z][o][0] = (dp[z-1][o][0] + dp[z-1][o][1]) % MOD;

                if(z - limit - 1 >= 0) {
                    dp[z][o][0] = (dp[z][o][0] - dp[z-limit-1][o][1] + MOD) % MOD;
                }
                // place 1 at the end
                dp[z][o][1] = (dp[z][o-1][0] + dp[z][o-1][1]) % MOD;

                if(o - limit - 1 >= 0) {
                    dp[z][o][1] = (dp[z][o][1] - dp[z][o-limit-1][0] + MOD) % MOD;
                }
            }
        }
        return (int)((dp[zero][one][0] + dp[zero][one][1]) % MOD);
    }
}
```

### 💡 Approach 3: 🔥 Naruto BEATS 100% VIDEO SEE IT IN ACTION 🔥 — [`Solution3129_FindAllPossibleStableBinaryArraysI_Approach3.java`](./Solution3129_FindAllPossibleStableBinaryArraysI_Approach3.java)

#### 📝 Explanation

<!-- Site -->
> [Tap the image to SEE IT IN ACTION](https://code-crusaders-leetcode.vercel.app/potd/3129-find-all-possible-stable-binary-arrays-i) 👇🔗

[](https://code-crusaders-leetcode.vercel.app/potd/3129-find-all-possible-stable-binary-arrays-i)

- [potd/3129-find-all-possible-stable-binary-arrays-i](http://code-crusaders-leetcode.vercel.app/potd/3129-find-all-possible-stable-binary-arrays-i) 👈🔗

---

---

**🍥 [Naruto Analogy](https://youtu.be/LicRVlhCz2c?t=9)**

> Skip if not interested!

**Shadow Clone Formation 🌀**

<details>
<summary> 👈 Tap to open </summary>

<br>

During a training exercise, **Naruto** creates formations of **shadow clones**.

But **Kakashi** gives a rule:

> No more than **limit clones of the same type in a row**.

Example rule:

Valid formations:

Invalid:

Naruto builds formations **step by step**.

Track:

If a formation creates **limit+1 clones**, Kakashi removes it.

That is exactly what DP does:

</details>

---

**[What Are We Actually Doing?](https://youtu.be/LicRVlhCz2c?t=71)**

>Tap the title to understand quickly 👆

We build binary arrays with:

Rule

Example

Valid

Invalid

Goal

---

**[Key Insight](https://youtu.be/LicRVlhCz2c?t=127)**

While building we track:

State

---

**[Pattern](https://youtu.be/LicRVlhCz2c?t=127)**

| Signal | Technique |
|---|---|
count sequences | DP
consecutive constraint | track last digit
limit on runs | subtract overflow
large answer | modulo

Pattern → **3-D Dynamic Programming**

---

**[Example + DP Idea](https://youtu.be/LicRVlhCz2c?t=277)**

**[SEE IT IN ACTION](http://code-crusaders-leetcode.vercel.app/potd/3129-find-all-possible-stable-binary-arrays-i)**

Input

| Array | Valid | Reason |
|---|---|---|
101 | ✅ | no run >1
110 | ❌ | two 1s
011 | ❌ | two 1s

---

**[Code](https://youtu.be/LicRVlhCz2c?t=394)**

>Tap the title to understand quickly 👆

---

**[Complexity](https://youtu.be/LicRVlhCz2c?t=459)**

| Metric | Value        |
| ------ | ------------ |
| Time   | **O(z × o)** |
| Space  | **O(z × o)** |

---

**[Recap](https://youtu.be/LicRVlhCz2c?t=1)**

Core pattern:

Pattern name:

---

| ------------------------------------------------------------------------------------------------------------------ |
|  |

_Explanation source: [original post](https://leetcode.com/problems/find-all-possible-stable-binary-arrays-i/solutions/7636118/)_

```java
import java.util.*;

public class Solution3129_FindAllPossibleStableBinaryArraysI_Approach3 {
    public int numberOfStableArrays(int zero, int one, int limit) {
        int MOD = 1_000_000_007;
        long[][][] dp = new long[zero+1][one+1][2];

        for(int i=1;i<=Math.min(zero,limit);i++) dp[i][0][0]=1;
        for(int j=1;j<=Math.min(one,limit);j++) dp[0][j][1]=1;

        for(int i=1;i<=zero;i++){
            for(int j=1;j<=one;j++){
                long over0 = (i-limit>=1)? dp[i-limit-1][j][1]:0;
                long over1 = (j-limit>=1)? dp[i][j-limit-1][0]:0;

                dp[i][j][0]=(dp[i-1][j][0]+dp[i-1][j][1]-over0+MOD)%MOD;
                dp[i][j][1]=(dp[i][j-1][0]+dp[i][j-1][1]-over1+MOD)%MOD;
            }
        }

        return (int)((dp[zero][one][0]+dp[zero][one][1])%MOD);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3129_FindAllPossibleStableBinaryArraysI_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_3129_find_all_possible_stable_binary_arrays_i/java/Solution3129_FindAllPossibleStableBinaryArraysI_Approach1Test.java)
- [`Solution3129_FindAllPossibleStableBinaryArraysI_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_3129_find_all_possible_stable_binary_arrays_i/java/Solution3129_FindAllPossibleStableBinaryArraysI_Approach2Test.java)
- [`Solution3129_FindAllPossibleStableBinaryArraysI_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_3129_find_all_possible_stable_binary_arrays_i/java/Solution3129_FindAllPossibleStableBinaryArraysI_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
