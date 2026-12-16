<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3333 — Find the Original Typed String II

### *Dynamic Programming · String, Dynamic Programming, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3333** | 🔴 Hard | String, Dynamic Programming, Prefix Sum | [`Solution3333_FindTheOriginalTypedStringIi_Approach1.java`](./Solution3333_FindTheOriginalTypedStringIi_Approach1.java) · [`Solution3333_FindTheOriginalTypedStringIi_Approach2.java`](./Solution3333_FindTheOriginalTypedStringIi_Approach2.java) · [`Solution3333_FindTheOriginalTypedStringIi_Approach3.java`](./Solution3333_FindTheOriginalTypedStringIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-the-original-typed-string-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Alice is attempting to type a specific string on her computer. However, she tends to be clumsy and **may** press a key for too long, resulting in a character being typed **multiple** times.

You are given a string `word`, which represents the **final** output displayed on Alice's screen. You are also given a **positive** integer `k`.

Return the total number of _possible_ original strings that Alice _might_ have intended to type, if she was trying to type a string of size **at least** `k`.

Since the answer may be very large, return it **modulo** `10^9 + 7`.

**Example 1:**

**Input:** word = "aabbccdd", k = 7

**Output:** 5

**Explanation:**

The possible strings are: `"aabbccdd"`, `"aabbccd"`, `"aabbcdd"`, `"aabccdd"`, and `"abbccdd"`.

**Example 2:**

**Input:** word = "aabbccdd", k = 8

**Output:** 1

**Explanation:**

The only possible string is `"aabbccdd"`.

**Example 3:**

**Input:** word = "aaabbb", k = 3

**Output:** 8

**Constraints:**

  * `1 <= word.length <= 5 * 10^5`
  * `word` consists only of lowercase English letters.
  * `1 <= k <= 2000`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3333_FindTheOriginalTypedStringIi_Approach1.java`](./Solution3333_FindTheOriginalTypedStringIi_Approach1.java)

```java
import java.util.*;

public class Solution3333_FindTheOriginalTypedStringIi_Approach1 {

    private static final int mod = 1000000007;

    public int possibleStringCount(String word, int k) {
        int n = word.length();
        int cnt = 1;
        List<Integer> freq = new ArrayList<>();
        for (int i = 1; i < n; ++i) {
            if (word.charAt(i) == word.charAt(i - 1)) {
                ++cnt;
            } else {
                freq.add(cnt);
                cnt = 1;
            }
        }
        freq.add(cnt);

        long ans = 1;
        for (int o : freq) {
            ans = (ans * o) % mod;
        }
        if (freq.size() >= k) {
            return (int) ans;
        }

        int[] f = new int[k];
        int[] g = new int[k];

        Arrays.fill(g, 1);
        for (int i = 0; i < freq.size(); ++i) {
            int[] f_new = new int[k];
            for (int j = 1; j < k; ++j) {
                f_new[j] = g[j - 1];
                if (j - freq.get(i) - 1 >= 0) {
                    f_new[j] = (f_new[j] - g[j - freq.get(i) - 1] + mod) % mod;
                }
            }
            int[] g_new = new int[k];
            g_new[0] = f_new[0];
            for (int j = 1; j < k; ++j) {
                g_new[j] = (g_new[j - 1] + f_new[j]) % mod;
            }
            f = f_new;
            g = g_new;
        }

        return (int) ((ans - g[k - 1] + mod) % mod);
    }
}
```

### 💡 Approach 2: Group Karlo, Multiply Karlo, DP Se Minus Karlo — [`Solution3333_FindTheOriginalTypedStringIi_Approach2.java`](./Solution3333_FindTheOriginalTypedStringIi_Approach2.java)

#### 📝 Explanation

**Intuition**

Tumhe ek string di gayi hai jisme same character ek saath aaye hue hain.

**Toh isme groups banenge:**

- Pehla group: 3 'a'

- Dusra group: 2 'b'

- Teesra group: 2 'c'

Har group ka matlab hota hai: kitne tareeke se us group se characters le sakte ho.
Example: 3 'a' hain, toh 1 se 3 'a' tak select kar sakte ho.

Har group ka count multiply kar do, tab total combinations mil jaate hain.

Problem yeh hai ki agar groups ki total ginti k se kam ho, toh tumhe un subsequences ko minus karna padega jo exactly k groups se bane hain.

**Approach**

**1. String ko groups mein todho:**

- Har group ka size count karo aur ek list mein store karo.

- Example: [3,2,2]

**2. Saare groups ka combinations nikalo:**

- Har group ka size multiply karte jao.

- Yeh tumhara total subsequences banega bina kisi restriction ke.

**3. Agar groups ki ginti >= k hai:**

- Bas total answer return kar do.

**4. Agar groups ki ginti < k hai:**

- Tab Dynamic Programming lagao:

- DP se calculate karo kitne subsequences hain jo exactly k groups se bane hain.

- Un subsequences ko total mein se minus kar do.

**Complexity**

**Time complexity:**
- Groups ko nikalne mein O(n) time lagta hai.

- DP mein bhi O(k * n) lagta hai.

- Total approx: O(n * k)

**Space complexity:**
- DP arrays ke liye O(k) extra space lagta hai.

_Explanation source: [original post](https://leetcode.com/problems/find-the-original-typed-string-ii/solutions/6909438/)_

```java
import java.util.*;

