<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2999 — Count the Number of Powerful Integers

### *Dynamic Programming · Math, String, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2999** | 🔴 Hard | Math, String, Dynamic Programming | [`Solution2999_CountTheNumberOfPowerfulIntegers_Approach1.java`](./Solution2999_CountTheNumberOfPowerfulIntegers_Approach1.java) · [`Solution2999_CountTheNumberOfPowerfulIntegers_Approach2.java`](./Solution2999_CountTheNumberOfPowerfulIntegers_Approach2.java) · [`Solution2999_CountTheNumberOfPowerfulIntegers_Approach3.java`](./Solution2999_CountTheNumberOfPowerfulIntegers_Approach3.java) | [Open Problem](https://leetcode.com/problems/count-the-number-of-powerful-integers/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given three integers `start`, `finish`, and `limit`. You are also given a **0-indexed** string `s` representing a **positive** integer.

A **positive** integer `x` is called **powerful** if it ends with `s` (in other words, `s` is a **suffix** of `x`) and each digit in `x` is at most `limit`.

Return _the**total** number of powerful integers in the range_ `[start..finish]`.

A string `x` is a suffix of a string `y` if and only if `x` is a substring of `y` that starts from some index (**including**`0`) in `y` and extends to the index `y.length - 1`. For example, `25` is a suffix of `5125` whereas `512` is not.

**Example 1:**
    
    
    **Input:** start = 1, finish = 6000, limit = 4, s = "124"
    **Output:** 5
    **Explanation:** The powerful integers in the range [1..6000] are 124, 1124, 2124, 3124, and, 4124. All these integers have each digit <= 4, and "124" as a suffix. Note that 5124 is not a powerful integer because the first digit is 5 which is greater than 4.
    It can be shown that there are only 5 powerful integers in this range.
    

**Example 2:**
    
    
    **Input:** start = 15, finish = 215, limit = 6, s = "10"
    **Output:** 2
    **Explanation:** The powerful integers in the range [15..215] are 110 and 210. All these integers have each digit <= 6, and "10" as a suffix.
    It can be shown that there are only 2 powerful integers in this range.
    

**Example 3:**
    
    
    **Input:** start = 1000, finish = 2000, limit = 4, s = "3000"
    **Output:** 0
    **Explanation:** All integers in the range [1000..2000] are smaller than 3000, hence "3000" cannot be a suffix of any integer in this range.
    

**Constraints:**

  * `1 <= start <= finish <= 10^15`
  * `1 <= limit <= 9`
  * `1 <= s.length <= floor(log_10(finish)) + 1`
  * `s` only consists of numeric digits which are at most `limit`.
  * `s` does not have leading zeros.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2999_CountTheNumberOfPowerfulIntegers_Approach1.java`](./Solution2999_CountTheNumberOfPowerfulIntegers_Approach1.java)

```java
import java.util.*;

public class Solution2999_CountTheNumberOfPowerfulIntegers_Approach1 {

    public long numberOfPowerfulInt(
        long start,
        long finish,
        int limit,
        String s
    ) {
        String low = Long.toString(start);
        String high = Long.toString(finish);
        int n = high.length();
        low = String.format("%" + n + "s", low).replace(' ', '0'); // align digits
        int pre_len = n - s.length(); // prefix length
        long[] memo = new long[n];
        Arrays.fill(memo, -1);

        return dfs(0, true, true, low, high, limit, s, pre_len, memo);
    }

