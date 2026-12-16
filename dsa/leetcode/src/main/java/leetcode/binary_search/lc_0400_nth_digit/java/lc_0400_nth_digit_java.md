<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #400 — Nth Digit

### *Binary Search · Math, Binary Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#400** | 🟡 Medium | Math, Binary Search | [`Solution0400_NthDigit_Approach1.java`](./Solution0400_NthDigit_Approach1.java) · [`Solution0400_NthDigit_Approach2.java`](./Solution0400_NthDigit_Approach2.java) | [Open Problem](https://leetcode.com/problems/nth-digit/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer `n`, return the `n^th` digit of the infinite integer sequence `[1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, ...]`.

**Example 1:**
    
    
    **Input:** n = 3
    **Output:** 3
    

**Example 2:**
    
    
    **Input:** n = 11
    **Output:** 0
    **Explanation:** The 11^th digit of the sequence 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, ... is a 0, which is part of the number 10.
    

**Constraints:**

  * `1 <= n <= 2^31 - 1`

---

## ☕ Java Solutions

### 💡 Approach 1: Beats 100%🔥| Nth digit | Binary Search | Java | 0ms — [`Solution0400_NthDigit_Approach1.java`](./Solution0400_NthDigit_Approach1.java)

#### 📝 Explanation

**Intuition**

The problem asks us to find the n-th digit in the infinite sequence formed by concatenating all positive integers:
1 2 3 4 5 6 7 8 9 10 11 12 13 14 ...

At first, this looks like a simple string problem — but we obviously cannot build such a large sequence for big n (up to billions).
So, we need a way to mathematically locate which number and which digit corresponds to position n.

To do that, we observe a pattern in how digits are distributed:

1-digit numbers: 1 to 9 → 9 numbers → 9 digits total

2-digit numbers: 10 to 99 → 90 numbers → 180 digits total

3-digit numbers: 100 to 999 → 900 numbers → 2700 digits total

and so on...

Each group contributes a predictable number of digits, which helps us skip large chunks of the sequence without actually generating them.

**Approach**

1. Group the numbers by their digit length

    - All 1-digit numbers contribute 9 × 1 = 9 digits.
    - All 2-digit numbers contribute 90 × 2 = 180 digits.
    - All 3-digit numbers contribute 900 × 3 = 2700 digits.
    - Continue until we find the group that contains the n-th digit.

2. Skip complete groups
Subtract the total number of digits in each group from n until n falls inside one of these groups.
The group where n becomes less than or equal to the total digits of that group is the one that contains our target digit.

3. Find the exact number within that group
Once we know the group (say the 3-digit group), we can calculate which number within that group contains our n-th digit.

    - For example, if n is the 250th digit, we can divide (n - 1) by the number of digits per number in that group to find the offset.
    - Add this offset to the starting number of that group (like 100 for 3-digit numbers).

4. Find the exact digit within that number
The remainder from that division tells us which digit within that number we need.
    - For example, if the number is 120 and we need its first digit, that’s '1';
    if it’s the second digit, it’s '2'; and so on.

5. Return that digit
After locating both the number and the correct digit inside it, we can directly return the result.

**Complexity**

- Time complexity: O(log₁₀(n)) + O(1) = O(logn)
	​
- Space complexity: O(1)

_Explanation source: [original post](https://leetcode.com/problems/nth-digit/solutions/7302307/)_

```java
import java.util.*;

public class Solution0400_NthDigit_Approach1 {
    public int findNthDigit(int n){

        long digitlength = 1;
        int start = 1;
        int end = 9;

        // digitlength*end = digits between the particular range
        // 1-9 , 10-99 , 100-999
        while(n > digitlength*end){
            n -= digitlength*end;
            digitlength++;
            start*=10;
            end*=10;
        }

        start += (n-1)/digitlength;
        String number = String.valueOf(start); // Exact number

        int index = (int) ((n - 1) % digitlength); // Exact digit 
        return number.charAt(index) - '0';
    
    }
}
```

### 💡 Approach 2: easy java solution — [`Solution0400_NthDigit_Approach2.java`](./Solution0400_NthDigit_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/nth-digit/solutions/7505175/)_

```java
import java.util.*;

public class Solution0400_NthDigit_Approach2 {
    public int findNthDigit(int n) {
        long len=1,c=9,s=1;
        while(n>len*c){
        n-=len*c;
        len++;
        c*=10;
        s*=10;

    }
    s+=(n-1)/len;
    return String.valueOf(s).charAt((n-1)%(int)len)- '0';
}
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0400_NthDigit_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0400_nth_digit/java/Solution0400_NthDigit_Approach1Test.java)
- [`Solution0400_NthDigit_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0400_nth_digit/java/Solution0400_NthDigit_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