public class Solution3333_FindTheOriginalTypedStringIi_Approach2 {

    private static final int mod = 1000000007;

    public int possibleStringCount(String word, int k) {
        int n = word.length();
        // Group ka size count karne ke liye
        int currentCount = 1;

        // Sab group sizes yahan store karenge
        List<Integer> groupSizes = new ArrayList<>();

        // Group sizes banao
        for (int i = 1; i < n; ++i) {
            if (word.charAt(i) == word.charAt(i - 1)) {
                currentCount++;
            } else {
                groupSizes.add(currentCount);
                currentCount = 1;
            }
        }
        groupSizes.add(currentCount);

        // Total combinations without restriction
        long totalWays = 1;
        for (int size : groupSizes) {
            totalWays = (totalWays * size) % mod;
        }

        // Agar groups k se jyada ya barabar hain, koi problem nahi
        if (groupSizes.size() >= k) {
            return (int) totalWays;
        }

        // DP Arrays
        int[] dp = new int[k]; // dp[j] = number of ways using j+1 groups
        int[] prefixSum = new int[k]; // prefix sum to optimize DP

        dp[0] = 1;
        Arrays.fill(prefixSum, 1);

        // Har group process karo
        for (int i = 0; i < groupSizes.size(); ++i) {
            int groupSize = groupSizes.get(i);
            int[] newDp = new int[k];

            for (int j = 1; j < k; ++j) {
                // Ye prefix sum se calculate ho raha hai
                newDp[j] = prefixSum[j - 1];

                // Agar ye group include karne se extra ho ja raha hai toh subtract karo
                if (j - groupSize - 1 >= 0) {
                    newDp[j] = (newDp[j] - prefixSum[j - groupSize - 1] + mod) % mod;
                }
            }

            // Naya prefix sum banaye
            int[] newPrefix = new int[k];
            newPrefix[0] = newDp[0];
            for (int j = 1; j < k; ++j) {
                newPrefix[j] = (newPrefix[j - 1] + newDp[j]) % mod;
            }

            dp = newDp;
            prefixSum = newPrefix;
        }

        // Total ways me se wo subtract karo jo exactly k groups se ban rahe hain
        return (int) ((totalWays - prefixSum[k - 1] + mod) % mod);
    }
}
```

### 💡 Approach 3: ✅ BEGINNER FREINDLY |  Group Counting + DP 💡 | Java, Python, C++ 🔥 — [`Solution3333_FindTheOriginalTypedStringIi_Approach3.java`](./Solution3333_FindTheOriginalTypedStringIi_Approach3.java)

#### 📝 Explanation

**🧩 Problem Statement**

Alice is typing a string, but sometimes holds a key too long, causing **repeated characters**.

You're given:
- A final string `word`
- An integer `k`

Your task:
> Return the total number of **possible original strings of length ≥ k** that Alice might've intended.

**Modulo:** 10⁹ + 7

---

**✨ Visual Walkthrough**

**Example Input**

`

