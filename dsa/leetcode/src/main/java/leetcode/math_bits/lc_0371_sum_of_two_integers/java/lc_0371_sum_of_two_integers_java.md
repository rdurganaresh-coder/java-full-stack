<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #371 — Sum of Two Integers

### *Bit Manipulation & Math · Math, Bit Manipulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#371** | 🟡 Medium | Math, Bit Manipulation | [`Solution0371_SumOfTwoIntegers_Approach1.java`](./Solution0371_SumOfTwoIntegers_Approach1.java) · [`Solution0371_SumOfTwoIntegers_Approach2.java`](./Solution0371_SumOfTwoIntegers_Approach2.java) | [Open Problem](https://leetcode.com/problems/sum-of-two-integers/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given two integers `a` and `b`, return _the sum of the two integers without using the operators_ `+` _and_ `-`.

**Example 1:**
    
    
    **Input:** a = 1, b = 2
    **Output:** 3
    

**Example 2:**
    
    
    **Input:** a = 2, b = 3
    **Output:** 5
    

**Constraints:**

  * `-1000 <= a, b <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: 🌀IN-DEPTH EXPLANATION🌃 | EASY-CLEAN SOLUTION✅| 💯BEATS 100⚡[PYTHON(masking)/C++/Java/JS]🍨 — [`Solution0371_SumOfTwoIntegers_Approach1.java`](./Solution0371_SumOfTwoIntegers_Approach1.java)

#### 📝 Explanation

**Intuition**

We need to add two integers without using `+` or `-`. This can be done using bitwise operations:
- XOR (`^`) computes the sum without carry.
>If we want to calculate the sum of a and b such that a and b has no common set bit, then a ^ b is same as a + b. So, we can say that a + b without carry = a ^ b.
- AND (`&`) followed by left shift (`<< 1`) computes the carry.
>To calculate the carry, we know that carry will only have the common set bits of a and b, shifted 1 place to the left. So, we can say that carry = (a & b) << 1.
- We repeat the process until there is no carry left.

>Handling negative numbers:
**In C++ and Java, integers are fixed-width (32-bit signed). Python, however, supports arbitrary precision, so we need masking to mimic 32-bit integer behavior.**

**Approach**

**Step 1: Compute Sum Without Carry Using XOR (`^`)**

- `XOR` (`^`) adds two numbers without considering the carry.
- This effectively adds bits where only one of them is `1`, while ignoring cases where both are `1` (which should generate a carry).

**Step 2: Compute the Carry Using AND (`&`) and Left Shift (`<< 1`)**

- `AND` (`&`) identifies positions where both bits are `1`, meaning a carry is needed.
- The result is then left-shifted (`<< 1`) to move the carry to the correct position for the next iteration.

**Step 3: Iterative Addition Until Carry Becomes Zero**

- Repeat the process while `b` (carry) is not `0`:
  1. Compute the carry: `(a & b) << 1`
  2. Compute the sum without carry: `a = a ^ b`
  3. Assign `b = carry` to process the carry in the next loop.

**Step 4: Return the Final Result**

- When `b` becomes `0`, `a` holds the final sum, which is returned.

**Complexity**

- **Time Complexity**: `O(log(max(a, b)))`
  Each iteration processes one bit, up to 32 iterations in the worst case.
- **Space Complexity**: `O(1)`

_Explanation source: [original post](https://leetcode.com/problems/sum-of-two-integers/solutions/6402773/)_

```java
import java.util.*;

public class Solution0371_SumOfTwoIntegers_Approach1 {
    public int getSum(int a, int b) {
        while (b != 0) {
            int carry = (a & b) << 1;
            a = a ^ b;
            b = carry; 
        }
        return a;
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0371_SumOfTwoIntegers_Approach2.java`](./Solution0371_SumOfTwoIntegers_Approach2.java)

```java
import java.util.*;

public class Solution0371_SumOfTwoIntegers_Approach2 {

    public int getSum(int a, int b) {
        while (b != 0) {
            int tmp = (a & b) << 1;
            a = (a ^ b);
            b = tmp;
        }
        return a;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0371_SumOfTwoIntegers_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0371_sum_of_two_integers/java/Solution0371_SumOfTwoIntegers_Approach1Test.java)
- [`Solution0371_SumOfTwoIntegers_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0371_sum_of_two_integers/java/Solution0371_SumOfTwoIntegers_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
