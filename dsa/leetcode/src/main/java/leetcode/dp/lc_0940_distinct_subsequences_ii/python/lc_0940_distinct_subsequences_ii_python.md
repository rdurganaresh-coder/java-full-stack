[← Back to Dynamic Programming](../../README.md)

# 🧩 #940 — Distinct Subsequences II (Python)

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

## 🐍 Python Solutions

**Python tests:** [`Solution0940_DistinctSubsequencesIi_Approach1_test.py`](../../../../../../test/python/dp/lc_0940_distinct_subsequences_ii/Solution0940_DistinctSubsequencesIi_Approach1_test.py) · [`Solution0940_DistinctSubsequencesIi_Approach2_test.py`](../../../../../../test/python/dp/lc_0940_distinct_subsequences_ii/Solution0940_DistinctSubsequencesIi_Approach2_test.py) · [`Solution0940_DistinctSubsequencesIi_Approach3_test.py`](../../../../../../test/python/dp/lc_0940_distinct_subsequences_ii/Solution0940_DistinctSubsequencesIi_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0940_DistinctSubsequencesIi_Approach1.py`](./Solution0940_DistinctSubsequencesIi_Approach1.py)

```python
class Solution0940_DistinctSubsequencesIi_Approach1:
    def distinctSubseqII(self, s: str) -> int:
        dp = [1]
        last = {}
        for i, x in enumerate(s):
            dp.append(dp[-1] * 2)
            if x in last:
                dp[-1] -= dp[last[x]]
            last[x] = i

        return (dp[-1] - 1) % (10**9 + 7)
```

### 🐍 Python 2:  Character DP | Duplicate Tracking | No Extra Space | Beats 100% — [`Solution0940_DistinctSubsequencesIi_Approach2.py`](./Solution0940_DistinctSubsequencesIi_Approach2.py)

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

```python
class Solution0940_DistinctSubsequencesIi_Approach2:

   MOD = 10**9 + 7

   def distinctSubseqII(self, s: str) -> int:

       tot = 0

       dp = [0] * 26


       for c in s:

           c = ord(c) - 97

           new = tot + 1 - dp[c]

           tot = (tot + new) % self.MOD

           dp[c] = (dp[c] + new) % self.MOD


       return tot
```

### 🐍 Python 3: ᯓ★ Trust me it's not Hard! • O(N) Time & O(1) Space ⚡︎ Visualization • Simple Explanation! ✈︎ — [`Solution0940_DistinctSubsequencesIi_Approach3.py`](./Solution0940_DistinctSubsequencesIi_Approach3.py)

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

```python
class Solution0940_DistinctSubsequencesIi_Approach3:
    def distinctSubseqII(self, s):
        n = len(s)
        MOD = 10**9 + 7

        dp = [1] * n
        result = 0

        for i in range(n):

            for j in range(i):
                if s[i] != s[j]:
                    dp[i] = (dp[i] + dp[j]) % MOD

            result = (result + dp[i]) % MOD

        return result
```
