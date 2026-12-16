<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2657 — Find the Prefix Common Array of Two Arrays

### *Bit Manipulation & Math · Array, Hash Table, Bit Manipulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2657** | 🟡 Medium | Array, Hash Table, Bit Manipulation | [`Solution2657_FindThePrefixCommonArrayOfTwoArrays_Approach1.java`](./Solution2657_FindThePrefixCommonArrayOfTwoArrays_Approach1.java) · [`Solution2657_FindThePrefixCommonArrayOfTwoArrays_Approach2.java`](./Solution2657_FindThePrefixCommonArrayOfTwoArrays_Approach2.java) · [`Solution2657_FindThePrefixCommonArrayOfTwoArrays_Approach3.java`](./Solution2657_FindThePrefixCommonArrayOfTwoArrays_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-the-prefix-common-array-of-two-arrays/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two **0-indexed** integer**** permutations `A` and `B` of length `n`.

A **prefix common array** of `A` and `B` is an array `C` such that `C[i]` is equal to the count of numbers that are present at or before the index `i` in both `A` and `B`.

Return _the**prefix common array** of _`A` _and_`B`.

A sequence of `n` integers is called a **permutation** if it contains all integers from `1` to `n` exactly once.

**Example 1:**
    
    
    **Input:** A = [1,3,2,4], B = [3,1,2,4]
    **Output:** [0,2,3,4]
    **Explanation:** At i = 0: no number is common, so C[0] = 0.
    At i = 1: 1 and 3 are common in A and B, so C[1] = 2.
    At i = 2: 1, 2, and 3 are common in A and B, so C[2] = 3.
    At i = 3: 1, 2, 3, and 4 are common in A and B, so C[3] = 4.
    

**Example 2:**
    
    
    **Input:** A = [2,3,1], B = [3,1,2]
    **Output:** [0,1,3]
    **Explanation:** At i = 0: no number is common, so C[0] = 0.
    At i = 1: only 3 is common in A and B, so C[1] = 1.
    At i = 2: 1, 2, and 3 are common in A and B, so C[2] = 3.
    

**Constraints:**

  * `1 <= A.length == B.length == n <= 50`
  * `1 <= A[i], B[i] <= n`
  * `It is guaranteed that A and B are both a permutation of n integers.`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2657_FindThePrefixCommonArrayOfTwoArrays_Approach1.java`](./Solution2657_FindThePrefixCommonArrayOfTwoArrays_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**🚀 2657. Find the Prefix Common Array of Two Arrays | Intuition + Two Approaches**

**🔍 Intuition**

To find the prefix common array \( C[i] \), we need to count how many numbers are common in \( A \) and \( B \) up to index \( i \).

Key observations:
1. Both \( A \) and \( B \) are permutations, meaning all integers from \( 1 \) to \( n \) are present exactly once.
2. We can use an auxiliary structure to track which elements have been encountered in both arrays.

---

**🛠️ Approach 1: **Using a Frequency Array**

- Use an array \( {seen} \) of size \( n+1 \) to track numbers encountered in \( A \) and \( B \).
- For each index \( i \), check the current elements in \( A[i] \) and \( B[i] \).
- If an element is seen once, mark it. If seen twice, increment the common count.

---

**🔑 **Key Idea**

Track the occurrences of each number and update the common count when a number is seen twice.

**⏱️ **Complexity**

- **Time Complexity:** \( O(n) \), as we traverse the arrays once.
- **Space Complexity:** \( O(n) \), for the auxiliary array.

---

**🛠️ **Approach 2: Using Bitmasking**

Use a single integer bitmask to track numbers encountered in \( A \) and \( B \).
Each bit in the bitmask represents whether a number \( k \) (1-indexed) has been seen.
Check if the current numbers in \( A[i] \) and \( B[i] \) are already marked in the bitmask.

🔑 **Key Idea:**
Represent the presence of each number using bits in an integer. Update and count overlaps efficiently using bitwise operations.

⏱️ **Complexity:**
- **Time Complexity:** \( O(n) \), as we traverse the arrays once.
- **Space Complexity:** \( O(1) \), since the bitmask is a single integer.

🔄 **Comparison of Approaches**

| **Approach**         | **Advantages**                       | **Drawbacks**                        |
|-----------------------|---------------------------------------|---------------------------------------|
| **1. Frequency Array**| Simple to understand and implement.  | Requires \( O(n) \) extra space.      |
| **2. Bitmasking**     | Space-efficient with \( O(1) \) space.| Bitwise operations may seem complex. |

---

🏆 **Conclusion**
Both approaches solve the problem efficiently. If space optimization is important, go with **Approach 2 (Bitmasking)**. For readability and simplicity, **Approach 1** is a great choice.

_Explanation source: [original post](https://leetcode.com/problems/find-the-prefix-common-array-of-two-arrays/solutions/6276375/)_

```java
import java.util.*;

