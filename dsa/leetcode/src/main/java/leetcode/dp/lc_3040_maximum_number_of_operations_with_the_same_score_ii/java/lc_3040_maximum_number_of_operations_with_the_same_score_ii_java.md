<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3040 — Maximum Number of Operations With the Same Score II

### *Dynamic Programming · Array, Dynamic Programming, Memoization*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3040** | 🟡 Medium | Array, Dynamic Programming, Memoization | [`Solution3040_MaximumNumberOfOperationsWithTheSameScoreIi.java`](./Solution3040_MaximumNumberOfOperationsWithTheSameScoreIi.java) | [Open Problem](https://leetcode.com/problems/maximum-number-of-operations-with-the-same-score-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array of integers called `nums`, you can perform **any** of the following operation while `nums` contains **at least** `2` elements:

  * Choose the first two elements of `nums` and delete them.
  * Choose the last two elements of `nums` and delete them.
  * Choose the first and the last elements of `nums` and delete them.



The**score** of the operation is the sum of the deleted elements.

Your task is to find the **maximum** number of operations that can be performed, such that **all operations have the same score**.

Return _the**maximum** number of operations possible that satisfy the condition mentioned above_.

**Example 1:**
    
    
    **Input:** nums = [3,2,1,2,3,4]
    **Output:** 3
    **Explanation:** We perform the following operations:
    - Delete the first two elements, with score 3 + 2 = 5, nums = [1,2,3,4].
    - Delete the first and the last elements, with score 1 + 4 = 5, nums = [2,3].
    - Delete the first and the last elements, with score 2 + 3 = 5, nums = [].
    We are unable to perform any more operations as nums is empty.
    

**Example 2:**
    
    
    **Input:** nums = [3,2,6,1,4]
    **Output:** 2
    **Explanation:** We perform the following operations:
    - Delete the first two elements, with score 3 + 2 = 5, nums = [6,1,4].
    - Delete the last two elements, with score 1 + 4 = 5, nums = [6].
    It can be proven that we can perform at most 2 operations.
    

**Constraints:**

  * `2 <= nums.length <= 2000`
  * `1 <= nums[i] <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution3040_MaximumNumberOfOperationsWithTheSameScoreIi.java`](./Solution3040_MaximumNumberOfOperationsWithTheSameScoreIi.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The problem requires finding the maximum number of operations that can be performed on an array of integers, such that each operation yields the same score. The operations involve selecting pairs of elements from either end or both ends of the array and summing them up.

**Approach**

<!-- Describe your approach to solving the problem. -->
- Dynamic Programming with Memoization: We can solve this problem efficiently using dynamic programming with memoization. We define a recursive function that explores all possible choices of pairs of elements, keeping track of the maximum number of operations for each choice.

- Recurrence Relation: The recurrence relation for our function considers three cases: selecting the first two elements, selecting the first and last elements, and selecting the last two elements. We compute the maximum number of operations possible for each case and choose the maximum among them.

- Memoization: We use a 2D memoization array to store the results of subproblems. Before computing the maximum operations for a particular subarray, we check if it has already been computed. If so, we retrieve the result from the memoization table instead of recomputing it.

- Base Cases: We handle base cases where the subarray has only one or no elements. In such cases, the maximum number of operations possible is zero.

- Main Function: In the main function, we initialize the memoization array and call the recursive function with appropriate parameters for each of the three cases: selecting the first two elements, selecting the first and last elements, and selecting the last two elements. Finally, we return the maximum number of operations among these three cases.
**why using only one dp table isn\'t three dp table is reqired for three case**

Using only one dynamic programming (DP) table suffices because the paths corresponding to different previous sum values never collide within the DP table. At any given point where paths might intersect, only one path can pass through, and it will correspond to a specific previous sum value. Consequently, the calculated answer at that point is only relevant for future paths with the same previous sum value. Therefore, a single DP table effectively stores the results for all cases, ensuring accurate memoization and preventing interference between different cases.
because of this one dp table is suffice

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
The time complexity of this approach is O(n^2), where n is the number of elements in the input array. This is because the memoization table has dimensions of n * n, and each entry in the table is computed once.
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
The space complexity is also O(n^2) due to the memoization table, which stores the results of subproblems. Additionally, the recursive stack can go up to O(n) levels in the worst case. Therefore, the total space complexity is dominated by the memoization table.

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-of-operations-with-the-same-score-ii/solutions/4742293/)_

```java
import java.util.*;

public class Solution3040_MaximumNumberOfOperationsWithTheSameScoreIi {
    public int maxOperations(int[] nums) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3040_MaximumNumberOfOperationsWithTheSameScoreIiTest.java`](../../../../../../test/java/leetcode/dp/lc_3040_maximum_number_of_operations_with_the_same_score_ii/java/Solution3040_MaximumNumberOfOperationsWithTheSameScoreIiTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
