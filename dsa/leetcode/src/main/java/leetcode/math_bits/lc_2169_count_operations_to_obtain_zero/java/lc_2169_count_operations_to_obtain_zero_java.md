<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2169 — Count Operations to Obtain Zero

### *Bit Manipulation & Math · Math, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2169** | 🟢 Easy | Math, Simulation | [`Solution2169_CountOperationsToObtainZero_Approach1.java`](./Solution2169_CountOperationsToObtainZero_Approach1.java) · [`Solution2169_CountOperationsToObtainZero_Approach2.java`](./Solution2169_CountOperationsToObtainZero_Approach2.java) · [`Solution2169_CountOperationsToObtainZero_Approach3.java`](./Solution2169_CountOperationsToObtainZero_Approach3.java) | [Open Problem](https://leetcode.com/problems/count-operations-to-obtain-zero/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two **non-negative** integers `num1` and `num2`.

In one **operation** , if `num1 >= num2`, you must subtract `num2` from `num1`, otherwise subtract `num1` from `num2`.

  * For example, if `num1 = 5` and `num2 = 4`, subtract `num2` from `num1`, thus obtaining `num1 = 1` and `num2 = 4`. However, if `num1 = 4` and `num2 = 5`, after one operation, `num1 = 4` and `num2 = 1`.



Return _the**number of operations** required to make either_ `num1 = 0` _or_ `num2 = 0`.

**Example 1:**
    
    
    **Input:** num1 = 2, num2 = 3
    **Output:** 3
    **Explanation:** 
    - Operation 1: num1 = 2, num2 = 3. Since num1 < num2, we subtract num1 from num2 and get num1 = 2, num2 = 3 - 2 = 1.
    - Operation 2: num1 = 2, num2 = 1. Since num1 > num2, we subtract num2 from num1.
    - Operation 3: num1 = 1, num2 = 1. Since num1 == num2, we subtract num2 from num1.
    Now num1 = 0 and num2 = 1. Since num1 == 0, we do not need to perform any further operations.
    So the total number of operations required is 3.
    

**Example 2:**
    
    
    **Input:** num1 = 10, num2 = 10
    **Output:** 1
    **Explanation:** 
    - Operation 1: num1 = 10, num2 = 10. Since num1 == num2, we subtract num2 from num1 and get num1 = 10 - 10 = 0.
    Now num1 = 0 and num2 = 10. Since num1 == 0, we are done.
    So the total number of operations required is 1.
    

**Constraints:**

  * `0 <= num1, num2 <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2169_CountOperationsToObtainZero_Approach1.java`](./Solution2169_CountOperationsToObtainZero_Approach1.java)

```java
import java.util.*;

public class Solution2169_CountOperationsToObtainZero_Approach1 {

    public int countOperations(int num1, int num2) {
        int res = 0; // total number of subtraction operations
        while (num1 != 0 && num2 != 0) {
            // each step of the Euclidean algorithm
            res += num1 / num2;
            num1 %= num2;
            // swap two numbers
            int temp = num1;
            num1 = num2;
            num2 = temp;
        }
        return res;
    }
}
```

### 💡 Approach 2: ☠️Beats 100%☠️ Super Easy Explanation using maths (GCD)🔥🔥 — [`Solution2169_CountOperationsToObtainZero_Approach2.java`](./Solution2169_CountOperationsToObtainZero_Approach2.java)

#### 📝 Explanation

**Intuition**

This problem is mathematically similar to the Euclidean Algorithm used to find the greatest common divisor (GCD).
In each step, we replace the larger number with its remainder when divided by the smaller number, and we count how many subtractions (or operations) that represents.

Instead of repeatedly subtracting n2 from n1 one by one, we use integer division n1 / n2 to count how many times we can subtract it in a single step — optimizing the process.

**Approach**

Initialize a counter c = 0.

While both numbers are positive:

Add n1 / n2 to the count — this represents how many operations it would take to reduce n1 by repeatedly subtracting n2.

Update n1 = n1 % n2 (similar to the Euclidean step).

Swap n1 and n2 so the next step always deals with the larger number first.

When either number becomes 0, stop and return the count.

**Complexity**

- Time complexity:
O(log(min(num1,num2))) — same as the Euclidean algorithm.

- Space complexity:
O(1)

_Explanation source: [original post](https://leetcode.com/problems/count-operations-to-obtain-zero/solutions/7336262/)_

```java
import java.util.*;

public class Solution2169_CountOperationsToObtainZero_Approach2 {
    public int countOperations(int n1, int n2) {
        int c = 0;
        while (n1 > 0 && n2 > 0) {
            c += n1 / n2;
            n1 %= n2;
            // swap num1 and num2
            int temp = n1;
            n1 = n2;
            n2 = temp;
        }
        return c;
    }
}
```

### 💡 Approach 3: ⚡️Solution of the Day || 🎯99.95% Beats || ✅Simple Explanation — [`Solution2169_CountOperationsToObtainZero_Approach3.java`](./Solution2169_CountOperationsToObtainZero_Approach3.java)

#### 📝 Explanation

**Approach**

1. Initialize a counter count = 0.
1. Loop until either num1 or num2 becomes 0.
1. In each step:
    - If num1 >= num2, subtract num2 from num1.
    - Otherwise, subtract num1 from num2.
1. Increment the counter after every subtraction.
1. Return the total count once one of the numbers becomes zero.

**Complexity**

- Time complexity:
O(Min(Num1,Num2))

- Space complexity:
O(1)

_Explanation source: [original post](https://leetcode.com/problems/count-operations-to-obtain-zero/solutions/7336378/)_

```java
import java.util.*;

public class Solution2169_CountOperationsToObtainZero_Approach3 {
    public int countOperations(int a, int b) {
        return (a == 0 || b == 0) ? 0 : a / b + countOperations(b, a % b);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2169_CountOperationsToObtainZero_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2169_count_operations_to_obtain_zero/java/Solution2169_CountOperationsToObtainZero_Approach1Test.java)
- [`Solution2169_CountOperationsToObtainZero_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2169_count_operations_to_obtain_zero/java/Solution2169_CountOperationsToObtainZero_Approach2Test.java)
- [`Solution2169_CountOperationsToObtainZero_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2169_count_operations_to_obtain_zero/java/Solution2169_CountOperationsToObtainZero_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
