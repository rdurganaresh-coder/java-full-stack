<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1323 — Maximum 69 Number

### *Bit Manipulation & Math · Math, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1323** | 🟢 Easy | Math, Greedy | [`Solution1323_Maximum69Number_Approach1.java`](./Solution1323_Maximum69Number_Approach1.java) · [`Solution1323_Maximum69Number_Approach2.java`](./Solution1323_Maximum69Number_Approach2.java) · [`Solution1323_Maximum69Number_Approach3.java`](./Solution1323_Maximum69Number_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-69-number/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a positive integer `num` consisting only of digits `6` and `9`.

Return _the maximum number you can get by changing**at most** one digit (_`6` _becomes_`9` _, and_`9` _becomes_`6` _)_.

**Example 1:**
    
    
    **Input:** num = 9669
    **Output:** 9969
    **Explanation:** 
    Changing the first digit results in 6669.
    Changing the second digit results in 9969.
    Changing the third digit results in 9699.
    Changing the fourth digit results in 9666.
    The maximum number is 9969.
    

**Example 2:**
    
    
    **Input:** num = 9996
    **Output:** 9999
    **Explanation:** Changing the last digit 6 to 9 results in the maximum number.
    

**Example 3:**
    
    
    **Input:** num = 9999
    **Output:** 9999
    **Explanation:** It is better not to apply any change.
    

**Constraints:**

  * `1 <= num <= 10^4`
  * `num` consists of only `6` and `9` digits.

---

## ☕ Java Solutions

### 💡 Approach 1: ✅ Simple Trick💡| 100% Runtime Beat ⚡🧩🚀 | 🔍 Maximum 69 Number in O(1) 🪄 — [`Solution1323_Maximum69Number_Approach1.java`](./Solution1323_Maximum69Number_Approach1.java)

#### 📝 Explanation

**1323. Maximum 69 Number —**

**🔍 Problem Recap**

We are given a number that contains only the digits **6** and **9**.
We can **change at most one digit**:
- If it’s a **6**, we can make it **9**.
- If it’s a **9**, we can make it **6**.

Our goal is to get the **biggest possible number** after making at most one change.

---

**💡 Intuition**

The number will be largest if we change the **first 6 we see** (from left to right) into a **9**.
Why?
- Digits on the left have a higher value than digits on the right.
- Changing a leftmost digit affects the number more than changing any digit on the right.

---

**📝 Approach**

1. **Convert the number into characters** so we can look at each digit easily.
2. **Scan from left to right**:
   - If we find a '6', change it to '9'.
   - Stop immediately after the first change (since we can only change one digit).
3. Convert the characters back into a number.
4. Return that number.

---

**📌 Example**

**Input: `9669`**

- Step 1: Convert to `['9', '6', '6', '9']`
- Step 2: First digit is 9 → skip
- Step 3: Second digit is 6 → change it to 9
- Step 4: Now it’s `['9', '9', '6', '9']` → **9969**
- That’s our answer.

---

**⏱ Complexity Analysis**

- **Time Complexity:** `O(n)` — we scan the number’s digits once (where `n` is the number of digits).
- **Space Complexity:** `O(n)` — for storing the digits as a character array.
  *(If we used a math-only method, we could make space `O(1)`)*

---

_Explanation source: [original post](https://leetcode.com/problems/maximum-69-number/solutions/7085948/)_

```java
import java.util.*;

public class Solution1323_Maximum69Number_Approach1 {
    public int maximum69Number(int num) {
  char[] digits = String.valueOf(num).toCharArray();  
        for (int i = 0; i < digits.length; i++) {
            if (digits[i] == '6') {
                digits[i] = '9';
                break; 
            }
        }
        return Integer.parseInt(new String(digits));
    }
}
```

### 💡 Approach 2: Swap The First [C++/Python/Java] — [`Solution1323_Maximum69Number_Approach2.java`](./Solution1323_Maximum69Number_Approach2.java)

#### 📝 Explanation

**🚀 Swapping The First**

- Inorder to maximize the value of `num` we just need to swap the first `6` from the left of the string with a `9`.
- This is because, starting from the left, the elements with **higher place values** (tens, hundreds, thousands, etc.) have **greater priority**.
---
**💻 Implementation**

---

_Explanation source: [original post](https://leetcode.com/problems/maximum-69-number/solutions/7086060/)_

```java
import java.util.*;

public class Solution1323_Maximum69Number_Approach2 {
    public int maximum69Number (int num) {
        char[] s = String.valueOf(num).toCharArray();
        for (int i = 0; i < s.length; i++) {
            if (s[i] == '6') {
                s[i] = '9';
                break;
            }
        }
        return Integer.parseInt(new String(s));
    }
}
=
```

### 💡 Approach 3: Beats 100%, Very Noob code — [`Solution1323_Maximum69Number_Approach3.java`](./Solution1323_Maximum69Number_Approach3.java)

```java
import java.util.*;

public class Solution1323_Maximum69Number_Approach3 {
    public int maximum69Number (int num) {
        if(num == 9999 || num == 9996 || num == 9969 || num == 9699 || num == 6999)return 9999;
        if(num == 999 || num == 996 || num == 969 || num == 699)return 999;
        if(num == 99 || num == 96 || num == 69)return 99;   
        if(num == 9966 || num == 9696 || num == 6996)return 9996;
        if(num == 9669 || num == 6969)return 9969;
        if(num == 6699)return 9699;
        if(num == 966 || num == 696)return 996;
        if(num == 669)return 969;
        if(num == 66)return 96;

        if(num == 9666 || num == 6966)return 9966;
        if(num == 6696)return 9696;
        if(num == 6669)return 9669;
        if(num == 666)return 966;
        if(num == 6666)return 9666;

        return 9;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1323_Maximum69Number_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1323_maximum_69_number/java/Solution1323_Maximum69Number_Approach1Test.java)
- [`Solution1323_Maximum69Number_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1323_maximum_69_number/java/Solution1323_Maximum69Number_Approach2Test.java)
- [`Solution1323_Maximum69Number_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1323_maximum_69_number/java/Solution1323_Maximum69Number_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
