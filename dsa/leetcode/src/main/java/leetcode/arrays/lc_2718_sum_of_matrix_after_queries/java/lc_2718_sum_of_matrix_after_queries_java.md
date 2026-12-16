<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2718 — Sum of Matrix After Queries

### *Arrays, Hashing & Greedy · Array, Hash Table*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2718** | 🟡 Medium | Array, Hash Table | [`Solution2718_SumOfMatrixAfterQueries.java`](./Solution2718_SumOfMatrixAfterQueries.java) | [Open Problem](https://leetcode.com/problems/sum-of-matrix-after-queries/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer `n` and a **0-indexed** **2D array** `queries` where `queries[i] = [type_i, index_i, val_i]`.

Initially, there is a **0-indexed** `n x n` matrix filled with `0`'s. For each query, you must apply one of the following changes:

  * if `type_i == 0`, set the values in the row with `index_i` to `val_i`, overwriting any previous values.
  * if `type_i == 1`, set the values in the column with `index_i` to `val_i`, overwriting any previous values.



Return _the sum of integers in the matrix after all queries are applied_.

**Example 1:**

![](./images/lc_2718_sum_of_matrix_after_queries_img1.png)
    
    
    **Input:** n = 3, queries = [[0,0,1],[1,2,2],[0,2,3],[1,0,4]]
    **Output:** 23
    **Explanation:** The image above describes the matrix after each query. The sum of the matrix after all queries are applied is 23. 
    

**Example 2:**

![](./images/lc_2718_sum_of_matrix_after_queries_img2.png)
    
    
    **Input:** n = 3, queries = [[0,0,4],[0,1,2],[1,0,1],[0,2,3],[1,2,1]]
    **Output:** 17
    **Explanation:** The image above describes the matrix after each query. The sum of the matrix after all queries are applied is 17.
    

**Constraints:**

  * `1 <= n <= 10^4`
  * `1 <= queries.length <= 5 * 10^4`
  * `queries[i].length == 3`
  * `0 <= type_i <= 1`
  * `0 <= index_i < n`
  * `0 <= val_i <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2718_SumOfMatrixAfterQueries.java`](./Solution2718_SumOfMatrixAfterQueries.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

The queries which will come later will have a **greater** impact on final sum because it will overwrite any cell that was filled/not-filled before. Therefore, we can try to make sum by traversing in reverse direction of `queries`.

In above example,
1. We can first add `2 * 10 = 20` to our sum because it will overwrite everything as it is the **last** query.
2. Then, while considering the previous query `[1, 7, 1]`, we need to know how many rows will be there that would have been overwritten in upcoming queries. So, we can track this by maintaining seen rows\' count. By this we will know that there is one row that will be overwritten in future so we add `1 * 9 = 9` to our sum.

**Complexity**

- Time complexity: $$O(queries.length)$$
- Space complexity: $$O(n)$$

**QnA**

**Q:** [@Bacon_lord](/Bacon_lord) : I dont understand why we need to track the rows/cols, shouldn\'t counting the rows/cols be enough, and once you reach n no need to increment further.... this is wrong but i dont understand why it\'s wrong?
**A:** It is required as there can be multiple queries for same row (or same column). Take same example as above, add another query:

Final matrix will be same as in above image. But if we counted same row `6` twice, then when we reach `[1, 7, 1]` we will do `1 * 8 = 8` but we should have done `1 * 9 = 9`.
Also, those multiple queries are meaningless because only last of all the same will be in the final result as it will overwrite on completely same row (or column). Since we are traversing in reverse direction, we put it in hashmap or visited array and we will not consider queries to same row (or column) that would have been made in past with respect to it.

_Explanation source: [original post](https://leetcode.com/problems/sum-of-matrix-after-queries/solutions/3595010/)_

```java
import java.util.*;

public class Solution2718_SumOfMatrixAfterQueries {
    public long matrixSumQueries(int n, int[][] queries) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2718_SumOfMatrixAfterQueriesTest.java`](../../../../../../test/java/leetcode/arrays/lc_2718_sum_of_matrix_after_queries/java/Solution2718_SumOfMatrixAfterQueriesTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
