<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #2396 — Strictly Palindromic Number

### *Sliding Window & Two Pointers · Math, Two Pointers, Brainteaser*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2396** | 🟡 Medium | Math, Two Pointers, Brainteaser | [`Solution2396_StrictlyPalindromicNumber_Approach1.java`](./Solution2396_StrictlyPalindromicNumber_Approach1.java) · [`Solution2396_StrictlyPalindromicNumber_Approach2.java`](./Solution2396_StrictlyPalindromicNumber_Approach2.java) · [`Solution2396_StrictlyPalindromicNumber_Approach3.java`](./Solution2396_StrictlyPalindromicNumber_Approach3.java) | [Open Problem](https://leetcode.com/problems/strictly-palindromic-number/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

An integer `n` is **strictly palindromic** if, for **every** base `b` between `2` and `n - 2` (**inclusive**), the string representation of the integer `n` in base `b` is **palindromic**.

Given an integer `n`, return `true` _if_`n` _is**strictly palindromic** and _`false` _otherwise_.

A string is **palindromic** if it reads the same forward and backward.

**Example 1:**
    
    
    **Input:** n = 9
    **Output:** false
    **Explanation:** In base 2: 9 = 1001 (base 2), which is palindromic.
    In base 3: 9 = 100 (base 3), which is not palindromic.
    Therefore, 9 is not strictly palindromic so we return false.
    Note that in bases 4, 5, 6, and 7, n = 9 is also not palindromic.
    

**Example 2:**
    
    
    **Input:** n = 4
    **Output:** false
    **Explanation:** We only consider base 2: 4 = 100 (base 2), which is not palindromic.
    Therefore, we return false.
    
    

**Constraints:**

  * `4 <= n <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: ✨ Clean & Simple | 💡 Easy Explanation | 📝 One Liner | 🚀 Beats 100% | 👶 Beginner Friendly — [`Solution2396_StrictlyPalindromicNumber_Approach1.java`](./Solution2396_StrictlyPalindromicNumber_Approach1.java)

#### 📝 Explanation

**Intuition**

This problem asks us to determine if a number n is palindromic when represented in every base from 2 to n-2. A strictly palindromic number must read the same forwards and backwards in all these base representations. We need to convert n to each base and check if the resulting string is a palindrome.

**Approach**

We'll use base conversion with palindrome validation:
1. **Base iteration**: Check every base from 2 to n-2 (as required by definition)
2. **Base conversion**: For each base, convert n using repeated division and modulo operations
3. **String construction**: Build the base representation by prepending remainders
4. **Palindrome check**: Compare the string with its reverse using slicing
5. **Early termination**: Return false immediately if any base representation is not palindromic
6. **Complete validation**: Return true only if all bases produce palindromes

This approach systematically validates the palindrome property across all required bases.

**Complexity**

- Time complexity: $$O(n \times \log n)$$
  We check O(n) bases, and each base conversion takes O(log n) time for digit extraction.

- Space complexity: $$O(\log n)$$
  We store the string representation of n in each base, which has at most log n digits.

**Code (My Approach)**

**Code (One-Liner)**

The problem asks if a number `n` is strictly palindromic in **every** base from 2 to `n-2`. However, it is mathematically proven that **no number greater than or equal to 4** can satisfy this condition because in base `n-2`, the representation of `n` is always "12", which is not a palindrome. Thus, the solution simply returns `False` for all `n >= 4`.

_Explanation source: [original post](https://leetcode.com/problems/strictly-palindromic-number/solutions/7170965/)_

```java
import java.util.*;

public class Solution2396_StrictlyPalindromicNumber_Approach1 {
    public boolean isStrictlyPalindromic(int n) {
        for (int i = 2; i <= n - 2; i++) {
            int temp = n;
            String digits = "";
            while (temp > 0) {
                int rem = temp % i;
                digits = rem + digits;
                temp /= i;
            }
            String rev = new StringBuilder(digits).reverse().toString();
            if (!digits.equals(rev)) return false;
        }
        return true;
    }
}
```

### 💡 Approach 2: Just return false??? Beats 100% — [`Solution2396_StrictlyPalindromicNumber_Approach2.java`](./Solution2396_StrictlyPalindromicNumber_Approach2.java)

```java
import java.util.*;

