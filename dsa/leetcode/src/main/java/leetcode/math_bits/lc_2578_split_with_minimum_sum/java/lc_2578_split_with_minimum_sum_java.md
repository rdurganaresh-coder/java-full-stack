<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2578 — Split With Minimum Sum

### *Bit Manipulation & Math · Math, Greedy, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2578** | 🟢 Easy | Math, Greedy, Sorting | [`Solution2578_SplitWithMinimumSum.java`](./Solution2578_SplitWithMinimumSum.java) | [Open Problem](https://leetcode.com/problems/split-with-minimum-sum/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a positive integer `num`, split it into two non-negative integers `num1` and `num2` such that:

  * The concatenation of `num1` and `num2` is a permutation of `num`. 
    * In other words, the sum of the number of occurrences of each digit in `num1` and `num2` is equal to the number of occurrences of that digit in `num`.
  * `num1` and `num2` can contain leading zeros.



Return _the**minimum** possible sum of_ `num1` _and_ `num2`.

**Notes:**

  * It is guaranteed that `num` does not contain any leading zeros.
  * The order of occurrence of the digits in `num1` and `num2` may differ from the order of occurrence of `num`.



**Example 1:**
    
    
    **Input:** num = 4325
    **Output:** 59
    **Explanation:** We can split 4325 so that num1 is 24 and num2 is 35, giving a sum of 59. We can prove that 59 is indeed the minimal possible sum.
    

**Example 2:**
    
    
    **Input:** num = 687
    **Output:** 75
    **Explanation:** We can split 687 so that num1 is 68 and num2 is 7, which would give an optimal sum of 75.
    

**Constraints:**

  * `10 <= num <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: 🌟🔥 Very Easy Java Solution - 100% BEATS ✅🚀💯 — [`Solution2578_SplitWithMinimumSum.java`](./Solution2578_SplitWithMinimumSum.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The goal is to split the given number into two integers such that their sum is minimized. To achieve the smallest sum, we should aim for the two numbers to be as balanced as possible in terms of magnitude. A key observation is that sorting the digits in ascending order helps us distribute smaller digits early, ensuring that neither of the two numbers grows too large.

By sorting the digits and distributing them alternately, we keep both numbers relatively small, leading to the minimum sum.
**Approach**

<!-- Describe your approach to solving the problem. -->
1.Convert the number to a list of digits → Extract digits from num and store them in an array.

2.Sort the digits in ascending order → This helps in forming the smallest possible numbers.

3.Distribute digits alternately → Assign digits to two numbers (num1 and num2) one by one.

4.Return the sum of the two numbers → Since they are formed optimally, their sum is minimized.
**Complexity**

- Time complexity: O(NLogN)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(N)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/split-with-minimum-sum/solutions/6594898/)_

```java
import java.util.*;

public class Solution2578_SplitWithMinimumSum {
    public int splitNum(int num) {
        // Convert the number to a character array
        char[] arr = String.valueOf(num).toCharArray();
        
        // Sort the array to get digits in ascending order
        Arrays.sort(arr);
        
        int num1 = 0, num2 = 0, n = arr.length;
        
        // Distribute digits alternatively into num1 and num2
        for (int i = 0, j = 1; i < n; i += 2, j += 2) {
            num1 = num1 * 10 + (arr[i] - '0');  // Add digit at even index to num1
            if (j < n)
                num2 = num2 * 10 + (arr[j] - '0');  // Add digit at odd index to num2
        }
        
        // Return the sum of both numbers
        return num1 + num2;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2578_SplitWithMinimumSumTest.java`](../../../../../../test/java/leetcode/math_bits/lc_2578_split_with_minimum_sum/java/Solution2578_SplitWithMinimumSumTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
