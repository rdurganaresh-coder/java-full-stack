<a id="top"></a>

[← Back to Backtracking](../../README.md)

<div align="center">

# 🧩 #89 — Gray Code

### *Backtracking · Math, Backtracking, Bit Manipulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#89** | 🟡 Medium | Math, Backtracking, Bit Manipulation | [`Solution0089_GrayCode_Approach1.java`](./Solution0089_GrayCode_Approach1.java) · [`Solution0089_GrayCode_Approach2.java`](./Solution0089_GrayCode_Approach2.java) | [Open Problem](https://leetcode.com/problems/gray-code/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

An **n-bit gray code sequence** is a sequence of `2^n` integers where:

  * Every integer is in the **inclusive** range `[0, 2^n - 1]`,
  * The first integer is `0`,
  * An integer appears **no more than once** in the sequence,
  * The binary representation of every pair of **adjacent** integers differs by **exactly one bit** , and
  * The binary representation of the **first** and **last** integers differs by **exactly one bit**.



Given an integer `n`, return _any valid**n-bit gray code sequence**_.

**Example 1:**
    
    
    **Input:** n = 2
    **Output:** [0,1,3,2]
    **Explanation:**
    The binary representation of [0,1,3,2] is [00,01,11,10].
    - 0 _0_ and 0 _1_ differ by one bit
    - _0_ 1 and _1_ 1 differ by one bit
    - 1 _1_ and 1 _0_ differ by one bit
    - _1_ 0 and _0_ 0 differ by one bit
    [0,2,3,1] is also a valid gray code sequence, whose binary representation is [00,10,11,01].
    - _0_ 0 and _1_ 0 differ by one bit
    - 1 _0_ and 1 _1_ differ by one bit
    - _1_ 1 and _0_ 1 differ by one bit
    - 0 _1_ and 0 _0_ differ by one bit
    

**Example 2:**
    
    
    **Input:** n = 1
    **Output:** [0,1]
    

**Constraints:**

  * `1 <= n <= 16`

---

## ☕ Java Solutions

### 💡 Approach 1: 🔥Simplest Logic Ever|🧠Crazy Explanation |⚡Defeats 100% Solutions[0ms] — [`Solution0089_GrayCode_Approach1.java`](./Solution0089_GrayCode_Approach1.java)

#### 📝 Explanation

**✅ Intuition**

**Gray Code** is a binary numeral system where **two successive values differ in only one bit**. This property is crucial in hardware design and encoding schemes to avoid transitional errors — especially in systems sensitive to signal changes.

Instead of brute-forcing combinations, we can directly generate the Gray code using a simple and elegant formula:

>> Gray(i)=i ⊕ (i/2)

where `i` is the integer value or an integer number

*or in code:*

This formula works because:

- The **most significant bit** (MSB) of the Gray code is the same as the MSB of the binary number.
- Every subsequent bit in the Gray code is computed by XOR'ing the current bit and the previous bit in the binary representation.
 (You might study this in any electronics related subject in your graduation or highh school.)

For example, converting binary `100110` to Gray code:
- Keep the first bit: `1`
- Then XOR each bit with the one before it:
  - `0 ⊕ 1 = 1`
  - `0 ⊕ 0 = 0`
  - `1 ⊕ 0 = 1`
  - `1 ⊕ 1 = 0`
  - `0 ⊕ 1 = 1`
- Final Gray code: `110101`

**-> Boom...Magic!!!**

The code `i ^ (i >> 1)` performs exactly this logic **in one step** using bitwise operations.
-

.

- Or we can just remeber that the formula to convert any number `i`(integer) to it's gray code equivalent is:

**Binary and Gray-Code Equivalnets**

**Example Dry-Run for your satisfaction**

---

**✅ Approach**

1. There are \(2^n\) values in the n-bit Gray code sequence.
2. For each number `i` from `0` to `2^n - 1`, calculate the corresponding Gray code using:

3. Collect all Gray codes into a datatype and return it.

---

**✅ Complexity**

- **Time complexity:**  O(2^n)

  We generate (2^n) Gray code values.

- **Space complexity:**  O(2^n)

  We store all results in a list/vector.

---

**✅ Code**

---

**💡 **Pro Tip (You'll find nowhere Else)**

 If you ever need to convert a Gray code *back to binary*, you can do it iteratively by XOR'ing all higher bits:

---

**📈 If you found this solution helpful, please UPVOTE!!**

**💡 If you found this solution helpful, please UPVOTE!!**

**✅ If you found this solution helpful, please UPVOTE!!**

_Explanation source: [original post](https://leetcode.com/problems/gray-code/solutions/6805603/)_

```java
import java.util.*;

public class Solution0089_GrayCode_Approach1 {
    public List<Integer> grayCode(int n) {
        int size = 1 << n;  // 2^n
        List<Integer> result = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            result.add(i ^ (i >> 1));
        }
        return result;
    }
}
```

### 💡 Approach 2: Easy to Understand | Clean Modular Arithmetic Solution [O(n)] | 10 languages - 100% beats — [`Solution0089_GrayCode_Approach2.java`](./Solution0089_GrayCode_Approach2.java)

#### 📝 Explanation

**Table of Contents**

[toc]

**Intuition**

The problem asks us to transform an array based on circular movement. My first thought is that finding the correct element for any index `i` is purely a math problem. We need to jump `nums[i]` steps from `i`. Since the array is circular, this is a classic application of modular arithmetic. The main challenge is simply handling negative numbers correctly so that we wrap around to the end of the array instead of accessing a negative index.

**Approach**

1.  **Initialize Result Array:** Create a new array `ans` of the same size `n` as the input.
2.  **Iterate:** Loop through every index `i` from `0` to `n-1`.
3.  **Calculate Circular Index:**
    * The target position is mathematically `i + nums[i]`.
    * In many languages (like Java, C++, C#), the `%` operator preserves the sign of the dividend (e.g., `-2 % 5 = -2`).
    * To ensure we always get a valid positive index, we use the standard formula: `((target % n) + n) % n`.
    * This formula handles both positive shifts (wrapping from end to start) and negative shifts (wrapping from start to end) correctly.
4.  **Assign:** Set `ans[i]` to the value of `nums` at this calculated index.

**Complexity**

- Time complexity: $$O(n)$$
  We iterate through the array exactly once, performing constant-time mathematical operations for each element.

- Space complexity: $$O(n)$$
  We use an additional array of size `n` to store the result.

_Explanation source: [original post](https://leetcode.com/problems/gray-code/solutions/7553992/)_

```java
import java.util.*;

public class Solution0089_GrayCode_Approach2 {
    public int[] constructTransformedArray(int[] nums) {
        int n = nums.length;
        int[] ans = new int[n];
        for (int i = 0; i < n; i++) {
            ans[i] = nums[((i + nums[i]) % n + n) % n];
        }
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0089_GrayCode_Approach1Test.java`](../../../../../../test/java/leetcode/backtracking/lc_0089_gray_code/java/Solution0089_GrayCode_Approach1Test.java)
- [`Solution0089_GrayCode_Approach2Test.java`](../../../../../../test/java/leetcode/backtracking/lc_0089_gray_code/java/Solution0089_GrayCode_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
