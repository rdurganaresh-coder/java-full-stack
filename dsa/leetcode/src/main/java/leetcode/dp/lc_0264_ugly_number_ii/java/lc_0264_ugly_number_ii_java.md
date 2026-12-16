<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #264 — Ugly Number II

### *Dynamic Programming · Hash Table, Math, Dynamic Programming, Heap (Priority Queue)*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#264** | 🟡 Medium | Hash Table, Math, Dynamic Programming, Heap (Priority Queue) | [`Solution0264_UglyNumberIi_Approach1.java`](./Solution0264_UglyNumberIi_Approach1.java) · [`Solution0264_UglyNumberIi_Approach2.java`](./Solution0264_UglyNumberIi_Approach2.java) · [`Solution0264_UglyNumberIi_Approach3.java`](./Solution0264_UglyNumberIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/ugly-number-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

An **ugly number** is a positive integer whose prime factors are limited to `2`, `3`, and `5`.

Given an integer `n`, return _the_ `n^th` _**ugly number**_.

**Example 1:**
    
    
    **Input:** n = 10
    **Output:** 12
    **Explanation:** [1, 2, 3, 4, 5, 6, 8, 9, 10, 12] is the sequence of the first 10 ugly numbers.
    

**Example 2:**
    
    
    **Input:** n = 1
    **Output:** 1
    **Explanation:** 1 has no prime factors, therefore all of its prime factors are limited to 2, 3, and 5.
    

**Constraints:**

  * `1 <= n <= 1690`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0264_UglyNumberIi_Approach1.java`](./Solution0264_UglyNumberIi_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

The idea of this solution is from this page:http://www.geeksforgeeks.org/ugly-numbers/

The ugly-number sequence is 1, 2, 3, 4, 5, 6, 8, 9, 10, 12, 15, \u2026
because every number can only be divided by 2, 3, 5, one way to look at the sequence is to split the sequence to three groups as below:

    (1) 1\xd72, 2\xd72, 3\xd72, 4\xd72, 5\xd72, \u2026
    (2) 1\xd73, 2\xd73, 3\xd73, 4\xd73, 5\xd73, \u2026
    (3) 1\xd75, 2\xd75, 3\xd75, 4\xd75, 5\xd75, \u2026

We can find that every subsequence is the ugly-sequence itself (1, 2, 3, 4, 5, \u2026) multiply 2, 3, 5.

Then we use similar merge method as merge sort, to get every ugly number from the three subsequence.

Every step we choose the smallest one, and move one step after,including nums with same value.

Thanks for this author about this brilliant idea. Here is my java solution

    public class Solution {
        public int nthUglyNumber(int n) {
            int[] ugly = new int[n];
            ugly[0] = 1;
            int index2 = 0, index3 = 0, index5 = 0;
            int factor2 = 2, factor3 = 3, factor5 = 5;
            for(int i=1;i<n;i++){
                int min = Math.min(Math.min(factor2,factor3),factor5);
                ugly[i] = min;
                if(factor2 == min)
                    factor2 = 2*ugly[++index2];
                if(factor3 == min)
                    factor3 = 3*ugly[++index3];
                if(factor5 == min)
                    factor5 = 5*ugly[++index5];
            }
            return ugly[n-1];
        }
    }

_Explanation source: [original post](https://leetcode.com/problems/ugly-number-ii/solutions/69362/)_

```java
import java.util.*;

public class Solution0264_UglyNumberIi_Approach1 {

    public int nthUglyNumber(int n) {
        TreeSet<Long> uglyNumbersSet = new TreeSet<>(); // TreeSet to store potential ugly numbers
        uglyNumbersSet.add(1L); // Start with 1, the first ugly number
        // TreeSet automatically sorts elements in ascending order and does not
        // allow duplicate entries, just like a HashSet in python

        Long currentUgly = 1L;
        for (int i = 0; i < n; i++) {
            currentUgly = uglyNumbersSet.pollFirst(); // Get the smallest number from the set and remove it

            // Insert the next potential ugly numbers into the set
            uglyNumbersSet.add(currentUgly * 2);
            uglyNumbersSet.add(currentUgly * 3);
            uglyNumbersSet.add(currentUgly * 5);
        }

        return currentUgly.intValue(); // Return the nth ugly number
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0264_UglyNumberIi_Approach2.java`](./Solution0264_UglyNumberIi_Approach2.java)

```java
import java.util.*;

public class Solution0264_UglyNumberIi_Approach2 {

    public int nthUglyNumber(int n) {
        PriorityQueue<Long> minHeap = new PriorityQueue<>();
        Set<Long> seenNumbers = new HashSet<>(); // Set to avoid duplicates
        int[] primeFactors = { 2, 3, 5 }; // Factors for generating new ugly numbers

        minHeap.offer(1L);
        seenNumbers.add(1L);

        long currentUgly = 1L;
        for (int i = 0; i < n; i++) {
            currentUgly = minHeap.poll(); // Get the smallest number

            // Generate and push the next ugly numbers
            for (int prime : primeFactors) {
                long nextUgly = currentUgly * prime;
                if (seenNumbers.add(nextUgly)) { // Avoid duplicates
                    minHeap.offer(nextUgly);
                }
            }
        }

        return (int) currentUgly; // Return the nth ugly number
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution0264_UglyNumberIi_Approach3.java`](./Solution0264_UglyNumberIi_Approach3.java)

```java
import java.util.*;

public class Solution0264_UglyNumberIi_Approach3 {

    public int nthUglyNumber(int n) {
        int[] uglyNumbers = new int[n]; // DP array to store ugly numbers
        uglyNumbers[0] = 1; // The first ugly number is 1

        // Three pointers for the multiples of 2, 3, and 5
        int indexMultipleOf2 = 0, indexMultipleOf3 = 0, indexMultipleOf5 = 0;
        int nextMultipleOf2 = 2, nextMultipleOf3 = 3, nextMultipleOf5 = 5;

        // Generate ugly numbers until we reach the nth one
        for (int i = 1; i < n; i++) {
            // Find the next ugly number as the minimum of the next multiples
            int nextUglyNumber = Math.min(
                nextMultipleOf2,
                Math.min(nextMultipleOf3, nextMultipleOf5)
            );
            uglyNumbers[i] = nextUglyNumber;

            // Update the corresponding pointer and next multiple
            if (nextUglyNumber == nextMultipleOf2) {
                indexMultipleOf2++;
                nextMultipleOf2 = uglyNumbers[indexMultipleOf2] * 2;
            }
            if (nextUglyNumber == nextMultipleOf3) {
                indexMultipleOf3++;
                nextMultipleOf3 = uglyNumbers[indexMultipleOf3] * 3;
            }
            if (nextUglyNumber == nextMultipleOf5) {
                indexMultipleOf5++;
                nextMultipleOf5 = uglyNumbers[indexMultipleOf5] * 5;
            }
        }

        return uglyNumbers[n - 1]; // Return the nth ugly number
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0264_UglyNumberIi_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0264_ugly_number_ii/java/Solution0264_UglyNumberIi_Approach1Test.java)
- [`Solution0264_UglyNumberIi_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0264_ugly_number_ii/java/Solution0264_UglyNumberIi_Approach2Test.java)
- [`Solution0264_UglyNumberIi_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_0264_ugly_number_ii/java/Solution0264_UglyNumberIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
