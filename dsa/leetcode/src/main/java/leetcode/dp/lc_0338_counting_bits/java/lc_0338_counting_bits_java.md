<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #338 — Counting Bits

### *Dynamic Programming · Dynamic Programming, Bit Manipulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#338** | 🟢 Easy | Dynamic Programming, Bit Manipulation | [`Solution0338_CountingBits_Approach1.java`](./Solution0338_CountingBits_Approach1.java) · [`Solution0338_CountingBits_Approach2.java`](./Solution0338_CountingBits_Approach2.java) | [Open Problem](https://leetcode.com/problems/counting-bits/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer `n`, return _an array_`ans` _of length_`n + 1` _such that for each_`i` __(`0 <= i <= n`)_,_`ans[i]`_is the**number of**_`1` _**'s** in the binary representation of _`i`.

Do not solve it with built-in functions (i.e., like `__builtin_popcount` in C++). 

**Example 1:**
    
    
    **Input:** n = 2
    **Output:** [0,1,1]
    **Explanation:**
    0 --> 0
    1 --> 1
    2 --> 10
    

**Example 2:**
    
    
    **Input:** n = 5
    **Output:** [0,1,1,2,1,2]
    **Explanation:**
    0 --> 0
    1 --> 1
    2 --> 10
    3 --> 11
    4 --> 100
    5 --> 101
    

**Constraints:**

  * `0 <= n <= 10^5`



**Follow up:**

  * It is very easy to come up with a solution with a runtime of `O(n log n)`. Can you do it in linear time `O(n)` and possibly in a single pass?

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】Time: O(n), Space: O(n) solution with Python, JavaScript, Java and C++ — [`Solution0338_CountingBits_Approach1.java`](./Solution0338_CountingBits_Approach1.java)

#### 📝 Explanation

**Intuition**

The most important idea to solve the question of counting the number of set bits (1s) in the binary representation of numbers from 0 to n is to recognize and utilize the pattern that relates the count of set bits in a number to the count of set bits in another number that is a power of 2. This concept allows you to optimize the counting process and avoid redundant calculations.

The key idea is to leverage dynamic programming and exploit the fact that a number i can be represented as the sum of a smaller number i - sub and 1. The value of sub is adjusted whenever i is a power of 2. This enables efficient counting of set bits by using the previously calculated counts for smaller numbers.

By following this approach, you can dramatically reduce the number of bit counting operations needed to solve the problem, making the algorithm more efficient and faster than naïve approaches that directly iterate through each bit of every number.

---

**Solution Video**

**[⭐️ Counting Bits video is available from here](https://youtu.be/24ieN85axOU)**

---

**Approach**

This is based on Python. Other might be differnt a bit

1. Initialize Variables and Data Structures:
   - Create a class named `Solution`.
   - Define a method within the class called `countBits`, which takes an integer `n` as an argument.
   - Create an array `dp` of length `(n + 1)` to store the count of set bits for numbers from 0 to `n`.
   - Initialize a variable `sub` with the value 1.

2. Iterate through Numbers:
   - Use a `for` loop to iterate over numbers from 1 to `n`, inclusive.

3. Determine Subsequence Reset:
   - Check if `sub` multiplied by 2 is equal to the current value of `i`.
   - If true, update the value of `sub` to be equal to `i`. This step is responsible for resetting the subsequence when the current number is a power of 2.

4. Count Set Bits:
   - Calculate the count of set bits for the current number by accessing `dp[i - sub]` and adding 1.
   - This step utilizes the fact that the count of set bits for a number `i` can be obtained by counting the set bits of the number `i - sub` and adding 1.

5. Store Result in dp Array:
   - Assign the calculated count of set bits for the current number to `dp[i]`.

6. Return Result:
   - After the loop completes, the `dp` array will contain the count of set bits for numbers from 0 to `n`.
   - Return the `dp` array as the final result of the `countBits` method.

In summary, the code implements a dynamic programming approach to count the number of set bits (1s) in the binary representation of numbers from 0 to `n`. It uses an array `dp` to store the results and calculates the count of set bits step by step, based on the idea of resetting subsequences at powers of 2.

**Complexity**

- Time complexity: O(n)

- Space complexity: O(n)

---

Thank you for reading my post.

---

How I Studied LeetCode as a Beginner (That Actually Worked)
**[⭐️ How to Use LeetCode Effectively video is available from here](https://youtu.be/bU_dXCOWHls)**

_Explanation source: [original post](https://leetcode.com/problems/counting-bits/solutions/6756593/)_

```java
import java.util.*;

public class Solution0338_CountingBits_Approach1 {
    public int[] countBits(int n) {
        int[] dp = new int[n + 1];
        int sub = 1;

        for (int i = 1; i <= n; i++) {
            if (sub * 2 == i) {
                sub = i;
            }

            dp[i] = dp[i - sub] + 1;
        }

        return dp;        
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0338_CountingBits_Approach2.java`](./Solution0338_CountingBits_Approach2.java)

```java
import java.util.*;

public class Solution0338_CountingBits_Approach2 {
    public int[] countBits(int n) {
        int res[] = new int[n + 1];
        for (int i = 1; i <= n; i++)
            res[i] = 1 + res[i & (i - 1)];
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0338_CountingBits_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0338_counting_bits/java/Solution0338_CountingBits_Approach1Test.java)
- [`Solution0338_CountingBits_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0338_counting_bits/java/Solution0338_CountingBits_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
