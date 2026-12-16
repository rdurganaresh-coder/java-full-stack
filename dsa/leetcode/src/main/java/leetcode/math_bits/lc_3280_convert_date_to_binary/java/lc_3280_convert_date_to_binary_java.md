<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #3280 — Convert Date to Binary

### *Bit Manipulation & Math · Math, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3280** | 🟢 Easy | Math, String | [`Solution3280_ConvertDateToBinary_Approach1.java`](./Solution3280_ConvertDateToBinary_Approach1.java) · [`Solution3280_ConvertDateToBinary_Approach2.java`](./Solution3280_ConvertDateToBinary_Approach2.java) | [Open Problem](https://leetcode.com/problems/convert-date-to-binary/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `date` representing a Gregorian calendar date in the `yyyy-mm-dd` format.

`date` can be written in its binary representation obtained by converting year, month, and day to their binary representations without any leading zeroes and writing them down in `year-month-day` format.

Return the **binary** representation of `date`.

**Example 1:**

**Input:** date = "2080-02-29"

**Output:** "100000100000-10-11101"

**Explanation:**

100000100000, 10, and 11101 are the binary representations of 2080, 02, and 29 respectively.

**Example 2:**

**Input:** date = "1900-01-01"

**Output:** "11101101100-1-1"

**Explanation:**

11101101100, 1, and 1 are the binary representations of 1900, 1, and 1 respectively.

**Constraints:**

  * `date.length == 10`
  * `date[4] == date[7] == '-'`, and all other `date[i]`'s are digits.
  * The input is generated such that `date` represents a valid Gregorian calendar date between Jan 1^st, 1900 and Dec 31^st, 2100 (both inclusive).

---

## ☕ Java Solutions

### 💡 Approach 1: Clean ✅ | Simple ✨ | Beats 💯% | Easy to Understand 💡 | Efficient ⚡ — [`Solution3280_ConvertDateToBinary_Approach1.java`](./Solution3280_ConvertDateToBinary_Approach1.java)

#### 📝 Explanation

**Intuition**

When I first read this problem, I noticed that we need to convert each component of the date (year, month, day) into its binary representation. The natural approach is to split the date by the dash separator, convert each part to binary, and then reconstruct the date format with dashes.

**Approach**

The solution processes the date string in these steps:
1. Split the date string by '-' to separate year, month, and day components
2. Iterate through each component
3. Convert each component to an integer, then to binary using `bin()` function
4. The `bin()` function returns a string like '0b1010', so we slice from index 2 onwards to remove the '0b' prefix
5. Add each binary representation to our result string
6. Add dashes between components (but not after the last one)
7. Return the final binary date string

This approach maintains the date format while converting each numeric part to binary.

**Complexity**

- Time complexity: $$O(n)$$
  where n is the total number of digits across all date components. We iterate through the date components and perform string operations that depend on the number of digits.

- Space complexity: $$O(n)$$
  where n is the length of the resulting binary string. We store the split date components and build the result string.

_Explanation source: [original post](https://leetcode.com/problems/convert-date-to-binary/solutions/7279503/)_

```java
import java.util.*;

public class Solution3280_ConvertDateToBinary_Approach1 {
    public String convertDateToBinary(String date) {
        String[] parts = date.split("-");
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < parts.length; i++) {
            int num = Integer.parseInt(parts[i]);
            sb.append(Integer.toBinaryString(num));
            if (i != parts.length - 1) sb.append("-");
        }
        return sb.toString();
    }
}
```

### 💡 Approach 2:  ✅ Easy to Understand Java Solution - Detailed Explanation !!!! 🧠 — [`Solution3280_ConvertDateToBinary_Approach2.java`](./Solution3280_ConvertDateToBinary_Approach2.java)

#### 📝 Explanation

**Intuition**

The date is given in the format `"yyyy-mm-dd"`.
We need to convert each part (year, month, day) into its **binary representation** and join them back using `-`.

---

**Approach**

1. Split the input string using `"-"` to get year, month, and day.
2. Convert each part from string to integer.
3. Convert each integer to binary using `Integer.toBinaryString()`.
4. Append the binary values with `-` between them.
5. Return the final string.

---

**Complexity**

**Time Complexity:**  `O(1)`  The input size is fixed (always 3 parts).
**Space Complexity:**  `O(1)`  Only a few variables are used.

_Explanation source: [original post](https://leetcode.com/problems/convert-date-to-binary/solutions/7687956/)_

```java
import java.util.*;

public class Solution3280_ConvertDateToBinary_Approach2 {
    public String convertDateToBinary(String date) {
        String [] parts = date.split("-");
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<parts.length;i++)
        {
            int num = Integer.parseInt(parts[i]);
            sb.append(Integer.toBinaryString(num));
            if(i != parts.length-1)
            {
                sb.append("-");
            }
        }
        return sb.toString();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3280_ConvertDateToBinary_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3280_convert_date_to_binary/java/Solution3280_ConvertDateToBinary_Approach1Test.java)
- [`Solution3280_ConvertDateToBinary_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3280_convert_date_to_binary/java/Solution3280_ConvertDateToBinary_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
