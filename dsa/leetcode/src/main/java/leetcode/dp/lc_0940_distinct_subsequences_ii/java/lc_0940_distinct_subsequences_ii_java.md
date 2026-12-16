<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #940 — Distinct Subsequences II

### *Dynamic Programming · String, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#940** | 🔴 Hard | String, Dynamic Programming | [`Solution0940_DistinctSubsequencesIi_Approach1.java`](./Solution0940_DistinctSubsequencesIi_Approach1.java) · [`Solution0940_DistinctSubsequencesIi_Approach2.java`](./Solution0940_DistinctSubsequencesIi_Approach2.java) · [`Solution0940_DistinctSubsequencesIi_Approach3.java`](./Solution0940_DistinctSubsequencesIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/distinct-subsequences-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string s, return _the number of**distinct non-empty subsequences** of_ `s`. Since the answer may be very large, return it **modulo** `10^9 + 7`.

A **subsequence** of a string is a new string that is formed from the original string by deleting some (can be none) of the characters without disturbing the relative positions of the remaining characters. (i.e., `"ace"` is a subsequence of `"_a_ b _c_ d _e_ "` while `"aec"` is not. 

**Example 1:**
    
    
    **Input:** s = "abc"
    **Output:** 7
    **Explanation:** The 7 distinct subsequences are "a", "b", "c", "ab", "ac", "bc", and "abc".
    

**Example 2:**
    
    
    **Input:** s = "aba"
    **Output:** 6
    **Explanation:** The 6 distinct subsequences are "a", "b", "ab", "aa", "ba", and "aba".
    

**Example 3:**
    
    
    **Input:** s = "aaa"
    **Output:** 3
    **Explanation:** The 3 distinct subsequences are "a", "aa" and "aaa".
    

**Constraints:**

  * `1 <= s.length <= 2000`
  * `s` consists of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0940_DistinctSubsequencesIi_Approach1.java`](./Solution0940_DistinctSubsequencesIi_Approach1.java)

```java
import java.util.*;

public class Solution0940_DistinctSubsequencesIi_Approach1 {
    public int distinctSubseqII(String S) {
        int MOD = 1_000_000_007;
        int N = S.length();
        int[] dp = new int[N+1];
        dp[0] = 1;

        int[] last = new int[26];
        Arrays.fill(last, -1);

        for (int i = 0; i < N; ++i) {
            int x = S.charAt(i) - 'a';
            dp[i+1] = dp[i] * 2 % MOD;
            if (last[x] >= 0)
                dp[i+1] -= dp[last[x]];
            dp[i+1] %= MOD;
            last[x] = i;
        }

        dp[N]--;
        if (dp[N] < 0) dp[N] += MOD;
        return dp[N];
    }
}
```

### 💡 Approach 2:  Character DP | Duplicate Tracking | No Extra Space | Beats 100% — [`Solution0940_DistinctSubsequencesIi_Approach2.java`](./Solution0940_DistinctSubsequencesIi_Approach2.java)

#### 📝 Explanation

---

**Intuition**

Suppose we have a substring $s=“ab”$, the current distinct subsequences are:

{:align=center}

Appending a new character $“\text{c}”$  gives us $new$ subsequences:

{:align=center}

- The $previous$ subsequences contribute $3$.
- Appending $“\text{c}”$ to each previous subsequence produces another $3$ subsequences.
- The subsequence containing only $“\text{c}”$  contributes $1$ more.

 Therefore, the current $total$ count is:

{:align=center}

---

In general, let $total$ be the count of $distinct$ non-empty subsequences formed so far.

Appending a new character $char$ to every existing subsequence produces the $current$ $total$ subsequences, and $char$ alone contributes $^+1$ more:

$$
\begin{aligned}
total&=
\underbrace{total_{prev}}_{\text{# previous subseq.}}
+
\underbrace{total_{prev}}_{\text{# appended }char}
+
\underbrace{1}_{char\text{ only}}\\\\\\
total&=
2 \times total_{prev} + 1
\end{aligned}
$$

---

Let's continue our previous example:

- Now, we append $“\text{b}”$ to the previous $7$ existing non-empty subsequences:

- This gives us another $7$ new subsequences, and $1$ for $“\text{b}”$ itself.

{:align=center}

>However, this may also include $duplicates$.

---

**Removing Duplicate Subsequences**

We can observe that duplicates are exactly the subsequences that already have $“\text{b}”$ as the $\underline{last~character}$:

{:align=center}

Essentially, there are $2$ candidates that are duplicates, which gives us :

{:align=center}

Thus, the current $total$ subsequences are:

$$
\begin{aligned}
total &=(2 \cdot total_{prev} + 1)-duplicate\\
&=(2\cdot7+1)-2\\
total &=13
\end{aligned}
$$

---
**Tracking Duplicates**

So, in general, the number of $duplicates$ is determined by how many $distinct~subsequences$ already end with the appended character.

- Let $dp[c]$ denote the number of distinct subsequences that have the current char $c$ as the last character.

- Therefore, when appending $c$, the subsequences stored in $dp[c]$ are exactly the duplicates.

The remaining subsequences, $total_{prev}$ minus the $dp[c]$ do not end with $c$ and can produce new distinct subsequences.

---
Including $c$ itself, the number of $new$ distinct subsequences is:

$$
\begin{aligned}
new = total_{prev} + 1 - dp[c]
\end{aligned}
$$

Adding these new subsequences to the previous total, gives us:

$$
\begin{aligned}
total
&= total_{prev} + (new) \\
&= total_{prev} + (total_{prev} + 1 - dp[c]) \\
&= 2\cdot total_{prev} + 1 - dp[c]
\end{aligned}
$$

Since the $new$ subsequences all end with $c$, add $new$ to $dp[c]$.
>All updates are taken modulo $10^9 + 7$.

---

{:align=center}

**Time Complexity:** $O(n)$
**Space Complexity:** $O(26)$

_Explanation source: [original post](https://leetcode.com/problems/distinct-subsequences-ii/solutions/8506448/)_

```java
import java.util.*;

public class Solution0940_DistinctSubsequencesIi_Approach2 {
    static constexpr int MOD = 1e9 + 7;

public:
    int distinctSubseqII(string s) {
        int tot = 0, dp[26]{};

        for (auto& c : s) {
            c -= 'a';
            int add = (tot - dp[c] + MOD) % MOD;
            dp[c] = 1 + tot;
            tot = (dp[c] + add) % MOD;
        }

        return tot;
    }
};
```

### 💡 Approach 3: ᯓ★ Trust me it's not Hard! • O(N) Time & O(1) Space ⚡︎ Visualization • Simple Explanation! ✈︎ — [`Solution0940_DistinctSubsequencesIi_Approach3.java`](./Solution0940_DistinctSubsequencesIi_Approach3.java)

#### 📝 Explanation

***Everything is hard before it is easy!***

**[ᯓ★ Jump To Code!](#code)**

**⧉ Intuition**

- The main challenge here is **not counting subsequences**  it is counting only the **distinct** subsequences.

- So the real question becomes:

> When we add a new character, how many *new* distinct subsequences does it actually create?

**A Simple Visualization**

- For unique characters, every new character creates completely new subsequences. The problem starts when a character **repeats**.

**⧉ Approach With Visualization!**

**Approach 1 : DP by Last Character's Position**

- This is the most direct way to think about the problem.

- But if we combined it with **every** previous position, the old `'a'` and the new `'a'` could generate the exact same strings  creating duplicates.

- condition:

- ensures we only extend subsequences whose last character is **different**, which avoids counting the same subsequence twice through two occurrences of the same character.

**Step 5 : Visual Walkthrough of `"aba"`**

- The condition prevents counting the same subsequence through two different occurrences of the same character.

**Approach 2 : Optimize Using Character Groups**

- Approach 1 checks all previous positions, so it takes `O(n²)`. We can do better  instead of every index, we only need to know:

> How many distinct subsequences currently end with each character?

- Since only lowercase letters exist, we keep a `countEndWith[26]` array  one bucket per letter.

**Step 1 : The Formula**

**Step 2 : Example**

**Step 3 : Update the Bucket**

- All `cur` new subsequences end with the current character, so add them back:

---

**Approach 3 : Same Idea, Less Space**

- Approach 2 stores a full `dp[n]` array, but we only ever use the current value  never the old ones. So we can drop the array entirely and just keep one variable, `cur`.

**Visualization**

- Each bucket = how many distinct subsequences currently end with that letter.

- Then move the new count into the `'a'` bucket.

---
**Approach 1: DP by Last Character's Position**

**Approach 2: Optimize Using Character Groups**

**Approach 3: Optimized Character DP (Best)**

---

**ᯓ★ Complexity**

**Approach 1 : Position DP**

**Approach 2 : Character DP**

**Approach 3 : Optimized Character DP**

**Best implementation:** Approach 3 | it keeps the exact same DP idea while removing the unnecessary `dp` array.

---

***If you found this article helpful!***

***follow for more HighQuality articles!***

_Explanation source: [original post](https://leetcode.com/problems/distinct-subsequences-ii/solutions/8506562/)_

```java
import java.util.*;

public class Solution0940_DistinctSubsequencesIi_Approach3 {
    public int distinctSubseqII(String s) {
        int n = s.length();
        int MOD = (int) 1e9 + 7;

        int[] dp = new int[n];
        Arrays.fill(dp, 1);
        int result = 0;

        for (int i = 0; i < n; i++) {

            for (int j = 0; j < i; j++) {
                if (s.charAt(i) != s.charAt(j)) {
                    dp[i] = (int) ((dp[i] + (long) dp[j]) % MOD);
                }
            }

            result = (int) ((result + (long) dp[i]) % MOD);
        }

        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0940_DistinctSubsequencesIi_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0940_distinct_subsequences_ii/java/Solution0940_DistinctSubsequencesIi_Approach1Test.java)
- [`Solution0940_DistinctSubsequencesIi_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0940_distinct_subsequences_ii/java/Solution0940_DistinctSubsequencesIi_Approach2Test.java)
- [`Solution0940_DistinctSubsequencesIi_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_0940_distinct_subsequences_ii/java/Solution0940_DistinctSubsequencesIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
