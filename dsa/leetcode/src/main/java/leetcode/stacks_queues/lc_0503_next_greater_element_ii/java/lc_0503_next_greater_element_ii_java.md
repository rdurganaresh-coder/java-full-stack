<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #503 — Next Greater Element II

### *Stacks & Queues · Array, Stack, Monotonic Stack*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#503** | 🟡 Medium | Array, Stack, Monotonic Stack | [`Solution0503_NextGreaterElementIi_Approach1.java`](./Solution0503_NextGreaterElementIi_Approach1.java) · [`Solution0503_NextGreaterElementIi_Approach2.java`](./Solution0503_NextGreaterElementIi_Approach2.java) · [`Solution0503_NextGreaterElementIi_Approach3.java`](./Solution0503_NextGreaterElementIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/next-greater-element-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a circular integer array `nums` (i.e., the next element of `nums[nums.length - 1]` is `nums[0]`), return _the**next greater number** for every element in_ `nums`.

The **next greater number** of a number `x` is the first greater number to its traversing-order next in the array, which means you could search circularly to find its next greater number. If it doesn't exist, return `-1` for this number.

**Example 1:**
    
    
    **Input:** nums = [1,2,1]
    **Output:** [2,-1,2]
    Explanation: The first 1's next greater number is 2; 
    The number 2 can't find next greater number. 
    The second 1's next greater number needs to search circularly, which is also 2.
    

**Example 2:**
    
    
    **Input:** nums = [1,2,3,4,3]
    **Output:** [2,3,4,-1,4]
    

**Constraints:**

  * `1 <= nums.length <= 10^4`
  * `-10^9 <= nums[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0503_NextGreaterElementIi_Approach1.java`](./Solution0503_NextGreaterElementIi_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Time Complexity : O(n)**
**Space Complexity : O(n)**

**Time Complexity : O(n)**
**Space Complexity : O(n)**

_Explanation source: [original post](https://leetcode.com/problems/next-greater-element-ii/solutions/1449789/)_

```java
import java.util.*;

public class Solution0503_NextGreaterElementIi_Approach1 {

    public int[] nextGreaterElements(int[] nums) {
        int[] res = new int[nums.length];
        int[] doublenums = new int[nums.length * 2];
        System.arraycopy(nums, 0, doublenums, 0, nums.length);
        System.arraycopy(nums, 0, doublenums, nums.length, nums.length);
        for (int i = 0; i < nums.length; i++) {
            res[i]=-1;
            for (int j = i + 1; j < doublenums.length; j++) {
                if (doublenums[j] > doublenums[i]) {
                    res[i] = doublenums[j];
                    break;
                }
            }
        }
        return res;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0503_NextGreaterElementIi_Approach2.java`](./Solution0503_NextGreaterElementIi_Approach2.java)

```java
import java.util.*;

public class Solution0503_NextGreaterElementIi_Approach2 {
    public int[] nextGreaterElements(int[] nums) {
        int[] res = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            res[i] = -1;
            for (int j = 1; j < nums.length; j++) {
                if (nums[(i + j) % nums.length] > nums[i]) {
                    res[i] = nums[(i + j) % nums.length];
                    break;
                }
            }
        }
        return res;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution0503_NextGreaterElementIi_Approach3.java`](./Solution0503_NextGreaterElementIi_Approach3.java)

```java
import java.util.*;

public class Solution0503_NextGreaterElementIi_Approach3 {

    public int[] nextGreaterElements(int[] nums) {
        int[] res = new int[nums.length];
        Stack<Integer> stack = new Stack<>();
        for (int i = 2 * nums.length - 1; i >= 0; --i) {
            while (!stack.empty() && nums[stack.peek()] <= nums[i % nums.length]) {
                stack.pop();
            }
            res[i % nums.length] = stack.empty() ? -1 : nums[stack.peek()];
            stack.push(i % nums.length);
        }
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0503_NextGreaterElementIi_Approach1Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0503_next_greater_element_ii/java/Solution0503_NextGreaterElementIi_Approach1Test.java)
- [`Solution0503_NextGreaterElementIi_Approach2Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0503_next_greater_element_ii/java/Solution0503_NextGreaterElementIi_Approach2Test.java)
- [`Solution0503_NextGreaterElementIi_Approach3Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0503_next_greater_element_ii/java/Solution0503_NextGreaterElementIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
