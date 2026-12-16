<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1432 — Max Difference You Can Get From Changing an Integer

### *Bit Manipulation & Math · Math, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1432** | 🟡 Medium | Math, Greedy | [`Solution1432_MaxDifferenceYouCanGetFromChangingAnInteger_Approach1.java`](./Solution1432_MaxDifferenceYouCanGetFromChangingAnInteger_Approach1.java) · [`Solution1432_MaxDifferenceYouCanGetFromChangingAnInteger_Approach2.java`](./Solution1432_MaxDifferenceYouCanGetFromChangingAnInteger_Approach2.java) · [`Solution1432_MaxDifferenceYouCanGetFromChangingAnInteger_Approach3.java`](./Solution1432_MaxDifferenceYouCanGetFromChangingAnInteger_Approach3.java) | [Open Problem](https://leetcode.com/problems/max-difference-you-can-get-from-changing-an-integer/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer `num`. You will apply the following steps to `num` **two** separate times:

  * Pick a digit `x (0 <= x <= 9)`.
  * Pick another digit `y (0 <= y <= 9)`. Note `y` can be equal to `x`.
  * Replace all the occurrences of `x` in the decimal representation of `num` by `y`.



Let `a` and `b` be the two results from applying the operation to `num` _independently_.

Return _the max difference_ between `a` and `b`.

Note that neither `a` nor `b` may have any leading zeros, and **must not** be 0.

**Example 1:**
    
    
    **Input:** num = 555
    **Output:** 888
    **Explanation:** The first time pick x = 5 and y = 9 and store the new integer in a.
    The second time pick x = 5 and y = 1 and store the new integer in b.
    We have now a = 999 and b = 111 and max difference = 888
    

**Example 2:**
    
    
    **Input:** num = 9
    **Output:** 8
    **Explanation:** The first time pick x = 9 and y = 9 and store the new integer in a.
    The second time pick x = 9 and y = 1 and store the new integer in b.
    We have now a = 9 and b = 1 and max difference = 8
    

**Constraints:**

  * `1 <= num <= 10^8`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1432_MaxDifferenceYouCanGetFromChangingAnInteger_Approach1.java`](./Solution1432_MaxDifferenceYouCanGetFromChangingAnInteger_Approach1.java)

```java
import java.util.*;

public class Solution1432_MaxDifferenceYouCanGetFromChangingAnInteger_Approach1 {

    public int maxDiff(int num) {
        int min_num = num;
        int max_num = num;
        for (int x = 0; x < 10; ++x) {
            for (int y = 0; y < 10; ++y) {
                String res = change(num, x, y);
                // Check if there are leading zeros
                if (res.charAt(0) != '0') {
                    int res_i = Integer.parseInt(res);
                    min_num = Math.min(min_num, res_i);
                    max_num = Math.max(max_num, res_i);
                }
            }
        }

        return max_num - min_num;
    }

