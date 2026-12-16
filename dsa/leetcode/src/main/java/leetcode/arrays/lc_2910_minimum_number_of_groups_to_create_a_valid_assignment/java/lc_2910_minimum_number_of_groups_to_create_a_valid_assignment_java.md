<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2910 — Minimum Number of Groups to Create a Valid Assignment

### *Arrays, Hashing & Greedy · Array, Hash Table, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2910** | 🟡 Medium | Array, Hash Table, Greedy | [`Solution2910_MinimumNumberOfGroupsToCreateAValidAssignment.java`](./Solution2910_MinimumNumberOfGroupsToCreateAValidAssignment.java) | [Open Problem](https://leetcode.com/problems/minimum-number-of-groups-to-create-a-valid-assignment/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a collection of numbered `balls` and instructed to sort them into boxes for a nearly balanced distribution. There are two rules you must follow:

  * Balls with the same box must have the same value. But, if you have more than one ball with the same number, you can put them in different boxes.
  * The biggest box can only have one more ball than the smallest box.



​Return the _fewest number of boxes_ to sort these balls following these rules.

**Example 1:**

**Input:** balls = [3,2,3,2,3] 

**Output:** 2 

**Explanation:**

We can sort `balls` into boxes as follows:

  * `[3,3,3]`
  * `[2,2]`



The size difference between the two boxes doesn't exceed one.

**Example 2:**

**Input:** balls = [10,10,10,3,1,1] 

**Output:** 4 

**Explanation:**

We can sort `balls` into boxes as follows:



  * `[10]`
  * `[10,10]`
  * `[3]`
  * `[1,1]`



You can't use fewer than four boxes while still following the rules. For example, putting all three balls numbered 10 in one box would break the rule about the maximum size difference between boxes.

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2910_MinimumNumberOfGroupsToCreateAValidAssignment.java`](./Solution2910_MinimumNumberOfGroupsToCreateAValidAssignment.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

We have to divide numbers into groups where each element has the same size. Solution is built on three intuitios:
1. The minimum size of a group can be 1. The maximum possible size of a group can be `min`: the count of the least frequent element.
2. In order to get the least number of groups will need biggest group sizes (greedy). So just iterate down `size`: `{min, min-1, ... 1` and see which `size` works.

**Approach**

For each `size`, let\'s find the number of groups.
1. First divide each group into sub-groups of size `size+1`. Last one can have size in `{1, 2, ..., size, size + 1}`
2. If the division is perfect, then it means that all subgroups will have size `size+1` including the last one. So just add the quotient to the number of groups.
3. If the division is not perfect, then the last group has `{1, 2, ..., size}` elements. So some of the full groups (groups of `size+1`) will have to donate one element each to the last group so that the last group has `size` elements.
4. So the number of full groups should at least be more than `size - remaining` elements.
5. If so, then add the quotient + 1 to the number of groups.
6. If not, then just return 0 implying that no such grouping is possible.

**Complexity**

- Time complexity: $$O(km)$$ where k is the frequency of the least frequent element and m is the number of distinct elements. This is upper bounded by $$O(n)$$.

- Space complexity: $$O(n)$$

_Explanation source: [original post](https://leetcode.com/problems/minimum-number-of-groups-to-create-a-valid-assignment/solutions/4194763/)_

```java
import java.util.*;

public class Solution2910_MinimumNumberOfGroupsToCreateAValidAssignment {
    public int minGroupsForValidAssignment(int[] balls) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2910_MinimumNumberOfGroupsToCreateAValidAssignmentTest.java`](../../../../../../test/java/leetcode/arrays/lc_2910_minimum_number_of_groups_to_create_a_valid_assignment/java/Solution2910_MinimumNumberOfGroupsToCreateAValidAssignmentTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
