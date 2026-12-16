<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #1253 — Reconstruct a 2-Row Binary Matrix

### *Matrices & Grids · Array, Greedy, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1253** | 🟡 Medium | Array, Greedy, Matrix | [`Solution1253_ReconstructA2RowBinaryMatrix.java`](./Solution1253_ReconstructA2RowBinaryMatrix.java) | [Open Problem](https://leetcode.com/problems/reconstruct-a-2-row-binary-matrix/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the following details of a matrix with `n` columns and `2` rows :

  * The matrix is a binary matrix, which means each element in the matrix can be `0` or `1`.
  * The sum of elements of the 0-th(upper) row is given as `upper`.
  * The sum of elements of the 1-st(lower) row is given as `lower`.
  * The sum of elements in the i-th column(0-indexed) is `colsum[i]`, where `colsum` is given as an integer array with length `n`.



Your task is to reconstruct the matrix with `upper`, `lower` and `colsum`.

Return it as a 2-D integer array.

If there are more than one valid solution, any of them will be accepted.

If no valid solution exists, return an empty 2-D array.

**Example 1:**
    
    
    **Input:** upper = 2, lower = 1, colsum = [1,1,1]
    **Output:** [[1,1,0],[0,0,1]]
    **Explanation:**[[1,0,1],[0,1,0]], and [[0,1,1],[1,0,0]] are also correct answers.
    

**Example 2:**
    
    
    **Input:** upper = 2, lower = 3, colsum = [2,2,1,1]
    **Output:** []
    

**Example 3:**
    
    
    **Input:** upper = 5, lower = 5, colsum = [2,1,2,0,1,0,1,2,0,1]
    **Output:** [[1,1,1,0,1,0,0,1,0,0],[1,0,1,0,0,0,1,1,0,1]]
    

**Constraints:**

  * `1 <= colsum.length <= 10^5`
  * `0 <= upper, lower <= colsum.length`
  * `0 <= colsum[i] <= 2`

---

## ☕ Java Solutions

### 💡 Approach 1: 1 ms Beats 84.62%|| with INDIAN tAdka || [cpp/java/py] --code — [`Solution1253_ReconstructA2RowBinaryMatrix.java`](./Solution1253_ReconstructA2RowBinaryMatrix.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
We are given:

- A number of `1s` required in each row (`upper`, `lower`)
- A list colsum indicating how many 1s should be present in each column.

So:

- If `colsum[i] == 2`,  we must place 1 in both rows.
- If `colsum[i] == 1`, we must place one 1 in either upper or lower (whichever has quota left).
- If` colsum[i] == 0`, place nothing (both rows get 0).

**Approach**

<!-- Describe your approach to solving the problem. -->
- Precheck 1: If sum(colsum) != upper + lower, return empty — impossible to divide properly.

- Precheck 2: Count how many 2s exist in colsum. Each such column reduces both upper and lower by 1.

    - If count(2) > upper || count(2) > lower, return empty.

- Step 1: Fill all columns with colsum[i] == 2. Put 1 in both rows.

- Step 2: Iterate over remaining 1s and greedily fill upper row if quota (upper > 0), else fill lower.

**Complexity**

- Time complexity:$$O(3*n)$$  accumulate + 2 pass for loop
<!-- Add your time complexity here, e.g. -->

- Space complexity:$$ O(2*n)$$, for the 2D result matrix
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Indian tAdka (**

Socho tumhare paas ek 2-row ki binary matrix hai, jisme sirf 0 ya 1 hone chahiye. Tumhe pata hai:

- Har column me 0, 1, ya 2 ho sakta hai (i.e., dono rows me 1s ho sakti hai ek column me).

- Tumhare paas upper ka matlab hai first row ka total 1s kitne hone chahiye.

- lower matlab second row ka total 1s kitne hone chahiye.

Ab har column ke liye tumhe ek clue diya gaya hai (colsum array) jisme:

- Agar colsum[i] == 2, iska matlab dono rows me 1 hona hi padega.

- Agar colsum[i] == 1, tumhe decide karna hai kahan 1 rakhoge (upper ya lower), based on remaining quota.

- Agar colsum[i] == 0, to us column me dono rows 0 hi hongi.

_Explanation source: [original post](https://leetcode.com/problems/reconstruct-a-2-row-binary-matrix/solutions/7002034/)_

```java
import java.util.*;

public class Solution1253_ReconstructA2RowBinaryMatrix {
    public List<List<Integer>> reconstructMatrix(int upper, int lower, int[] colsum) {
        int n = colsum.length;
        List<List<Integer>> res = Arrays.asList(new ArrayList<>(Collections.nCopies(n, 0)),
                                                new ArrayList<>(Collections.nCopies(n, 0)));
        
        int total = Arrays.stream(colsum).sum();
        if (total != upper + lower) return new ArrayList<>();
        
        for (int i = 0; i < n; i++) {
            if (colsum[i] == 2) {
                res.get(0).set(i, 1);
                res.get(1).set(i, 1);
                upper--; lower--;
            }
        }
        
        for (int i = 0; i < n; i++) {
            if (colsum[i] == 1) {
                if (upper > 0) {
                    res.get(0).set(i, 1);
                    upper--;
                } else {
                    res.get(1).set(i, 1);
                    lower--;
                }
            }
        }
        
        return (upper == 0 && lower == 0) ? res : new ArrayList<>();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1253_ReconstructA2RowBinaryMatrixTest.java`](../../../../../../test/java/leetcode/matrix/lc_1253_reconstruct_a_2_row_binary_matrix/java/Solution1253_ReconstructA2RowBinaryMatrixTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
