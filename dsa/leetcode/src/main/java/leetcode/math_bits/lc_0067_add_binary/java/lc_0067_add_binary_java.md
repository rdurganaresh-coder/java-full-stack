<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #67 — Add Binary

### *Bit Manipulation & Math · Math, String, Bit Manipulation, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#67** | 🟢 Easy | Math, String, Bit Manipulation, Simulation | [`Solution0067_AddBinary_Approach1.java`](./Solution0067_AddBinary_Approach1.java) · [`Solution0067_AddBinary_Approach2.java`](./Solution0067_AddBinary_Approach2.java) | [Open Problem](https://leetcode.com/problems/add-binary/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given two binary strings `a` and `b`, return _their sum as a binary string_.

**Example 1:**
    
    
    **Input:** a = "11", b = "1"
    **Output:** "100"
    

**Example 2:**
    
    
    **Input:** a = "1010", b = "1011"
    **Output:** "10101"
    

**Constraints:**

  * `1 <= a.length, b.length <= 10^4`
  * `a` and `b` consist only of `'0'` or `'1'` characters.
  * Each string does not contain leading zeros except for the zero itself.

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】Iterate from the end — [`Solution0067_AddBinary_Approach1.java`](./Solution0067_AddBinary_Approach1.java)

#### 📝 Explanation

**Intuition**

Iterate from the end

**Solution Video Link**

**[⭐️ 67. Add Binary video is available from here](https://youtu.be/OtZSR_Ab-tQ)**

Thank you for your support!

---

**Approach**

In this case,

From above example, we have two points.

---

⭐️ Points

1. It's easy to iterate through from the end, so that we can calculate one places, tens place...
2. We have carry when we reach `2`.

---

Let's see one by one.

First of all, ones place is `2`. In that case, we should put `0` at ones place and keep `1` as a carry.

**How can we put `0`?**

My strategy is to devide by `2` and use remainder. If we want to put `1`, it will also work.

After that, we want to calculate the carry. In this case, we devide by `2` but it's not remainder.

Looks good!

we keep the result with array.

Next

Next

All we have to do is just reverse them, connect them and convert them to string.

---

---

**Complexity**

This is based on Python. Other language might be different.

- Time complexity: $$O(max(a, b))$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(max(a, b))$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Step by Step Algorithm**

---

**Step 1: Initialize Variables**

- **Purpose**:
  - `carry`: To keep track of the carry during the binary addition (starts at 0).
  - `res`: A list to store the result of the binary addition (as characters) in reverse order.
  - `idxA` and `idxB`: Pointers to the last index of strings `a` and `b`, respectively.

---

**Step 2: Loop Through the Strings**

- **Purpose**:
  - Continue iterating as long as:
    - There are unprocessed digits in `a` (`idxA >= 0`).
    - There are unprocessed digits in `b` (`idxB >= 0`).
    - There is a carry to process (`carry == 1`).

---

**Step 3: Process the Current Digit of `a`**

- **Purpose**:
  - If there are remaining digits in `a` (when `idxA >= 0`):
    - Add the value of the current digit of `a` to `carry`.
    - Move the pointer `idxA` to the next digit (leftward).

---

**Step 4: Process the Current Digit of `b`**

- **Purpose**:
  - If there are remaining digits in `b` (when `idxB >= 0`):
    - Add the value of the current digit of `b` to `carry`.
    - Move the pointer `idxB` to the next digit (leftward).

---

**Step 5: Compute the Current Binary Digit and Update the Carry**

- **Purpose**:
  - Append the least significant bit of the sum (`carry % 2`) to the result list `res`.
  - Update `carry` to the quotient when dividing by 2 (`carry // 2`), which will be used in the next iteration.

---

**Step 6: Reverse and Join the Result**

- **Purpose**:
  - `res` contains the binary result in reverse order (from least significant bit to most significant bit).
  - Reverse the list using slicing (`res[::-1]`) and join the characters into a string using `"".join()`.

---

**Bonus**

We can write a solution code like this.

---

**⭐️ Subscribe URL**

---

**[⭐️ 66. Plus One video is available from here](https://youtu.be/9Ea9RH7Dm-g)**

_Explanation source: [original post](https://leetcode.com/problems/add-binary/solutions/6072669/)_

```java
import java.util.*;

public class Solution0067_AddBinary_Approach1 {
    public String addBinary(String a, String b) {
        char[] charArrA = a.toCharArray();
        char[] charArrB = b.toCharArray();
        StringBuilder sb = new StringBuilder();

        int i = charArrA.length - 1, j = charArrB.length - 1;
        int carry = 0;
        while (i >= 0 || j >= 0 || carry > 0) {
            int aNum = i >= 0 ? charArrA[i] - '0' : 0;
            int bNum = j >= 0 ? charArrB[j] - '0' : 0;

            int sum = aNum + bNum + carry;
            int digit = sum % 2;
            carry = sum / 2;
            i--;
            j--;

            sb.append((char)(digit + '0'));
        }

        return sb.reverse().toString();
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0067_AddBinary_Approach2.java`](./Solution0067_AddBinary_Approach2.java)

```java
import java.util.*;

public class Solution0067_AddBinary_Approach2 {
    public String addBinary(String a, String b) {
        // Go from right to left
        int len1 = a.length();
        int len2 = b.length();

        int minLen = Math.min(len1, len2);
        int maxLen = Math.max(len1, len2);

        int index1 = len1 - 1;
        int index2 = len2 - 1;

        StringBuilder bld = new StringBuilder();
        boolean carry = false;

        while((index1 >= 0) || (index2 >= 0) || carry) {
            char c1 = (index1 >= 0) ? a.charAt(index1) : '0';
            char c2 = (index2 >= 0) ? b.charAt(index2) : '0';

            char sum;
            if((c1 == '0') && (c2 == '0')) {        // Both zeros
                sum = carry ? '1' : '0';
                carry = false;
            }
            else if((c1 == '1') && (c2 == '1')) {   // Both ones
                sum = carry ? '1' : '0';
                carry = true;
            }
            else {                                  // Any one with a one
                sum = carry ? '0' : '1';
                // carry will be forwarded
            }
            bld.append(sum);

            index1--;
            index2--;
        }

        return bld.reverse().toString();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0067_AddBinary_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0067_add_binary/java/Solution0067_AddBinary_Approach1Test.java)
- [`Solution0067_AddBinary_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0067_add_binary/java/Solution0067_AddBinary_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
