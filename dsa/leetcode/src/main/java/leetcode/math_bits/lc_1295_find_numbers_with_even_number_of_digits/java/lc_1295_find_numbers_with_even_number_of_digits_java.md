<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1295 — Find Numbers with Even Number of Digits

### *Bit Manipulation & Math · Array, Math*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1295** | 🟢 Easy | Array, Math | [`Solution1295_FindNumbersWithEvenNumberOfDigits_Approach1.java`](./Solution1295_FindNumbersWithEvenNumberOfDigits_Approach1.java) · [`Solution1295_FindNumbersWithEvenNumberOfDigits_Approach2.java`](./Solution1295_FindNumbersWithEvenNumberOfDigits_Approach2.java) · [`Solution1295_FindNumbersWithEvenNumberOfDigits_Approach3.java`](./Solution1295_FindNumbersWithEvenNumberOfDigits_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-numbers-with-even-number-of-digits/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array `nums` of integers, return how many of them contain an **even number** of digits.

**Example 1:**
    
    
    **Input:** nums = [12,345,2,6,7896]
    **Output:** 2
    **Explanation:** 12 contains 2 digits (even number of digits). 
    345 contains 3 digits (odd number of digits). 
    2 contains 1 digit (odd number of digits). 
    6 contains 1 digit (odd number of digits). 
    7896 contains 4 digits (even number of digits). 
    Therefore only 12 and 7896 contain an even number of digits.
    

**Example 2:**
    
    
    **Input:** nums = [555,901,482,1771]
    **Output:** 1 
    **Explanation:**
    Only 1771 contains an even number of digits.
    

**Constraints:**

  * `1 <= nums.length <= 500`
  * `1 <= nums[i] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1295_FindNumbersWithEvenNumberOfDigits_Approach1.java`](./Solution1295_FindNumbersWithEvenNumberOfDigits_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Very Simple
10-99 ---- EVEN digit
1000-9999 --- EVEN digit
100000 -- EVEN digit

_Explanation source: [original post](https://leetcode.com/problems/find-numbers-with-even-number-of-digits/solutions/459489/)_

```java
import java.util.*;

public class Solution1295_FindNumbersWithEvenNumberOfDigits_Approach1 {
    // Helper function to check if the number of digits is even
    private boolean hasEvenDigits(int num) {
        int digitCount = 0;
        while (num != 0) {
            digitCount++;
            num /= 10;
        }
        return (digitCount & 1) == 0;
    }

    public int findNumbers(int[] nums) {
        // Counter to count the number of even digit integers
        int evenDigitCount = 0;

        for (int num : nums) {
            if (hasEvenDigits(num))
                evenDigitCount++;
        }

        return evenDigitCount;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1295_FindNumbersWithEvenNumberOfDigits_Approach2.java`](./Solution1295_FindNumbersWithEvenNumberOfDigits_Approach2.java)

```java
import java.util.*;

public class Solution1295_FindNumbersWithEvenNumberOfDigits_Approach2 {
    public int findNumbers(int[] nums) {
        // Counter to count the number of even digit integers
        int evenDigitCount = 0;

        for (int num : nums) {
            // Convert num to string and find its length
            int length = String.valueOf(num).length();
            if (length % 2 == 0)
                evenDigitCount++;
        }

        return evenDigitCount;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1295_FindNumbersWithEvenNumberOfDigits_Approach3.java`](./Solution1295_FindNumbersWithEvenNumberOfDigits_Approach3.java)

```java
import java.util.*;

public class Solution1295_FindNumbersWithEvenNumberOfDigits_Approach3 {
    public int findNumbers(int[] nums) {
        // Counter to count the number of even digit integers
        int evenDigitCount = 0;

        for (int num : nums) {
            // Compute the number of digits in the num
            int digitCount = (int) Math.floor(Math.log10(num)) + 1;
            if (digitCount % 2 == 0)
                evenDigitCount++;
        }

        return evenDigitCount;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1295_FindNumbersWithEvenNumberOfDigits_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1295_find_numbers_with_even_number_of_digits/java/Solution1295_FindNumbersWithEvenNumberOfDigits_Approach1Test.java)
- [`Solution1295_FindNumbersWithEvenNumberOfDigits_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1295_find_numbers_with_even_number_of_digits/java/Solution1295_FindNumbersWithEvenNumberOfDigits_Approach2Test.java)
- [`Solution1295_FindNumbersWithEvenNumberOfDigits_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1295_find_numbers_with_even_number_of_digits/java/Solution1295_FindNumbersWithEvenNumberOfDigits_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
