<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #74 — Search a 2D Matrix

### *Binary Search · Array, Binary Search, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#74** | 🟡 Medium | Array, Binary Search, Matrix | [`Solution0074_SearchA2dMatrix_Approach1.java`](./Solution0074_SearchA2dMatrix_Approach1.java) · [`Solution0074_SearchA2dMatrix_Approach2.java`](./Solution0074_SearchA2dMatrix_Approach2.java) | [Open Problem](https://leetcode.com/problems/search-a-2d-matrix/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an `m x n` integer matrix `matrix` with the following two properties:

  * Each row is sorted in non-decreasing order.
  * The first integer of each row is greater than the last integer of the previous row.



Given an integer `target`, return `true` _if_ `target` _is in_ `matrix` _or_ `false` _otherwise_.

You must write a solution in `O(log(m * n))` time complexity.

**Example 1:**

![](./images/lc_0074_search_a_2d_matrix_img1.jpg)
    
    
    **Input:** matrix = [[1,3,5,7],[10,11,16,20],[23,30,34,60]], target = 3
    **Output:** true
    

**Example 2:**

![](./images/lc_0074_search_a_2d_matrix_img2.jpg)
    
    
    **Input:** matrix = [[1,3,5,7],[10,11,16,20],[23,30,34,60]], target = 13
    **Output:** false
    

**Constraints:**

  * `m == matrix.length`
  * `n == matrix[i].length`
  * `1 <= m, n <= 100`
  * `-10^4 <= matrix[i][j], target <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】Simple Solution — [`Solution0074_SearchA2dMatrix_Approach1.java`](./Solution0074_SearchA2dMatrix_Approach1.java)

#### 📝 Explanation

**Intuition**

Using binary search twice. (At the bottom of this arcile, I put a new solution with single binary search as a bonus code)

---

**Solution Video**

**Subscribe to my channel from here.**

---

**Approach**

This is based on Python. Other might be different a bit.

1. Initialize `top` to 0 and `bot` to the length of the matrix minus 1.

2. Use a binary search algorithm to find a row where the target could potentially exist. Repeat the following steps while `top` is less than or equal to `bot`:
   a. Calculate the middle index `mid` as the average of `top` and `bot`.
   b. Check if the value at `matrix[mid][0]` is less than the `target` and the value at `matrix[mid][-1]` (last element in the row) is greater than the `target`. If this condition is met, it means the target could potentially exist in this row. Break the loop.
   c. If the value at `matrix[mid][0]` is greater than the `target`, update `bot` to be `mid - 1` to search in the upper half.
   d. Otherwise, update `top` to be `mid + 1` to search in the lower half.

3. After exiting the above loop, the variable `row` will hold the index of the row where the target could potentially exist.

4. Initialize `left` to 0 and `right` to the length of the row minus 1.

5. Use another binary search algorithm to search for the target within the selected row. Repeat the following steps while `left` is less than or equal to `right`:
   a. Calculate the middle index `mid` as the average of `left` and `right`.
   b. Check if the value at `matrix[row][mid]` is equal to the `target`. If it is, return `True` as the target is found.
   c. If the value at `matrix[row][mid]` is greater than the `target`, update `right` to be `mid - 1` to search in the left half.
   d. Otherwise, update `left` to be `mid + 1` to search in the right half.

6. If the second binary search loop completes without finding the target, return `False` as the target is not in the matrix.

This algorithm efficiently searches for the `target` in a sorted matrix using binary search in both rows and columns.

**Complexity**

- Time complexity: O(log(m) + log(n))

- Space complexity: O(1)

These are bonus codes. If you want to solve this question with single binary search, please use these. I created the video around Feb 2023 and I solved this question with single binary search on Aug 7th 2023.

---

Thank you for reading my post.

**⭐️ Subscribe URL**

**⭐️ My recent video**

**121 Best Time to Buy and Sell Stock**

_Explanation source: [original post](https://leetcode.com/problems/search-a-2d-matrix/solutions/6750177/)_

```java
import java.util.*;

public class Solution0074_SearchA2dMatrix_Approach1 {
    public boolean searchMatrix(int[][] matrix, int target) {
        int top = 0;
        int bot = matrix.length - 1;

        while (top <= bot) {
            int mid = (top + bot) / 2;

            if (matrix[mid][0] < target && matrix[mid][matrix[mid].length - 1] > target) {
                break;
            } else if (matrix[mid][0] > target) {
                bot = mid - 1;
            } else {
                top = mid + 1;
            }
        }

        int row = (top + bot) / 2;

        int left = 0;
        int right = matrix[row].length - 1;

        while (left <= right) {
            int mid = (left + right) / 2;

            if (matrix[row][mid] == target) {
                return true;
            } else if (matrix[row][mid] > target) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }

        return false;        
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0074_SearchA2dMatrix_Approach2.java`](./Solution0074_SearchA2dMatrix_Approach2.java)

```java
import java.util.*;

//Similar to binary search in 1D array, here the search space is from (0,0) to (m-1,n-1)
public class Solution0074_SearchA2dMatrix_Approach2 {

    public boolean searchMatrix(int[][] matrix, int target) {
        int i = 0, j = matrix[0].length - 1;
        while (i < matrix.length && j >= 0) {
            if (matrix[i][j] == target) {
		 return true;
	    } else if (matrix[i][j] > target) {
		 j--;
	    } else {
		 i++;
	    }
        }
        return false;
    }

    //    Time: O(log(mn)) | Space: O(1)
    public boolean searchMatrix2(int[][] matrix, int target) {
        if(matrix.length == 0) return false;

        int rows = matrix.length;
        int columns = matrix[0].length;

        int low = 0;
        int high = rows * columns;

        while(low < high) {
            int mid = (low+high)/2;

            if(matrix[mid/columns][mid%columns] == target) {
                return true;
            } else if (matrix[mid/columns][mid%columns] < target) {
                low = mid+1;
            } else {
                high = mid;
            }
        }
        return false;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0074_SearchA2dMatrix_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0074_search_a_2d_matrix/java/Solution0074_SearchA2dMatrix_Approach1Test.java)
- [`Solution0074_SearchA2dMatrix_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0074_search_a_2d_matrix/java/Solution0074_SearchA2dMatrix_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
