<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #565 — Array Nesting

### *Arrays, Hashing & Greedy · Array, Depth-First Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#565** | 🟡 Medium | Array, Depth-First Search | [`Solution0565_ArrayNesting_Approach1.java`](./Solution0565_ArrayNesting_Approach1.java) · [`Solution0565_ArrayNesting_Approach2.java`](./Solution0565_ArrayNesting_Approach2.java) · [`Solution0565_ArrayNesting_Approach3.java`](./Solution0565_ArrayNesting_Approach3.java) | [Open Problem](https://leetcode.com/problems/array-nesting/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums` of length `n` where `nums` is a permutation of the numbers in the range `[0, n - 1]`.

You should build a set `s[k] = {nums[k], nums[nums[k]], nums[nums[nums[k]]], ... }` subjected to the following rule:

  * The first element in `s[k]` starts with the selection of the element `nums[k]` of `index = k`.
  * The next element in `s[k]` should be `nums[nums[k]]`, and then `nums[nums[nums[k]]]`, and so on.
  * We stop adding right before a duplicate element occurs in `s[k]`.



Return _the longest length of a set_ `s[k]`.

**Example 1:**
    
    
    **Input:** nums = [5,4,0,3,1,6,2]
    **Output:** 4
    **Explanation:** 
    nums[0] = 5, nums[1] = 4, nums[2] = 0, nums[3] = 3, nums[4] = 1, nums[5] = 6, nums[6] = 2.
    One of the longest sets s[k]:
    s[0] = {nums[0], nums[5], nums[6], nums[2]} = {5, 6, 2, 0}
    

**Example 2:**
    
    
    **Input:** nums = [0,1,2]
    **Output:** 1
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `0 <= nums[i] < nums.length`
  * All the values of `nums` are **unique**.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0565_ArrayNesting_Approach1.java`](./Solution0565_ArrayNesting_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

The main idea is to check for every index and keep count of the distinct elements which is donw by using HashSet.

Result: TLE in last 3 test cases.

Observation: We can use a single HashSet for the entire operation. Since there are elements from 0 to (n - 1) so overlapping indexes can be avoided by keeping track of the number of times insertion is done. The implementation is given below.

Result : Accepted.

_Explanation source: [original post](https://leetcode.com/problems/array-nesting/solutions/1439808/)_

```java
import java.util.*;

public class Solution0565_ArrayNesting_Approach1 {
    public int arrayNesting(int[] nums) {
        int res = 0;
        for (int i = 0; i < nums.length; i++) {
            int start = nums[i], count = 0;
            do {
                start = nums[start];
                count++;
            }
            while (start != nums[i]);
            res = Math.max(res, count);

        }
        return res;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0565_ArrayNesting_Approach2.java`](./Solution0565_ArrayNesting_Approach2.java)

```java
import java.util.*;

public class Solution0565_ArrayNesting_Approach2 {
    public int arrayNesting(int[] nums) {
        boolean[] visited = new boolean[nums.length];
        int res = 0;
        for (int i = 0; i < nums.length; i++) {
            if (!visited[i]) {
                int start = nums[i], count = 0;
                do {
                    start = nums[start];
                    count++;
                    visited[start] = true;
                }
                while (start != nums[i]);
                res = Math.max(res, count);
            }
        }
        return res;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution0565_ArrayNesting_Approach3.java`](./Solution0565_ArrayNesting_Approach3.java)

```java
import java.util.*;

public class Solution0565_ArrayNesting_Approach3 {
    public int arrayNesting(int[] nums) {
        int res = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != Integer.MAX_VALUE) {
                int start = nums[i], count = 0;
                while (nums[start] != Integer.MAX_VALUE) {
                    int temp = start;
                    start = nums[start];
                    count++;
                    nums[temp] = Integer.MAX_VALUE;
                }
                res = Math.max(res, count);
            }
        }
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0565_ArrayNesting_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_0565_array_nesting/java/Solution0565_ArrayNesting_Approach1Test.java)
- [`Solution0565_ArrayNesting_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_0565_array_nesting/java/Solution0565_ArrayNesting_Approach2Test.java)
- [`Solution0565_ArrayNesting_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_0565_array_nesting/java/Solution0565_ArrayNesting_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
