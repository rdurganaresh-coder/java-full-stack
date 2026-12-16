<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3335 — Total Characters in String After Transformations I

### *Dynamic Programming · Hash Table, Math, String, Dynamic Programming, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3335** | 🟡 Medium | Hash Table, Math, String, Dynamic Programming, Counting | [`Solution3335_TotalCharactersInStringAfterTransformationsI_Approach1.java`](./Solution3335_TotalCharactersInStringAfterTransformationsI_Approach1.java) · [`Solution3335_TotalCharactersInStringAfterTransformationsI_Approach2.java`](./Solution3335_TotalCharactersInStringAfterTransformationsI_Approach2.java) · [`Solution3335_TotalCharactersInStringAfterTransformationsI_Approach3.java`](./Solution3335_TotalCharactersInStringAfterTransformationsI_Approach3.java) | [Open Problem](https://leetcode.com/problems/total-characters-in-string-after-transformations-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s` and an integer `t`, representing the number of **transformations** to perform. In one **transformation** , every character in `s` is replaced according to the following rules:

  * If the character is `'z'`, replace it with the string `"ab"`.
  * Otherwise, replace it with the **next** character in the alphabet. For example, `'a'` is replaced with `'b'`, `'b'` is replaced with `'c'`, and so on.



Return the **length** of the resulting string after **exactly** `t` transformations.

Since the answer may be very large, return it **modulo** `10^9 + 7`.

**Example 1:**

**Input:** s = "abcyy", t = 2

**Output:** 7

**Explanation:**

  * **First Transformation (t = 1)** : 
    * `'a'` becomes `'b'`
    * `'b'` becomes `'c'`
    * `'c'` becomes `'d'`
    * `'y'` becomes `'z'`
    * `'y'` becomes `'z'`
    * String after the first transformation: `"bcdzz"`
  * **Second Transformation (t = 2)** : 
    * `'b'` becomes `'c'`
    * `'c'` becomes `'d'`
    * `'d'` becomes `'e'`
    * `'z'` becomes `"ab"`
    * `'z'` becomes `"ab"`
    * String after the second transformation: `"cdeabab"`
  * **Final Length of the string** : The string is `"cdeabab"`, which has 7 characters.



**Example 2:**

**Input:** s = "azbk", t = 1

**Output:** 5

**Explanation:**

  * **First Transformation (t = 1)** : 
    * `'a'` becomes `'b'`
    * `'z'` becomes `"ab"`
    * `'b'` becomes `'c'`
    * `'k'` becomes `'l'`
    * String after the first transformation: `"babcl"`
  * **Final Length of the string** : The string is `"babcl"`, which has 5 characters.



**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s` consists only of lowercase English letters.
  * `1 <= t <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3335_TotalCharactersInStringAfterTransformationsI_Approach1.java`](./Solution3335_TotalCharactersInStringAfterTransformationsI_Approach1.java)

```java
import java.util.*;

public class Solution3335_TotalCharactersInStringAfterTransformationsI_Approach1 {

    private static final int MOD = 1000000007;

    public int lengthAfterTransformations(String s, int t) {
        int[] cnt = new int[26];
        for (char ch : s.toCharArray()) {
            ++cnt[ch - 'a'];
        }
        for (int round = 0; round < t; ++round) {
            int[] nxt = new int[26];
            nxt[0] = cnt[25];
            nxt[1] = (cnt[25] + cnt[0]) % MOD;
            for (int i = 2; i < 26; ++i) {
                nxt[i] = cnt[i - 1];
            }
            cnt = nxt;
        }
        int ans = 0;
        for (int i = 0; i < 26; ++i) {
            ans = (ans + cnt[i]) % MOD;
        }
        return ans;
    }
}
```

### 💡 Approach 2: DP / Simulation |✅With Images |🚶‍♂️Example Walkthrough [C++/Python/Java] — [`Solution3335_TotalCharactersInStringAfterTransformationsI_Approach2.java`](./Solution3335_TotalCharactersInStringAfterTransformationsI_Approach2.java)

#### 📝 Explanation

**🤔 Understanding The Problem**

- We're given a string `s` and an integer `t`.
- We need to perform `t` operations on `s` where in one operation we change each characters from `[a...y]` changes to its next character, that is,
    - `a → b`, `b → c`, `c → d` and so on...
    - When we reach the end or encounter a 'z', it changes to `ab`.
- **For example :** if `s = abcyy` & `t = 2`,

---
**🚀 Using Simulation**

- We do not need to create the string directly in `t` operations as said in the problem as that would be too time expensive.
- Instead we simulate the process of the length increasing by tracking the frequencies of each letter in the string `s`.
**1️⃣ Step 1 → Count the frequencies**

- Counting the frequencies of all characters in `s`.
---
**2️⃣ Step 2 → Applying `t` transformations**

- We use `t--` to simulate through the `t` rounds of string length updations.
---
**3️⃣ Step 3 → Transforming Characters**

- Here we just use the count of frequencies of the characters to simulate the transformation logic without actually building the string.
---
**4️⃣ Step 4 → Updating Count Array**

- Updating our count array for the **26 letters possible** after each traversal.
---
**5️⃣ Step 5 → Counting Total Letters After All Transformations**

- **Adding up** the count of all characters **after all transformations**.
- I've used `mod_add` here as we're supposed to return the result `modulo 1e9 + 7`
---
**💻 Implementation**

---
**💡 Using DP**

- We now use dynamic programming to optimize this further in terms of time complexity.
**1️⃣ Step 1 → Initializing dp array & observing recurrence**

- We maintain a `dp` array where,
    - `dp[i]` **:** **numbers of characters** we get if we start from 'a' and apply `i` transformations.
- And there are 2 cases for `i` here,
    - When `i < 26` **:** We never hit 'z' so `dp[i] = 1`.
    - When `i >= 26` **:** the last shift can be
        - Transforming a **non - 'z'** letter → contributes `dp[i - 25]`
        - Splitting a **'z'** → contributes `dp[i - 26]` **twice**
    - So the recurrence we observe here is :
        - `dp[i] = (dp[i – 26] + dp[i – 25]) % mod`
**2️⃣ Step 2 → Resizing dp array**

- Any character `ch` originally has position `(ch - 'a')`
- So we apply `t` extra shifts on it and get **total shifts =** `(ch - 'a') + t`
- Therefore the maximum size of `dp` array we need here is `(t + 26)`
---
**🛠️ Implementation**

---

_Explanation source: [original post](https://leetcode.com/problems/total-characters-in-string-after-transformations-i/solutions/6738976/)_

```java
import java.util.*;

