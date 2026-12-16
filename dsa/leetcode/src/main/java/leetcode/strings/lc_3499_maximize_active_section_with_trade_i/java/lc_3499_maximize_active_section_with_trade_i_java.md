<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #3499 — Maximize Active Section with Trade I

### *Strings · String, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3499** | 🟡 Medium | String, Enumeration | [`Solution3499_MaximizeActiveSectionWithTradeI_Approach1.java`](./Solution3499_MaximizeActiveSectionWithTradeI_Approach1.java) · [`Solution3499_MaximizeActiveSectionWithTradeI_Approach2.java`](./Solution3499_MaximizeActiveSectionWithTradeI_Approach2.java) · [`Solution3499_MaximizeActiveSectionWithTradeI_Approach3.java`](./Solution3499_MaximizeActiveSectionWithTradeI_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximize-active-section-with-trade-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a binary string `s` of length `n`, where:

  * `'1'` represents an **active** section.
  * `'0'` represents an **inactive** section.



You can perform **at most one trade** to maximize the number of active sections in `s`. In a trade, you:

  * Convert a contiguous block of `'1'`s that is surrounded by `'0'`s to all `'0'`s.
  * Afterward, convert a contiguous block of `'0'`s that is surrounded by `'1'`s to all `'1'`s.



Return the **maximum** number of active sections in `s` after making the optimal trade.

**Note:** Treat `s` as if it is **augmented** with a `'1'` at both ends, forming `t = '1' + s + '1'`. The augmented `'1'`s **do not** contribute to the final count.

**Example 1:**

**Input:** s = "01"

**Output:** 1

**Explanation:**

Because there is no block of `'1'`s surrounded by `'0'`s, no valid trade is possible. The maximum number of active sections is 1.

**Example 2:**

**Input:** s = "0100"

**Output:** 4

**Explanation:**

  * String `"0100"` → Augmented to `"101001"`.
  * Choose `"0100"`, convert `"10 _**1**_ 001"` → `"1 _**0000**_ 1"` → `"1 _**1111**_ 1"`.
  * The final string without augmentation is `"1111"`. The maximum number of active sections is 4.



**Example 3:**

**Input:** s = "1000100"

**Output:** 7

**Explanation:**

  * String `"1000100"` → Augmented to `"110001001"`.
  * Choose `"000100"`, convert `"11000 _**1**_ 001"` → `"11 _**000000**_ 1"` → `"11 _**111111**_ 1"`.
  * The final string without augmentation is `"1111111"`. The maximum number of active sections is 7.



**Example 4:**

**Input:** s = "01010"

**Output:** 4

**Explanation:**

  * String `"01010"` → Augmented to `"1010101"`.
  * Choose `"010"`, convert `"10 _**1**_ 0101"` → `"1 _**000**_ 101"` → `"1 _**111**_ 101"`.
  * The final string without augmentation is `"11110"`. The maximum number of active sections is 4.



**Constraints:**

  * `1 <= n == s.length <= 10^5`
  * `s[i]` is either `'0'` or `'1'`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3499_MaximizeActiveSectionWithTradeI_Approach1.java`](./Solution3499_MaximizeActiveSectionWithTradeI_Approach1.java)

```java
import java.util.*;

public class Solution3499_MaximizeActiveSectionWithTradeI_Approach1 {

