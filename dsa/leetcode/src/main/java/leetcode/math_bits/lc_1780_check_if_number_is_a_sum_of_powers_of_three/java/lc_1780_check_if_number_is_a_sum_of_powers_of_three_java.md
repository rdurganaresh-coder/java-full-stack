<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1780 — Check if Number is a Sum of Powers of Three

### *Bit Manipulation & Math · Math*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1780** | 🟡 Medium | Math | [`Solution1780_CheckIfNumberIsASumOfPowersOfThree_Approach1.java`](./Solution1780_CheckIfNumberIsASumOfPowersOfThree_Approach1.java) · [`Solution1780_CheckIfNumberIsASumOfPowersOfThree_Approach2.java`](./Solution1780_CheckIfNumberIsASumOfPowersOfThree_Approach2.java) · [`Solution1780_CheckIfNumberIsASumOfPowersOfThree_Approach3.java`](./Solution1780_CheckIfNumberIsASumOfPowersOfThree_Approach3.java) | [Open Problem](https://leetcode.com/problems/check-if-number-is-a-sum-of-powers-of-three/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer `n`, return `true` _if it is possible to represent_`n` _as the sum of distinct powers of three._ Otherwise, return `false`.

An integer `y` is a power of three if there exists an integer `x` such that `y == 3^x`.

**Example 1:**
    
    
    **Input:** n = 12
    **Output:** true
    **Explanation:** 12 = 3^1 + 3^2
    

**Example 2:**
    
    
    **Input:** n = 91
    **Output:** true
    **Explanation:** 91 = 3^0 + 3^2 + 3^4
    

**Example 3:**
    
    
    **Input:** n = 21
    **Output:** false
    

**Constraints:**

  * `1 <= n <= 10^7`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1780_CheckIfNumberIsASumOfPowersOfThree_Approach1.java`](./Solution1780_CheckIfNumberIsASumOfPowersOfThree_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

This problem asks if we can represent a number as the sum of **distinct powers of three**. The key insight is to think about how numbers are represented in different number systems. When we represent a number in **base-3** (ternary), each position corresponds to a power of 3:
  - The rightmost digit represents $3^0$
  - The second digit from right represents $3^1$
  - The third digit represents $3^2$, and so on

For example, 91 in base-3 is 10101:
- 1×$3^0$ + 0×$3^1$ + 1×$3^2$ + 0×$3^3$ + 1×$3^4$ = 1 + 0 + 9 + 0 + 81 = 91

---

---

If we can only use distinct powers of three (use each power at most once), then we can only use digits 0 and 1 in our base-3 representation. We can never use digit 2, because that would mean using the same power of three twice.
**Approach**

- Convert the given integer n to base-3 representation
- Check if there are any `"2"` digits in this representation
- If there are no `"2"` digits, then we can represent the number as a sum of distinct powers of three

**Complexity**

- **Time complexity**: O(log n)

- **Space complexity**: O(1)

**Bonus**

---

_Explanation source: [original post](https://leetcode.com/problems/check-if-number-is-a-sum-of-powers-of-three/solutions/6492524/)_

```java
import java.util.*;

public class Solution1780_CheckIfNumberIsASumOfPowersOfThree_Approach1 {

    public boolean checkPowersOfThree(int n) {
        return checkPowersOfThreeHelper(0, n);
    }

    private boolean checkPowersOfThreeHelper(int power, int n) {
        // Base case: if n becomes 0, we have successfully formed the sum
        if (n == 0) return true;

        // If the current power of 3 exceeds n, we can't use it, so return false
        if (Math.pow(3, power) > n) return false;

        // Option 1: Include the current power of 3 and subtract it from n
        boolean addPower = checkPowersOfThreeHelper(
            power + 1,
            n - (int) Math.pow(3, power)
        );

        // Option 2: Skip the current power of 3 and try with the next power
        boolean skipPower = checkPowersOfThreeHelper(power + 1, n);

        // Return true if either option leads to a valid solution
        return addPower || skipPower;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1780_CheckIfNumberIsASumOfPowersOfThree_Approach2.java`](./Solution1780_CheckIfNumberIsASumOfPowersOfThree_Approach2.java)

```java
import java.util.*;

public class Solution1780_CheckIfNumberIsASumOfPowersOfThree_Approach2 {

    public boolean checkPowersOfThree(int n) {
        int power = 0;

        // Find the largest power that is smaller or equal to n
        while (Math.pow(3, power) <= n) {
            power++;
        }

        while (n > 0) {
            // Subtract current power from n
            if (n >= Math.pow(3, power)) {
                n -= (int) Math.pow(3, power);
            }
            // We cannot use the same power twice
            if (n >= Math.pow(3, power)) {
                return false;
            }
            // Move to the next lower power
            power--;
        }

        // n has reached 0
        return true;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1780_CheckIfNumberIsASumOfPowersOfThree_Approach3.java`](./Solution1780_CheckIfNumberIsASumOfPowersOfThree_Approach3.java)

```java
import java.util.*;

public class Solution1780_CheckIfNumberIsASumOfPowersOfThree_Approach3 {

    public boolean checkPowersOfThree(int n) {
        while (n > 0) {
            // Check if this power should be used twice
            if (n % 3 == 2) {
                return false;
            }
            // Divide n by 3 to move to the next greater power
            n /= 3;
        }
        // The ternary representation of n consists only of 0s and 1s
        return true;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1780_CheckIfNumberIsASumOfPowersOfThree_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1780_check_if_number_is_a_sum_of_powers_of_three/java/Solution1780_CheckIfNumberIsASumOfPowersOfThree_Approach1Test.java)
- [`Solution1780_CheckIfNumberIsASumOfPowersOfThree_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1780_check_if_number_is_a_sum_of_powers_of_three/java/Solution1780_CheckIfNumberIsASumOfPowersOfThree_Approach2Test.java)
- [`Solution1780_CheckIfNumberIsASumOfPowersOfThree_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1780_check_if_number_is_a_sum_of_powers_of_three/java/Solution1780_CheckIfNumberIsASumOfPowersOfThree_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
