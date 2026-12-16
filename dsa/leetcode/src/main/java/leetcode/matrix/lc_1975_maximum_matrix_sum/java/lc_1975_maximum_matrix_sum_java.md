<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #1975 — Maximum Matrix Sum

### *Matrices & Grids · Array, Greedy, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1975** | 🟡 Medium | Array, Greedy, Matrix | [`Solution1975_MaximumMatrixSum_Approach1.java`](./Solution1975_MaximumMatrixSum_Approach1.java) · [`Solution1975_MaximumMatrixSum_Approach2.java`](./Solution1975_MaximumMatrixSum_Approach2.java) · [`Solution1975_MaximumMatrixSum_Approach3.java`](./Solution1975_MaximumMatrixSum_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-matrix-sum/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an `n x n` integer `matrix`. You can do the following operation **any** number of times:

  * Choose any two **adjacent** elements of `matrix` and **multiply** each of them by `-1`.



Two elements are considered **adjacent** if and only if they share a **border**.

Your goal is to **maximize** the summation of the matrix's elements. Return _the**maximum** sum of the matrix's elements using the operation mentioned above._

**Example 1:**

![](./images/lc_1975_maximum_matrix_sum_img1.png)
    
    
    **Input:** matrix = [[1,-1],[-1,1]]
    **Output:** 4
    **Explanation:** We can follow the following steps to reach sum equals 4:
    - Multiply the 2 elements in the first row by -1.
    - Multiply the 2 elements in the first column by -1.
    

**Example 2:**

![](./images/lc_1975_maximum_matrix_sum_img2.png)
    
    
    **Input:** matrix = [[1,2,3],[-1,-2,-3],[1,2,3]]
    **Output:** 16
    **Explanation:** We can follow the following step to reach sum equals 16:
    - Multiply the 2 last elements in the second row by -1.
    

**Constraints:**

  * `n == matrix.length == matrix[i].length`
  * `2 <= n <= 250`
  * `-10^5 <= matrix[i][j] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1975_MaximumMatrixSum_Approach1.java`](./Solution1975_MaximumMatrixSum_Approach1.java)

```java
import java.util.*;

public class Solution1975_MaximumMatrixSum_Approach1 {

    public long maxMatrixSum(int[][] matrix) {
        long totalSum = 0;
        int minAbsVal = Integer.MAX_VALUE;
        int negativeCount = 0;

        for (int[] row : matrix) {
            for (int val : row) {
                totalSum += Math.abs(val);
                if (val < 0) {
                    negativeCount++;
                }
                minAbsVal = Math.min(minAbsVal, Math.abs(val));
            }
        }

        // Adjust if the count of negative numbers is odd
        if (negativeCount % 2 != 0) {
            totalSum -= 2 * minAbsVal;
        }

        return totalSum;
    }
}
```

### 💡 Approach 2: ✅ CLEAN CODE 💯 ✅ ⚡ TIME: O(n^2) SPACE: O(1) ⚡ GREEDY + PARITY — [`Solution1975_MaximumMatrixSum_Approach2.java`](./Solution1975_MaximumMatrixSum_Approach2.java)

#### 📝 Explanation

Primarily coded in **Java**. Time/Space complexity for other codes may vary. Have used AI for generating rest of the codes.
**What this code does?**

> 1. Iterates over every element of the matrix.
> 1. Converts each value to its absolute value and adds it to totalSum.
> 1. Counts how many numbers in the matrix are negative.
> 1. Tracks the smallest absolute value in the entire matrix.
> 1. Uses the fact that sign flips affect negatives in pairs.
> 1. If the number of negative values is even, all numbers can be made positive.
> 1. In that case, returns the sum of all absolute values.
> 1. If the number of negative values is odd, one value must stay negative.
> 1. To minimize loss, subtracts 2 × (smallest absolute value) from the total.
> 1. Returns the maximum possible matrix sum after optimal sign flips.

_Explanation source: [original post](https://leetcode.com/problems/maximum-matrix-sum/solutions/7466982/)_

```java
import java.util.*;

public class Solution1975_MaximumMatrixSum_Approach2 {
    public long maxMatrixSum(int[][] matrix) {
        int n = matrix.length;
        long totalSum = 0;
        int negativeCount = 0;
        int minAbsValue = Integer.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                int value = matrix[i][j];
                totalSum += Math.abs(value);
                if (value < 0) {
                    negativeCount++;
                }
                minAbsValue = Math.min(minAbsValue, Math.abs(value));
            }
        }

        if (negativeCount % 2 == 0) {
            return totalSum;
        } else {
            return totalSum - 2 * minAbsValue;
        }
    }
}
```

### 💡 Approach 3: ⚡️Beginner Friendly Solution || 🎯99.78% Beats || ✅0ms Runtime — [`Solution1975_MaximumMatrixSum_Approach3.java`](./Solution1975_MaximumMatrixSum_Approach3.java)

#### 📝 Explanation

**Intuition**

Greedy algorithm.
Since every operation makes the adjacent pair changing signs, it can make all values non-negative up to 1 exception, if there are odd number of negative numbers in total.

**Complexity**

- Time complexity:
O(N∗M)

- Space complexity:
O(1)

_Explanation source: [original post](https://leetcode.com/problems/maximum-matrix-sum/solutions/7466974/)_

```java
import java.util.*;

public class Solution1975_MaximumMatrixSum_Approach3 {
    public long maxMatrixSum(int[][] matrix) {
        int n = matrix.length;

        int leastElement = 100001;
        long sum = 0L;
        int negativeCount = 0;

        for(int[] rows : matrix ){
            for(int value : rows){
                if(value < 0){
                    negativeCount++;
                    value = -value;
                }

                sum += value;
                if(value < leastElement){
                    leastElement = value;
                }
                
            }
        }

        return (negativeCount%2 == 0) ? sum : (sum - 2*leastElement);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1975_MaximumMatrixSum_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_1975_maximum_matrix_sum/java/Solution1975_MaximumMatrixSum_Approach1Test.java)
- [`Solution1975_MaximumMatrixSum_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_1975_maximum_matrix_sum/java/Solution1975_MaximumMatrixSum_Approach2Test.java)
- [`Solution1975_MaximumMatrixSum_Approach3Test.java`](../../../../../../test/java/leetcode/matrix/lc_1975_maximum_matrix_sum/java/Solution1975_MaximumMatrixSum_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
