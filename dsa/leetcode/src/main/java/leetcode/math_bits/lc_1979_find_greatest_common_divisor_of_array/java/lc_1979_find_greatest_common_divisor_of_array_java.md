<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1979 — Find Greatest Common Divisor of Array

### *Bit Manipulation & Math · Array, Math, Number Theory, Euclidean Algorithm, Greatest Common Divisor*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1979** | 🟢 Easy | Array, Math, Number Theory, Euclidean Algorithm, Greatest Common Divisor | [`Solution1979_FindGreatestCommonDivisorOfArray_Approach1.java`](./Solution1979_FindGreatestCommonDivisorOfArray_Approach1.java) · [`Solution1979_FindGreatestCommonDivisorOfArray_Approach2.java`](./Solution1979_FindGreatestCommonDivisorOfArray_Approach2.java) · [`Solution1979_FindGreatestCommonDivisorOfArray_Approach3.java`](./Solution1979_FindGreatestCommonDivisorOfArray_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-greatest-common-divisor-of-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array `nums`, return****_the**greatest common divisor** of the smallest number and largest number in _`nums`.

The **greatest common divisor** of two numbers is the largest positive integer that evenly divides both numbers.

**Example 1:**
    
    
    **Input:** nums = [2,5,6,9,10]
    **Output:** 2
    **Explanation:**
    The smallest number in nums is 2.
    The largest number in nums is 10.
    The greatest common divisor of 2 and 10 is 2.
    

**Example 2:**
    
    
    **Input:** nums = [7,5,6,8,3]
    **Output:** 1
    **Explanation:**
    The smallest number in nums is 3.
    The largest number in nums is 8.
    The greatest common divisor of 3 and 8 is 1.
    

**Example 3:**
    
    
    **Input:** nums = [3,3]
    **Output:** 3
    **Explanation:**
    The smallest number in nums is 3.
    The largest number in nums is 3.
    The greatest common divisor of 3 and 3 is 3.
    

**Constraints:**

  * `2 <= nums.length <= 1000`
  * `1 <= nums[i] <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1979_FindGreatestCommonDivisorOfArray_Approach1.java`](./Solution1979_FindGreatestCommonDivisorOfArray_Approach1.java)

```java
import java.util.*;

public class Solution1979_FindGreatestCommonDivisorOfArray_Approach1 {

    public int findGCD(int[] nums) {
        int mx = Integer.MIN_VALUE;
        int mn = Integer.MAX_VALUE;
        for (int num : nums) {
            mn = Math.min(mn, num);
            mx = Math.max(mx, num);
        }
        return gcd(mx, mn);
    }

    private int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
}
```

### 💡 Approach 2: Eucledian Algorithm | explained everything about it, how it works and why | video solution available — [`Solution1979_FindGreatestCommonDivisorOfArray_Approach2.java`](./Solution1979_FindGreatestCommonDivisorOfArray_Approach2.java)

#### 📝 Explanation

**Intuition**

**steps**

1. iterate over the array and find the min element and the max element
2. return gcd(min,max)

**Eucledian algorithm**

example:
a=36 and b=24

code of Eucledian Algorithm:
iterative:

Recursive:

**if you have to understand about eucledian algorithm, please watch out the video.**

_Explanation source: [original post](https://leetcode.com/problems/find-greatest-common-divisor-of-array/solutions/8403991/)_

```java
import java.util.*;

public class Solution1979_FindGreatestCommonDivisorOfArray_Approach2 {
    public int findGCD(int[] nums) {
        int mn = 1001, mx = 0;

        for (int num : nums) {
            if (num < mn)
                mn = num;
            if (num > mx)
                mx = num;
        }

        return gcd(mn, mx);
    }

    private int gcd(int a, int b) {
        while (b != 0) {
            int rem = a % b;
            a = b;
            b = rem;
        }
        return a;
    }
}
```

### 💡 Approach 3: 0ms | Beats 100.00% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution1979_FindGreatestCommonDivisorOfArray_Approach3.java`](./Solution1979_FindGreatestCommonDivisorOfArray_Approach3.java)

#### 📝 Explanation

---

**Approach**

First, I scan the entire array once to find the smallest and largest numbers.

After I have both values, I use the Euclidean Algorithm.

The Euclidean Algorithm works like this:

* While the second number is not `0`,
* Replace the first number with the second.
* Replace the second number with the remainder of the first divided by the second.
* When the second number becomes `0`, the first number is the GCD.

Finally, I return that value.

---

_Explanation source: [original post](https://leetcode.com/problems/find-greatest-common-divisor-of-array/solutions/8404057/)_

```java
import java.util.*;

public class Solution1979_FindGreatestCommonDivisorOfArray_Approach3 {

    private int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }

        return a;
    }

    public int findGCD(int[] nums) {

        int min = nums[0];
        int max = nums[0];

        for (int num : nums) {
            min = Math.min(min, num);
            max = Math.max(max, num);
        }

        return gcd(min, max);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1979_FindGreatestCommonDivisorOfArray_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1979_find_greatest_common_divisor_of_array/java/Solution1979_FindGreatestCommonDivisorOfArray_Approach1Test.java)
- [`Solution1979_FindGreatestCommonDivisorOfArray_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1979_find_greatest_common_divisor_of_array/java/Solution1979_FindGreatestCommonDivisorOfArray_Approach2Test.java)
- [`Solution1979_FindGreatestCommonDivisorOfArray_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1979_find_greatest_common_divisor_of_array/java/Solution1979_FindGreatestCommonDivisorOfArray_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
