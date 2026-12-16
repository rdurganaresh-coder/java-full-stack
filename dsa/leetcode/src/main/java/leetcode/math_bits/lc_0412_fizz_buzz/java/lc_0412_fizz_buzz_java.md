<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #412 — Fizz Buzz

### *Bit Manipulation & Math · Math, String, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#412** | 🟢 Easy | Math, String, Simulation | [`Solution0412_FizzBuzz_Approach1.java`](./Solution0412_FizzBuzz_Approach1.java) · [`Solution0412_FizzBuzz_Approach2.java`](./Solution0412_FizzBuzz_Approach2.java) | [Open Problem](https://leetcode.com/problems/fizz-buzz/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer `n`, return _a string array_`answer` _(**1-indexed**) where_:

  * `answer[i] == "FizzBuzz"` if `i` is divisible by `3` and `5`.
  * `answer[i] == "Fizz"` if `i` is divisible by `3`.
  * `answer[i] == "Buzz"` if `i` is divisible by `5`.
  * `answer[i] == i` (as a string) if none of the above conditions are true.



**Example 1:**
    
    
    **Input:** n = 3
    **Output:** ["1","2","Fizz"]
    

**Example 2:**
    
    
    **Input:** n = 5
    **Output:** ["1","2","Fizz","4","Buzz"]
    

**Example 3:**
    
    
    **Input:** n = 15
    **Output:** ["1","2","Fizz","4","Buzz","Fizz","7","8","Fizz","Buzz","11","Fizz","13","14","FizzBuzz"]
    

**Constraints:**

  * `1 <= n <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】Fizz Buzz and the Importance of Condition Order — [`Solution0412_FizzBuzz_Approach1.java`](./Solution0412_FizzBuzz_Approach1.java)

#### 📝 Explanation

**Solution Video**

**This time, I did a slightly different from what I usually do. I created animation to explain it. Hope you enjoy it!**

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Approach**

**Understanding the Problem**

The rules of Fizz Buzz are simple.

Given an integer n, we process every number from 1 to n and generate a string according to the following rules:

- If the number is divisible by both 3 and 5, return "FizzBuzz"
- If it is divisible by 3, return "Fizz"
- If it is divisible by 5, return "Buzz"
- If none of these conditions apply, return the number itself as a string

The final output must be a list of strings, in order.

---

**Thinking About the Shape of the Solution**

The first important observation is that every number from `1`to `n` must be processed exactly once.

From this alone, the overall structure of the solution becomes clear:

- A loop that runs from `1` to `n`
- A list to store the results
- Conditional logic inside the loop to decide what to append for each number

---

**The Most Important Insight: Order Matters**

The core difficulty of Fizz Buzz is not checking divisibility.
It is handling overlapping conditions correctly.

Consider the number 15:

- It is divisible by 3
- It is also divisible by 5

If we check “divisible by 3” first, the program will incorrectly return "Fizz" instead of "FizzBuzz".

This leads to a fundamental rule of conditional logic:

**Always check the most restrictive condition first.**

In Fizz Buzz, the condition “divisible by both 3 and 5” is more specific than either individual condition, so it must be evaluated first.

---

**Expressing “Divisible by Both 3 and 5”**

There are two common ways to write this condition:

Option 1: Check both explicitly

Option 2: Use the least common multiple

Since the least common multiple of 3 and 5 is 15, checking i % 15 == 0 is concise, readable, and mathematically clear.
For this reason, it is often the preferred approach.

This condition becomes the first check in the loop, where we append "FizzBuzz".

---

**Completing the Logic**

Once the most specific case is handled, the remaining logic is straightforward:

1. If the number is divisible by 3, append "Fizz"
2. If it is divisible by 5, append "Buzz"
3. Otherwise, append the number converted to a string

The string conversion is important because the problem explicitly requires the output to be a list of strings.

---

**Complexity**

Based on Python. Other might be different.

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$ except `res`

_Explanation source: [original post](https://leetcode.com/problems/fizz-buzz/solutions/7497667/)_

```java
import java.util.*;

public class Solution0412_FizzBuzz_Approach1 {
    public List<String> fizzBuzz(int n) {
        List<String> res = new ArrayList<>();

        for (int i = 1; i <= n; i++) {
            if (i % 15 == 0) {
                res.add("FizzBuzz");
            } else if (i % 3 == 0) {
                res.add("Fizz");
            } else if (i % 5 == 0) {
                res.add("Buzz");
            } else {
                res.add(String.valueOf(i));
            }
        }

        return res;        
    }
}
```

### 💡 Approach 2: ✨ Clean & Simple Solution | 🧠 Easy Explanation | 🚀 Straightforward Approach | Beats 💯% — [`Solution0412_FizzBuzz_Approach2.java`](./Solution0412_FizzBuzz_Approach2.java)

#### 📝 Explanation

**Intuition**

This is the classic FizzBuzz problem where we replace numbers with specific strings based on divisibility rules. Numbers divisible by 3 become "Fizz", numbers divisible by 5 become "Buzz", and numbers divisible by both 3 and 5 become "FizzBuzz". All other numbers remain as strings of their numeric value.

**Approach**

We'll iterate through numbers 1 to n and apply conditional logic:
1. **Check divisibility by both 3 and 5**: If true, append "FizzBuzz"
2. **Check divisibility by 3 only**: If true, append "Fizz"
3. **Check divisibility by 5 only**: If true, append "Buzz"
4. **Default case**: Convert the number to string and append

The order of conditions is crucial - we must check for divisibility by both 3 and 5 first, otherwise numbers like 15 would incorrectly match the "Fizz" condition before reaching the "FizzBuzz" check.

**Complexity**

- Time complexity: $$O(n)$$
  We iterate through all numbers from 1 to n exactly once, performing constant-time operations for each.

- Space complexity: $$O(n)$$
  We create a result list that stores n string elements.

_Explanation source: [original post](https://leetcode.com/problems/fizz-buzz/solutions/7140462/)_

```java
import java.util.*;

public class Solution0412_FizzBuzz_Approach2 {
    public List<String> fizzBuzz(int n) {
        List<String> result = new ArrayList<>();
        
        for (int i = 1; i <= n; i++) {
            if (i % 3 == 0 && i % 5 == 0)
                result.add("FizzBuzz");
            else if (i % 3 == 0)
                result.add("Fizz");
            else if (i % 5 == 0)
                result.add("Buzz");
            else
                result.add(String.valueOf(i));
        }
        
        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0412_FizzBuzz_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0412_fizz_buzz/java/Solution0412_FizzBuzz_Approach1Test.java)
- [`Solution0412_FizzBuzz_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0412_fizz_buzz/java/Solution0412_FizzBuzz_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
