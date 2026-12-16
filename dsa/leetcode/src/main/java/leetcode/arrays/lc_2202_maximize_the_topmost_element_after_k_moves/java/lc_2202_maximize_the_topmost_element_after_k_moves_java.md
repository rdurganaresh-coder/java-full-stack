<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2202 — Maximize the Topmost Element After K Moves

### *Arrays, Hashing & Greedy · Array, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2202** | 🟡 Medium | Array, Greedy | [`Solution2202_MaximizeTheTopmostElementAfterKMoves.java`](./Solution2202_MaximizeTheTopmostElementAfterKMoves.java) | [Open Problem](https://leetcode.com/problems/maximize-the-topmost-element-after-k-moves/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums` representing the contents of a **pile** , where `nums[0]` is the topmost element of the pile.

In one move, you can perform **either** of the following:

  * If the pile is not empty, **remove** the topmost element of the pile.
  * If there are one or more removed elements, **add** any one of them back onto the pile. This element becomes the new topmost element.



You are also given an integer `k`, which denotes the total number of moves to be made.

Return _the**maximum value** of the topmost element of the pile possible after **exactly**_ `k` _moves_. In case it is not possible to obtain a non-empty pile after `k` moves, return `-1`.

**Example 1:**
    
    
    **Input:** nums = [5,2,2,4,0,6], k = 4
    **Output:** 5
    **Explanation:**
    One of the ways we can end with 5 at the top of the pile after 4 moves is as follows:
    - Step 1: Remove the topmost element = 5. The pile becomes [2,2,4,0,6].
    - Step 2: Remove the topmost element = 2. The pile becomes [2,4,0,6].
    - Step 3: Remove the topmost element = 2. The pile becomes [4,0,6].
    - Step 4: Add 5 back onto the pile. The pile becomes [5,4,0,6].
    Note that this is not the only way to end with 5 at the top of the pile. It can be shown that 5 is the largest answer possible after 4 moves.
    

**Example 2:**
    
    
    **Input:** nums = [2], k = 1
    **Output:** -1
    **Explanation:** 
    In the first move, our only option is to pop the topmost element of the pile.
    Since it is not possible to obtain a non-empty pile after one move, we return -1.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `0 <= nums[i], k <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Easy Solution in Java — [`Solution2202_MaximizeTheTopmostElementAfterKMoves.java`](./Solution2202_MaximizeTheTopmostElementAfterKMoves.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

The idea is quite simple and straitforward based on observation:
1)when n==1
2)when n > 1
        1. when k > n
        2. when k == n
        3. when k < n

_Explanation source: [original post](https://leetcode.com/problems/maximize-the-topmost-element-after-k-moves/solutions/1844710/)_

```java
import java.util.*;

public class Solution2202_MaximizeTheTopmostElementAfterKMoves {
    public int maximumTop(int[] nums, int k) {
        if(k % 2 == 1 && nums.length == 1) return -1;
        int max = -1;
        if(k > nums.length){
            for(int num : nums)
                max = Math.max(max, num);
        }
        else{
            for(int i=0; i<k-1; i++)
                max = Math.max(max, nums[i]);
            if(k < nums.length) max = Math.max(max, nums[k]);
        }
        return max;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2202_MaximizeTheTopmostElementAfterKMovesTest.java`](../../../../../../test/java/leetcode/arrays/lc_2202_maximize_the_topmost_element_after_k_moves/java/Solution2202_MaximizeTheTopmostElementAfterKMovesTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
