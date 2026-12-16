<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2566 — Maximum Difference by Remapping a Digit

### *Bit Manipulation & Math · Math, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2566** | 🟢 Easy | Math, Greedy | [`Solution2566_MaximumDifferenceByRemappingADigit_Approach1.java`](./Solution2566_MaximumDifferenceByRemappingADigit_Approach1.java) · [`Solution2566_MaximumDifferenceByRemappingADigit_Approach2.java`](./Solution2566_MaximumDifferenceByRemappingADigit_Approach2.java) · [`Solution2566_MaximumDifferenceByRemappingADigit_Approach3.java`](./Solution2566_MaximumDifferenceByRemappingADigit_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-difference-by-remapping-a-digit/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer `num`. You know that Bob will sneakily **remap** one of the `10` possible digits (`0` to `9`) to another digit.

Return _the difference between the maximum and minimum values Bob can make by remapping**exactly** **one** digit in _`num`.

**Notes:**

  * When Bob remaps a digit d1 to another digit d2, Bob replaces all occurrences of `d1` in `num` with `d2`.
  * Bob can remap a digit to itself, in which case `num` does not change.
  * Bob can remap different digits for obtaining minimum and maximum values respectively.
  * The resulting number after remapping can contain leading zeroes.



**Example 1:**
    
    
    **Input:** num = 11891
    **Output:** 99009
    **Explanation:** 
    To achieve the maximum value, Bob can remap the digit 1 to the digit 9 to yield 99899.
    To achieve the minimum value, Bob can remap the digit 1 to the digit 0, yielding 890.
    The difference between these two numbers is 99009.
    

**Example 2:**
    
    
    **Input:** num = 90
    **Output:** 99
    **Explanation:**
    The maximum value that can be returned by the function is 99 (if 0 is replaced by 9) and the minimum value that can be returned by the function is 0 (if 9 is replaced by 0).
    Thus, we return 99.

**Constraints:**

  * `1 <= num <= 10^8`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2566_MaximumDifferenceByRemappingADigit_Approach1.java`](./Solution2566_MaximumDifferenceByRemappingADigit_Approach1.java)

```java
import java.util.*;

public class Solution2566_MaximumDifferenceByRemappingADigit_Approach1 {

    public int minMaxDifference(int num) {
        String s = Integer.toString(num);
        String t = s;
        int pos = 0;
        while (pos < s.length() && s.charAt(pos) == '9') {
            pos++;
        }
        if (pos < s.length()) {
            s = s.replace(s.charAt(pos), '9');
        }
        t = t.replace(t.charAt(0), '0');
        return Integer.parseInt(s) - Integer.parseInt(t);
    }
}
```

### 💡 Approach 2: CPP / JAVA / PYTHON ||🫅GREEDY ||👍100% beats ||😊easy to understand  — [`Solution2566_MaximumDifferenceByRemappingADigit_Approach2.java`](./Solution2566_MaximumDifferenceByRemappingADigit_Approach2.java)

#### 📝 Explanation

**🫅FOR CPP🫅**

**Intuition**

We are given a number and we want to maximize and minimize it by replacing digits (one digit at a time for each). We aim to:
- Replace one digit to get the **maximum** value.
- Replace one digit to get the **minimum** value.
Then return the difference between them.

---
**Approach**

1. Convert the number to a string to easily manipulate digits.
2. To get the **maximum number**:
   - Find the first digit not equal to '9'.
   - Replace **all occurrences** of that digit with '9'.
3. To get the **minimum number**:
   - Replace **all occurrences** of the **first digit** with '0' (to minimize).
4. Convert both modified strings back to integers and return their difference.

---
**Complexity**

- **Time complexity:** $$O(n)$$ where $$n$$ is the number of digits in the number (at most 10 for int).
- **Space complexity:** $$O(n)$$ for storing the string and modified results.

---
**Code (C++)**

---
**🫅FOR JAVA🫅**

**Intuition**

We want to transform a given integer into two different values:
- One with the **maximum** value achievable by replacing a digit with '9'.
- One with the **minimum** value by replacing a digit with '0'.

Then, return the **difference** between the two values.

---
**Approach**

1. Convert the number into a string so individual digits can be manipulated.
2. **For the maximum number**:
   - Find the **first digit** that is not '9'.
   - Replace **all occurrences** of this digit with '9'.
3. **For the minimum number**:
   - Replace all occurrences of the **first digit** with '0'.
4. Convert both strings back to integers and subtract to find the difference.

---
**Complexity**

- **Time complexity:** $$O(n)$$ where $$n$$ is the number of digits (at most 10 for a 32-bit integer).
- **Space complexity:** $$O(n)$$ to store modified digit strings.

---
**Code (Java)**

---
**🫅FOR PYTHON🫅**

**Intuition**

We want to create two versions of the input number:
- The **maximum** value by replacing one digit with `'9'`
- The **minimum** value by replacing one digit with `'0'`

Then, calculate the difference between them.

---
**Approach**

1. Convert the number to a string.
2. **Maximum Transformation**:
   - Find the first digit (from left) that is not `'9'`
   - Replace all its occurrences with `'9'`
3. **Minimum Transformation**:
   - Replace all occurrences of the first digit (leftmost) with `'0'`
4. Convert both strings to integers and subtract to get the result.

---
**Complexity**

- **Time complexity:** $$O(n)$$ where $$n$$ is the number of digits in the number.
- **Space complexity:** $$O(n)$$ for storing intermediate strings.

---
**Code (Python)**

_Explanation source: [original post](https://leetcode.com/problems/maximum-difference-by-remapping-a-digit/solutions/6841029/)_

```java
import java.util.*;