public class Solution2657_FindThePrefixCommonArrayOfTwoArrays_Approach1 {

    public int[] findThePrefixCommonArray(int[] A, int[] B) {
        int n = A.length;
        int[] prefixCommonArray = new int[n];

        // Loop through each index to calculate common elements for each prefix
        for (int currentIndex = 0; currentIndex < n; ++currentIndex) {
            int commonCount = 0;

            // Compare elements in A and B within the range of current prefix
            for (int aIndex = 0; aIndex <= currentIndex; ++aIndex) {
                for (int bIndex = 0; bIndex <= currentIndex; ++bIndex) {
                    // Check if elements match, and count if they do
                    if (A[aIndex] == B[bIndex]) {
                        ++commonCount;
                        break; // Prevent counting duplicates
                    }
                }
            }

            // Store the count of common elements for the current prefix
            prefixCommonArray[currentIndex] = commonCount;
        }

        // Return the final array with counts of common elements in each prefix
        return prefixCommonArray;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2657_FindThePrefixCommonArrayOfTwoArrays_Approach2.java`](./Solution2657_FindThePrefixCommonArrayOfTwoArrays_Approach2.java)

```java
import java.util.*;

public class Solution2657_FindThePrefixCommonArrayOfTwoArrays_Approach2 {

    public int[] findThePrefixCommonArray(int[] A, int[] B) {
        int n = A.length;
        int[] prefixCommonArray = new int[n];

        // Initialize sets to store elements from A and B
        Set<Integer> elementsInA = new HashSet<Integer>();
        Set<Integer> elementsInB = new HashSet<Integer>();

        // Iterate through the elements of both arrays
        for (int currentIndex = 0; currentIndex < n; ++currentIndex) {
            // Add current elements from A and B to respective sets
            elementsInA.add(A[currentIndex]);
            elementsInB.add(B[currentIndex]);

            int commonCount = 0;

            // Count common elements between the sets
            for (int element : elementsInA) {
                if (elementsInB.contains(element)) {
                    ++commonCount;
                }
            }

            // Store the count of common elements for the current prefix
            prefixCommonArray[currentIndex] = commonCount;
        }

        // Return the final array with counts of common elements in each prefix
        return prefixCommonArray;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution2657_FindThePrefixCommonArrayOfTwoArrays_Approach3.java`](./Solution2657_FindThePrefixCommonArrayOfTwoArrays_Approach3.java)

```java
import java.util.*;

public class Solution2657_FindThePrefixCommonArrayOfTwoArrays_Approach3 {

    public int[] findThePrefixCommonArray(int[] A, int[] B) {
        int n = A.length;
        int[] prefixCommonArray = new int[n];
        int[] frequency = new int[n + 1];
        int commonCount = 0;

        // Iterate through the elements of both arrays
        for (int currentIndex = 0; currentIndex < n; ++currentIndex) {
            // Increment frequency of current elements in A and B
            // Check if the element in A has appeared before (common in prefix)
            frequency[A[currentIndex]] += 1;
            if (frequency[A[currentIndex]] == 2) ++commonCount;

            // Check if the element in B has appeared before (common in prefix)
            frequency[B[currentIndex]] += 1;
            if (frequency[B[currentIndex]] == 2) ++commonCount;

            // Store the count of common elements for the current prefix
            prefixCommonArray[currentIndex] = commonCount;
        }

        // Return the final array with counts of common elements in each prefix
        return prefixCommonArray;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2657_FindThePrefixCommonArrayOfTwoArrays_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2657_find_the_prefix_common_array_of_two_arrays/java/Solution2657_FindThePrefixCommonArrayOfTwoArrays_Approach1Test.java)
- [`Solution2657_FindThePrefixCommonArrayOfTwoArrays_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2657_find_the_prefix_common_array_of_two_arrays/java/Solution2657_FindThePrefixCommonArrayOfTwoArrays_Approach2Test.java)
- [`Solution2657_FindThePrefixCommonArrayOfTwoArrays_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2657_find_the_prefix_common_array_of_two_arrays/java/Solution2657_FindThePrefixCommonArrayOfTwoArrays_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
