<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #504 — Base 7

### *Bit Manipulation & Math · Math, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#504** | 🟢 Easy | Math, String | [`Solution0504_Base7_Approach1.java`](./Solution0504_Base7_Approach1.java) · [`Solution0504_Base7_Approach2.java`](./Solution0504_Base7_Approach2.java) | [Open Problem](https://leetcode.com/problems/base-7/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer `num`, return _a string of its**base 7** representation_.

**Example 1:**
    
    
    **Input:** num = 100
    **Output:** "202"
    

**Example 2:**
    
    
    **Input:** num = -7
    **Output:** "-10"
    

**Constraints:**

  * `-10^7 <= num <= 10^7`

---

## ☕ Java Solutions

### 💡 Approach 1: Beats 100%✅| One-line Code & Proper Maths Solution| JAVA/C++/Python/JS | Easy and Optimized Solution — [`Solution0504_Base7_Approach1.java`](./Solution0504_Base7_Approach1.java)

#### 📝 Explanation

**🧠 Intuition**

- We need to convert a given integer to its **base-7 representation**.
- The key observation is that repeatedly dividing the number by 7 and recording remainders gives the digits of the base-7 number.
- Negative numbers can be handled separately by taking the absolute value and prepending a minus sign if needed.

**⚙️ Approach**

1. Check if the number is zero → return `"0"`.
2. Determine if the number is negative and store the sign.
3. Take the absolute value of the number.
4. While the number is greater than zero:
   - Compute the remainder when divided by 7 → this is the current base-7 digit.
   - Divide the number by 7.
   - Append the remainder to a StringBuilder.
5. Reverse the StringBuilder to get the correct order of digits.
6. If the original number was negative, prepend `"-"`.
7. Return the resulting string.

**⏱️ Complexity**

- Time complexity: $$O(\log_7(|num|))$$ → proportional to the number of digits in base-7.
- Space complexity: $$O(\log_7(|num|))$$ → for storing the digits in the string.

_Explanation source: [original post](https://leetcode.com/problems/base-7/solutions/7724184/)_

```java
import java.util.*;

public class Solution0504_Base7_Approach1 {
    public String convertToBase7(int num) {
        return Integer.toString(num, 7);
    }
}
// class Solution {
//     public String convertToBase7(int num) {
//         if (num == 0) return "0";

//         boolean negative = num < 0;
//         num = Math.abs(num);
//         StringBuilder sb = new StringBuilder();

//         while (num > 0) {
//             int rem = num % 7;
//             sb.append(rem);   // append remainder
//             num /= 7;         // divide by 7
//         }

//         if (negative) sb.append('-');

//         return sb.reverse().toString();
//     }
// }
```

### 💡 Approach 2: Beats 16%  JAVA Code || Basic Understanding of NumberSystem|| Solution for Beginners😎😎🔥 — [`Solution0504_Base7_Approach2.java`](./Solution0504_Base7_Approach2.java)

#### 📝 Explanation

**Intuition**

To understand this problem, you must first understand how number system works, which is explained pretty simply below.

1. Decimal (Base 10) VisualizationOur familiar decimal system uses powers of 10.Consider the decimal number $\mathbf{4321_{10}}$. Its value is calculated as the sum of each digit multiplied by the corresponding power of 10:$$\begin{aligned}
4321_{10} &= (4 \times 10^3) + (3 \times 10^2) + (2 \times 10^1) + (1 \times 10^0) \\
&= (4 \times 1000) + (3 \times 100) + (2 \times 10) + (1 \times 1) \\
&= 4000 + 300 + 20 + 1 \\
&= 4321
\end{aligned}$$

2. Generalizing to Base $B$ (e.g., Base 7)The principle remains the same for any base $B$. The value of a digit at a specific position is the digit's value multiplied by the corresponding power of $B$.Base 7 ExampleThe base 7 system uses the digits $\mathbf{0}$ through $\mathbf{6}$. The number $\mathbf{123_7}$ is calculated using powers of 7:$$\begin{aligned}
123_7 &= (1 \times 7^2) + (2 \times 7^1) + (3 \times 7^0) \\
&= (1 \times 49) + (2 \times 7) + (3 \times 1) \\
&= 49 + 14 + 3 \\
&= 66_{10}
\end{aligned}$$

Now the intuition,

To convert a number to base 7, repeatedly divide the number by 7 and store the remainders. For negative numbers, convert the absolute value and add - sign in front. Handle 0 directly since its base-7 form is also "0".

**Approach**

1. If num is 0 → return "0"
2. Store the original value of num and make the number positive.
3. Work with absolute value of num
4. Repeatedly:
5. take remainder mod 7
6. append to result
7. divide num by 7
8. Reverse the result and add "-" if needed
9. Return final string

**Complexity**

- Time complexity: O(log₇ n)

- Space complexity: O(log₇ n)

_Explanation source: [original post](https://leetcode.com/problems/base-7/solutions/7331232/)_

```java
import java.util.*;

public class Solution0504_Base7_Approach2 {
    public String convertToBase7(int num) {
        String s = "";
        String revs = "";
        int original = num;
        num = Math.abs(num);
        if(num == 0){
            return "0";
        }
        while(num > 0){
            s += num%7;
            num /= 7;
        }
        if(original < num){
            s += "-";
        }
        
        for(int i = s.length()-1; i>=0; i--){
            revs += s.charAt(i);
        }


        return revs;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0504_Base7_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0504_base_7/java/Solution0504_Base7_Approach1Test.java)
- [`Solution0504_Base7_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0504_base_7/java/Solution0504_Base7_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
