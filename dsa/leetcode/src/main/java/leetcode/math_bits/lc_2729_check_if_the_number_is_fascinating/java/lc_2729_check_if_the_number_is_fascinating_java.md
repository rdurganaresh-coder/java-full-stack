<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2729 — Check if The Number is Fascinating

### *Bit Manipulation & Math · Hash Table, Math*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2729** | 🟢 Easy | Hash Table, Math | [`Solution2729_CheckIfTheNumberIsFascinating.java`](./Solution2729_CheckIfTheNumberIsFascinating.java) | [Open Problem](https://leetcode.com/problems/check-if-the-number-is-fascinating/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer `n` that consists of exactly `3` digits.

We call the number `n` **fascinating** if, after the following modification, the resulting number contains all the digits from `1` to `9` **exactly** once and does not contain any `0`'s:

  * **Concatenate** `n` with the numbers `2 * n` and `3 * n`.



Return `true` _if_`n` _is fascinating, or_`false` _otherwise_.

**Concatenating** two numbers means joining them together. For example, the concatenation of `121` and `371` is `121371`.

**Example 1:**
    
    
    **Input:** n = 192
    **Output:** true
    **Explanation:** We concatenate the numbers n = 192 and 2 * n = 384 and 3 * n = 576. The resulting number is 192384576. This number contains all the digits from 1 to 9 exactly once.
    

**Example 2:**
    
    
    **Input:** n = 100
    **Output:** false
    **Explanation:** We concatenate the numbers n = 100 and 2 * n = 200 and 3 * n = 300. The resulting number is 100200300. This number does not satisfy any of the conditions.
    

**Constraints:**

  * `100 <= n <= 999`

---

## ☕ Java Solutions

### 💡 Approach 1: 😼 Digit Array: Easy to Understand — [`Solution2729_CheckIfTheNumberIsFascinating.java`](./Solution2729_CheckIfTheNumberIsFascinating.java)

#### 📝 Explanation

**Intuition**

We don't need to actually build a String. We can just mathematically check if the condition holds true. We maintain a boolean array keeping track of which digits we have already seen. We can get each digit of a num `n` with the following approach:
 - While `n > 0`, do the following 2 steps
    - Take `n % 10` to extract the last digit
    - Divide `n /= 10` to remove the last digit

**Approach**

For each multiplier, do the steps above as described. We use a variable `c` and assign `n` times the current `multi` to it.

Once we're done we are sure every digit only appeared once. Just need to check if 0 appeared.

_Explanation source: [original post](https://leetcode.com/problems/check-if-the-number-is-fascinating/solutions/8562847/)_

```java
import java.util.*;

public class Solution2729_CheckIfTheNumberIsFascinating {
    public boolean isFascinating(int n) {
        boolean[] digits = new boolean[10];
        for(int multi = 1; multi <= 3; multi++) {
            int c = n * multi;
            while(c > 0) {
                if(digits[c % 10]) return false;
                digits[c % 10] = true;
                c /= 10;
            }
        }
        return !digits[0]; 
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2729_CheckIfTheNumberIsFascinatingTest.java`](../../../../../../test/java/leetcode/math_bits/lc_2729_check_if_the_number_is_fascinating/java/Solution2729_CheckIfTheNumberIsFascinatingTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