This word has **groups**:

* "aa", "bb", "cc", "dd"

Each group means:

* It could represent 1 or 2 original characters.

| Group | Repeats | Possibilities |
| ----- | ------- | ------------- |
| a     | 2       | choose 1 or 2 |
| b     | 2       | choose 1 or 2 |
| c     | 2       | choose 1 or 2 |
| d     | 2       | choose 1 or 2 |

So total ways without restriction:
**2 × 2 × 2 × 2 = 16** possible strings

Now we want only those with **length ≥ 7**

Enumerating valid strings:

* "aabbccdd"
* "aabbccd"
* "aabbcdd"
* "aabccdd"
* "abbccdd"

✅ Total = 5

---

**💡 Intuition**

* Each group of repeated letters gives us options to include 1 up to N of that character.
* We count the **total possibilities**, then **subtract invalid ones** (length < k).
* Use **dynamic programming** to count combinations of group lengths forming total < k.

---

**✅ Optimized Approach (Group Multiplication + DP)**

---

**☕ Java Code**

---

**🐍 Python Version**

---

**💠 C++ Version**

---

**⏱ Complexity**

| Metric           | Value     |
| ---------------- | --------- |
| Time Complexity  | O(n \* k) |
| Space Complexity | O(k)      |

---

**🙌 If this helped...**

as it would motivate me to continue sharing more solutions.

_Explanation source: [original post](https://leetcode.com/problems/find-the-original-typed-string-ii/solutions/6909316/)_

```java
import java.util.*;

public class Solution3333_FindTheOriginalTypedStringIi_Approach3 {
    private static int MOD = 1_000_000_007;

    public int possibleStringCount(String word, int k) {
        if (word.isEmpty()) return 0;

        List<Integer> groups = new ArrayList<>();

        // Count consecutive character groups
        int count = 1;
        for (int i = 1; i < word.length(); i++) {
            if (word.charAt(i) == word.charAt(i - 1)) count++;
            else {
                groups.add(count);
                count = 1;
            }
        }
        groups.add(count); // Add the last group

        // Total combinations = product of each group count
        long total = 1;
        for (int num : groups) {
            total = (total * num) % MOD;
        }

        // If all strings must be at least of length k or smaller, return early
        if (k <= groups.size()) return (int) total;

        // DP to count number of combinations with length < k
        int[] dp = new int[k];
        dp[0] = 1;

        for (int num : groups) {
            int[] newDp = new int[k];
            long sum = 0;
            for (int s = 0; s < k; s++) {
                if (s > 0) sum = (sum + dp[s - 1]) % MOD;
                if (s > num) sum = (sum - dp[s - num - 1] + MOD) % MOD;
                newDp[s] = (int) sum;
            }
            dp = newDp;
        }

        // Subtract invalid combinations (length < k)
        long invalid = 0;
        for (int s = groups.size(); s < k; s++) {
            invalid = (invalid + dp[s]) % MOD;
        }

        return (int) ((total - invalid + MOD) % MOD);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3333_FindTheOriginalTypedStringIi_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_3333_find_the_original_typed_string_ii/java/Solution3333_FindTheOriginalTypedStringIi_Approach1Test.java)
- [`Solution3333_FindTheOriginalTypedStringIi_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_3333_find_the_original_typed_string_ii/java/Solution3333_FindTheOriginalTypedStringIi_Approach2Test.java)
- [`Solution3333_FindTheOriginalTypedStringIi_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_3333_find_the_original_typed_string_ii/java/Solution3333_FindTheOriginalTypedStringIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
