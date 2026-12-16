<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #137 — Single Number II

### *Bit Manipulation & Math · Array, Bit Manipulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#137** | 🟡 Medium | Array, Bit Manipulation | [`Solution0137_SingleNumberIi.java`](./Solution0137_SingleNumberIi.java) | [Open Problem](https://leetcode.com/problems/single-number-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array `nums` where every element appears **three times** except for one, which appears **exactly once**. _Find the single element and return it_.

You must implement a solution with a linear runtime complexity and use only constant extra space.

**Example 1:**
    
    
    **Input:** nums = [2,2,3,2]
    **Output:** 3
    

**Example 2:**
    
    
    **Input:** nums = [0,1,0,1,0,1,99]
    **Output:** 99
    

**Constraints:**

  * `1 <= nums.length <= 3 * 10^4`
  * `-2^31 <= nums[i] <= 2^31 - 1`
  * Each element in `nums` appears exactly **three times** except for one element which appears **once**.

---

## ☕ Java Solutions

### 💡 Approach 1: ✅ 🔥 0 ms Runtime Beats 100% User🔥||  Code Idea ✅ ||  Algorithm & Solving Step  ✅ || — [`Solution0137_SingleNumberIi.java`](./Solution0137_SingleNumberIi.java)

#### 📝 Explanation

**Core Idea**

Instead of counting occurrences of numbers, we count occurrences of **bits**.
- For each bit position (0 to 31), count how many times the bit is set (`1`) across all numbers in the array.
- If the count of a bit is not a multiple of 3, then the single number must have that bit set.

---

**Algorithm**

1. Use two variables, `ones` and `twos`, to track the bits appearing **once** and **twice**, respectively.
2. For every number in the array:
   - Update `ones` to hold the bits that have appeared once but not twice.
   - Update `twos` to hold the bits that have appeared twice but not three times.
   - Any bit that appears three times will automatically be cleared from both `ones` and `twos`.
3. At the end, `ones` will contain the bits of the number that appears only once.

---

**Key Bitwise Operations**

- `&`: Bitwise AND
- `~`: Bitwise NOT
- `|`: Bitwise OR
- `^`: Bitwise XOR

---

**Steps in Code**

1. Iterate through the array, updating `ones` and `twos`:
   - `ones = (ones ^ num) & ~twos`
   - `twos = (twos ^ num) & ~ones`
2. Return the value of `ones` after processing all numbers.

---

**Code Implementation**

**Java Solution**

---

**Explanation of Bit Logic**

1. **`ones` Update**:
   - `(ones ^ num)`: Adds the current number's bits to `ones`.
   - `& ~twos`: Ensures that any bit present in `twos` (appearing twice) is removed from `ones`.
2. **`twos` Update**:
   - `(twos ^ num)`: Adds the current number's bits to `twos`.
   - `& ~ones`: Ensures that any bit present in `ones` (appearing once) is removed from `twos`.
3. Bits that appear three times are cleared out from both `ones` and `twos`.

---

**Complexity**

- **Time Complexity**: \( O(n) \)
  - We process each number in the array exactly once.
- **Space Complexity**: \( O(1) \)
  - Only two integers (`ones` and `twos`) are used for bit tracking.

---

**Example Walkthrough** process**

**Input: `nums = [2,2,3,2]`**

1. Start with `ones = 0`, `twos = 0`.
2. Process `2`:
   - `ones = (0 ^ 2) & ~0 = 2`
   - `twos = (0 ^ 2) & ~2 = 0`
3. Process `2` again:
   - `ones = (2 ^ 2) & ~0 = 0`
   - `twos = (0 ^ 2) & ~0 = 2`
4. Process `2` again:
   - `ones = (0 ^ 2) & ~2 = 0`
   - `twos = (2 ^ 2) & ~0 = 0`
5. Process `3`:
   - `ones = (0 ^ 3) & ~0 = 3`
   - `twos = (0 ^ 3) & ~3 = 0`
6. Result: `ones = 3`

---

**Test Cases**

**Example 1**

**Example 2**

**C++ Solution**

---

**Python 3 Solution**

---

**Explanation for Both Implementations**

The logic remains consistent across languages:
- Use two variables (`ones` and `twos`) to track bits appearing once and twice.
- Use bitwise operations to efficiently handle the bit count and eliminate bits that appear three times.

_Explanation source: [original post](https://leetcode.com/problems/single-number-ii/solutions/6072211/)_

```java
import java.util.*;

public class Solution0137_SingleNumberIi {
 public int singleNumber(int[] nums) {
  int ones = 0, twos = 0;
  for (int num : nums) {
   ones = (ones ^ num) & ~twos;
   twos = (twos ^ num) & ~ones;
  }
  return ones;
 }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0137_SingleNumberIiTest.java`](../../../../../../test/java/leetcode/math_bits/lc_0137_single_number_ii/java/Solution0137_SingleNumberIiTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
