<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #926 — Flip String to Monotone Increasing

### *Dynamic Programming · String, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#926** | 🟡 Medium | String, Dynamic Programming | [`Solution0926_FlipStringToMonotoneIncreasing.java`](./Solution0926_FlipStringToMonotoneIncreasing.java) | [Open Problem](https://leetcode.com/problems/flip-string-to-monotone-increasing/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A binary string is monotone increasing if it consists of some number of `0`'s (possibly none), followed by some number of `1`'s (also possibly none).

You are given a binary string `s`. You can flip `s[i]` changing it from `0` to `1` or from `1` to `0`.

Return _the minimum number of flips to make_`s` _monotone increasing_.

**Example 1:**
    
    
    **Input:** s = "00110"
    **Output:** 1
    **Explanation:** We flip the last digit to get 00111.
    

**Example 2:**
    
    
    **Input:** s = "010110"
    **Output:** 2
    **Explanation:** We flip to get 011111, or alternatively 000111.
    

**Example 3:**
    
    
    **Input:** s = "00011000"
    **Output:** 2
    **Explanation:** We flip to get 00000000.
    

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s[i]` is either `'0'` or `'1'`.

---

## ☕ Java Solutions

### 💡 Approach 1: Simple Explanation With Images || O(n) time, O(1) Space — [`Solution0926_FlipStringToMonotoneIncreasing.java`](./Solution0926_FlipStringToMonotoneIncreasing.java)

#### 📝 Explanation

**Intuition**

How about we think about the cost and gain? As we go from left to right, the zeroes we get are our costs and the ones we get are our gains.
<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

We will first store the count of zeroes. Then from left to right we will decrease the count of `zeroes` if we find any '0'. We will also increase the count of `ones` if we find any '1'.

After each iteration we will calculate the minimum of `zeroes + ones`. The minimum count of zeroes and ones count is the answer.

**Algorithm**

- Initialize variables `zeroes` and `ones` to 0.
- First, we need to keep the count of the zeroes. We will determine it by iterating the loop.
- Initialize variable `output` equals to `zeores`.
- Now, iterate the loop again. While Iterating:
    - Decrease the count of `zeroes` if '0' is found.
    - Increase the count of `ones` if '1' is found.
    - after each calculations, we determine the output. The output will be the minimum value. So, we do `output = Math.min(output, zeroes+ones)`.
- Return the `output`.

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: $$O(n)$$
Actually, it is $$O(n + n)$$, because we iterate the loop twice. So, we can write, $$O(2n) = O(n)$$.
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
We haven't used any n length array or, string or any other datastructure. So, space is fixed and constant.
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/flip-string-to-monotone-increasing/solutions/3061841/)_

```java
import java.util.*;

public class Solution0926_FlipStringToMonotoneIncreasing {
    /**
     * Time Complexity: O(n) where n is the length of string s
     * - We iterate through the string twice, each taking O(n) time
     * 
     * Space Complexity: O(1)
     * - We only use a constant amount of extra space regardless of input size
     * - No additional data structures that scale with input
     */
    public int minFlipsMonoIncr(String s) {
        int zeroes = 0;
        int ones = 0;
        
        // First pass: count total zeroes
        for(char ch : s.toCharArray()){
            if(ch == '0'){
                zeroes++;
            }
        }
        
        int output = zeroes; // Initialize with flipping all zeroes to ones
        
        // Second pass: find minimum flips needed
        for(char ch : s.toCharArray()){
            if(ch == '0'){
                zeroes--; // One less zero to flip if we include this position in prefix
            }
            else if(ch == '1'){
                ones++; // Need to flip this one to zero if in prefix
            }
            output = Math.min(output, zeroes+ones);
        }
        
        return output;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0926_FlipStringToMonotoneIncreasingTest.java`](../../../../../../test/java/leetcode/dp/lc_0926_flip_string_to_monotone_increasing/java/Solution0926_FlipStringToMonotoneIncreasingTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