    private long dfs(
        int i,
        boolean limit_low,
        boolean limit_high,
        String low,
        String high,
        int limit,
        String s,
        int pre_len,
        long[] memo
    ) {
        // recursive boundary
        if (i == low.length()) {
            return 1;
        }
        if (!limit_low && !limit_high && memo[i] != -1) {
            return memo[i];
        }

        int lo = limit_low ? low.charAt(i) - '0' : 0;
        int hi = limit_high ? high.charAt(i) - '0' : 9;
        long res = 0;
        if (i < pre_len) {
            for (int digit = lo; digit <= Math.min(hi, limit); digit++) {
                res += dfs(
                    i + 1,
                    limit_low && digit == lo,
                    limit_high && digit == hi,
                    low,
                    high,
                    limit,
                    s,
                    pre_len,
                    memo
                );
            }
        } else {
            int x = s.charAt(i - pre_len) - '0';
            if (lo <= x && x <= Math.min(hi, limit)) {
                res = dfs(
                    i + 1,
                    limit_low && x == lo,
                    limit_high && x == hi,
                    low,
                    high,
                    limit,
                    s,
                    pre_len,
                    memo
                );
            }
        }
        if (!limit_low && !limit_high) {
            memo[i] = res;
        }
        return res;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2999_CountTheNumberOfPowerfulIntegers_Approach2.java`](./Solution2999_CountTheNumberOfPowerfulIntegers_Approach2.java)

```java
import java.util.*;

public class Solution2999_CountTheNumberOfPowerfulIntegers_Approach2 {

    public long numberOfPowerfulInt(
        long start,
        long finish,
        int limit,
        String s
    ) {
        String start_ = Long.toString(start - 1);
        String finish_ = Long.toString(finish);
        return calculate(finish_, s, limit) - calculate(start_, s, limit);
    }

    private long calculate(String x, String s, int limit) {
        if (x.length() < s.length()) {
            return 0;
        }
        if (x.length() == s.length()) {
            return x.compareTo(s) >= 0 ? 1 : 0;
        }

        String suffix = x.substring(x.length() - s.length());
        long count = 0;
        int preLen = x.length() - s.length();

        for (int i = 0; i < preLen; i++) {
            int digit = x.charAt(i) - '0';
            if (limit < digit) {
                count += (long) Math.pow(limit + 1, preLen - i);
                return count;
            }
            count +=
                (long) (digit) * (long) Math.pow(limit + 1, preLen - 1 - i);
        }
        if (suffix.compareTo(s) >= 0) {
            count++;
        }
        return count;
    }
}
```

### 💡 Approach 3: 🔥NARUTO VIDEO 🌀: STEP BY STEP SIMPLE EXPLANATION🧠 — [`Solution2999_CountTheNumberOfPowerfulIntegers_Approach3.java`](./Solution2999_CountTheNumberOfPowerfulIntegers_Approach3.java)

#### 📝 Explanation

**EASIEST FUN EXPLANATION EVER !!!**

**🍥 Mission Name**

**"Find the Powerful Shinobi Numbers (Suffix Chakra Restraint Scroll)"**

---

**🗺️ Mission Scroll (a.k.a. The Strategy)**

**Mission Objective:**
Find all numbers between `start` and `finish` that:
1. End with a specific suffix `s` (like having a clan symbol at the end 🌀),
2. Every digit in the number is ≤ `limit` (chakra control level),
3. Return how many such shinobi numbers exist.

We'll use a **two-phase plan**, like how Naruto first powers up his Rasengan, then releases it.

---

**⚔️ Shikamaru's Strategy Log**

“Troublesome… but here’s the simplest way to handle it.”

- Break the number into two parts:
  1. **Prefix Chakra Control** – digits before the suffix `s`.
  2. **Suffix Validation** – check if the number ends with the clan symbol `s`.

- Convert `finish` and `start - 1` into strings (our chakra flow),
- Count how many numbers up to `finish` are valid,
- Subtract how many are valid up to `start - 1`.

---

**Let’s break it down Naruto-style with a **real example** before diving into the code. Think of this as **Kakashi-sensei** walking us through a secret mission step by step! 🐺⚔️**

🎯 **Problem Recap (Mission Goal):**
We are given:

- `start = 123`
- `finish = 789`
- `limit = 5`
- `s = "34"`

✅ We need to count how many numbers in the range **[123, 789]**:

- All digits ≤ 5 (chakra control limit ⚡)
- Ends with `"34"` (suffix match)

---

🧠 **Step-by-Step Example Walkthrough:**
We'll use the method:

Which calls:

---

🔎 **Step 1: `countPowerful(789, 5, "34")`**

- `val = 789`
- `valStr = "789"`
- Suffix = `"34"` (length = 2)
- Prefix length = `3 - 2 = 1` → we need to generate **1-digit prefixes** using digits ≤ 5

✅ Valid prefixes = `0, 1, 2, 3, 4, 5`
👉 Combine with `"34"` → `034, 134, ..., 534`

Let’s check them:

| Prefix | Full Number | ≤ 789? | Chakra Limit | Range Valid? |
|--------|-------------|--------|--------------|--------------|
| 0      | 034 (→ 34)  | ✅     | ✅           | ❌ (34 < 123) |
| 1      | 134         | ✅     | ✅           | ✅            |
| 2      | 234         | ✅     | ✅           | ✅            |
| 3      | 334         | ✅     | ✅           | ✅            |
| 4      | 434         | ✅     | ✅           | ✅            |
| 5      | 534         | ✅     | ✅           | ✅            |

➡️ `countPowerful(789, 5, "34") = 6` (includes `034`)

---

🔎 **Step 2: `countPowerful(122, 5, "34")`**

- `val = 122`
- We again form: `034, 134, 234, ..., 534`

Now, check which ones are **≤ 122**:

✅ Only `034` (aka `34`) fits
❌ But `34 < 123`, so it’s **not in our desired range**

➡️ `countPowerful(122, 5, "34") = 1`, but it won’t count toward the final answer.

---

🧮 **Final Calculation:**

📌 **Final Answer: 5**

---

**📝 Summary (Naruto-style)**

> Imagine the Hokage says: “Only shinobi whose **chakra level** is ≤ 5 and who wear the **‘34’ clan symbol** at the end are allowed.”

- You go scouting from 1 to 789 → find 6 potential ninjas (034 to 534)
- You remove anyone born before 123 (start of our search) → only 5 remain

Those 5? They’re your powerful shinobi.

**💻 Code of the Hidden Java Village (with Chakra-Based Variables)**

---

**🧠 Chakra Complexity Breakdown (Nara-style Analysis)**

| Phase | Chakra Cost |
|-------|-------------|
| Time  | `O(N)` where N = digits in finish |
| Space | `O(N)` for the scroll (DP table) |

---

**🎙️ Naruto-Style Final Words**

> “Just like a shinobi who knows their limits but never backs down…
> These numbers stay within chakra bounds, hold onto their clan's suffix,
> and rise up in the range to shine as **Powerful Integers**.”

**PLEASE UPVOTE 👍🏻**

_Explanation source: [original post](https://leetcode.com/problems/count-the-number-of-powerful-integers/solutions/6634808/)_

```java
import java.util.*;

public class Solution2999_CountTheNumberOfPowerfulIntegers_Approach3 {

    public long numberOfPowerfulInt(long rangeStart, long rangeEnd, int chakraLimit, String clanSymbolSuffix) {
        return countPowerfulShinobi(rangeEnd, chakraLimit, clanSymbolSuffix)
             - countPowerfulShinobi(rangeStart - 1, chakraLimit, clanSymbolSuffix);
    }

    private long countPowerfulShinobi(long chakraCap, int chakraLimit, String clanSymbol) {
        String chakraFlow = Long.toString(chakraCap);  // The full chakra path
        int prefixLength = chakraFlow.length() - clanSymbol.length();

        // If the chakra flow is too short to even hold the clan symbol – mission fails
        if (prefixLength < 0) return 0;

        long[][] rasenganScroll = new long[prefixLength + 1][2]; // [i][tightMode]

        // Base case: chakra prefix is complete; now check if the suffix meets the clan symbol
        rasenganScroll[prefixLength][0] = 1; // Not bound to chakraCap
        rasenganScroll[prefixLength][1] = chakraFlow.substring(prefixLength).compareTo(clanSymbol) >= 0 ? 1 : 0;

        // Iterate backward like a careful strategist
        for (int i = prefixLength - 1; i >= 0; i--) {
            int currentChakra = chakraFlow.charAt(i) - '0';

            // If not tight to chakraCap, any digit from 0 to chakraLimit is okay
            rasenganScroll[i][0] = (chakraLimit + 1) * rasenganScroll[i + 1][0];

            // If we're still under chakraCap, be careful
            if (currentChakra <= chakraLimit) {
                rasenganScroll[i][1] = (long) currentChakra * rasenganScroll[i + 1][0] + rasenganScroll[i + 1][1];
            } else {
                rasenganScroll[i][1] = (long) (chakraLimit + 1) * rasenganScroll[i + 1][0];
            }
        }

        return rasenganScroll[0][1];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2999_CountTheNumberOfPowerfulIntegers_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_2999_count_the_number_of_powerful_integers/java/Solution2999_CountTheNumberOfPowerfulIntegers_Approach1Test.java)
- [`Solution2999_CountTheNumberOfPowerfulIntegers_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_2999_count_the_number_of_powerful_integers/java/Solution2999_CountTheNumberOfPowerfulIntegers_Approach2Test.java)
- [`Solution2999_CountTheNumberOfPowerfulIntegers_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_2999_count_the_number_of_powerful_integers/java/Solution2999_CountTheNumberOfPowerfulIntegers_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
