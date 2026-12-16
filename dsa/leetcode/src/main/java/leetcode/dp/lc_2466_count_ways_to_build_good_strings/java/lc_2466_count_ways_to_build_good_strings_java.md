<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2466 — Count Ways To Build Good Strings

### *Dynamic Programming · Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2466** | 🟡 Medium | Dynamic Programming | [`Solution2466_CountWaysToBuildGoodStrings_Approach1.java`](./Solution2466_CountWaysToBuildGoodStrings_Approach1.java) · [`Solution2466_CountWaysToBuildGoodStrings_Approach2.java`](./Solution2466_CountWaysToBuildGoodStrings_Approach2.java) · [`Solution2466_CountWaysToBuildGoodStrings_Approach3.java`](./Solution2466_CountWaysToBuildGoodStrings_Approach3.java) | [Open Problem](https://leetcode.com/problems/count-ways-to-build-good-strings/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the integers `zero`, `one`, `low`, and `high`, we can construct a string by starting with an empty string, and then at each step perform either of the following:

  * Append the character `'0'` `zero` times.
  * Append the character `'1'` `one` times.



This can be performed any number of times.

A **good** string is a string constructed by the above process having a **length** between `low` and `high` (**inclusive**).

Return _the number of**different** good strings that can be constructed satisfying these properties._ Since the answer can be large, return it **modulo** `10^9 + 7`.

**Example 1:**
    
    
    **Input:** low = 3, high = 3, zero = 1, one = 1
    **Output:** 8
    **Explanation:** 
    One possible valid good string is "011". 
    It can be constructed as follows: "" -> "0" -> "01" -> "011". 
    All binary strings from "000" to "111" are good strings in this example.
    

**Example 2:**
    
    
    **Input:** low = 2, high = 3, zero = 1, one = 2
    **Output:** 5
    **Explanation:** The good strings are "00", "11", "000", "110", and "011".
    

**Constraints:**

  * `1 <= low <= high <= 10^5`
  * `1 <= zero, one <= low`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2466_CountWaysToBuildGoodStrings_Approach1.java`](./Solution2466_CountWaysToBuildGoodStrings_Approach1.java)

```java
import java.util.*;

