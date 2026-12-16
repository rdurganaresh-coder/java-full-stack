<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #498 — Diagonal Traverse

### *Matrices & Grids · Array, Matrix, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#498** | 🟡 Medium | Array, Matrix, Simulation | [`Solution0498_DiagonalTraverse_Approach1.java`](./Solution0498_DiagonalTraverse_Approach1.java) · [`Solution0498_DiagonalTraverse_Approach2.java`](./Solution0498_DiagonalTraverse_Approach2.java) · [`Solution0498_DiagonalTraverse_Approach3.java`](./Solution0498_DiagonalTraverse_Approach3.java) | [Open Problem](https://leetcode.com/problems/diagonal-traverse/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an `m x n` matrix `mat`, return _an array of all the elements of the array in a diagonal order_.

**Example 1:**

![](./images/lc_0498_diagonal_traverse_img1.jpg)
    
    
    **Input:** mat = [[1,2,3],[4,5,6],[7,8,9]]
    **Output:** [1,2,4,7,5,3,6,8,9]
    

**Example 2:**
    
    
    **Input:** mat = [[1,2],[3,4]]
    **Output:** [1,2,3,4]
    

**Constraints:**

  * `m == mat.length`
  * `n == mat[i].length`
  * `1 <= m, n <= 10^4`
  * `1 <= m * n <= 10^4`
  * `-10^5 <= mat[i][j] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0498_DiagonalTraverse_Approach1.java`](./Solution0498_DiagonalTraverse_Approach1.java)

```java
import java.util.*;

public class Solution0498_DiagonalTraverse_Approach1 {
    public int[] findDiagonalOrder(int[][] matrix) {
        
        // Check for empty matrices
        if (matrix == null || matrix.length == 0) {
            return new int[0];
        }
        
        // Variables to track the size of the matrix
        int N = matrix.length;
        int M = matrix[0].length;
        
        // The two arrays as explained in the algorithm
        int[] result = new int[N*M];
        int k = 0;
        ArrayList<Integer> intermediate = new ArrayList<Integer>();
        
        // We have to go over all the elements in the first
        // row and the last column to cover all possible diagonals
        for (int d = 0; d < N + M - 1; d++) {
            
            // Clear the intermediate array every time we start
            // to process another diagonal
            intermediate.clear();
            
            // We need to figure out the "head" of this diagonal
            // The elements in the first row and the last column
            // are the respective heads.
            int r = d < M ? 0 : d - M + 1;
            int c = d < M ? d : M - 1;
            
            // Iterate until one of the indices goes out of scope
            // Take note of the index math to go down the diagonal
            while (r < N && c > -1) {
                
                intermediate.add(matrix[r][c]);
                ++r;
                --c;
            }
                
            // Reverse even numbered diagonals. The
            // article says we have to reverse odd 
            // numbered articles but here, the numbering
            // is starting from 0 :P
            if (d % 2 == 0) {
                Collections.reverse(intermediate);
            }
            
            for (int i = 0; i < intermediate.size(); i++) {
                result[k++] = intermediate.get(i);
            }
        }
        return result;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0498_DiagonalTraverse_Approach2.java`](./Solution0498_DiagonalTraverse_Approach2.java)

