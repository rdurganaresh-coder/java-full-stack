<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1071 — Greatest Common Divisor of Strings

### *Bit Manipulation & Math · Math, String, Euclidean Algorithm, Greatest Common Divisor*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1071** | 🟢 Easy | Math, String, Euclidean Algorithm, Greatest Common Divisor | [`Solution1071_GreatestCommonDivisorOfStrings_Approach1.java`](./Solution1071_GreatestCommonDivisorOfStrings_Approach1.java) · [`Solution1071_GreatestCommonDivisorOfStrings_Approach2.java`](./Solution1071_GreatestCommonDivisorOfStrings_Approach2.java) · [`Solution1071_GreatestCommonDivisorOfStrings_Approach3.java`](./Solution1071_GreatestCommonDivisorOfStrings_Approach3.java) | [Open Problem](https://leetcode.com/problems/greatest-common-divisor-of-strings/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

For two strings `s` and `t`, we say "`t` divides `s`" if and only if `s = t + t + t + ... + t + t` (i.e., `t` is concatenated with itself one or more times).

Given two strings `str1` and `str2`, return _the largest string_`x` _such that_`x` _divides both_`str1` _and_`str2`.

**Example 1:**

**Input:** str1 = "ABCABC", str2 = "ABC"

**Output:** "ABC"

**Example 2:**

**Input:** str1 = "ABABAB", str2 = "ABAB"

**Output:** "AB"

**Example 3:**

**Input:** str1 = "LEET", str2 = "CODE"

**Output:** ""

**Example 4:**

**Input:** str1 = "AAAAAB", str2 = "AAA"

**Output:** ""​​​​​​​

**Constraints:**

  * `1 <= str1.length, str2.length <= 1000`
  * `str1` and `str2` consist of English uppercase letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1071_GreatestCommonDivisorOfStrings_Approach1.java`](./Solution1071_GreatestCommonDivisorOfStrings_Approach1.java)

```java
import java.util.*;

public class Solution1071_GreatestCommonDivisorOfStrings_Approach1 {
    public boolean valid(String str1, String str2, int k) {
        int len1 = str1.length(), len2 = str2.length();
        if (len1 % k > 0 || len2 % k > 0) {
            return false;
        } else {
            String base = str1.substring(0, k);
            return str1.replace(base, "").isEmpty() && str2.replace(base, "").isEmpty();
        }
    }
    
    
    public String gcdOfStrings(String str1, String str2) {
        int len1 = str1.length(), len2 = str2.length();
        for (int i = Math.min(len1, len2); i >= 1; --i) {
            if (valid(str1, str2, i)) {
                return str1.substring(0, i);
            }
        }
        return "";
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1071_GreatestCommonDivisorOfStrings_Approach2.java`](./Solution1071_GreatestCommonDivisorOfStrings_Approach2.java)

```java
import java.util.*;

public class Solution1071_GreatestCommonDivisorOfStrings_Approach2 {
    public int gcd(int x, int y) {
        if (y == 0) {
            return x;
        } else {
            return gcd(y, x % y);
        }    
    }
    
    public String gcdOfStrings(String str1, String str2) {
        // Check if they have non-zero GCD string.
        if (!(str1 + str2).equals(str2 + str1)) {
            return "";
        }
        
        // Get the GCD of the two lengths.
        int gcdLength = gcd(str1.length(), str2.length());
        return str1.substring(0, gcdLength);
    }
}
```

### 💡 Approach 3: 【Video】Euclid's algorithm Solution + Bonus Solution without Euclid's algorithm — [`Solution1071_GreatestCommonDivisorOfStrings_Approach3.java`](./Solution1071_GreatestCommonDivisorOfStrings_Approach3.java)

#### 📝 Explanation

**Intuition**

Using greatest common divisor.

---

**Solution Video Link**

**[⭐️ Greatest Common Divisor of Strings video is available from here](https://youtu.be/2ScpGrDNOZ8)**

Thank you for your support!

---

**Approach**

The problem requires finding the longest string `X` that satisfies the following conditions for the given strings `str1` and `str2`:

1. `X` can be repeated to construct `str1`.
2. `X` can be repeated to construct `str2`.

This means `str1` and `str2` must have the same structure of characters.

- **Valid example:**

- **Invalid example:**

**How do we check if the character structures are the same?**

It's simple. Just create `str1 + str2` and `str2 + str1`.

If we have a valid case, we can create the same strings, if not, we can't find `X`, so

Let's continue with the valid example above.

When multiple strings are given, determining whether they share a common repeating pattern requires identifying the length of the repeating pattern for each string.

For example,

In this case, the length of the common repeating pattern `X` must divide both `len(str1)` and `len(str2)`.

Furthermore, since we need to return the largest string, **we must return the string with the maximum length that divides both strings, which corresponds to the greatest common divisor (GCD) of their lengths.**

---

⭐️ Points

1. We have to divide both lengths of the two strings with `X`.
2. We have to return the largest string `X`

We notice that we should use GCD.

---

The most efficient and widely used method for finding the greatest common divisor is probably `Euclid's algorithm`. Explaining Euclid's algorithm would make the post longer, so let me skip it.

I put wikipedia for Euclid's algorithm.
https://en.wikipedia.org/wiki/Greatest_common_divisor

You can see Euclid's algorithm in the solution code below(gcd function).

---

**Complexity**

This is about Python. Other might be different.

- Time complexity: $$O(m + n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(m + n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Bonus**

**If we solve this problem without using Euclid's algorithm,** we can approach it as follows:

We pass the lengths of the two strings and use the smaller length as the upper limit for iteration.

In the loop, we start from the minimum length and decrement towards `0`. If we find a value where `len1 % i == 0 and len2 % i == 0`, that value is the greatest common divisor.

- Time complexity: $$O(m + n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(m + n)$$

---

**Next Question**

**[⭐️ 1768. Merge Strings Alternately video is available from here](https://youtu.be/itdnQKDGWIQ)**

_Explanation source: [original post](https://leetcode.com/problems/greatest-common-divisor-of-strings/solutions/6146832/)_

```java
import java.util.*;

public class Solution1071_GreatestCommonDivisorOfStrings_Approach3 {
    public String gcdOfStrings(String str1, String str2) {
        if (!(str1 + str2).equals(str2 + str1)) {
            return "";
        }

        int lenGCD = gcd(str1.length(), str2.length());
        return str1.substring(0, lenGCD);        
    }

    private int gcd(int len1, int len2) {
        while (len2 != 0) {
            int temp = len1 % len2;
            len1 = len2;
            len2 = temp;
        }
        return len1;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1071_GreatestCommonDivisorOfStrings_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1071_greatest_common_divisor_of_strings/java/Solution1071_GreatestCommonDivisorOfStrings_Approach1Test.java)
- [`Solution1071_GreatestCommonDivisorOfStrings_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1071_greatest_common_divisor_of_strings/java/Solution1071_GreatestCommonDivisorOfStrings_Approach2Test.java)
- [`Solution1071_GreatestCommonDivisorOfStrings_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1071_greatest_common_divisor_of_strings/java/Solution1071_GreatestCommonDivisorOfStrings_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