    public String change(int num, int x, int y) {
        StringBuffer num_s = new StringBuffer(String.valueOf(num));
        int length = num_s.length();
        for (int i = 0; i < length; i++) {
            char digit = num_s.charAt(i);
            if (digit - '0' == x) {
                num_s.setCharAt(i, (char) ('0' + y));
            }
        }
        return num_s.toString();
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1432_MaxDifferenceYouCanGetFromChangingAnInteger_Approach2.java`](./Solution1432_MaxDifferenceYouCanGetFromChangingAnInteger_Approach2.java)

```java
import java.util.*;

public class Solution1432_MaxDifferenceYouCanGetFromChangingAnInteger_Approach2 {

    public int maxDiff(int num) {
        StringBuffer min_num = new StringBuffer(String.valueOf(num));
        StringBuffer max_num = new StringBuffer(String.valueOf(num));

        // Find a high position and replace it with 9.
        int max_length = max_num.length();
        for (int i = 0; i < max_length; ++i) {
            char digit = max_num.charAt(i);
            if (digit != '9') {
                replace(max_num, digit, '9');
                break;
            }
        }

        // Replace the most significant bit with 1
        // Or find a high-order digit that is not equal to the highest digit and replace it with 0.
        int min_length = min_num.length();
        for (int i = 0; i < min_length; ++i) {
            char digit = min_num.charAt(i);
            if (i == 0) {
                if (digit != '1') {
                    replace(min_num, digit, '1');
                    break;
                }
            } else {
                if (digit != '0' && digit != min_num.charAt(0)) {
                    replace(min_num, digit, '0');
                    break;
                }
            }
        }

        return (
            Integer.parseInt(max_num.toString()) -
            Integer.parseInt(min_num.toString())
        );
    }

    public void replace(StringBuffer s, char x, char y) {
        int length = s.length();
        for (int i = 0; i < length; ++i) {
            if (s.charAt(i) == x) {
                s.setCharAt(i, y);
            }
        }
    }
}
```

### 💡 Approach 3: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART  — [`Solution1432_MaxDifferenceYouCanGetFromChangingAnInteger_Approach3.java`](./Solution1432_MaxDifferenceYouCanGetFromChangingAnInteger_Approach3.java)

#### 📝 Explanation

**NOTE* :  ***Submission in Dart language**

----
----

---

**✅ Intuition**

The goal is to find the **maximum difference** between two numbers that can be created by replacing **all occurrences of one digit** in the number with **another digit**.

We try replacing each **unique digit** in the number with **digits 0 through 9**, making sure the result is valid (no leading zeros), and track the max and min values.

---

**✅ Approach**

1. Convert the number to a string to access individual digits.
2. For each **unique digit** in the number:

   * Try replacing it with every digit from `0` to `9`.
   * Skip invalid replacements that would cause a leading zero.
   * Calculate the new number, and update the max and min values accordingly.
3. Return the difference between `maxVal` and `minVal`.

---

**✅ Complexity**

* **Time complexity:**
  $O(d \cdot 10 \cdot d) = O(100) = O(1)$
  where `d` is the number of digits in the number (max 10 for int).
* **Space complexity:**
  $O(d)$
  for storing the string version and sets.

---

---

 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/max-difference-you-can-get-from-changing-an-integer/solutions/6845360/)_

```java
import java.util.*;

public class Solution1432_MaxDifferenceYouCanGetFromChangingAnInteger_Approach3 {
    public int maxDiff(int num) {
        String numStr = String.valueOf(num);
        Set<Character> uniqueDigits = new HashSet<>();
        for (char ch : numStr.toCharArray()) {
            uniqueDigits.add(ch);
        }

        int maxVal = num, minVal = num;

        for (char digit : uniqueDigits) {
            for (char newDigit = '0'; newDigit <= '9'; newDigit++) {
                if (numStr.charAt(0) == digit && newDigit == '0') continue;
                String newNumStr = numStr.replace(digit, newDigit);
                int newNum = Integer.parseInt(newNumStr);
                maxVal = Math.max(maxVal, newNum);
                minVal = Math.min(minVal, newNum);
            }
        }
        return maxVal - minVal;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1432_MaxDifferenceYouCanGetFromChangingAnInteger_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1432_max_difference_you_can_get_from_changing_an_integer/java/Solution1432_MaxDifferenceYouCanGetFromChangingAnInteger_Approach1Test.java)
- [`Solution1432_MaxDifferenceYouCanGetFromChangingAnInteger_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1432_max_difference_you_can_get_from_changing_an_integer/java/Solution1432_MaxDifferenceYouCanGetFromChangingAnInteger_Approach2Test.java)
- [`Solution1432_MaxDifferenceYouCanGetFromChangingAnInteger_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1432_max_difference_you_can_get_from_changing_an_integer/java/Solution1432_MaxDifferenceYouCanGetFromChangingAnInteger_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