```java
import java.util.*;

public class Solution0498_DiagonalTraverse_Approach2 {
    public int[] findDiagonalOrder(int[][] matrix) {
        
        // Check for empty matrices
        if (matrix == null || matrix.length == 0) {
            return new int[0];
        }
        
        // Variables to track the size of the matrix
        int N = matrix.length;
        int M = matrix[0].length;
        
        // Incides that will help us progress through 
        // the matrix, one element at a time.
        int row = 0, column = 0;
        
        // As explained in the article, this is the variable
        // that helps us keep track of what direction we are
        // processing the current diaonal
        int direction = 1;
        
         // The final result array
        int[] result = new int[N*M];
        int r = 0;
        
        // The uber while loop which will help us iterate over all
        // the elements in the array.
        while (row < N && column < M) {
            
            // First and foremost, add the current element to 
            // the result matrix. 
            result[r++] = matrix[row][column];
            
            // Move along in the current diagonal depending upon
            // the current direction.[i, j] -> [i - 1, j + 1] if 
            // going up and [i, j] -> [i + 1][j - 1] if going down.
            int new_row = row + (direction == 1 ? -1 : 1);
            int new_column = column + (direction == 1 ? 1 : -1);
            
            // Checking if the next element in the diagonal is within the
            // bounds of the matrix or not. If it's not within the bounds,
            // we have to find the next head. 
            if (new_row < 0 || new_row == N || new_column < 0 || new_column == M) {
                
                // If the current diagonal was going in the upwards
                // direction.
                if (direction == 1) {
                    
                    // For an upwards going diagonal having [i, j] as its tail
                    // If [i, j + 1] is within bounds, then it becomes
                    // the next head. Otherwise, the element directly below
                    // i.e. the element [i + 1, j] becomes the next head
                    row += (column == M - 1 ? 1 : 0) ;
                    column += (column < M - 1 ? 1 : 0);
                        
                } else {
                    
                    // For a downwards going diagonal having [i, j] as its tail
                    // if [i + 1, j] is within bounds, then it becomes
                    // the next head. Otherwise, the element directly below
                    // i.e. the element [i, j + 1] becomes the next head
                    column += (row == N - 1 ? 1 : 0);
                    row += (row < N - 1 ? 1 : 0);
                }
                    
                // Flip the direction
                direction = 1 - direction;        
                        
            } else {
                
                row = new_row;
                column = new_column;
            }
        }
        return result;      
    }
}
```

### 💡 Approach 3: Diagonal Traverse | 100% Beat | Most Efficient | Java | C++ | C | C# | Python3 | Go | JS | TS — [`Solution0498_DiagonalTraverse_Approach3.java`](./Solution0498_DiagonalTraverse_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
- When looking at the matrix, the elements are grouped diagonally. If we carefully observe, every diagonal can be uniquely identified by the sum of its row and column indices (row + col).
- To traverse in the required zig-zag (up-right and down-left) pattern, we alternate directions based on whether (row + col) is even or odd.
  - If (row + col) is even → we move up-right.

  - If (row + col) is odd → we move down-left.
- By following these simple movement rules and handling boundary conditions (top row, bottom row, leftmost column, rightmost column), we can cover the entire matrix in diagonal order.
**Approach**

<!-- Describe your approach to solving the problem. -->
- Initialization:
  - Get the dimensions of the matrix m x n.
  - Prepare an output array of size m * n to store the traversal.
  - Start from the top-left cell (row = 0, col = 0).
- Traversal Rule:
  - For each step, add the current element to the result.
  - The direction of movement depends on the sum of indices (row + col):
  - Even sum → move up-right (row--, col++).
  - Odd sum → move down-left (row++, col--).
- Boundary Conditions:
  - While moving up-right:
      - If we are at the last column, move down (row++).
      - Else if we are at the first row, move right (col++).

  - While moving down-left:
      - If we are at the last row, move right (col++).
      - Else if we are at the first column, move down (row++).

- Repeat until all m * n elements are filled in the result array.
- Return the result array containing elements in diagonal order.
-  Example : Input: mat = [[1,2,3],[4,5,6],[7,8,9]]

**Complexity**

- Time complexity: O (M * N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O (1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/diagonal-traverse/solutions/7118780/)_

```java
import java.util.*;

public class Solution0498_DiagonalTraverse_Approach3 {
    public int[] findDiagonalOrder(int[][] matrix) {
        if (matrix == null || matrix.length == 0) return new int[0];

        int m = matrix.length, n = matrix[0].length;
        int[] result = new int[m * n];
        int row = 0, col = 0;

        for (int i = 0; i < m * n; i++) {
            result[i] = matrix[row][col];

            if ((row + col) % 2 == 0) {
                if (col == n - 1) row++;
                else if (row == 0) col++;
                else { row--; col++; }
            } else {
                if (row == m - 1) col++;
                else if (col == 0) row++;
                else { row++; col--; }
            }
        }

        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0498_DiagonalTraverse_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_0498_diagonal_traverse/java/Solution0498_DiagonalTraverse_Approach1Test.java)
- [`Solution0498_DiagonalTraverse_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_0498_diagonal_traverse/java/Solution0498_DiagonalTraverse_Approach2Test.java)
- [`Solution0498_DiagonalTraverse_Approach3Test.java`](../../../../../../test/java/leetcode/matrix/lc_0498_diagonal_traverse/java/Solution0498_DiagonalTraverse_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
