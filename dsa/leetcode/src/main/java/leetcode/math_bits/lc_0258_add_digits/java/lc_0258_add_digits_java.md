<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #258 — Add Digits

### *Bit Manipulation & Math · Math, Simulation, Number Theory*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#258** | 🟢 Easy | Math, Simulation, Number Theory | [`Solution0258_AddDigits_Approach1.java`](./Solution0258_AddDigits_Approach1.java) · [`Solution0258_AddDigits_Approach2.java`](./Solution0258_AddDigits_Approach2.java) · [`Solution0258_AddDigits_Approach3.java`](./Solution0258_AddDigits_Approach3.java) | [Open Problem](https://leetcode.com/problems/add-digits/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer `num`, repeatedly add all its digits until the result has only one digit, and return it.

**Example 1:**
    
    
    **Input:** num = 38
    **Output:** 2
    **Explanation:** The process is
    38 --> 3 + 8 --> 11
    11 --> 1 + 1 --> 2 
    Since 2 has only one digit, return it.
    

**Example 2:**
    
    
    **Input:** num = 0
    **Output:** 0
    

**Constraints:**

  * `0 <= num <= 2^31 - 1`



**Follow up:** Could you do it without any loop/recursion in `O(1)` runtime?

---

## ☕ Java Solutions

### 💡 Approach 1: Clean ✅ | Simple ✨ | Beats 💯% | Easy to Understand 💡 | Efficient ⚡ — [`Solution0258_AddDigits_Approach1.java`](./Solution0258_AddDigits_Approach1.java)

#### 📝 Explanation

**Intuition**

This problem asks us to repeatedly sum digits of a number until only a single digit remains. The elegant mathematical insight is that this "digital root" follows a pattern: it equals (num - 1) % 9 + 1 for positive numbers, or equivalently num % 9 with special handling for 0 and multiples of 9. This avoids iterative summation entirely.

**Approach**

We'll use a mathematical pattern recognition strategy:
1. **Zero case**: If num is 0, digital root is 0
2. **Multiple of 9**: If num % 9 equals 0 (and num ≠ 0), digital root is 9
3. **General case**: For all other numbers, digital root is num % 9
4. **Mathematical property**: This works because repeatedly summing digits is equivalent to finding the remainder when divided by 9
5. **Constant time**: No loops or recursion needed

This approach leverages the mathematical relationship between digital roots and modulo 9.

**Complexity**

- Time complexity: $$O(1)$$
  We perform only constant-time modulo and comparison operations.

- Space complexity: $$O(1)$$
  We use only constant extra space for the calculation.

_Explanation source: [original post](https://leetcode.com/problems/add-digits/solutions/7534032/)_

```java
import java.util.*;

public class Solution0258_AddDigits_Approach1 {
    public int addDigits(int num) {
        if (num == 0)
            return 0;
        if (num % 9 == 0)
            return 9;
        return num % 9;
    }
}
```

### 💡 Approach 2: simple solution — [`Solution0258_AddDigits_Approach2.java`](./Solution0258_AddDigits_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
It takes a number and keeps adding its digits together until only one digit is left.
**Approach**

<!-- Describe your approach to solving the problem. -->
Check if the number has more than one digit (10 or more).

If yes, break the number into its digits and add them all up.

Replace the original number with this sum.

Repeat until the number is a single digit.

Return that single digit.

Example:
For number 38:

3 + 8 = 11 (still two digits)

1 + 1 = 2 (one digit, stop)

Return 2

**Complexity**

- Time complexity:  O(log n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/add-digits/solutions/6998356/)_

```java
import java.util.*;

public class Solution0258_AddDigits_Approach2 {
    public int addDigits(int num) {
        int sum=0;
        while(num>=10)
        {
            sum=0;
            while(num>0)
            {
                int temp= num%10;
                sum+=temp;
                num/=10;
            }
            num=sum;
        }
        return num;
    }
}
```

### 💡 Approach 3: 💻⌛(C++/Python3/Java/Js)⌛💻 BEATS 100%⚡✅| EASY SOLUTION EXPLANATION🧠 — [`Solution0258_AddDigits_Approach3.java`](./Solution0258_AddDigits_Approach3.java)

#### 📝 Explanation

**Intuition**

The problem is to repeatedly sum the digits of a number until the result is a single-digit number. This process can be achieved through iterative summing of the digits.

**Approach**

1. Use a loop to repeatedly calculate the sum of the digits of the number.
2. For each iteration:
   - Initialize a variable to store the sum of the digits.
   - Extract each digit using the modulus operator (`%`) and add it to the sum.
   - Update the number by dividing it by 10.
3. Continue the process until the number becomes a single-digit number.
4. Return the single-digit result.

**Complexity**

- **Time Complexity**:
  - The number of iterations is proportional to the number of digits, which decreases with each pass. In the worst case, this is `O(log(num))`.
- **Space Complexity**:
  - `O(1)` since no additional data structures are used.

**(read comment reply for detailed explanation of the working)**

_Explanation source: [original post](https://leetcode.com/problems/add-digits/solutions/6262327/)_

```java
import java.util.*;

public class Solution0258_AddDigits_Approach3 {
    public int addDigits(int num){
        if(num==0) return 0;
        else if(num%9==0) return 9;
        else return num%9;
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0258_AddDigits_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0258_add_digits/java/Solution0258_AddDigits_Approach1Test.java)
- [`Solution0258_AddDigits_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0258_add_digits/java/Solution0258_AddDigits_Approach2Test.java)
- [`Solution0258_AddDigits_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0258_add_digits/java/Solution0258_AddDigits_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
