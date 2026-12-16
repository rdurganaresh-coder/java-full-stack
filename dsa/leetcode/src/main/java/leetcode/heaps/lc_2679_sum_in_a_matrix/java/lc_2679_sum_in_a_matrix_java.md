<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #2679 — Sum in a Matrix

### *Heaps & Priority Queues · Array, Sorting, Heap (Priority Queue), Matrix, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2679** | 🟡 Medium | Array, Sorting, Heap (Priority Queue), Matrix, Simulation | [`Solution2679_SumInAMatrix_Approach1.java`](./Solution2679_SumInAMatrix_Approach1.java) · [`Solution2679_SumInAMatrix_Approach2.java`](./Solution2679_SumInAMatrix_Approach2.java) | [Open Problem](https://leetcode.com/problems/sum-in-a-matrix/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** 2D integer array `nums`. Initially, your score is `0`. Perform the following operations until the matrix becomes empty:

  1. From each row in the matrix, select the largest number and remove it. In the case of a tie, it does not matter which number is chosen.
  2. Identify the highest number amongst all those removed in step 1. Add that number to your **score**.



Return _the final**score**._

**Example 1:**
    
    
    **Input:** nums = [[7,2,1],[6,4,2],[6,5,3],[3,2,1]]
    **Output:** 15
    **Explanation:** In the first operation, we remove 7, 6, 6, and 3. We then add 7 to our score. Next, we remove 2, 4, 5, and 2. We add 5 to our score. Lastly, we remove 1, 2, 3, and 1. We add 3 to our score. Thus, our final score is 7 + 5 + 3 = 15.
    

**Example 2:**
    
    
    **Input:** nums = [[1]]
    **Output:** 1
    **Explanation:** We remove 1 and add it to the answer. We return 1.

**Constraints:**

  * `1 <= nums.length <= 300`
  * `1 <= nums[i].length <= 500`
  * `0 <= nums[i][j] <= 10^3`

---

## ☕ Java Solutions

### 💡 Approach 1: Java Solution :) — [`Solution2679_SumInAMatrix_Approach1.java`](./Solution2679_SumInAMatrix_Approach1.java)

```java
import java.util.*;

public class Solution2679_SumInAMatrix_Approach1 {
    public int matrixSum(int[][] nums) {
        for(int[] row:nums){
            Arrays.sort(row);
        }
        int score = 0;
        for(int i=0;i<nums[0].length;i++){
            int max = nums[0][i];
            for(int j=1;j<nums.length;j++){
                if(max<nums[j][i]){
                    max = nums[j][i];
                }
            }
            score += max;
        }
        return score;
    }
}
```

### 💡 Approach 2: WHY SORT ? Explained || No Heap || Easiest Solution || Java || C++ — [`Solution2679_SumInAMatrix_Approach2.java`](./Solution2679_SumInAMatrix_Approach2.java)

#### 📝 Explanation

**This is similar to [LC 2500. Delete Greatest Value in Each Row](https://leetcode.com/problems/delete-greatest-value-in-each-row/solutions/6704807/why-sort-explained-no-heap-easiest-solut-ng4z/)**

**Intuition**

As per the problem statement
**From each row in the matrix, select the largest number and remove it**

For every row, select the maximum present in the row
That maximum value does not always present in the left so to get efficiently the maximum number from a row, sorting is done
<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

- Sort the rows of matrix in non-decreasing order.
- Initialise a sum variable
- For every column
  - iterate all the rows of that particular column
  - get the maximum of all those
  - add it to the sum
- return the sum
<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:$$O(m* n \log n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:$$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/sum-in-a-matrix/solutions/6704795/)_

```java
import java.util.*;

public class Solution2679_SumInAMatrix_Approach2 {
    public int matrixSum(int[][] nums) {
        for(int [] row:nums){
            Arrays.sort(row);
        }
        int sum = 0;
        for (int i = 0; i < nums[0].length; i++) {
            int maxi = 0;
            for (int j = 0; j < nums.length; j++) {
                maxi = Math.max(maxi, nums[j][i]);
            }
            sum += maxi;
        }
        return sum;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2679_SumInAMatrix_Approach1Test.java`](../../../../../../test/java/leetcode/heaps/lc_2679_sum_in_a_matrix/java/Solution2679_SumInAMatrix_Approach1Test.java)
- [`Solution2679_SumInAMatrix_Approach2Test.java`](../../../../../../test/java/leetcode/heaps/lc_2679_sum_in_a_matrix/java/Solution2679_SumInAMatrix_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
