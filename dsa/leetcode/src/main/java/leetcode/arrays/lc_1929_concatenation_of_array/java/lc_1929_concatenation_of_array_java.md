<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1929 — Concatenation of Array

### *Arrays, Hashing & Greedy · Array, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1929** | 🟢 Easy | Array, Simulation | [`Solution1929_ConcatenationOfArray_Approach1.java`](./Solution1929_ConcatenationOfArray_Approach1.java) · [`Solution1929_ConcatenationOfArray_Approach2.java`](./Solution1929_ConcatenationOfArray_Approach2.java) · [`Solution1929_ConcatenationOfArray_Approach3.java`](./Solution1929_ConcatenationOfArray_Approach3.java) | [Open Problem](https://leetcode.com/problems/concatenation-of-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array `nums` of length `n`, you want to create an array `ans` of length `2n` where `ans[i] == nums[i]` and `ans[i + n] == nums[i]` for `0 <= i < n` (**0-indexed**).

Specifically, `ans` is the **concatenation** of two `nums` arrays.

Return _the array_`ans`.

**Example 1:**
    
    
    **Input:** nums = [1,2,1]
    **Output:** [1,2,1,1,2,1]
    **Explanation:** The array ans is formed as follows:
    - ans = [nums[0],nums[1],nums[2],nums[0],nums[1],nums[2]]
    - ans = [1,2,1,1,2,1]

**Example 2:**
    
    
    **Input:** nums = [1,3,2,1]
    **Output:** [1,3,2,1,1,3,2,1]
    **Explanation:** The array ans is formed as follows:
    - ans = [nums[0],nums[1],nums[2],nums[3],nums[0],nums[1],nums[2],nums[3]]
    - ans = [1,3,2,1,1,3,2,1]
    

**Constraints:**

  * `n == nums.length`
  * `1 <= n <= 1000`
  * `1 <= nums[i] <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: 🚀 Best Optimal Solution | Easy Solution | Java | C++ | Python | JavaScript  — [`Solution1929_ConcatenationOfArray_Approach1.java`](./Solution1929_ConcatenationOfArray_Approach1.java)

#### 📝 Explanation

**🧠 Intuition**

We are given an array `nums`.

We need to create a new array:

That means:

---

**Example**

Result:

---

**⚙️ Approach (Using Modulo)**

**Key Idea**

We create a new array of size:

Now we need to fill it:

---

**🔥 Why `%` Works?**

---

**Example**

Loop:

Final:

---

**🔄 Algorithm**

1️⃣ Create new array:

2️⃣ Loop:

3️⃣ Fill:

---

**⏱️ Complexity Analysis**

**Time Complexity**

---

**Space Complexity**

(New array of size 2n)

---

**💻 Code**

---

**✅ Key Idea**

Use modulo:

to **repeat array indexing** and simulate concatenation efficiently.

_Explanation source: [original post](https://leetcode.com/problems/concatenation-of-array/solutions/7703094/)_

```java
import java.util.*;

public class Solution1929_ConcatenationOfArray_Approach1 {
    public int[] getConcatenation(int[] nums) {

        int ans[] = new int[nums.length * 2];

        for (int i = 0; i < ans.length; i++) {
            ans[i] = nums[i % nums.length];
        }

        return ans;
    }
}
```

### 💡 Approach 2: ⚡2 CLEAN SOLUTIONS🗝️| ✅language specific sol⏳ & universally implementable sol🌌)| BEATS 💯 — [`Solution1929_ConcatenationOfArray_Approach2.java`](./Solution1929_ConcatenationOfArray_Approach2.java)

#### 📝 Explanation

**Complexity**

- Time Complexity: `O(log x)`
- Space Complexity: `O(1)`

**WITHOUT USING LANGUAGE SPECIFIC FUCNTIONS**

_Explanation source: [original post](https://leetcode.com/problems/concatenation-of-array/solutions/6300687/)_

```java
import java.util.*;

public class Solution1929_ConcatenationOfArray_Approach2 {
    public int[] getConcatenation(int[] nums) {
        int n = nums.length;
        int[] result = new int[2 * n];
        
        System.arraycopy(nums, 0, result, 0, n);
        System.arraycopy(nums, 0, result, n, n);
        
        return result;
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution1929_ConcatenationOfArray_Approach3.java`](./Solution1929_ConcatenationOfArray_Approach3.java)

```java
import java.util.*;

public class Solution1929_ConcatenationOfArray_Approach3 {
    public int[] getConcatenation(int[] nums) {
        int[] ans = new int[nums.length*2];
        for(int i=0;i<nums.length;i++) {
            ans[i] = nums[i];
            ans[i+nums.length] = nums[i];
        }
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1929_ConcatenationOfArray_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_1929_concatenation_of_array/java/Solution1929_ConcatenationOfArray_Approach1Test.java)
- [`Solution1929_ConcatenationOfArray_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_1929_concatenation_of_array/java/Solution1929_ConcatenationOfArray_Approach2Test.java)
- [`Solution1929_ConcatenationOfArray_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_1929_concatenation_of_array/java/Solution1929_ConcatenationOfArray_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
