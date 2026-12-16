<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #457 — Circular Array Loop

### *Sliding Window & Two Pointers · Array, Hash Table, Two Pointers, Floyd's Cycle Finding Algorithm*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#457** | 🟡 Medium | Array, Hash Table, Two Pointers, Floyd's Cycle Finding Algorithm | [`Solution0457_CircularArrayLoop.java`](./Solution0457_CircularArrayLoop.java) | [Open Problem](https://leetcode.com/problems/circular-array-loop/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are playing a game involving a **circular** array of non-zero integers `nums`. Each `nums[i]` denotes the number of indices forward/backward you must move if you are located at index `i`:

  * If `nums[i]` is positive, move `nums[i]` steps **forward** , and
  * If `nums[i]` is negative, move `abs(nums[i])` steps **backward**.



Since the array is **circular** , you may assume that moving forward from the last element puts you on the first element, and moving backwards from the first element puts you on the last element.

A **cycle** in the array consists of a sequence of indices `seq` of length `k` where:

  * Following the movement rules above results in the repeating index sequence `seq[0] -> seq[1] -> ... -> seq[k - 1] -> seq[0] -> ...`
  * Every `nums[seq[j]]` is either **all positive** or **all negative**.
  * `k > 1`



Return `true` _if there is a**cycle** in _`nums` _, or_`false` _otherwise_.

**Example 1:**

![](./images/lc_0457_circular_array_loop_img1.jpg)
    
    
    **Input:** nums = [2,-1,1,2,2]
    **Output:** true
    **Explanation:** The graph shows how the indices are connected. White nodes are jumping forward, while red is jumping backward.
    We can see the cycle 0 --> 2 --> 3 --> 0 --> ..., and all of its nodes are white (jumping in the same direction).
    

**Example 2:**

![](./images/lc_0457_circular_array_loop_img2.jpg)
    
    
    **Input:** nums = [-1,-2,-3,-4,-5,6]
    **Output:** false
    **Explanation:** The graph shows how the indices are connected. White nodes are jumping forward, while red is jumping backward.
    The only cycle is of size 1, so we return false.
    

**Example 3:**

![](./images/lc_0457_circular_array_loop_img3.jpg)
    
    
    **Input:** nums = [1,-1,5,1,4]
    **Output:** true
    **Explanation:** The graph shows how the indices are connected. White nodes are jumping forward, while red is jumping backward.
    We can see the cycle 0 --> 1 --> 0 --> ..., and while it is of size > 1, it has a node jumping forward and a node jumping backward, so **it is not a cycle**.
    We can see the cycle 3 --> 4 --> 3 --> ..., and all of its nodes are white (jumping in the same direction).
    

**Constraints:**

  * `1 <= nums.length <= 5000`
  * `-1000 <= nums[i] <= 1000`
  * `nums[i] != 0`



**Follow up:** Could you solve it in `O(n)` time complexity and `O(1)` extra space complexity?

---

## ☕ Java Solutions

### 💡 Approach 1: 457. Circular Array Loop — [`Solution0457_CircularArrayLoop.java`](./Solution0457_CircularArrayLoop.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

Since the array is circular, moving forward from the end or backward from the start wraps around.
A valid cycle must:

move in only one direction (all positive or all negative),

have length > 1 (self-loop not allowed).

So we try to detect a cycle while ensuring these conditions.

**Approach**

<!-- Describe your approach to solving the problem. -->
1.For each index, use slow and fast pointers (Floyd’s cycle detection).

2.Decide the direction using the starting element.

3.Move pointers using circular index calculation:
(i + nums[i]) % n

Break if:

4.direction changes,

5.a single-element loop is found.

6.If slow == fast, a valid cycle exists.

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
O(N)

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
O(1)

_Explanation source: [original post](https://leetcode.com/problems/circular-array-loop/solutions/7453164/)_

```java
import java.util.*;

public class Solution0457_CircularArrayLoop {
    public boolean circularArrayLoop(int[] nums) {
        int n = nums.length;

        for (int i = 0; i < n; i++) {
            int slow = i, fast = i;
            boolean forward = nums[i] > 0;

            while (true) {
                slow = next(nums, slow);
                if ((nums[slow] > 0) != forward) break;

                fast = next(nums, fast);
                if ((nums[fast] > 0) != forward) break;

               fast = next(nums, fast); 
                if ((nums[fast] > 0) != forward) break;

                if (slow == fast) {
                    if (slow == next(nums, slow)) break;
                    return true;
                }
            }
        }
        return false;
    }

    private int next(int[] nums, int i) {
        int n = nums.length;
        int next = (i + nums[i]) % n;
        if (next < 0) next += n;
        return next;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0457_CircularArrayLoopTest.java`](../../../../../../test/java/leetcode/two_pointers/lc_0457_circular_array_loop/java/Solution0457_CircularArrayLoopTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
