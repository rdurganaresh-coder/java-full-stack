<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #1284 — Minimum Number of Flips to Convert Binary Matrix to Zero Matrix

### *Matrices & Grids · Array, Hash Table, Bit Manipulation, Breadth-First Search, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1284** | 🔴 Hard | Array, Hash Table, Bit Manipulation, Breadth-First Search, Matrix | [`Solution1284_MinimumNumberOfFlipsToConvertBinaryMatrixToZeroMatrix_Approach1.java`](./Solution1284_MinimumNumberOfFlipsToConvertBinaryMatrixToZeroMatrix_Approach1.java) · [`Solution1284_MinimumNumberOfFlipsToConvertBinaryMatrixToZeroMatrix_Approach2.java`](./Solution1284_MinimumNumberOfFlipsToConvertBinaryMatrixToZeroMatrix_Approach2.java) | [Open Problem](https://leetcode.com/problems/minimum-number-of-flips-to-convert-binary-matrix-to-zero-matrix/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a `m x n` binary matrix `mat`. In one step, you can choose one cell and flip it and all the four neighbors of it if they exist (Flip is changing `1` to `0` and `0` to `1`). A pair of cells are called neighbors if they share one edge.

Return the _minimum number of steps_ required to convert `mat` to a zero matrix or `-1` if you cannot.

A **binary matrix** is a matrix with all cells equal to `0` or `1` only.

A **zero matrix** is a matrix with all cells equal to `0`.

**Example 1:**

![](./images/lc_1284_minimum_number_of_flips_to_convert_binary_matrix_to_zero_matri_img1.png)
    
    
    **Input:** mat = [[0,0],[0,1]]
    **Output:** 3
    **Explanation:** One possible solution is to flip (1, 0) then (0, 1) and finally (1, 1) as shown.
    

**Example 2:**
    
    
    **Input:** mat = [[0]]
    **Output:** 0
    **Explanation:** Given matrix is a zero matrix. We do not need to change it.
    

**Example 3:**
    
    
    **Input:** mat = [[1,0,0],[1,0,0]]
    **Output:** -1
    **Explanation:** Given matrix cannot be a zero matrix.
    

**Constraints:**

  * `m == mat.length`
  * `n == mat[i].length`
  * `1 <= m, n <= 3`
  * `mat[i][j]` is either `0` or `1`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1284_MinimumNumberOfFlipsToConvertBinaryMatrixToZeroMatrix_Approach1.java`](./Solution1284_MinimumNumberOfFlipsToConvertBinaryMatrixToZeroMatrix_Approach1.java)

```java
import java.util.*;

public class Solution1284_MinimumNumberOfFlipsToConvertBinaryMatrixToZeroMatrix_Approach1 {
    
    private int better(int x, int y) {
        return x < 0 || (y >= 0 && y < x)? y : x;
    }
    
    private int dfs(int[][] mat, List<Integer> operations) {
        if (operations.size() == mat[0].length) {
            int[] changed = new int[mat[0].length];
            int[] lastState = operations
                .stream()
                .mapToInt(Integer::intValue)
                .toArray();
            int maybe = 0;
            for (int[] row : mat) {
                int[] state = changed;
                for (int j = 0; j < row.length; ++j) {
                    state[j] ^= row[j];
                    if (lastState[j] == 1) {
                        state[j] ^= 1;
                        if (j > 0) {
                            state[j - 1] ^= 1;
                        }
                        if (j + 1 < row.length) {
                            state[j + 1] ^= 1;
                        }
                        ++maybe;
                    }
                }
                changed = lastState;
                lastState = state;
            }
            for (int x : lastState) {
                if (x == 1) {
                    return -1;
                }
            }
            return maybe;
        }
        operations.add(0);
        final int maybe1 = dfs(mat, operations);
        operations.set(operations.size() - 1, 1);
        final int maybe2 = dfs(mat, operations);
        operations.remove(operations.size() - 1);
        return better(maybe1, maybe2);
    }
    
    public int minFlips(int[][] mat) {
        return dfs(mat, new ArrayList<>());  
    }
}
```

### 💡 Approach 2: 23/4/26 - BFS — [`Solution1284_MinimumNumberOfFlipsToConvertBinaryMatrixToZeroMatrix_Approach2.java`](./Solution1284_MinimumNumberOfFlipsToConvertBinaryMatrixToZeroMatrix_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/minimum-number-of-flips-to-convert-binary-matrix-to-zero-matrix/solutions/8078324/)_

```java
import java.util.*;

// This code can be heavily optimized by modifying the Data class
// We can use int to store the states
// And modify the int value by thinking it as an array 
class Data{
    int arr[][];
    int steps;
    Data(int arr[][],int steps){
        int m = arr.length;
        int n = arr[0].length;

        this.arr = new int[m][n];

        for(int r=0;r<m;r++){
            for(int c=0;c<n;c++){
                this.arr[r][c] = arr[r][c];
            }
        }
        
        this.steps = steps;
    }
}

public class Solution1284_MinimumNumberOfFlipsToConvertBinaryMatrixToZeroMatrix_Approach2 {
    public int minFlips(int[][] mat) {
        int m = mat.length;
        int n = mat[0].length;

        int len = m * n;

        PriorityQueue<Data> q = new PriorityQueue<>((a,b)->(a.steps-b.steps));
        Set<String> set = new HashSet<>();

        q.offer(new Data(mat,0));

        while(!q.isEmpty()){
            Data d = q.poll();
            int arr[][] = d.arr;
            int ct = 0;

            StringBuilder sb = new StringBuilder("");

            for(int r=0;r<m;r++){
                for(int c=0;c<n;c++){
                    sb.append(arr[r][c]);
                    if(arr[r][c] == 1)
                        ct++;
                }
            }

            if(ct == 0)
                return d.steps;

            String state = sb.toString();

            if(set.contains(state))
                continue;
            
            set.add(state);
            
            for(int r=0;r<m;r++){
                for(int c=0;c<n;c++){

                    int nxtDir[][] = new int[][]{{r+1,c+0},{r-1,c+0},{r+0,c+1},{r+0,c-1}};
                    
                    arr[r][c] ^= 1;
                    for(int i=0;i<4;i++){
                        int nR = nxtDir[i][0];
                        int nC = nxtDir[i][1];
                        if(nR >= 0 && nR < m && nC >= 0 && nC < n)
                            arr[nR][nC] ^= 1;
                    }

                    q.offer(new Data(arr,d.steps+1));

                    arr[r][c] ^= 1;
                    for(int i=0;i<4;i++){
                        int nR = nxtDir[i][0];
                        int nC = nxtDir[i][1];
                        if(nR >= 0 && nR < m && nC >= 0 && nC < n)
                            arr[nR][nC] ^= 1;
                    }

                }
            }

        }

        return -1;

    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1284_MinimumNumberOfFlipsToConvertBinaryMatrixToZeroMatrix_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_1284_minimum_number_of_flips_to_convert_binary_matrix_to_zero_matri/java/Solution1284_MinimumNumberOfFlipsToConvertBinaryMatrixToZeroMatrix_Approach1Test.java)
- [`Solution1284_MinimumNumberOfFlipsToConvertBinaryMatrixToZeroMatrix_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_1284_minimum_number_of_flips_to_convert_binary_matrix_to_zero_matri/java/Solution1284_MinimumNumberOfFlipsToConvertBinaryMatrixToZeroMatrix_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
