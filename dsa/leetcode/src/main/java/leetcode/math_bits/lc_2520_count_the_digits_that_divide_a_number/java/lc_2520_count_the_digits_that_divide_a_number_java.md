<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2520 — Count the Digits That Divide a Number

### *Bit Manipulation & Math · Math*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2520** | 🟢 Easy | Math | [`Solution2520_CountTheDigitsThatDivideANumber_Approach1.java`](./Solution2520_CountTheDigitsThatDivideANumber_Approach1.java) · [`Solution2520_CountTheDigitsThatDivideANumber_Approach2.java`](./Solution2520_CountTheDigitsThatDivideANumber_Approach2.java) | [Open Problem](https://leetcode.com/problems/count-the-digits-that-divide-a-number/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer `num`, return _the number of digits in`num` that divide _`num`.

An integer `val` divides `nums` if `nums % val == 0`.

**Example 1:**
    
    
    **Input:** num = 7
    **Output:** 1
    **Explanation:** 7 divides itself, hence the answer is 1.
    

**Example 2:**
    
    
    **Input:** num = 121
    **Output:** 2
    **Explanation:** 121 is divisible by 1, but not 2. Since 1 occurs twice as a digit, we return 2.
    

**Example 3:**
    
    
    **Input:** num = 1248
    **Output:** 4
    **Explanation:** 1248 is divisible by all of its digits, hence the answer is 4.
    

**Constraints:**

  * `1 <= num <= 10^9`
  * `num` does not contain `0` as one of its digits.

---

## ☕ Java Solutions

### 💡 Approach 1: Clean ✅ | Only 8 Lines ✍️ | Beats 100% 🚀 | Easy Explanation 🧠 | Beginner-Friendly 👶 — [`Solution2520_CountTheDigitsThatDivideANumber_Approach1.java`](./Solution2520_CountTheDigitsThatDivideANumber_Approach1.java)

#### 📝 Explanation

**Intuition**

This problem asks us to count how many digits in a number can evenly divide the original number. We need to extract each digit from the number, then check if the original number is divisible by that digit. We use digit extraction through repeated division and modulo operations.

**Approach**

We'll use digit extraction with divisibility testing:
1. **Digit extraction loop**: Use modulo and integer division to extract digits from right to left
2. **Divisibility check**: For each extracted digit, test if the original number is divisible by it
3. **Counter increment**: Increase count when we find a digit that divides the number evenly
4. **Number reduction**: Remove the processed digit using integer division by 10
5. **Termination**: Continue until all digits are processed (temp becomes 0)

This approach processes each digit exactly once while maintaining the original number for divisibility checks.

**Complexity**

- Time complexity: $$O(d)$$
  Where d is the number of digits in the number, as we process each digit once.

- Space complexity: $$O(1)$$
  We only use a constant amount of extra variables for counting and digit extraction.

_Explanation source: [original post](https://leetcode.com/problems/count-the-digits-that-divide-a-number/solutions/7207127/)_

```java
import java.util.*;

public class Solution2520_CountTheDigitsThatDivideANumber_Approach1 {
    public int countDigits(int num) {
        int count = 0;
        int temp = num;

        while (temp > 0) {
            int digit = temp % 10;
            if (digit != 0 && num % digit == 0) {
                count++;
            }
            temp /= 10;
        }

        return count;
    }
}
```

### 💡 Approach 2:  🚀 Count the Dividing Digits — 0ms and 100% beating Easy Java Solution for Beginners!🚀 — [`Solution2520_CountTheDigitsThatDivideANumber_Approach2.java`](./Solution2520_CountTheDigitsThatDivideANumber_Approach2.java)

#### 📝 Explanation

**🧠 Intuition**

The problem asks: given a number, how many of its digits exactly divide the number?
My first thought was to extract each digit and check if the number is divisible by that digit without any remainder. Since the number never contains digit zero, division by zero isn't a worry here.

**🛠️ Approach**

**Runs in 0ms and beats 100% of Java submissions!**
- Store the original number in a variable num.

- Use a loop to extract digits one-by-one (modulus and division by 10).

- For each digit, check if **num % digit == 0**. If yes, increment the count.
-Continue until all digits are processed.
- Return the count.

This is a straightforward direct approach using simple arithmetic and iteration, easy to understand and implement!

**📊 Complexity**

**Time complexity: O(log n)**

**Space complexity:O(1)**

**💻 Code**

**✨ Highlights**

Purely arithmetic and iteration — no extra overhead or complicated logic.

Perfect for beginners who want a solid, clean implementation.

_Explanation source: [original post](https://leetcode.com/problems/count-the-digits-that-divide-a-number/solutions/7118159/)_

```java
import java.util.*;

public class Solution2520_CountTheDigitsThatDivideANumber_Approach2 {
    public int countDigits(int n) {
        int c=0;
        int num=n;
        while(n>0){
            int val=n%10;
            if(num%val==0){
                c++;
            }
            n/=10;
        }
        return c;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2520_CountTheDigitsThatDivideANumber_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2520_count_the_digits_that_divide_a_number/java/Solution2520_CountTheDigitsThatDivideANumber_Approach1Test.java)
- [`Solution2520_CountTheDigitsThatDivideANumber_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2520_count_the_digits_that_divide_a_number/java/Solution2520_CountTheDigitsThatDivideANumber_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
