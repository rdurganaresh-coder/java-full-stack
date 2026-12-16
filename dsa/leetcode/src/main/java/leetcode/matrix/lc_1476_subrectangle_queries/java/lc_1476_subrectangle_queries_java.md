<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #1476 — Subrectangle Queries

### *Matrices & Grids · Array, Design, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1476** | 🟡 Medium | Array, Design, Matrix | [`Solution1476_SubrectangleQueries.java`](./Solution1476_SubrectangleQueries.java) | [Open Problem](https://leetcode.com/problems/subrectangle-queries/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Implement the class `SubrectangleQueries` which receives a `rows x cols` rectangle as a matrix of integers in the constructor and supports two methods:

1.` updateSubrectangle(int row1, int col1, int row2, int col2, int newValue)`

  * Updates all values with `newValue` in the subrectangle whose upper left coordinate is `(row1,col1)` and bottom right coordinate is `(row2,col2)`.



2.` getValue(int row, int col)`

  * Returns the current value of the coordinate `(row,col)` from the rectangle.



**Example 1:**
    
    
    **Input**
    ["SubrectangleQueries","getValue","updateSubrectangle","getValue","getValue","updateSubrectangle","getValue","getValue"]
    [[[[1,2,1],[4,3,4],[3,2,1],[1,1,1]]],[0,2],[0,0,3,2,5],[0,2],[3,1],[3,0,3,2,10],[3,1],[0,2]]
    **Output**
    [null,1,null,5,5,null,10,5]
    **Explanation**
    SubrectangleQueries subrectangleQueries = new SubrectangleQueries([[1,2,1],[4,3,4],[3,2,1],[1,1,1]]);  
    // The initial rectangle (4x3) looks like:
    // 1 2 1
    // 4 3 4
    // 3 2 1
    // 1 1 1
    subrectangleQueries.getValue(0, 2); // return 1
    subrectangleQueries.updateSubrectangle(0, 0, 3, 2, 5);
    // After this update the rectangle looks like:
    // 5 5 5
    // 5 5 5
    // 5 5 5
    // 5 5 5 
    subrectangleQueries.getValue(0, 2); // return 5
    subrectangleQueries.getValue(3, 1); // return 5
    subrectangleQueries.updateSubrectangle(3, 0, 3, 2, 10);
    // After this update the rectangle looks like:
    // 5   5   5
    // 5   5   5
    // 5   5   5
    // 10  10  10 
    subrectangleQueries.getValue(3, 1); // return 10
    subrectangleQueries.getValue(0, 2); // return 5
    

**Example 2:**
    
    
    **Input**
    ["SubrectangleQueries","getValue","updateSubrectangle","getValue","getValue","updateSubrectangle","getValue"]
    [[[[1,1,1],[2,2,2],[3,3,3]]],[0,0],[0,0,2,2,100],[0,0],[2,2],[1,1,2,2,20],[2,2]]
    **Output**
    [null,1,null,100,100,null,20]
    **Explanation**
    SubrectangleQueries subrectangleQueries = new SubrectangleQueries([[1,1,1],[2,2,2],[3,3,3]]);
    subrectangleQueries.getValue(0, 0); // return 1
    subrectangleQueries.updateSubrectangle(0, 0, 2, 2, 100);
    subrectangleQueries.getValue(0, 0); // return 100
    subrectangleQueries.getValue(2, 2); // return 100
    subrectangleQueries.updateSubrectangle(1, 1, 2, 2, 20);
    subrectangleQueries.getValue(2, 2); // return 20
    

**Constraints:**

  * There will be at most `500` operations considering both methods: `updateSubrectangle` and `getValue`.
  * `1 <= rows, cols <= 100`
  * `rows == rectangle.length`
  * `cols == rectangle[i].length`
  * `0 <= row1 <= row2 < rows`
  * `0 <= col1 <= col2 < cols`
  * `1 <= newValue, rectangle[i][j] <= 10^9`
  * `0 <= row < rows`
  * `0 <= col < cols`

---

## ☕ Java Solutions

### 💡 Approach 1: Solution that Beats 100% — [`Solution1476_SubrectangleQueries.java`](./Solution1476_SubrectangleQueries.java)

#### 📝 Explanation

**Complexity**

- Time complexity: 20 ms
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: 48.66 MB
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/subrectangle-queries/solutions/7358864/)_

```java
import java.util.*;

public class Solution1476_SubrectangleQueries {
    class SubrectangleQueries {
    
        private int[][] rectangle;
    
        public SubrectangleQueries(int[][] rectangle) {
            // Deep copy to avoid external modification
            int rows = rectangle.length;
            int cols = rectangle[0].length;
            this.rectangle = new int[rows][cols];
            for (int i = 0; i < rows; i++) {
                System.arraycopy(rectangle[i], 0, this.rectangle[i], 0, cols);
            }
        }
        
        public void updateSubrectangle(int row1, int col1, int row2, int col2, int newValue) {
            for (int i = row1; i <= row2; i++) {
                for (int j = col1; j <= col2; j++) {
                    rectangle[i][j] = newValue;
                }
            }
        }
        
        public int getValue(int row, int col) {
            return rectangle[row][col];
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1476_SubrectangleQueriesTest.java`](../../../../../../test/java/leetcode/matrix/lc_1476_subrectangle_queries/java/Solution1476_SubrectangleQueriesTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
