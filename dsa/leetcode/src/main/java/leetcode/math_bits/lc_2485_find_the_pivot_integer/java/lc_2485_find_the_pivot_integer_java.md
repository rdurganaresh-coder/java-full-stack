<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2485 — Find the Pivot Integer

### *Bit Manipulation & Math · Math, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2485** | 🟢 Easy | Math, Prefix Sum | [`Solution2485_FindThePivotInteger_Approach1.java`](./Solution2485_FindThePivotInteger_Approach1.java) · [`Solution2485_FindThePivotInteger_Approach2.java`](./Solution2485_FindThePivotInteger_Approach2.java) · [`Solution2485_FindThePivotInteger_Approach3.java`](./Solution2485_FindThePivotInteger_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-the-pivot-integer/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a positive integer `n`, find the **pivot integer** `x` such that:

  * The sum of all elements between `1` and `x` inclusively equals the sum of all elements between `x` and `n` inclusively.



Return _the pivot integer_`x`. If no such integer exists, return `-1`. It is guaranteed that there will be at most one pivot index for the given input.

**Example 1:**
    
    
    **Input:** n = 8
    **Output:** 6
    **Explanation:** 6 is the pivot integer since: 1 + 2 + 3 + 4 + 5 + 6 = 6 + 7 + 8 = 21.
    

**Example 2:**
    
    
    **Input:** n = 1
    **Output:** 1
    **Explanation:** 1 is the pivot integer since: 1 = 1.
    

**Example 3:**
    
    
    **Input:** n = 4
    **Output:** -1
    **Explanation:** It can be proved that no such integer exist.
    

**Constraints:**

  * `1 <= n <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2485_FindThePivotInteger_Approach1.java`](./Solution2485_FindThePivotInteger_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

`1 \u2192 n` means sum from one to n.

1. Calculate the sum of integers.
- 1 to x = `x(x+1)/2`
- x to n = `(1 to n) - (1 to (x-1))`
- Equating both we get, `x^2= n(n+1)/2`

2. Find the square root of the `sum=n(n+1)/2`:

- Take the square root of the sum calculated in step 1 and store it in variable a.
- Check if the square root is an integer:
    - If the square root is an integer, it implies that the `pivot` point exists and that the sum of integers from `1` to that `pivot` point is equal to the sum of integers from the `pivot` point to
`n`
n.
    - We can check if the difference between the square root and its ceiling value (rounded up) is zero. If it is, it means the square root is an integer.
    - If the difference is zero, return the square root as the pivot integer.
    - If not, return -1, indicating that there\'s no valid pivot integer.

3. Return the result:

- If the square root is an integer, return it as the pivot integer.
- If not, return -1.

**Complexity**

- Time complexity: `O(1)`
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: `O(1)`
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Upvote the solution**

**Do checkout the video explanation if you are unable to understand**

_Explanation source: [original post](https://leetcode.com/problems/find-the-pivot-integer/solutions/4866663/)_

```java
import java.util.*;

public class Solution2485_FindThePivotInteger_Approach1 {
    public int pivotInteger(int n) {
        // Iterate through possible pivot values
        for (int i = 1; i <= n; i++) {
            int sumLeft = 0;
            int sumRight = 0;

            // Calculate the sum of elements on the left side of the pivot
            for (int j = 1; j <= i; j++) {
                sumLeft += j;
            }

            // Calculate the sum of elements on the right side of the pivot
            for (int k = i; k <= n; k++) {
                sumRight += k;
            }

            // Check if the sums on both sides are equal
            if (sumLeft == sumRight) {
                return i; // Return the pivot value if found
            }
        }

        return -1; // Return -1 if no pivot is found
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2485_FindThePivotInteger_Approach2.java`](./Solution2485_FindThePivotInteger_Approach2.java)

```java
import java.util.*;

public class Solution2485_FindThePivotInteger_Approach2 {
    public int pivotInteger(int n) {
        int leftValue = 1;
        int rightValue = n;
        int sumLeft = leftValue;
        int sumRight = rightValue;

        if (n == 1) return n;

        // Iterate until the pointers meet
        while (leftValue < rightValue) {
            // Adjust sums and pointers based on comparison
            if (sumLeft < sumRight) {
                sumLeft += ++leftValue;
            } else {
                sumRight += --rightValue;
            }

            // Check for pivot condition
            if (sumLeft == sumRight && leftValue + 1 == rightValue - 1) {
                return leftValue + 1;
            }
        }

        return -1; // Return -1 if no pivot is found
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution2485_FindThePivotInteger_Approach3.java`](./Solution2485_FindThePivotInteger_Approach3.java)

```java
import java.util.*;

public class Solution2485_FindThePivotInteger_Approach3 {
    public int pivotInteger(int n) {
        // Initialize left and right pointers for binary search
        int left = 1, right = n;
        
        // Calculate the total sum of the sequence
        int totalSum = n * (n + 1) / 2;

        // Binary search for the pivot point
        while (left < right) {
            // Calculate the mid-point
            int mid = (left + right) / 2;

            // Check if the difference between the square of mid and the total sum is negative
            if (mid * mid - totalSum < 0) {
                left = mid + 1; // Adjust the left bound if the sum is smaller
            } else {
                right = mid; // Adjust the right bound if the sum is equal or greater
            }
        }

        // Check if the square of the left pointer minus the total sum is zero
        if (left * left - totalSum == 0) {
            return left;
        } else {
            return -1;
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2485_FindThePivotInteger_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2485_find_the_pivot_integer/java/Solution2485_FindThePivotInteger_Approach1Test.java)
- [`Solution2485_FindThePivotInteger_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2485_find_the_pivot_integer/java/Solution2485_FindThePivotInteger_Approach2Test.java)
- [`Solution2485_FindThePivotInteger_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2485_find_the_pivot_integer/java/Solution2485_FindThePivotInteger_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
