<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #2022 — Convert 1D Array Into 2D Array

### *Matrices & Grids · Array, Matrix, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2022** | 🟢 Easy | Array, Matrix, Simulation | [`Solution2022_Convert1dArrayInto2dArray_Approach1.java`](./Solution2022_Convert1dArrayInto2dArray_Approach1.java) · [`Solution2022_Convert1dArrayInto2dArray_Approach2.java`](./Solution2022_Convert1dArrayInto2dArray_Approach2.java) | [Open Problem](https://leetcode.com/problems/convert-1d-array-into-2d-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** 1-dimensional (1D) integer array `original`, and two integers, `m` and `n`. You are tasked with creating a 2-dimensional (2D) array with ` m` rows and `n` columns using **all** the elements from `original`.

The elements from indices `0` to `n - 1` (**inclusive**) of `original` should form the first row of the constructed 2D array, the elements from indices `n` to `2 * n - 1` (**inclusive**) should form the second row of the constructed 2D array, and so on.

Return _an_`m x n` _2D array constructed according to the above procedure, or an empty 2D array if it is impossible_.

**Example 1:**

![](./images/lc_2022_convert_1d_array_into_2d_array_img1.png)
    
    
    **Input:** original = [1,2,3,4], m = 2, n = 2
    **Output:** [[1,2],[3,4]]
    **Explanation:** The constructed 2D array should contain 2 rows and 2 columns.
    The first group of n=2 elements in original, [1,2], becomes the first row in the constructed 2D array.
    The second group of n=2 elements in original, [3,4], becomes the second row in the constructed 2D array.
    

**Example 2:**
    
    
    **Input:** original = [1,2,3], m = 1, n = 3
    **Output:** [[1,2,3]]
    **Explanation:** The constructed 2D array should contain 1 row and 3 columns.
    Put all three elements in original into the first row of the constructed 2D array.
    

**Example 3:**
    
    
    **Input:** original = [1,2], m = 1, n = 1
    **Output:** []
    **Explanation:** There are 2 elements in original.
    It is impossible to fit 2 elements in a 1x1 2D array, so return an empty 2D array.
    

**Constraints:**

  * `1 <= original.length <= 5 * 10^4`
  * `1 <= original[i] <= 10^5`
  * `1 <= m, n <= 4 * 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2022_Convert1dArrayInto2dArray_Approach1.java`](./Solution2022_Convert1dArrayInto2dArray_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

I\'ll start with the problem overview. Our job here is to take a flat list of numbers and reshape it into a matrix with specific dimensions while keeping some important constraints in our mind this problem is asking us to do a transformation. We\'re given a linear sequence of numbers and we need to arrange them into rows and columns. It\'s like taking a long strip of paper with numbers written on it and trying to fold it neatly into a grid but this grid needs to have exact dimensions of \'m\' rows and \'n\' columns.

Try to look for a perfect fit. If our original array has 10 elements but we\'re asked to create a 3x3 grid, we\'re going to have a problem that\'s why the total number of elements in the original array must exactly match the product of m and n. If it doesn\'t we know right away that our task is impossible.

If this is your first time trying to approach this problem, several ideas might come to your mind maybe the most straightforward would be to simply iterate through the original array and filling up our new 2D array row by row. this would work but it feels a bit clunky what we need are nested loops where one is for rows and one is for columns and we\'d have to keep track of our position in the original array separately.

Another approach might be to try and use some math to map each index in the original array directly to its new position in the 2D array this sounds good tbh as it might allow us to construct our new array in a single pass through the original data but what if instead of constructing our 2D array element by element we could do it row by row I mean we can use array slicing to extract each row from the original array.

Think about it if we know how many columns our new array should have (that\'s our \'n\' value), then we know exactly where each row begins and ends in the original array The first row starts at the index 0 and goes up to index $n-1$. The second row starts at index n and goes up to index $2n-1$ and so on. This helps us to simplify our approach now instead of manually copying each element I was thinking that we can try to use built-in functions in each language to extract each row in one operation I hope this will make our code more concise and also maybe more efficient since we\'re using optimized system functions.

I like this approach better than the earlier ideas beacause it eliminates the need for nested loops and by working with whole rows at a time, we\'re reducing the number of operations we need to perform Instead of touching each element individually, we\'re handling them in batches and this approach handles the edge case where m or n is 1. even if we\'re creating a single row or a single column the logic remains the same we\'re still just extracting slices from our original array.

Also the mathematical insight is that if we think about the start index of each row, we can express it as $i * n$, where $i$ is the row number (starting from 0). The end index of each row is simply $(i * n) + n$. This forms a clear pattern that we can use in our solution just be mindful of a few things. First is the initial check to ensure that the dimensions are valid as this is important because it prevents us from attempting to construct an impossible array.

**Complexity**

**Time Complexity (TC) $O(m * n)$**

The time complexity of this solution is **$O(m * n)$**, which is equivalent to **O(len(original))**.

**Space Complexity (SC) $O(m * n)$**

The space complexity of this solution is also **$O(m * n)$** or **O(len(original))**.

_Explanation source: [original post](https://leetcode.com/problems/convert-1d-array-into-2d-array/solutions/5717773/)_

```java
import java.util.*;

public class Solution2022_Convert1dArrayInto2dArray_Approach1 {

    public int[][] construct2DArray(int[] original, int m, int n) {
        // Check if it is possible to form an m x n 2D array
        if (m * n != original.length) {
            // If not, return an empty array
            return new int[0];
        }

        // Initialize the result 2D array with m rows and n columns
        int resultArray[][] = new int[m][n];

        // Initialize a counter to track the current index in the original array
        int index = 0;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                // Assign the current element from original array to the 2D array
                resultArray[i][j] = original[index];
                // Move to the next element in the original array
                index++;
            }
        }

        return resultArray;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2022_Convert1dArrayInto2dArray_Approach2.java`](./Solution2022_Convert1dArrayInto2dArray_Approach2.java)

```java
import java.util.*;

public class Solution2022_Convert1dArrayInto2dArray_Approach2 {

    public int[][] construct2DArray(int[] original, int m, int n) {
        // Check if it is possible to form an m x n 2D array
        if (m * n != original.length) {
            // If not, return an empty array
            return new int[0];
        }

        // Initialize the result 2D array with m rows and n columns
        int[][] resultArray = new int[m][n];

        // Fill the 2D array with elements from the original array
        for (int i = 0; i < original.length; i++) {
            resultArray[i / n][i % n] = original[i];
        }

        return resultArray;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2022_Convert1dArrayInto2dArray_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_2022_convert_1d_array_into_2d_array/java/Solution2022_Convert1dArrayInto2dArray_Approach1Test.java)
- [`Solution2022_Convert1dArrayInto2dArray_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_2022_convert_1d_array_into_2d_array/java/Solution2022_Convert1dArrayInto2dArray_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
