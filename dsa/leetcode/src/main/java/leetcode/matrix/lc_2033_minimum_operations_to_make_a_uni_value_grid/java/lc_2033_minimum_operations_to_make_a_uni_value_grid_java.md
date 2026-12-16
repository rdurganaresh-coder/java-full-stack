<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #2033 — Minimum Operations to Make a Uni-Value Grid

### *Matrices & Grids · Array, Math, Sorting, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2033** | 🟡 Medium | Array, Math, Sorting, Matrix | [`Solution2033_MinimumOperationsToMakeAUniValueGrid_Approach1.java`](./Solution2033_MinimumOperationsToMakeAUniValueGrid_Approach1.java) · [`Solution2033_MinimumOperationsToMakeAUniValueGrid_Approach2.java`](./Solution2033_MinimumOperationsToMakeAUniValueGrid_Approach2.java) · [`Solution2033_MinimumOperationsToMakeAUniValueGrid_Approach3.java`](./Solution2033_MinimumOperationsToMakeAUniValueGrid_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-operations-to-make-a-uni-value-grid/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a 2D integer `grid` of size `m x n` and an integer `x`.

In one operation, you can **add** `x` to or **subtract** `x` from any element in the `grid`.

A **uni-value grid** is a grid where all the elements of it are equal.

Return the **minimum** number of operations to make the grid **uni-value**. If it is not possible, return -1.

**Example 1:**

![](./images/lc_2033_minimum_operations_to_make_a_uni_value_grid_img1.png)
    
    
    **Input:** grid = [[2,4],[6,8]], x = 2
    **Output:** 4
    **Explanation:** We can make every element equal to 4 by doing the following: 
    - Add x to 2 once.
    - Subtract x from 6 once.
    - Subtract x from 8 twice.
    A total of 4 operations were used.
    

**Example 2:**

![](./images/lc_2033_minimum_operations_to_make_a_uni_value_grid_img2.png)
    
    
    **Input:** grid = [[1,5],[2,3]], x = 1
    **Output:** 5
    **Explanation:** We can make every element equal to 3.
    

**Example 3:**

![](./images/lc_2033_minimum_operations_to_make_a_uni_value_grid_img3.png)
    
    
    **Input:** grid = [[1,2],[3,4]], x = 2
    **Output:** -1
    **Explanation:** It is impossible to make every element equal.
    

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `1 <= m, n <= 10^5`
  * `1 <= m * n <= 10^5`
  * `1 <= x, grid[i][j] <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2033_MinimumOperationsToMakeAUniValueGrid_Approach1.java`](./Solution2033_MinimumOperationsToMakeAUniValueGrid_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

To make all elements in the $
grid$ equal, all numbers in the grid must be reachable from one another.

This is only possible if every number belongs to the same sequence where the gap between consecutive values is always a multiple of the step size $x$.

---
If a number does not fit this sequence, it is impossible to transform it into the $target$ value.

The gap between that number and the target must be perfectly divisible by $x$.

---

The absolute difference (with step size of $x$) between a number and the chosen target represent the number of operations.

>Because every move has a fixed size of $x$, the number of operations for one element is found by dividing the distance from the target by $x$.

---

**Greedy Selection**

To minimize the $total~operations$, the target must be the $median$.

If we instead choose an arbitrary target towards one of the ends, one of the difference will become larger.

Since the $median$ is the middle number when the data is ordered,  it shall $minimize$ the absolute differences between all values.

---

**EXAMPLE**

Let's consider an array $[4, 10, 16, 19, 25]$ with step size $x = 3$.

If we sum all the absolute differences we can obtain:

$$
\begin{aligned}
\text{TOTAL OPERATIONS} = 4 + 2 + 0 + 1 + 3 = 10
\end{aligned}
$$

---

The main drawback of this method is that it only works efficiently when the values are sorted. We would need to sort the array first, which introduces additional runtime overhead.

---

**Median in a Frequency Distribution**

Instead of sorting, we can treat the data as a $frequency~distribution$ and locate the median using cumulative frequency.

The median corresponds to the value at the middle position of the ordered data.

$$
\begin{aligned}
\text{Median position} = \frac{N + 1}{2}
\end{aligned}
$$

Where:

* $N$ is the total number of elements $(n \times m)$.
* $Cumulative~frequency$ is used to identify which value contains that position.

---

**Steps**

1. Compute total count $N$
2. Find the middle position $\frac{N + 1}{2}$
3. Traverse each cumulative frequency until this position is reached
4. The corresponding value is the median

---

**Algorithm**

As we build the $frequency$ array, we also check whether all values are valid (differences are perfectly divisible by $x$).
- During this process, we determine the $minimum$ and $maximum$ values.

- We then traverse from minimum to maximum in steps of $x$ to locate the median using cumulative frequency.

Once the median is found, we compute the absolute difference between each element and the median.

Finally, we sum these values, and $return$ the $total$ number of $operations$ required.

---

**PLEASE UPVOTE**

_Explanation source: [original post](https://leetcode.com/problems/minimum-operations-to-make-a-uni-value-grid/solutions/8105710/)_

```java
import java.util.*;

public class Solution2033_MinimumOperationsToMakeAUniValueGrid_Approach1 {

    public int minOperations(int[][] grid, int x) {
        // Create a list to store all the numbers from the grid
        ArrayList<Integer> numsArray = new ArrayList<>();
        int result = 0;

        // Flatten the grid into numsArray
        for (int row = 0; row < grid.length; row++) {
            for (int col = 0; col < grid[0].length; col++) {
                numsArray.add(grid[row][col]);
            }
        }

        // Sort numsArray in non-decreasing order to easily find the median
        Collections.sort(numsArray);

        int length = numsArray.size();
        // Store the median element as the final common value
        int finalCommonNumber = numsArray.get(length / 2);

        // Iterate through each number in numsArray
        for (int number : numsArray) {
            // If the remainder when divided by x is different, return -1
            if (number % x != finalCommonNumber % x) {
                return -1;
            }
            // Add the number of operations required to make the current number equal to finalCommonNumber
            result += Math.abs(finalCommonNumber - number) / x;
        }

        return result;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2033_MinimumOperationsToMakeAUniValueGrid_Approach2.java`](./Solution2033_MinimumOperationsToMakeAUniValueGrid_Approach2.java)

```java
import java.util.*;

public class Solution2033_MinimumOperationsToMakeAUniValueGrid_Approach2 {

    public int minOperations(int[][] grid, int x) {
        // Initialize an empty array to store all numbers
        ArrayList<Integer> numsArray = new ArrayList<>();
        int result = Integer.MAX_VALUE;

        // Flatten the grid into numsArray and check if all elements have the same remainder when divided by x
        for (int row = 0; row < grid.length; row++) {
            for (int col = 0; col < grid[0].length; col++) {
                // If remainder of any element doesn't match the first element, return -1
                if (grid[row][col] % x != grid[0][0] % x) return -1;
                numsArray.add(grid[row][col]);
            }
        }

        // Sort numsArray in non-decreasing order to easily calculate operations
        Collections.sort(numsArray);

        int length = numsArray.size();
        int[] prefixSum = new int[length];
        int[] suffixSum = new int[length];

        // Calculate the prefix sum up to each index (excluding the current element)
        for (int index = 1; index < length; index++) {
            prefixSum[index] = prefixSum[index - 1] + numsArray.get(index - 1);
        }

        // Calculate the suffix sum from each index (excluding the current element)
        for (int index = length - 2; index >= 0; index--) {
            suffixSum[index] = suffixSum[index + 1] + numsArray.get(index + 1);
        }

        // Iterate through numsArray to calculate the number of operations for each potential common value
        for (int index = 0; index < length; index++) {
            int leftOperations =
                (numsArray.get(index) * index - prefixSum[index]) / x;
            int rightOperations =
                (suffixSum[index] -
                    numsArray.get(index) * (length - index - 1)) /
                x;
            // Update the result with the minimum operations needed
            result = Math.min(result, leftOperations + rightOperations);
        }

        return result;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution2033_MinimumOperationsToMakeAUniValueGrid_Approach3.java`](./Solution2033_MinimumOperationsToMakeAUniValueGrid_Approach3.java)

