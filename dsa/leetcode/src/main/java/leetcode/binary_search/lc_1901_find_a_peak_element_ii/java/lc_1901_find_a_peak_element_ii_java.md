<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #1901 — Find a Peak Element II

### *Binary Search · Array, Binary Search, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1901** | 🟡 Medium | Array, Binary Search, Matrix | [`Solution1901_FindAPeakElementIi_Approach1.java`](./Solution1901_FindAPeakElementIi_Approach1.java) · [`Solution1901_FindAPeakElementIi_Approach2.java`](./Solution1901_FindAPeakElementIi_Approach2.java) · [`Solution1901_FindAPeakElementIi_Approach3.java`](./Solution1901_FindAPeakElementIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-a-peak-element-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A **peak** element in a 2D grid is an element that is **strictly greater** than all of its **adjacent** neighbors to the left, right, top, and bottom.

Given a **0-indexed** `m x n` matrix `mat` where **no two adjacent cells are equal** , find **any** peak element `mat[i][j]` and return _the length 2 array_`[i,j]`.

You may assume that the entire matrix is surrounded by an **outer perimeter** with the value `-1` in each cell.

You must write an algorithm that runs in `O(m log(n))` or `O(n log(m))` time.

**Example 1:**

![](./images/lc_1901_find_a_peak_element_ii_img1.png)
    
    
    **Input:** mat = [[1,4],[3,2]]
    **Output:** [0,1]
    **Explanation:** Both 3 and 4 are peak elements so [1,0] and [0,1] are both acceptable answers.
    

**Example 2:**

**![](./images/lc_1901_find_a_peak_element_ii_img2.png)**
    
    
    **Input:** mat = [[10,20,15],[21,30,14],[7,16,32]]
    **Output:** [1,1]
    **Explanation:** Both 30 and 32 are peak elements so [1,1] and [2,2] are both acceptable answers.
    

**Constraints:**

  * `m == mat.length`
  * `n == mat[i].length`
  * `1 <= m, n <= 500`
  * `1 <= mat[i][j] <= 10^5`
  * No two adjacent cells are equal.

---

## ☕ Java Solutions

### 💡 Approach 1: 💯✅Understanding The Optimal Way✅🚀& Problem pattern🔥✔| JAVA 🍵| PYTHON🐍 | C++ ©| JAVASCRIPT✔ — [`Solution1901_FindAPeakElementIi_Approach1.java`](./Solution1901_FindAPeakElementIi_Approach1.java)

#### 📝 Explanation

**Intuition**

> To find a peak element in a 2D grid efficiently, we leverage the matrix's sorted properties. A peak element is strictly greater than its adjacent neighbors. By using a binary search approach on columns and checking neighbors, we can locate a peak without exploring the entire matrix.

---

**Problem Pattern**

> This is a **"Binary Search on Columns with Neighbor Check"** problem. The key is to reduce the search space by half in each step by comparing elements in adjacent columns.

---

**Approach**

> 1. **Binary Search on Columns**: Start with the entire range of columns and narrow down based on comparisons.

> 2. **Find Column Maximum**: For the current middle column, find the row with the maximum element.

> 3. **Check Neighbors**: Compare this maximum element with its left and right neighbors to decide the search direction.

> 4. **Adjust Search Range**: Move towards the column with a higher neighbor, ensuring the search space is halved each time.

---

**Explanation**

> - **Binary Search**: Efficiently narrows down columns to check.
> - **Neighbor Comparison**: Determines the direction to search for a higher element, ensuring a peak is found.

---

**Why Binary Search?**

> - **Efficiency**: Reduces the time complexity to $$O(mlogn)$$ , where $$m$$ is rows and $$n$$ is columns.

> - **Guaranteed Peak**: Due to the matrix properties, a peak exists and can be found by halving the search space.

---

**Complexity**

> - **Time**: $$O(mlogn) $$
 Binary search over $$(n) $$ columns, each requiring $$O(m)$$ time to find the column max.

> - **Space**: $$O(1)$$
 No extra space used.

---

**Setting Low and High**

> - **Initialization**: Start with `low = 0` and `high = n - 1` (all columns).

