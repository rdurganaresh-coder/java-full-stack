<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1945 — Sum of Digits of String After Convert

### *Strings · String, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1945** | 🟢 Easy | String, Simulation | [`Solution1945_SumOfDigitsOfStringAfterConvert_Approach1.java`](./Solution1945_SumOfDigitsOfStringAfterConvert_Approach1.java) · [`Solution1945_SumOfDigitsOfStringAfterConvert_Approach2.java`](./Solution1945_SumOfDigitsOfStringAfterConvert_Approach2.java) · [`Solution1945_SumOfDigitsOfStringAfterConvert_Approach3.java`](./Solution1945_SumOfDigitsOfStringAfterConvert_Approach3.java) | [Open Problem](https://leetcode.com/problems/sum-of-digits-of-string-after-convert/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s` consisting of lowercase English letters, and an integer `k`. Your task is to _convert_ the string into an integer by a special process, and then _transform_ it by summing its digits repeatedly `k` times. More specifically, perform the following steps:

  1. **Convert** `s` into an integer by replacing each letter with its position in the alphabet (i.e. replace `'a'` with `1`, `'b'` with `2`, ..., `'z'` with `26`).
  2. **T****ransform** the integer by replacing it with the **sum of its digits**.
  3. Repeat the **transform** operation (step 2) `k`**times** in total.



For example, if `s = "zbax"` and `k = 2`, then the resulting integer would be `8` by the following operations:

  1. **Convert** : `"zbax" ➝ "(26)(2)(1)(24)" ➝ "262124" ➝ 262124`
  2. **Transform #1** : `262124 ➝ 2 + 6 + 2 + 1 + 2 + 4 ➝ 17`
  3. **Transform #2** : `17 ➝ 1 + 7 ➝ 8`



Return the **resulting** **integer** after performing the **operations** described above.

**Example 1:**

**Input:** s = "iiii", k = 1

**Output:** 36

**Explanation:**

The operations are as follows:  
\- Convert: "iiii" ➝ "(9)(9)(9)(9)" ➝ "9999" ➝ 9999  
\- Transform #1: 9999 ➝ 9 + 9 + 9 + 9 ➝ 36  
Thus the resulting integer is 36.

**Example 2:**

**Input:** s = "leetcode", k = 2

**Output:** 6

**Explanation:**

The operations are as follows:  
\- Convert: "leetcode" ➝ "(12)(5)(5)(20)(3)(15)(4)(5)" ➝ "12552031545" ➝ 12552031545  
\- Transform #1: 12552031545 ➝ 1 + 2 + 5 + 5 + 2 + 0 + 3 + 1 + 5 + 4 + 5 ➝ 33  
\- Transform #2: 33 ➝ 3 + 3 ➝ 6  
Thus the resulting integer is 6.

**Example 3:**

**Input:** s = "zbax", k = 2

**Output:** 8

**Constraints:**

  * `1 <= s.length <= 100`
  * `1 <= k <= 10`
  * `s` consists of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1945_SumOfDigitsOfStringAfterConvert_Approach1.java`](./Solution1945_SumOfDigitsOfStringAfterConvert_Approach1.java)

```java
import java.util.*;

public class Solution1945_SumOfDigitsOfStringAfterConvert_Approach1 {

    public int getLucky(String s, int k) {
        // Convert each character to its numerical value and build a string
        String numericString = "";
        for (char ch : s.toCharArray()) {
            numericString += Integer.toString(ch - 'a' + 1);
        }

        // Apply digit sum transformations k times
        while (k-- > 0) {
            int digitSum = 0;
            for (char digit : numericString.toCharArray()) {
                digitSum += digit - '0';
            }
            // If the digit sum is less than 10, we can break early
            if (digitSum < 10) {
                return digitSum;
            }
            numericString = Integer.toString(digitSum);
        }

        // Convert the final string to integer and return
        return Integer.parseInt(numericString);
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1945_SumOfDigitsOfStringAfterConvert_Approach2.java`](./Solution1945_SumOfDigitsOfStringAfterConvert_Approach2.java)

```java
import java.util.*;

public class Solution1945_SumOfDigitsOfStringAfterConvert_Approach2 {

    public int getLucky(String s, int k) {
        // Convert the string to a number by summing digit values
        int currentNumber = 0;
        for (char ch : s.toCharArray()) {
            int position = ch - 'a' + 1;
            while (position > 0) {
                currentNumber += position % 10;
                position /= 10;
            }
        }

        // Apply digit sum transformations k-1 times
        for (int i = 1; i < k; ++i) {
            int digitSum = 0;
            while (currentNumber > 0) {
                digitSum += currentNumber % 10;
                currentNumber /= 10;
            }
            currentNumber = digitSum;

            // Break early if the current number becomes less than 10
            if (currentNumber < 10) {
                break;
            }
        }

        return currentNumber;
    }
}
```

### 💡 Approach 3: 💌💫BEATS 100% 💫[RUNTIME🧠✅] | SIMPLE EXPLANATION (C++/Python/Java/Js) — [`Solution1945_SumOfDigitsOfStringAfterConvert_Approach3.java`](./Solution1945_SumOfDigitsOfStringAfterConvert_Approach3.java)

#### 📝 Explanation

**Intuition**

To solve the problem, we need to break down the task into two key operations:
1. Convert the string `s` into a numerical value: For each character in the string, we need to replace it with its corresponding position in the alphabet (i.e., 'a' → 1, 'b' → 2, ..., 'z' → 26).
2. Repeatedly transform this number by summing its digits: After forming the number, we need to repeatedly sum its digits for `k` iterations until the number is reduced to a single-digit number.

**Approach**

1. Convert each letter to its corresponding numeric value:
   - Loop through each character of the string `s`.
   - Convert each character `ch` to its corresponding integer value by using `(ch - 'a') + 1` to get values from 1 for 'a' to 26 for 'z'.
   - Concatenate these values into a string or process them as needed.

2. Sum the digits of the number:
   - After forming a number from the string, repeatedly sum the digits of the number. Each time, we calculate the sum of digits and assign it back to the number.
   - Repeat this process `k` times.

3. Edge Case:
   - If `k` is 1, we only need to sum the digits once.
   - If the number becomes a single-digit number before completing `k` transformations, further transformations can stop early.

**Complexity**

- Time complexity: O(n + k * d),
- Space complexity: O(n)

_Explanation source: [original post](https://leetcode.com/problems/sum-of-digits-of-string-after-convert/solutions/6261707/)_

```java
import java.util.*;

public class Solution1945_SumOfDigitsOfStringAfterConvert_Approach3 {
    public int getLucky(String s, int k) {
        int sum = 0;

        for (char ch : s.toCharArray()) {
            int value = ch - 'a' + 1;  
            while (value > 0) {
                sum += value % 10;  
                value /= 10;
            }
        }
        int n = sum;
        for (int i = 1; i < k; i++) {
            int newSum = 0;
            while (n > 0) {
                newSum += n % 10; 
                n /= 10;           
            }
            n = newSum;  
        }return n;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1945_SumOfDigitsOfStringAfterConvert_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_1945_sum_of_digits_of_string_after_convert/java/Solution1945_SumOfDigitsOfStringAfterConvert_Approach1Test.java)
- [`Solution1945_SumOfDigitsOfStringAfterConvert_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_1945_sum_of_digits_of_string_after_convert/java/Solution1945_SumOfDigitsOfStringAfterConvert_Approach2Test.java)
- [`Solution1945_SumOfDigitsOfStringAfterConvert_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_1945_sum_of_digits_of_string_after_convert/java/Solution1945_SumOfDigitsOfStringAfterConvert_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