public class Solution3335_TotalCharactersInStringAfterTransformationsI_Approach2 {
    private static final int mod = 1000000007;
    private int mod_add(int a, int b) {
        a %= mod; b %= mod;
        return ((a + b) % mod + mod) % mod;
    }
    public int lengthAfterTransformations(String s, int t) {
        int[] nums = new int[26];
        for (char ch : s.toCharArray()) nums[ch - 'a']++;
        while (t-- > 0) {
            int[] cur = new int[26];
            for (int j = 0; j < 26; j++) {
                if (j == 25 && nums[j] > 0) {
                    cur[0] = mod_add(cur[0], nums[j]);
                    cur[1] = mod_add(cur[1], nums[j]);
                } else {
                    if (j < 25) cur[j + 1] = mod_add(cur[j + 1], nums[j]);
                }
            }
            nums = cur;
        }
        int ans = 0;
        for (int i : nums) ans = mod_add(ans, i);
        return ans;
    }
}
```

### 💡 Approach 3: Freq count manipulation || 50% to ~100% beat || Well optimized || O(26*t + n) to less than O(t + n)  — [`Solution3335_TotalCharactersInStringAfterTransformationsI_Approach3.java`](./Solution3335_TotalCharactersInStringAfterTransformationsI_Approach3.java)

#### 📝 Explanation

//c++

**🚀 String Transformation: Detailed Explanation & Optimization**

---

**1️⃣ Problem Description**

Given a string `s` and integer `t`, perform exactly **t** transformations. In each transformation, **every** character moves:

* `'a'–'y'` → replaced by **next** letter (e.g. `'a'`→`'b'`).
* `'z'` → replaced by **"ab"** (length +1).

Return the **length** of the resulting string modulo **10^9+7**.

**Example:**

* Step 1: "abcyy" → "bcdzz"
* Step 2: "bcdzz" → "cdeabab" ("z"→"ab")
  Final length = 7

---

**2️⃣ Intuition & First (Naïve) Solution**

Instead of building the string, **track frequencies** of each letter (`'a'`→index0 … `'z'`→index25).

In one step:

* For 0≤i<25: all `freq[i]` move to `i+1`.
* For `i=25`: all `freq[25]` split into +1 at index0 and +1 at index1.

Thus:

* After **t** loops, length = sum of `freq[]`.

---

**3️⃣ Populating `temp[]` in First Solution**

This exactly shifts counts and handles the special `'z'` case.

---

**4️⃣ Final Length Calculation (First Solution)**

After the loop:

---

**5️⃣ Example Walkthrough (First Solution)**

**Example:** `s="ayz"`, `t=3`.

Initial freq:

| Step | Non-zero Frequencies | Explanation                                      |
| ---- | -------------------- | ------------------------------------------------ |
| 0    | a→1, y→1, z→1        | Start: one `a`, one `y`, one `z`                 |
| 1    | a→1, b→2, z→1        | a→b, y→z, z→ab → a gets 1 (from z), b gets 2     |
|      |                      | (1 from a, 1 from z), z gets 1 (from y)          |
| 2    | a→1, b→1, c→2        | a→b, b→c, z→ab → a=1, b=1 (from a), c=2 (from b) |
| 3    | b→1, c→3, d→2        | a→b, b→c, c→d → b=1, c=3 (1+2), d=2              |

**Final non-zero frequencies:**

Sum = 1 + 3 + 2 = **6** → final length

Visual snapshot after each step:

(only showing non-zero letter runs)

---

**6️⃣ Complexity of First Solution**

* **Time:** O(26\*t + |s|) = O(t + n)
* **Space:** O(26)

---

* **Time:** O(26\*t + |s|) = O(t + n)
* **Space:** O(26)

---

**Ques. Why DP ?**

`Since, we are storing count of freq. and next step is based on current count of freq, that's why DP.In DP state, next step is based on current state, that's why we are calling here that we used DP.`

**7️⃣ Full Code (First Solution)**

---

**8️⃣ Optimization Idea**

**Observation:** 26 transformations cycle letters:

So **batch** 26 steps at once when `t >= 26`, instead of one-by-one.

---

**9️⃣ Batch Update Logic (Second Solution)**

This applies all 26 single-step transformations in one pass.

---

**🔟 Final Steps When**

For remaining `t` (<26), each letter only moves at most `t` positions forward.
If a letter’s index + t ≥ 26 (i.e., it reaches or crosses `'z'`), it **splits** into two characters: `'a'` and `'b'`.

**🔍 Why Does Frequency Double?**

When a letter like `'z'` transforms after 26 steps, the rule says:

* `'z'` → `'a'` and `'b'`

So each occurrence of `'z'` leads to 2 new characters instead of 1 — hence, **frequency doubles**.

**💡 Example**

Suppose we have:

* Input: `"y"` (i.e., freq\['y'] = 1)
* t = 3
* Index of `'y'` = 24 → 24 + 3 = 27 → \*\*crosses \*\*\`\`

After transformation:

* `'y'` → `'z'`
* `'z'` → `'a'`, `'b'`
  So `'y'` eventually results in **two characters**, hence its frequency is doubled.
* ✅ Code Snippet

  ✅ So:

  * If a character \*crosses\*, its contribution **doubles**.
  * If not, it contributes **as-is**.

---

**1️⃣1️⃣ Example Walkthrough (Optimized)**

**Example:** `s = "az"`, `t = 55`

---

**✅ Step 1: Initial Frequency**

---

**⚡ Step 2: First Batch (t -= 26)**

We process one full cycle:

* `'a'` → `'a','b'`
* `'z'` → `'z','a','b'` (wrap-around case)

**⚡ Step 3: Second Batch (t -= 26)**

Process another cycle:

* `'a'` → `'a','b'`
* `'b'` → `'b','c'`
* `'z'` → `'z','a','b'`

`t` is now reduced to 3.

---

**⏳ Step 4: Final 3 Steps (t < 26)**

Now we apply remaining `t = 3` steps:

* `'a'` → `'d'` in 3 steps (no wrap, no special addition)
* `'b'` → `'e'` in 3 steps
* `'c'` → `'f'` in 3 steps
* `'z'` → crosses 26 boundary → add freq to `'a'` and `'b'`

---

**🌟 Final Result**

Total number of characters after `t = 55` transformations:

---

**1️⃣2️⃣ Complexity of Optimized Solution**

* **Time:** O(n + 26 + 26) = O(n)
* **Space:** O(26)

---

**Upvote, before refering to code if you understand both logic, from naive to optimized one or comment down your doubt. :>**

**Happy coding! 🎉**

_Explanation source: [original post](https://leetcode.com/problems/total-characters-in-string-after-transformations-i/solutions/6739170/)_

```java
import java.util.*;