> - **Adjustment**: Move `low` or `high` based on neighbor comparisons.

---

**Checking Feasibility**

> - **Column Max**: Find the row with the maximum element in the current column.

> - **Neighbor Check**: Compare this max with left and right neighbors (if they exist).

---

**Step-by-Step Example**

**Example 1**:
> - **Input**: `mat = [[1,4],[3,2]]`, target peak.

> - **Steps**:
>   1. `low=0`, `high=1`, `mid=0`.
>   2. Max in column 0: 3 (row 1).
>   3. Compare left (none) and right (column 1, value 2). 3 > 2 → peak found at `[1,0]`.

**Example 2**:
> - **Input**: `mat = [[10,20,15],[21,30,14],[7,16,32]]`.

> - **Steps**:
>   1. `low=0`, `high=2`, `mid=1`.
>   2. Max in column 1: 30 (row 1).
>   3. Compare left (20 < 30) and right (14 < 30) → peak found at `[1,1]`.

---

**Key Insights**

> - **Binary Search on Columns**: Efficiently narrows the search space.

> - **Column Max Check**: Ensures we have the highest element in the current column.

> - **Neighbor Comparison**: Directs the search towards potential peaks.

---

**Real-World Example**

> Imagine a temperature grid where each row and column represents locations sorted by temperature. Finding a peak efficiently helps identify the hottest spot without checking every location.

---
`Feel free to comment if you guys are having any doubts or problems`

---

**UpVote Please**

---

_Explanation source: [original post](https://leetcode.com/problems/find-a-peak-element-ii/solutions/6706169/)_

```java
import java.util.*;

public class Solution1901_FindAPeakElementIi_Approach1 {
    public int[] findPeakGrid(int[][] mat) {
        int m = mat.length, n = mat[0].length;
        int low = 0, high = n - 1;
        
        while (low <= high) {
            int mid = low + (high - low) / 2;
            int maxRow = 0;
            for (int i = 0; i < m; i++) {
                if (mat[i][mid] > mat[maxRow][mid]) {
                    maxRow = i;
                }
            }
            
            boolean leftIsBigger = mid > 0 && mat[maxRow][mid - 1] > mat[maxRow][mid];
            boolean rightIsBigger = mid < n - 1 && mat[maxRow][mid + 1] > mat[maxRow][mid];
            
            if (!leftIsBigger && !rightIsBigger) {
                return new int[]{maxRow, mid};
            } else if (leftIsBigger) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return new int[]{-1, -1};
    }
}
```

### 💡 Approach 2: Binary Search on Columns || O(M log N)  ✅ — [`Solution1901_FindAPeakElementIi_Approach2.java`](./Solution1901_FindAPeakElementIi_Approach2.java)

#### 📝 Explanation

**Intuition**

This problem is a 2D extension of the "Find Peak Element" (1D) problem. In 1D, we used Binary Search to find a peak in $O(\log n)$. For 2D, we want to achieve something similar, ideally better than the brute force $O(m \times n)$.

The core idea is to perform **Binary Search on Columns**.
If we select a column `mid` and find the **maximum element** in that column, let's say at `mat[maxRow][mid]`, we know for sure it is greater than its top and bottom neighbors (because it's the maximum in that column).
Now, we only need to check its horizontal neighbors:
1.  If `mat[maxRow][mid]` is smaller than its **right** neighbor, a peak must exist in the columns to the right.
2.  If `mat[maxRow][mid]` is smaller than its **left** neighbor, a peak must exist in the columns to the left.
3.  Otherwise, `mat[maxRow][mid]` is larger than all four neighbors, making it a peak.

**Approach**

1.  **Binary Search Range:** Initialize `startCol = 0` and `endCol = n - 1`.
2.  **Iterate:** While `startCol <= endCol`:
    * **Find Mid:** `midCol = startCol + (endCol - startCol) / 2`.
    * **Find Global Max in Column:** Iterate through all rows for the current `midCol` to find the row index `maxRow` containing the largest value. This takes $O(m)$.
    * **Compare Neighbors:**
        * **Left Neighbor:** Check if `midCol > 0` and if `mat[maxRow][midCol - 1] > mat[maxRow][midCol]`. If true, the peak is to the left (`endCol = midCol - 1`).
        * **Right Neighbor:** Check if `midCol < n - 1` and if `mat[maxRow][midCol + 1] > mat[maxRow][midCol]`. If true, the peak is to the right (`startCol = midCol + 1`).
        * **Peak Found:** If neither neighbor is larger, then `mat[maxRow][midCol]` is the peak. Return `{maxRow, midCol}`.

