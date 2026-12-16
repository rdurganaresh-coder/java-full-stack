<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1689 — Partitioning Into Minimum Number Of Deci-Binary Numbers

### *Strings · String, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1689** | 🟡 Medium | String, Greedy | [`Solution1689_PartitioningIntoMinimumNumberOfDeciBinaryNumbers_Approach1.java`](./Solution1689_PartitioningIntoMinimumNumberOfDeciBinaryNumbers_Approach1.java) · [`Solution1689_PartitioningIntoMinimumNumberOfDeciBinaryNumbers_Approach2.java`](./Solution1689_PartitioningIntoMinimumNumberOfDeciBinaryNumbers_Approach2.java) | [Open Problem](https://leetcode.com/problems/partitioning-into-minimum-number-of-deci-binary-numbers/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A decimal number is called **deci-binary** if each of its digits is either `0` or `1` without any leading zeros. For example, `101` and `1100` are **deci-binary** , while `112` and `3001` are not.

Given a string `n` that represents a positive decimal integer, return _the**minimum** number of positive **deci-binary** numbers needed so that they sum up to _`n` _._

**Example 1:**
    
    
    **Input:** n = "32"
    **Output:** 3
    **Explanation:** 10 + 11 + 11 = 32
    

**Example 2:**
    
    
    **Input:** n = "82734"
    **Output:** 8
    

**Example 3:**
    
    
    **Input:** n = "27346209830709182346"
    **Output:** 9
    

**Constraints:**

  * `1 <= n.length <= 10^5`
  * `n` consists of only digits.
  * `n` does not contain any leading zeros and represents a positive integer.

---

## ☕ Java Solutions

### 💡 Approach 1: ⚡ Simpler Than You Think - Greedy Insight That Beats 100% — [`Solution1689_PartitioningIntoMinimumNumberOfDeciBinaryNumbers_Approach1.java`](./Solution1689_PartitioningIntoMinimumNumberOfDeciBinaryNumbers_Approach1.java)

#### 📝 Explanation

**Intuition**

- A deci-binary number contains only digits 0 or 1.
- We are given a decimal number n, and we must split it into the minimum number of deci-binary numbers whose sum equals n.

**Approach**

- Traverse the string.
- Track the maximum digit.
- Return that digit.

**Complexity**

- Time complexity: O(n)

- Space complexity: O(1)

