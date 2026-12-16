<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1317 — Convert Integer to the Sum of Two No-Zero Integers

### *Bit Manipulation & Math · Math*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1317** | 🟢 Easy | Math | [`Solution1317_ConvertIntegerToTheSumOfTwoNoZeroIntegers_Approach1.java`](./Solution1317_ConvertIntegerToTheSumOfTwoNoZeroIntegers_Approach1.java) · [`Solution1317_ConvertIntegerToTheSumOfTwoNoZeroIntegers_Approach2.java`](./Solution1317_ConvertIntegerToTheSumOfTwoNoZeroIntegers_Approach2.java) · [`Solution1317_ConvertIntegerToTheSumOfTwoNoZeroIntegers_Approach3.java`](./Solution1317_ConvertIntegerToTheSumOfTwoNoZeroIntegers_Approach3.java) | [Open Problem](https://leetcode.com/problems/convert-integer-to-the-sum-of-two-no-zero-integers/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

**No-Zero integer** is a positive integer that **does not contain any`0`** in its decimal representation.

Given an integer `n`, return _a list of two integers_ `[a, b]` _where_ :

  * `a` and `b` are **No-Zero integers**.
  * `a + b = n`



The test cases are generated so that there is at least one valid solution. If there are many valid solutions, you can return any of them.

**Example 1:**
    
    
    **Input:** n = 2
    **Output:** [1,1]
    **Explanation:** Let a = 1 and b = 1.
    Both a and b are no-zero integers, and a + b = 2 = n.
    

**Example 2:**
    
    
    **Input:** n = 11
    **Output:** [2,9]
    **Explanation:** Let a = 2 and b = 9.
    Both a and b are no-zero integers, and a + b = 11 = n.
    Note that there are other valid answers as [8, 3] that can be accepted.
    

**Constraints:**

  * `2 <= n <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1317_ConvertIntegerToTheSumOfTwoNoZeroIntegers_Approach1.java`](./Solution1317_ConvertIntegerToTheSumOfTwoNoZeroIntegers_Approach1.java)

```java
import java.util.*;

public class Solution1317_ConvertIntegerToTheSumOfTwoNoZeroIntegers_Approach1 {

    public int[] getNoZeroIntegers(int n) {
        for (int A = 1; A < n; ++A) {
            int B = n - A;
            if (
                !String.valueOf(A).contains("0") &&
                !String.valueOf(B).contains("0")
            ) {
                return new int[] { A, B };
            }
        }
        return new int[0];
    }
}
```

### 💡 Approach 2: ✅ Simple & Clean | 📘 Easy Explanation | 🚀 Beats 100% | 🌱 Beginner-Friendly — [`Solution1317_ConvertIntegerToTheSumOfTwoNoZeroIntegers_Approach2.java`](./Solution1317_ConvertIntegerToTheSumOfTwoNoZeroIntegers_Approach2.java)

#### 📝 Explanation

**Intuition**

This problem asks us to split a given number n into two positive integers that don't contain the digit '0' in their decimal representation. We need to find two "no-zero" integers that sum to n. The approach is to try different splits systematically until we find a valid pair where neither number contains a zero digit.

**Approach**

We'll use a brute force search with validation:
1. **Helper function**: Create a function to check if a number contains the digit '0' by converting to string
2. **Systematic search**: Try all possible splits where i ranges from 1 to n-1, and j = n - i
3. **Validation**: For each pair (i, j), check if both numbers are "no-zero" integers
4. **Early return**: Return the first valid pair we find, as the problem guarantees a solution exists
5. **String-based check**: Use string conversion to easily detect the presence of '0' digit

This approach guarantees finding a solution since we systematically check all possible decompositions.

**Complexity**

- Time complexity: $$O(n \times \log n)$$
  We try O(n) pairs, and each digit check takes O(log n) time for string conversion and search.

- Space complexity: $$O(\log n)$$
  We create temporary strings for digit validation, where string length is proportional to log n.

**One - Liner Code**

_Explanation source: [original post](https://leetcode.com/problems/convert-integer-to-the-sum-of-two-no-zero-integers/solutions/7167008/)_

```java
import java.util.*;

public class Solution1317_ConvertIntegerToTheSumOfTwoNoZeroIntegers_Approach2 {
    public int[] getNoZeroIntegers(int n) {
        for (int i = 1; i < n; i++) {
            int j = n - i;
            if (!String.valueOf(i).contains("0") && !String.valueOf(j).contains("0")) {
                return new int[]{i, j};
            }
        }
        return new int[0];
    }
}
```

### 💡 Approach 3: 2 simple approaches — [`Solution1317_ConvertIntegerToTheSumOfTwoNoZeroIntegers_Approach3.java`](./Solution1317_ConvertIntegerToTheSumOfTwoNoZeroIntegers_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The problem requires us to find two integers that sum up to n and do not contain the digit 0 in their decimal representation. We want to break down the problem into smaller, manageable parts.

Start by trying each integer i from 1 to n-1. For each i, compute the complementary integer n - i.

Check if both i and n - i do not contain the digit 0.

Return the first such pair of integers where both meet this condition.

**Approach**

<!-- Describe your approach to solving the problem. -->
Iterate over all possible pairs: We iterate from 1 to n-1 (let's call this integer left), and compute the corresponding right = n - left. This guarantees that we are testing every possible pair of integers that sum up to n.

Check for zero digits: For each pair (left, right), we check if either of them contains the digit 0. This can be efficiently done by converting the integers to strings and checking if the string contains the character '0'.

Return the valid pair: The first valid pair (left, right) where neither of the numbers contains 0 is returned immediately. If no such pair exists, return an empty list or an array with a failure value ([-1, -1]).

----

1st approach as follows:
Here we use string function to check whether we do have a zero or not this takes approximately 1 msecs.

_Explanation source: [original post](https://leetcode.com/problems/convert-integer-to-the-sum-of-two-no-zero-integers/solutions/7167695/)_

```java
import java.util.*;

public class Solution1317_ConvertIntegerToTheSumOfTwoNoZeroIntegers_Approach3 {
    public int[] getNoZeroIntegers(int n) { 
        for(int i=1;i<n;i++)
        {
            int left = i;
            int right=n-left;
            if(!String.valueOf(left).contains("0")&&!String.valueOf(right).contains("0"))
            return new int[] {left,right};
        }
        return new int[0];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1317_ConvertIntegerToTheSumOfTwoNoZeroIntegers_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1317_convert_integer_to_the_sum_of_two_no_zero_integers/java/Solution1317_ConvertIntegerToTheSumOfTwoNoZeroIntegers_Approach1Test.java)
- [`Solution1317_ConvertIntegerToTheSumOfTwoNoZeroIntegers_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1317_convert_integer_to_the_sum_of_two_no_zero_integers/java/Solution1317_ConvertIntegerToTheSumOfTwoNoZeroIntegers_Approach2Test.java)
- [`Solution1317_ConvertIntegerToTheSumOfTwoNoZeroIntegers_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1317_convert_integer_to_the_sum_of_two_no_zero_integers/java/Solution1317_ConvertIntegerToTheSumOfTwoNoZeroIntegers_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