public class Solution3335_TotalCharactersInStringAfterTransformationsI_Approach3 {
  private static final int MOD = 1_000_000_007;
  public int lengthAfterTransformations(String s, int t) {
    int[] freq = new int[26];
    for (char c : s.toCharArray()) freq[c-'a']++;
    while (t-- > 0) {
      int[] temp = new int[26];
      for (int j=0; j<25; j++) temp[j+1] = freq[j];
      temp[0] = (temp[0] + freq[25]) % MOD;
      temp[1] = (temp[1] + freq[25]) % MOD;
      freq = temp;
    }
    long ans=0;
    for (int x: freq) ans=(ans+x)%MOD;
    return (int)ans;
  }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3335_TotalCharactersInStringAfterTransformationsI_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_3335_total_characters_in_string_after_transformations_i/java/Solution3335_TotalCharactersInStringAfterTransformationsI_Approach1Test.java)
- [`Solution3335_TotalCharactersInStringAfterTransformationsI_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_3335_total_characters_in_string_after_transformations_i/java/Solution3335_TotalCharactersInStringAfterTransformationsI_Approach2Test.java)
- [`Solution3335_TotalCharactersInStringAfterTransformationsI_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_3335_total_characters_in_string_after_transformations_i/java/Solution3335_TotalCharactersInStringAfterTransformationsI_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