**Complexity**

- Time complexity: $$O(M \log N)$$
  We perform binary search on $N$ columns (taking $\log N$ steps). In each step, we iterate through $M$ rows to find the maximum.

- Space complexity: $$O(1)$$
  We use constant extra space.

**Please Upvote**

_Explanation source: [original post](https://leetcode.com/problems/find-a-peak-element-ii/solutions/7474921/)_

```java
import java.util.*;

public class Solution1901_FindAPeakElementIi_Approach2 {
    public int[] findPeakGrid(int[][] mat) {
        int n = mat.length;
        int m = mat[0].length;
        
        int startCol = 0;
        int endCol = m - 1;

        while (startCol <= endCol) {
            int midCol = startCol + (endCol - startCol) / 2;
            
            // 1. Find the row with the maximum element in the current midCol
            int maxRow = 0;
            for (int i = 0; i < n; i++) {
                if (mat[i][midCol] > mat[maxRow][midCol]) {
                    maxRow = i;
                }
            }
            
            // 2. Compare with Left and Right neighbors
            // Check Left Neighbor
            boolean isLeftBig = midCol > 0 && mat[maxRow][midCol - 1] > mat[maxRow][midCol];
            // Check Right Neighbor
            boolean isRightBig = midCol < m - 1 && mat[maxRow][midCol + 1] > mat[maxRow][midCol];

            if (isLeftBig) {
                // Peak must be on the left side
                endCol = midCol - 1;
            } else if (isRightBig) {
                // Peak must be on the right side
                startCol = midCol + 1;
            } else {
                // Determine if it is a peak:
                // It is already max in its column (so > top and bottom).
                // We checked left and right, and neither is bigger.
                return new int[]{maxRow, midCol};
            }
        }
        
        return new int[]{-1, -1};
    }
}
```

### 💡 Approach 3: Binary Search Solution — [`Solution1901_FindAPeakElementIi_Approach3.java`](./Solution1901_FindAPeakElementIi_Approach3.java)

```java
import java.util.*;

public class Solution1901_FindAPeakElementIi_Approach3 
{
    public int findmax(int[][]mat,int mid)
    {
        int idx=0;
        int maxi=mat[0][mid];
        for(int i=1;i<mat.length;i++)
        {
            if(mat[i][mid]>maxi)
            {
                maxi=mat[i][mid];
                idx=i;
            }
        }
        return idx;
    }
    public int[] findPeakGrid(int[][] mat) 
    {
        int n=mat.length;
        int m=mat[0].length;
        int l=0;
        int r=m-1;
        while(l<=r)
        {
            int mid=l+(r-l)/2;
            int idx=findmax(mat,mid);
            int left=-1;
            int right=-1;
            if(mid-1>=0) left=mat[idx][mid-1];
            if(mid+1<m) right=mat[idx][mid+1];
            if(mat[idx][mid]>left&&mat[idx][mid]>right)
            {
                return new int[]{idx,mid};
            }
            else if(left>mat[idx][mid])
            {
                r=mid-1;
            }
            else
            {
                l=mid+1;
            }
        }
        return new int[]{-1,-1};
    }
//please upvote if you find helpful...
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1901_FindAPeakElementIi_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_1901_find_a_peak_element_ii/java/Solution1901_FindAPeakElementIi_Approach1Test.java)
- [`Solution1901_FindAPeakElementIi_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_1901_find_a_peak_element_ii/java/Solution1901_FindAPeakElementIi_Approach2Test.java)
- [`Solution1901_FindAPeakElementIi_Approach3Test.java`](../../../../../../test/java/leetcode/binary_search/lc_1901_find_a_peak_element_ii/java/Solution1901_FindAPeakElementIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