_Explanation source: [original post](https://leetcode.com/problems/partitioning-into-minimum-number-of-deci-binary-numbers/solutions/7616128/)_

```java
import java.util.*;

public class Solution1689_PartitioningIntoMinimumNumberOfDeciBinaryNumbers_Approach1 {
    public int minPartitions(String n) {
        int ans = 0;
        for (int i = 0; i < n.length(); ++i) {
            ans = Math.max(ans, n.charAt(i) - '0');
        }
        return ans;
    }
}
```

### 💡 Approach 2: 💤 You don't understand? You'll understand NOW! 💤 — [`Solution1689_PartitioningIntoMinimumNumberOfDeciBinaryNumbers_Approach2.java`](./Solution1689_PartitioningIntoMinimumNumberOfDeciBinaryNumbers_Approach2.java)

#### 📝 Explanation

> Important: When solving logical problems, especially on LeetCode, it is extremely important to understand every detail of the condition and keep all the necessary information in memory throughout the solution. This is the key to finding the right approach.

---

**<span style="color:#1E90FF">THE ESSENCE OF THE PROBLEM</span>**

We have a positive decimal integer represented as a string `n`. A **deci‑binary** number is a number whose every digit is either `0` or `1` (like `101` or `1100`). We need to find the **minimum number** of positive deci‑binary numbers that add up exactly to `n`.

**Key Insight:**
When you add several deci‑binary numbers, each column (units, tens, hundreds, …) is simply the sum of the digits from each number in that column. Because each digit is at most `1`, the total in a column equals the **count** of deci‑binary numbers that have a `1` in that column.

That means: to get a digit `d` in the final number, you need at least `d` deci‑binary numbers that put a `1` in that column. And this has to happen for **every** column simultaneously.

So the **minimum number** we need is the **largest digit** in `n`. Because we must have at least that many numbers to satisfy that column, and we can always build exactly that many numbers to cover all columns.

---

Think of it like building a tower with stacks of coins. Each deci‑binary number is a row of coins (0 or 1 in each column). The final number’s digit in a column tells you how many coins are stacked there. The tallest stack determines how many rows you need. Once you know that number, you can simply put a `1` in every column that still needs a coin, row by row. It always works.

---

**EXAMPLES OF WORK**

**💠 **Example 1**

Digits: 3 and 2. Maximum digit = 3 → answer = 3.
Explanation: 10 + 11 + 11 = 32.

**💠 **Example 2**

Digits: 8,2,7,3,4 → max = 8 → answer = 8.
Explanation: we can construct eight deci‑binary numbers that sum to 82734 (e.g., by repeatedly adding 1 in each column that still needs it).

**💠 **Example 3**

The largest digit here is 9 → answer = 9.

---

**LINE-BY-LINE EXPLANATION OF THE CODE**

**<span style="color:#1E90FF">STEP 1: SCANNING FOR THE LARGEST DIGIT</span>**

**What's happening here:**
- We loop from `'9'` down to `'0'`.
- For each digit character, we check if it appears anywhere in the string `n` using `indexOf`.
- The **first** digit we find (starting from the largest) is guaranteed to be the **maximum digit** present in `n`.
- Once we find it, we convert it to an integer (`ch - '0'`) and return it immediately.

**Why this works:**
If the largest digit in `n` is, say, `7`, then `'7'` will be found when we reach `ch = '7'`. All larger digits (`'8'`, `'9'`) are not present, so we skip them. The moment we hit `'7'`, `indexOf` returns a valid index, and we return `7`. This is a clever way to find the maximum without explicitly tracking a max variable.

---

---

**🌐 Building a self-contained ecosystem from scratch, and also creating new algorithms/ideas.**

**Currently laying the **foundation**

- Writing the social **network core** in **C/Assembly**
  - my own **transcendent bridge at L2-L7 levels**
  - my own **onion router**, **in-memory db**, **firewall**, **cam_table (virtual)**, **lsm-tree** and etc.
- Writing secure **memset**, **malloc/calloc**, **msgid_cache**.

**...and much more**

**The channel will feature**

- Deep **breakdowns** of topics from **books/articles** etc.
- **Details** of **security/cryptography** implementation
- **Algorithm** explanations (**CLRS** in practice)
- **IEEE/RFC** and standards breakdowns
- Regular progress reports

**🔗 [Telegram (RUS)](https://t.me/dima853_code) | 🔗 [Telegram (ENG)](https://t.me/dima853_eng)**

*Currently also working on my own algorithms: data integrity verification, complex-unpredictable PRG, etc.*

_Explanation source: [original post](https://leetcode.com/problems/partitioning-into-minimum-number-of-deci-binary-numbers/solutions/7616862/)_

```java
import java.util.*;

public class Solution1689_PartitioningIntoMinimumNumberOfDeciBinaryNumbers_Approach2 {
    public int minPartitions(String n) {
        for (char ch = '9'; ch >= '0'; ch--) {
            if (n.indexOf(ch) != -1) {
                return ch - '0';
            }
        }
        return -1;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1689_PartitioningIntoMinimumNumberOfDeciBinaryNumbers_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_1689_partitioning_into_minimum_number_of_deci_binary_numbers/java/Solution1689_PartitioningIntoMinimumNumberOfDeciBinaryNumbers_Approach1Test.java)
- [`Solution1689_PartitioningIntoMinimumNumberOfDeciBinaryNumbers_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_1689_partitioning_into_minimum_number_of_deci_binary_numbers/java/Solution1689_PartitioningIntoMinimumNumberOfDeciBinaryNumbers_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
