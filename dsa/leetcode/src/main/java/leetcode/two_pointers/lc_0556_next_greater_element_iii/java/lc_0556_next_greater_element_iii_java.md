<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #556 — Next Greater Element III

### *Sliding Window & Two Pointers · Math, Two Pointers, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#556** | 🟡 Medium | Math, Two Pointers, String | [`Solution0556_NextGreaterElementIii.java`](./Solution0556_NextGreaterElementIii.java) | [Open Problem](https://leetcode.com/problems/next-greater-element-iii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a positive integer `n`, find _the smallest integer which has exactly the same digits existing in the integer_ `n` _and is greater in value than_ `n`. If no such positive integer exists, return `-1`.

**Note** that the returned integer should fit in **32-bit integer** , if there is a valid answer but it does not fit in **32-bit integer** , return `-1`.

**Example 1:**
    
    
    **Input:** n = 12
    **Output:** 21
    

**Example 2:**
    
    
    **Input:** n = 21
    **Output:** -1
    

**Constraints:**

  * `1 <= n <= 2^31 - 1`

---

## ☕ Java Solutions

### 💡 Approach 1: ⚡ Beat 100%: The Next Greater Element | This Solution Left 100% Behind! — [`Solution0556_NextGreaterElementIii.java`](./Solution0556_NextGreaterElementIii.java)

#### 📝 Explanation

**💡 Intuition**

When you look at a number like 1243, you might wonder:
➡️ "What's the next bigger number I can make by rearranging its digits?"
That’s exactly what we’re trying to find out! 🔍

We want to find the next greater number that can be formed by changing the order of the digits.
If there's no such number (like 4321), we return -1. 🙅‍♂️

**🛠️  Approach**

Let’s break it down step by step! 🪜

🧠 Step 1: Convert number to array of digits
📦 Turn the number into an array to easily access and swap digits.

🔍 Step 2: Find the first digit (from right) that is smaller than its next digit
This is the point where the digits start decreasing — we call this the pivot point.

🔻 Example: In 1243, 2 < 4 → so 2 is our pivot.

🔁 Step 3: Find the smallest digit on the right of the pivot that is greater than the pivot
📌 This is the number we’ll swap with the pivot.

🔄 Step 4: Swap them
Just like rearranging puzzle pieces 🧩

↩️ Step 5: Reverse the part after the pivot
So we get the smallest possible next greater number.

🚫 Step 6: Check for overflow
If the result is too big for an integer ➡️ return -1.

**⏱️ Complexity**

- Time complexity:
🕒 O(n) — Just a few loops over the digits.
- Space complexity:
📦 O(n) — Because we convert the number to an array.

_Explanation source: [original post](https://leetcode.com/problems/next-greater-element-iii/solutions/6652301/)_

```java
import java.util.*;

public class Solution0556_NextGreaterElementIii {
    public int nextGreaterElement(int n) {
        String numStr = String.valueOf(n);
        int[] digits = new int[numStr.length()];

        int len = numStr.length();
        for (int i = 0; i < len; i++) {
            digits[i] = numStr.charAt(i) - '0';
        }
        int found = -1;
        for (int i = len - 2; i >= 0; i--) {
            if (digits[i] < digits[i + 1]) {
                found = i;
                break;
            }
        }
        if (found == -1) {
            return -1;
        } else {
            for (int i = len - 1; i >= 0; i--) {
                if (digits[i] > digits[found]) {
                    int temp = digits[i];
                    digits[i] = digits[found];
                    digits[found] = temp;
                    break;
                }
            }
            int start = found + 1;
            int end = len - 1;
            while (start < end) {
                int temp = digits[start];
                digits[start] = digits[end];
                digits[end] = temp;
                start++;
                end--;
            }
            int newNum = 0;
            for (int digit : digits) {
                if (newNum > (Integer.MAX_VALUE - digit) / 10) {
                    return -1; // overflow will occur
                }
                newNum = newNum * 10 + digit;
            }

            return newNum;
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0556_NextGreaterElementIiiTest.java`](../../../../../../test/java/leetcode/two_pointers/lc_0556_next_greater_element_iii/java/Solution0556_NextGreaterElementIiiTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