public class Solution2466_CountWaysToBuildGoodStrings_Approach1 {
    public int countGoodStrings(int low, int high, int zero, int one) {
        // Use dp[i] to record to number of good strings of length i.
        int[] dp = new int[high + 1];
        dp[0] = 1;
        int mod = 1_000_000_007;
        
        // Iterate over each length `end`.
        for (int end = 1; end <= high; ++end) {
            // check if the current string can be made by append zero `0`s or one `1`s.
            if (end >= zero) {
                dp[end] += dp[end - zero];
            }
            if (end >= one) {
                dp[end] += dp[end - one];
            }
            dp[end] %= mod;
        }
        
        // Add up the number of strings with each valid length [low ~ high].
        int answer = 0;
        for (int i = low; i <= high; ++i) {
            answer += dp[i];
            answer %= mod;
        }
        return answer;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2466_CountWaysToBuildGoodStrings_Approach2.java`](./Solution2466_CountWaysToBuildGoodStrings_Approach2.java)

```java
import java.util.*;

public class Solution2466_CountWaysToBuildGoodStrings_Approach2 {
    // Use dp[i] to record to number of good strings of length i.
    int[] dp;
    int mod = 1_000_000_007;
    
    // Find the number of good strings of length `end`.
    private int dfs(int end, int zero, int one) {
        if (dp[end] != -1)
            return dp[end];
        int count = 0;
        if (end >= one) {
            count += dfs(end - one, zero, one);
        }
        if (end >= zero) {
            count += dfs(end - zero, zero, one);
        }
        dp[end] = count % mod;
        return dp[end];
    }
    
    public int countGoodStrings(int low, int high, int zero, int one) {
        dp = new int[high + 1];
        Arrays.fill(dp, -1);
        dp[0] = 1;
        
        // Add up the number of strings with each valid length [low ~ high].
        int answer = 0;
        for (int end = low; end <= high; ++end) {
            answer += dfs(end, zero, one);
            answer %= mod;
        }
        return answer;
    }
}
```

### 💡 Approach 3: ✅🔥 EASY 100% PROOF🔥||💡CONCISE CODE 🌟 DETAILED EXPLANATION ✅ ||🌟 JAVA ||🧑‍💻 BEGINNER FREINDLY — [`Solution2466_CountWaysToBuildGoodStrings_Approach3.java`](./Solution2466_CountWaysToBuildGoodStrings_Approach3.java)

#### 📝 Explanation

**✅ Proof**

---

---

**📝 Problem Analysis**

---
**This problem involves counting the number of "good strings" that can be constructed using a given process**

1. Starting with an empty string.
2. Appending either '`0`' `zero` times or '`1`' `one` times in each step.
3. The string's length must fall between `low` and `high`.

**Since the constraints are large (`high` up to `10^5`), we need an efficient approach using `Dynamic Programming` (DP).**

---

**💡 Intuition**

---
<!-- Describe your first thoughts on how to solve this problem. -->
**To solve the problem**

-  Use DP to count how many valid strings of a particular length can be formed.
- At each length `i`, check if we can append '`0`' or '`1`' to previously constructed strings.
- Use modular arithmetic (`10^9 +7`) to handle large numbers.

---

**🧠 Approach**

---
<!-- Describe your approach to solving the problem. -->
**1. Dynamic Programming Setup**

- Define `dp[i]` where `dp[i]` represents the number of ways to construct a string of length `i` using the given constraints.
- Initialize `dp[0]` to `1`, as an empty string is considered a valid starting point.
**2. Iterative Calculation**

- Iterate from `1` to `high`.
- For each length `i`, check:
    - If adding `zero` characters is valid `(i >= zero)`, update `dp[i]` by adding the value from `dp[i - zero]`.
    - Similarly, if adding `one` characters is valid `(i >= one)`, update `dp[i]` by adding the value from `dp[i - one]`.
**3. Count Valid Lengths**

- After calculating all possible lengths, sum up the dp values for lengths between `low` and `high` inclusive.
- Use modulo `10⁹ + 7` for all updates to handle large numbers.
**4. Return the Result**

- The final result is the count of good strings, stored in `res`.

---

**🌟 Complexity**

---
**1. Time complexity**

<!-- Add your time complexity here, e.g. $$O(n)$$ -->
- $$O(high)$$
- We iterate from `1` to `high` once.
- Each iteration performs $$O(1)$$ operations.
---
**2. Space complexity**

<!-- Add your space complexity here, e.g. $$O(n)$$ -->
- $$O(high)$$
- The DP array `dp` requires space up to `high + 1`.

---

**🏷️ Conecpt of Tags Used**

---
**1. Dynamic Programming**

- The problem uses a bottom-up dynamic programming approach.
- The `dp` array stores intermediate results, where `dp[i]` represents the number of ways to construct strings of length `i`.
- This avoids redundant calculations, ensuring efficiency.
**2. Modulo Arithmetic**

- Since the result can be very large, `modulo arithmetic` ensures we don't exceed the computational limit.
- By taking results modulo `10⁹ + 7`, we keep the computations manageable and within bounds.
**3. Sliding Window Concept (Implicit)**

- By using the `zero` and `one` constraints, the algorithm slides over valid lengths and updates the `dp` values accordingly.
- This ensures only valid strings contribute to the final count.
**4. Range Validation**

- The range `[low, high]` is critical to ensure that only strings with valid lengths are counted as `"good strings"`.
- The `res` variable accumulates counts from `dp[low]` to `dp[high]`.

---

**📒 Code**

---

---

_Explanation source: [original post](https://leetcode.com/problems/count-ways-to-build-good-strings/solutions/6203069/)_

```java
import java.util.*;

public class Solution2466_CountWaysToBuildGoodStrings_Approach3 {
    private int mod = (int) 1e9 + 7;

    public int countGoodStrings(int low, int high, int zero, int one) {
        if (zero > one) 
            return countGoodStrings(low, high, one, zero);

        int dp[] = new int[high + 1], res = 0;
        dp[0] = 1;

        for (int i = 1; i <= high; i++) {
            if (i >= zero)
                dp[i] = (dp[i] + dp[i - zero]) % mod;
            if (i >= one)
                dp[i] = (dp[i] + dp[i - one]) % mod;
            if (i >= low)
                res = (res + dp[i]) % mod;
        }

        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2466_CountWaysToBuildGoodStrings_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_2466_count_ways_to_build_good_strings/java/Solution2466_CountWaysToBuildGoodStrings_Approach1Test.java)
- [`Solution2466_CountWaysToBuildGoodStrings_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_2466_count_ways_to_build_good_strings/java/Solution2466_CountWaysToBuildGoodStrings_Approach2Test.java)
- [`Solution2466_CountWaysToBuildGoodStrings_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_2466_count_ways_to_build_good_strings/java/Solution2466_CountWaysToBuildGoodStrings_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