public class Solution2396_StrictlyPalindromicNumber_Approach2 {
    public boolean isStrictlyPalindromic(int n) {
        return false;
    }
}
```

### 💡 Approach 3: 🚀 Actual Solution || Not just a return false 🔥🔥 — [`Solution2396_StrictlyPalindromicNumber_Approach3.java`](./Solution2396_StrictlyPalindromicNumber_Approach3.java)

#### 📝 Explanation

**Intuition**

A number is strictly palindromic if its representation is a palindrome in every base from 2 to n - 2.

Instead of jumping straight to the mathematical shortcut, we can directly simulate the process:

1. Convert `n` into every base from base 2 up to `n - 2`.
2. Check whether the resulting string representation reads the same forwards and backwards.
3. If even one base yields a non-palindrome, return `false`. Otherwise, return `true`.

To convert a decimal number to an arbitrary base, we repeatedly take the remainder and divide by the base:

* `n % base` gives the least significant digit.
* `n /= base` strips that digit away.

Since digits are generated from right to left, we reverse the final string. For instance, converting 9 to base 3:

* 9 % 3 = 0, 9 / 3 = 3
* 3 % 3 = 0, 3 / 3 = 1
* 1 % 3 = 1, 1 / 3 = 0

This generates the digits `001`, which reverses to `100`. Since `100` is not a palindrome, 9 fails for base 3.

**Approach**

**1. Base Conversion (`convertToBase`)**

* Extract digits using modulo (`n % base`) and map them using a character set.
* Divide `n` by the base iteratively until `n` becomes `0`.
* Reverse the accumulated string/array since digits are collected in reverse order.

**2. Palindrome Check (`palindrome`)**

* Initialize two pointers: `l` at the start (`0`) and `h` at the end (`length - 1`).
* Compare characters at both pointers while moving inward (`l++`, `h--`).
* If any mismatch occurs, return `false`.

**3. Main Logic (`isStrictlyPalindromic`)**

* Loop through every base from `2` to `n - 2`.
* Convert `n` to the current base and check for palindromicity.
* Return `false` on the first failure.

**Complexity**

* **Time Complexity:** $\mathcal{O}(n \log n)$ in the worst case, as we iterate through $\mathcal{O}(n)$ bases, and each base conversion/palindrome check takes $\mathcal{O}(\log n)$ time.
* **Space Complexity:** $\mathcal{O}(\log n)$ auxiliary space to store the string representation of `n` for each base.

**The Catch**

While the simulation approach works correctly and handles the logic step-by-step, LeetCode 2396 has a hidden mathematical quirk: **no integer `n >= 4` can ever be strictly palindromic.**

Why? Look at the highest base checked: `n - 2`.
Any number `n` can be expressed in base `n - 2` as:
`n = 1 * (n - 2) + 2`
This always results in the string representation **`"12"`**.

Since `"12"` is never a palindrome, every single number `n >= 4` fails the check at base `n - 2`. Therefore, an optimal $\mathcal{O}(1)$ solution simply returns `false` straight away:

**If useful, please upvote!**

_Explanation source: [original post](https://leetcode.com/problems/strictly-palindromic-number/solutions/8448073/)_

```java
import java.util.*;

public class Solution2396_StrictlyPalindromicNumber_Approach3 {
    public String convertToBase(int n, int base) {
        String s = "0123456789";
        StringBuilder result = new StringBuilder();
        while (n > 0) {
            int rem = n % base;
            result.append(s.charAt(rem));
            n /= base;
        }
        return result.reverse().toString();
    }
    
    public boolean palindrome(String s) {
        int l = 0;
        int h = s.length() - 1;
        while (l <= h) {
            if (s.charAt(l) != s.charAt(h)) {
                return false;
            }
            l++;
            h--;
        }
        return true;
    }
    
    public boolean isStrictlyPalindromic(int n) {
        for (int base = 2; base <= n - 2; base++) {
            String result = convertToBase(n, base);
            if (!palindrome(result)) return false;
        }
        return true;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2396_StrictlyPalindromicNumber_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_2396_strictly_palindromic_number/java/Solution2396_StrictlyPalindromicNumber_Approach1Test.java)
- [`Solution2396_StrictlyPalindromicNumber_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_2396_strictly_palindromic_number/java/Solution2396_StrictlyPalindromicNumber_Approach2Test.java)
- [`Solution2396_StrictlyPalindromicNumber_Approach3Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_2396_strictly_palindromic_number/java/Solution2396_StrictlyPalindromicNumber_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