public class Solution2566_MaximumDifferenceByRemappingADigit_Approach2 {
    public int minMaxDifference(int num) {
        String str = Integer.toString(num);
        char[] maxChars = str.toCharArray();
        char[] minChars = str.toCharArray();

        // Step 1: Find first non-9 digit for max replacement
        char replaceForMax = ' ';
        for (char c : maxChars) {
            if (c != '9') {
                replaceForMax = c;
                break;
            }
        }

        // Step 2: Replace that digit with 9 for max
        for (int i = 0; i < maxChars.length; i++) {
            if (maxChars[i] == replaceForMax) {
                maxChars[i] = '9';
            }
        }

        // Step 3: Replace first digit for min with 0
        char replaceForMin = minChars[0];
        for (int i = 0; i < minChars.length; i++) {
            if (minChars[i] == replaceForMin) {
                minChars[i] = '0';
            }
        }

        // Step 4: Convert and calculate result
        int maxVal = Integer.parseInt(new String(maxChars));
        int minVal = Integer.parseInt(new String(minChars));

        return maxVal - minVal;
    }
}
```

### 💡 Approach 3: REGEXP | Elegant Solution || Beats all 100% — [`Solution2566_MaximumDifferenceByRemappingADigit_Approach3.java`](./Solution2566_MaximumDifferenceByRemappingADigit_Approach3.java)

#### 📝 Explanation

so we want to simulate replacing **one digit** in `num` with another digit (as per the problem constraints) to compute the **maximum** and **minimum** values obtainable.

$\textbf{Regular Expression Implementation:}$

first, we convert `num` into string `s` to utilize Regular Expressions:

---

$\textbf{Explanation of Regular Expression Logic:}$

**1. `s.search(/[0-8]/)`**

- This searches the string `s` for the **first digit that is not '9'**.
- Regex pattern `[0-8]` matches any one character between `'0'` and `'8'`.
- `search()` returns the index of the **first match**, or `-1` if not found.

**2. `s.search(/[1-9]/)`**

- This searches for the **first digit that is not '0'**.
- Pattern `[1-9]` matches any non-zero digit.
- Used to identify a digit to remap to `'0'`.

---

$\textbf{How do we match?}$

- `firstNon9` captures the **first digit candidate** to replace with `'9'` (maximize).
- `firstNon0` captures the **first digit candidate** to replace with `'0'` (minimize).

These are extracted with:

**3. `s.replace()`**

 - replaces all occurrences of the character stored in `firstNon0` or `firstNon9` with `0` or `9`, respectively in the string `s`.

---

$$\textbf{Time complexity}: \mathcal{O}(\text{digit})$$

$$\textbf{Space complexity}:\mathcal{O}(\text{digit})$$

---

>Leetcode doesn't support regex import natively in other language

_Explanation source: [original post](https://leetcode.com/problems/maximum-difference-by-remapping-a-digit/solutions/6840944/)_

```java
import java.util.*;

public class Solution2566_MaximumDifferenceByRemappingADigit_Approach3 {
    public int minMaxDifference(int num) {
        String s = Integer.toString(num);
        char firstNon9 = 0;
        char firstNon0 = 0;

        for (char c : s.toCharArray()) {
            if (firstNon9 == 0 && c >= '0' && c <= '8') firstNon9 = c;
            if (firstNon0 == 0 && c >= '1' && c <= '9') firstNon0 = c;
        }

        String maxStr = (firstNon9 != 0) ? s.replace(firstNon9, '9') : s;
        String minStr = (firstNon0 != 0) ? s.replace(firstNon0, '0') : s;

        return Integer.parseInt(maxStr) - Integer.parseInt(minStr);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2566_MaximumDifferenceByRemappingADigit_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2566_maximum_difference_by_remapping_a_digit/java/Solution2566_MaximumDifferenceByRemappingADigit_Approach1Test.java)
- [`Solution2566_MaximumDifferenceByRemappingADigit_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2566_maximum_difference_by_remapping_a_digit/java/Solution2566_MaximumDifferenceByRemappingADigit_Approach2Test.java)
- [`Solution2566_MaximumDifferenceByRemappingADigit_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2566_maximum_difference_by_remapping_a_digit/java/Solution2566_MaximumDifferenceByRemappingADigit_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