```java
import java.util.*;

public class Solution2033_MinimumOperationsToMakeAUniValueGrid_Approach3 {

    public int minOperations(int[][] grid, int x) {
        List<Integer> numsArray = new ArrayList<>();
        int result = 0;

        // Flatten the grid into numsArray and check remainder condition
        for (int row = 0; row < grid.length; row++) {
            for (int col = 0; col < grid[0].length; col++) {
                if (grid[row][col] % x != grid[0][0] % x) return -1;
                // If any element has a different remainder than the first
                // element, it is impossible to make all elements equal, so
                // return -1
                numsArray.add(grid[row][col]);
            }
        }

        Collections.sort(numsArray);

        int length = numsArray.size();
        int prefixIndex = 0;
        int suffixIndex = length - 1;

        // Move prefixIndex and suffixIndex towards the middle
        while (prefixIndex < suffixIndex) {
            // If the prefix of equal elements is shorter than the suffix
            if (prefixIndex < length - suffixIndex - 1) {
                // Calculate the number of operations required to extend the prefix
                int prefixOperations =
                    ((prefixIndex + 1) *
                        (numsArray.get(prefixIndex + 1) -
                            numsArray.get(prefixIndex))) /
                    x;
                result += prefixOperations;
                // Move the prefix index forward
                prefixIndex++;
            } else {
                // Calculate the number of operations required to extend the suffix
                int suffixOperations =
                    ((length - suffixIndex) *
                        (numsArray.get(suffixIndex) -
                            numsArray.get(suffixIndex - 1))) /
                    x;
                result += suffixOperations;
                // Move the suffix index backward
                suffixIndex--;
            }
        }

        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2033_MinimumOperationsToMakeAUniValueGrid_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_2033_minimum_operations_to_make_a_uni_value_grid/java/Solution2033_MinimumOperationsToMakeAUniValueGrid_Approach1Test.java)
- [`Solution2033_MinimumOperationsToMakeAUniValueGrid_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_2033_minimum_operations_to_make_a_uni_value_grid/java/Solution2033_MinimumOperationsToMakeAUniValueGrid_Approach2Test.java)
- [`Solution2033_MinimumOperationsToMakeAUniValueGrid_Approach3Test.java`](../../../../../../test/java/leetcode/matrix/lc_2033_minimum_operations_to_make_a_uni_value_grid/java/Solution2033_MinimumOperationsToMakeAUniValueGrid_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
