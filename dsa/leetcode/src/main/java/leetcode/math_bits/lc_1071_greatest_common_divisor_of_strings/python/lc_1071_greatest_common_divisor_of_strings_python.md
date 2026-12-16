[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #1071 — Greatest Common Divisor of Strings (Python)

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

## 🐍 Python Solutions

**Python tests:** [`Solution1071_GreatestCommonDivisorOfStrings_Approach1_test.py`](../../../../../../test/python/math_bits/lc_1071_greatest_common_divisor_of_strings/Solution1071_GreatestCommonDivisorOfStrings_Approach1_test.py) · [`Solution1071_GreatestCommonDivisorOfStrings_Approach2_test.py`](../../../../../../test/python/math_bits/lc_1071_greatest_common_divisor_of_strings/Solution1071_GreatestCommonDivisorOfStrings_Approach2_test.py) · [`Solution1071_GreatestCommonDivisorOfStrings_Approach3_test.py`](../../../../../../test/python/math_bits/lc_1071_greatest_common_divisor_of_strings/Solution1071_GreatestCommonDivisorOfStrings_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1071_GreatestCommonDivisorOfStrings_Approach1.py`](./Solution1071_GreatestCommonDivisorOfStrings_Approach1.py)

```python
class Solution1071_GreatestCommonDivisorOfStrings_Approach1:
    def gcdOfStrings(self, str1: str, str2: str) -> str:
        len1, len2 = len(str1), len(str2)

        def valid(k):
            if len1 % k or len2 % k: 
                return False
            n1, n2 = len1 // k, len2 // k
            base = str1[:k]
            return str1 == n1 * base and str2 == n2 * base 

        for i in range(min(len1, len2), 0, -1):
            if valid(i):
                return str1[:i]
        return ""
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1071_GreatestCommonDivisorOfStrings_Approach2.py`](./Solution1071_GreatestCommonDivisorOfStrings_Approach2.py)

```python
class Solution1071_GreatestCommonDivisorOfStrings_Approach2:
    def gcdOfStrings(self, str1: str, str2: str) -> str:
        # Check if they have non-zero GCD string.
        if str1 + str2 != str2 + str1:
            return ""

        # Get the GCD of the two lengths.
        max_length = gcd(len(str1), len(str2))
        return str1[:max_length]
```

### 🐍 Python 3: 【Video】Euclid's algorithm Solution + Bonus Solution without Euclid's algorithm — [`Solution1071_GreatestCommonDivisorOfStrings_Approach3.py`](./Solution1071_GreatestCommonDivisorOfStrings_Approach3.py)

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

```python
class Solution1071_GreatestCommonDivisorOfStrings_Approach3:
    def gcdOfStrings(self, str1: str, str2: str) -> str:

        if str1 + str2 != str2 + str1:
            return ""

        def gcd(len1, len2):
            while len2:
                len1, len2 = len2, len1 % len2
            return len1

        return str1[:gcd(len(str1), len(str2))]
```