    public int maxActiveSectionsAfterTrade(String s) {
        int n = s.length();
        int cnt1 = 0;
        for (char c : s.toCharArray()) {
            if (c == '1') cnt1++;
        }

        List<Integer> zeroBlocks = new ArrayList<>();
        int i = 0;
        while (i < n) {
            int start = i;
            while (i < n && s.charAt(i) == s.charAt(start)) {
                i++;
            }
            if (s.charAt(start) == '0') {
                zeroBlocks.add(i - start);
            }
        }

        int m = zeroBlocks.size();
        if (m < 2) {
            return cnt1;
        }
        int bestGain = 0; // Optimal Increment
        for (int j = 0; j < m - 1; j++) {
            bestGain = Math.max(
                bestGain,
                zeroBlocks.get(j) + zeroBlocks.get(j + 1)
            );
        }

        return cnt1 + bestGain;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution3499_MaximizeActiveSectionWithTradeI_Approach2.java`](./Solution3499_MaximizeActiveSectionWithTradeI_Approach2.java)

```java
import java.util.*;

public class Solution3499_MaximizeActiveSectionWithTradeI_Approach2 {

    public int maxActiveSectionsAfterTrade(String s) {
        int n = s.length();
        int cnt1 = 0;
        for (char c : s.toCharArray()) {
            if (c == '1') cnt1++;
        }

        int i = 0;
        int bestGain = 0;
        int prev = Integer.MIN_VALUE;
        int cur = 0;

        while (i < n) {
            int start = i;
            while (i < n && s.charAt(i) == s.charAt(start)) {
                i++;
            }
            if (s.charAt(start) == '0') {
                cur = i - start;
                if (prev != Integer.MIN_VALUE) {
                    bestGain = Math.max(bestGain, prev + cur);
                }
                prev = cur;
            }
        }

        return cnt1 + bestGain;
    }
}
```

### 💡 Approach 3: Sliding Three-Block Window | video solution available — [`Solution3499_MaximizeActiveSectionWithTradeI_Approach3.java`](./Solution3499_MaximizeActiveSectionWithTradeI_Approach3.java)

#### 📝 Explanation

**Intuition**

**steps**

1. in a trade we have to convert 1's surrounded by 0's to 0's.

2.

- so if we have L left 0's, M middle 1's and R right 0's. then the gain = left zeroes + right zeroes
3. So we take every possible block having 000...111...000
- Check what is the gain, gain = left zeroes + right zeroes
- Find the maximum gain among all the blocks
4. Final answer = no of 1’s initially + max gain

5. overall approach
- skip initial 1's
- then take left zeroes, middle 1's and right zeroes
- find gain and move to next block
- get the max gain out of all blocks
- final answer = initial 1's + max gain

_Explanation source: [original post](https://leetcode.com/problems/maximize-active-section-with-trade-i/solutions/8410254/)_

```java
import java.util.*;

public class Solution3499_MaximizeActiveSectionWithTradeI_Approach3 {
    public int maxActiveSectionsAfterTrade(String s) {
        int ones = 0;
        for (char c : s.toCharArray())
            if (c == '1')
                ones++;

        s = "1" + s + "1";

        int n = s.length();
        int i = 0;

        int ans = ones;

        // Skip first 1's
        while (i < n && s.charAt(i) == '1')
            i++;

        // Read first 0-block
        int c10 = 0;
        while (i < n && s.charAt(i) == '0') {
            c10++;
            i++;
        }

        while (i < n) {

            // Read middle 1-block
            int c11 = 0;
            while (i < n && s.charAt(i) == '1') {
                c11++;
                i++;
            }

            if (c11 == 0)
                break;

            // Read right 0-block
            int c20 = 0;
            while (i < n && s.charAt(i) == '0') {
                c20++;
                i++;
            }

            if (c20 == 0)
                break;

            ans = Math.max(ans, ones + c10 + c20);

            // Slide the window
            c10 = c20;
        }

        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3499_MaximizeActiveSectionWithTradeI_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_3499_maximize_active_section_with_trade_i/java/Solution3499_MaximizeActiveSectionWithTradeI_Approach1Test.java)
- [`Solution3499_MaximizeActiveSectionWithTradeI_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_3499_maximize_active_section_with_trade_i/java/Solution3499_MaximizeActiveSectionWithTradeI_Approach2Test.java)
- [`Solution3499_MaximizeActiveSectionWithTradeI_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_3499_maximize_active_section_with_trade_i/java/Solution3499_MaximizeActiveSectionWithTradeI_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
