<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1342 — Number of Steps to Reduce a Number to Zero

### *Bit Manipulation & Math · Math, Bit Manipulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1342** | 🟢 Easy | Math, Bit Manipulation | [`Solution1342_NumberOfStepsToReduceANumberToZero_Approach1.java`](./Solution1342_NumberOfStepsToReduceANumberToZero_Approach1.java) · [`Solution1342_NumberOfStepsToReduceANumberToZero_Approach2.java`](./Solution1342_NumberOfStepsToReduceANumberToZero_Approach2.java) | [Open Problem](https://leetcode.com/problems/number-of-steps-to-reduce-a-number-to-zero/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer `num`, return _the number of steps to reduce it to zero_.

In one step, if the current number is even, you have to divide it by `2`, otherwise, you have to subtract `1` from it.

**Example 1:**
    
    
    **Input:** num = 14
    **Output:** 6
    **Explanation:** 
    Step 1) 14 is even; divide by 2 and obtain 7. 
    Step 2) 7 is odd; subtract 1 and obtain 6.
    Step 3) 6 is even; divide by 2 and obtain 3. 
    Step 4) 3 is odd; subtract 1 and obtain 2. 
    Step 5) 2 is even; divide by 2 and obtain 1. 
    Step 6) 1 is odd; subtract 1 and obtain 0.
    

**Example 2:**
    
    
    **Input:** num = 8
    **Output:** 4
    **Explanation:** 
    Step 1) 8 is even; divide by 2 and obtain 4. 
    Step 2) 4 is even; divide by 2 and obtain 2. 
    Step 3) 2 is even; divide by 2 and obtain 1. 
    Step 4) 1 is odd; subtract 1 and obtain 0.
    

**Example 3:**
    
    
    **Input:** num = 123
    **Output:** 12
    

**Constraints:**

  * `0 <= num <= 10^6`

---

## ☕ Java Solutions

### 💡 Approach 1: Simple & Clean | Beats 100% | Straingtforward | Easy Explanation | Super Efficient — [`Solution1342_NumberOfStepsToReduceANumberToZero_Approach1.java`](./Solution1342_NumberOfStepsToReduceANumberToZero_Approach1.java)

#### 📝 Explanation

**Intuition**

This problem asks us to count how many steps it takes to reduce a number to zero using two operations: divide by 2 (if even) or subtract 1 (if odd). We simulate this process step by step, applying the appropriate operation based on the number's parity and counting each operation until we reach zero.

**Approach**

We'll use a simulation approach with conditional operations:
1. **Loop until zero**: Continue operations while the number is greater than 0
2. **Parity check**: Use modulo operation to determine if number is even or odd
3. **Even case**: Divide by 2 using integer division (equivalent to right bit shift)
4. **Odd case**: Subtract 1 to make the number even for the next iteration
5. **Step counting**: Increment counter for each operation performed
6. **Termination**: Return total steps when number reaches 0

This approach directly simulates the reduction process, making it easy to understand and verify.

**Complexity**

- Time complexity: $$O(\log n)$$
  Each division by 2 reduces the number significantly, and subtracting 1 from odd numbers is followed by division, so we get logarithmic behavior.

- Space complexity: $$O(1)$$
  We only use constant extra space for the counter and loop variables.

_Explanation source: [original post](https://leetcode.com/problems/number-of-steps-to-reduce-a-number-to-zero/solutions/7223064/)_

```java
import java.util.*;

public class Solution1342_NumberOfStepsToReduceANumberToZero_Approach1 {
    public int numberOfSteps(int num) {
        int count = 0;
        while (num > 0) {
            if (num % 2 == 0) {
                num /= 2;
            } else {
                num -= 1;
            }
            count++;
        }
        return count;
    }
}
```

### 💡 Approach 2: [Beats 100%🔥] | Using Recursion for Beginners🚀 | C++, Java, Python3, JavaScript — [`Solution1342_NumberOfStepsToReduceANumberToZero_Approach2.java`](./Solution1342_NumberOfStepsToReduceANumberToZero_Approach2.java)

#### 📝 Explanation

---

**🧠 Intuition**

The goal is to reduce a number to 0 using two operations:

* If it's even, divide it by 2
* If it's odd, subtract 1

The recursive approach counts the steps taken to reduce the number by applying these operations repeatedly. At each step, we reduce the problem size and increment a counter to track steps.

---

**🛠️ Approach**

We define a recursive helper that receives two arguments:

* `num`: the current number
* `count`: the number of steps taken so far

At each recursive call:

* If `num == 0`, return the total steps taken (`count`).
* If `num` is even, divide it by 2 and recurse with `count + 1`.
* If `num` is odd, subtract 1 and recurse with `count + 1`.

This continues until the number is reduced to 0.
Using recursion mimics the sequence of transformations cleanly and keeps track of progress with an accumulating counter.

---

**⏱️ Complexity**

* **Time Complexity:** $O(\log n)$ — each even division cuts the number in half, and odd steps reduce it by 1, so at most 2×log(n) steps.
* **Space Complexity:** $O(\log n)$ — due to recursion stack.

---

---

_Explanation source: [original post](https://leetcode.com/problems/number-of-steps-to-reduce-a-number-to-zero/solutions/6743989/)_

```java
import java.util.*;

public class Solution1342_NumberOfStepsToReduceANumberToZero_Approach2 {
    public int numberOfSteps(int num) {
        return steps(num);
    }

    public static int steps(int num){
        return helper(num, 0);
    }

    public static int helper(int num, int count){
        if(num == 0) return count;
        if(num % 2 == 0) return helper(num / 2, ++count);
        else return helper(num - 1, ++count);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1342_NumberOfStepsToReduceANumberToZero_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1342_number_of_steps_to_reduce_a_number_to_zero/java/Solution1342_NumberOfStepsToReduceANumberToZero_Approach1Test.java)
- [`Solution1342_NumberOfStepsToReduceANumberToZero_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1342_number_of_steps_to_reduce_a_number_to_zero/java/Solution1342_NumberOfStepsToReduceANumberToZero_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
