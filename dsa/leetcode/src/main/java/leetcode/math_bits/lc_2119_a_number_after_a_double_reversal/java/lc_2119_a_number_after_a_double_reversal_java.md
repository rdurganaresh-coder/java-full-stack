<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2119 — A Number After a Double Reversal

### *Bit Manipulation & Math · Math*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2119** | 🟢 Easy | Math | [`Solution2119_ANumberAfterADoubleReversal_Approach1.java`](./Solution2119_ANumberAfterADoubleReversal_Approach1.java) · [`Solution2119_ANumberAfterADoubleReversal_Approach2.java`](./Solution2119_ANumberAfterADoubleReversal_Approach2.java) · [`Solution2119_ANumberAfterADoubleReversal_Approach3.java`](./Solution2119_ANumberAfterADoubleReversal_Approach3.java) | [Open Problem](https://leetcode.com/problems/a-number-after-a-double-reversal/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

**Reversing** an integer means to reverse all its digits.

  * For example, reversing `2021` gives `1202`. Reversing `12300` gives `321` as the **leading zeros are not retained**.



Given an integer `num`, **reverse** `num` to get `reversed1`, **then reverse** `reversed1` to get `reversed2`. Return `true` _if_ `reversed2` _equals_ `num`. Otherwise return `false`.

**Example 1:**
    
    
    **Input:** num = 526
    **Output:** true
    **Explanation:** Reverse num to get 625, then reverse 625 to get 526, which equals num.
    

**Example 2:**
    
    
    **Input:** num = 1800
    **Output:** false
    **Explanation:** Reverse num to get 81, then reverse 81 to get 18, which does not equal num.
    

**Example 3:**
    
    
    **Input:** num = 0
    **Output:** true
    **Explanation:** Reverse num to get 0, then reverse 0 to get 0, which equals num.
    

**Constraints:**

  * `0 <= num <= 10^6`

---

## ☕ Java Solutions

### 💡 Approach 1: ✅ Fast and Clear with Iterations in Tables and Step-by-Step Explanations — [`Solution2119_ANumberAfterADoubleReversal_Approach1.java`](./Solution2119_ANumberAfterADoubleReversal_Approach1.java)

#### 📝 Explanation

**Approach**

**Explanation in Plain English:**

Imagine you're reversing a number. If it has trailing zeros (like 1200), those zeros disappear when you reverse it the first time (you get 0021, which becomes just 21). If the number doesn't have trailing zeros( like 123), then reversing it twice will give you the original number. The only exception is 0, so we should consider that edge case!

So, this code is essentially saying: "If the number is 0, or if it *doesn't* end in a zero, then reversing it twice will give you the same number back. Otherwise, it won't." It's a really clever trick! ✨

**Iteration Example (num = 123):**

There isn't really a loop in this code, so the concept of iterations doesn't exactly apply in the usual way. However, we can break down the decision-making process:

| Step | num   | num == 0 | num % 10 != 0 | Result (return value) |
|------|-------|----------|---------------|-----------------------|
| 1    | 123   | false    | true          | true                  |

**Iteration Example (num = 1200):**

| Step | num   | num == 0 | num % 10 != 0 | Result (return value) |
|------|-------|----------|---------------|-----------------------|
| 1    | 1200  | false    | false         | false                 |

**Iteration Example (num = 0):**

| Step | num   | num == 0 | num % 10 != 0 | Result (return value) |
|------|-------|----------|---------------|-----------------------|
| 1    | 0     | true     | (N/A)          | true                  |

_Explanation source: [original post](https://leetcode.com/problems/a-number-after-a-double-reversal/solutions/6768013/)_

```java
import java.util.*;

public class Solution2119_ANumberAfterADoubleReversal_Approach1 {
    public boolean isSameAfterReversals(int num) { // This is the main function. It takes an integer 'num' as input.

        if (num == 0) { // First, let's handle a special case: if the number is 0...
            return true;  // ...reversing it twice will still give you 0! So, it's the same. 😊
        }

        return num % 10 != 0; // Now, for the interesting part!
                               // This checks if the last digit of 'num' is *not* zero.
                               // If it's not zero, it means the number doesn't end with a zero.
                               // In that case, reversing it twice will give you the original number back! 🥳
                               // If it *does* end in a zero, reversing will cut off those zeros.
                               // Reversing it again won't bring them back, so it won't be the same.
    }
}
```

### 💡 Approach 2: Clean ✅ | Simple ✨ | Beats 💯% | One-Liner 📝| O(1) Complexity | Easy to Understand 💡  — [`Solution2119_ANumberAfterADoubleReversal_Approach2.java`](./Solution2119_ANumberAfterADoubleReversal_Approach2.java)

#### 📝 Explanation

---
**Approach 1 - My approach**

---

**Intuition**

This problem asks us to determine if a number remains the same after being reversed twice. The key insight is that reversing a number twice should return the original number unless trailing zeros are present. Numbers with trailing zeros will lose those zeros after the first reversal (e.g., 120 → 021 → 21), so they won't match the original.

**Approach**

We'll use a double reversal comparison strategy:
1. **Reversal function**: Create helper to reverse digits using modulo and division
2. **Digit extraction**: Extract rightmost digit with num % 10
3. **Build reversed**: Multiply running result by 10 and add new digit
4. **Double application**: Apply reversal twice: reverse(reverse(num))
5. **Equality check**: Compare double-reversed result with original

This approach directly implements the problem statement to check the property.

**Complexity**

- Time complexity: $$O(d)$$
  Where d is the number of digits, as we process each digit twice (two reversals).

- Space complexity: $$O(1)$$
  We use only constant extra space for variables during reversal operations.

**Approach 2 - One Liner and O(1) complexity**

---

**Only numbers with trailing zeros (except 0 itself) fail**

**Please note that all the code was written entirely by me. The explanation of the solution has been rephrased by AI to enhance clarity and understanding. Thank you for your understanding.**

_Explanation source: [original post](https://leetcode.com/problems/a-number-after-a-double-reversal/solutions/7518918/)_

```java
import java.util.*;

public class Solution2119_ANumberAfterADoubleReversal_Approach2 {
    int reverse(int num) {
        int temp = num;
        int rem = 0;
        while (temp > 0) {
            rem = rem * 10 + temp % 10;
            temp /= 10;
        }
        return rem;
    }

    public boolean isSameAfterReversals(int num) {
        return reverse(reverse(num)) == num;
    }
}
```

### 💡 Approach 3: na thanda Leo..! Leo Dasss.! :) — [`Solution2119_ANumberAfterADoubleReversal_Approach3.java`](./Solution2119_ANumberAfterADoubleReversal_Approach3.java)

#### 📝 Explanation

**Complexity**

- Time complexity:O(1)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/a-number-after-a-double-reversal/solutions/6322866/)_

```java
import java.util.*;

public class Solution2119_ANumberAfterADoubleReversal_Approach3 {
    public boolean isSameAfterReversals(int num) {


    return (num%10!=0 || num==0)?true:false;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2119_ANumberAfterADoubleReversal_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2119_a_number_after_a_double_reversal/java/Solution2119_ANumberAfterADoubleReversal_Approach1Test.java)
- [`Solution2119_ANumberAfterADoubleReversal_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2119_a_number_after_a_double_reversal/java/Solution2119_ANumberAfterADoubleReversal_Approach2Test.java)
- [`Solution2119_ANumberAfterADoubleReversal_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2119_a_number_after_a_double_reversal/java/Solution2119_ANumberAfterADoubleReversal_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
