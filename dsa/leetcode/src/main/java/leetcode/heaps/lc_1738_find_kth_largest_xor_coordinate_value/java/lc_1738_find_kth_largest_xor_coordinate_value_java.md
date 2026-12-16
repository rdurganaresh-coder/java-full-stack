<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #1738 — Find Kth Largest XOR Coordinate Value

### *Heaps & Priority Queues · Array, Divide and Conquer, Bit Manipulation, Sorting, Heap (Priority Queue), Matrix, Prefix Sum, Quickselect*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1738** | 🟡 Medium | Array, Divide and Conquer, Bit Manipulation, Sorting, Heap (Priority Queue), Matrix, Prefix Sum, Quickselect | [`Solution1738_FindKthLargestXorCoordinateValue_Approach1.java`](./Solution1738_FindKthLargestXorCoordinateValue_Approach1.java) · [`Solution1738_FindKthLargestXorCoordinateValue_Approach2.java`](./Solution1738_FindKthLargestXorCoordinateValue_Approach2.java) | [Open Problem](https://leetcode.com/problems/find-kth-largest-xor-coordinate-value/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a 2D `matrix` of size `m x n`, consisting of non-negative integers. You are also given an integer `k`.

The **value** of coordinate `(a, b)` of the matrix is the XOR of all `matrix[i][j]` where `0 <= i <= a < m` and `0 <= j <= b < n` **(0-indexed)**.

Find the `k^th` largest value **(1-indexed)** of all the coordinates of `matrix`.

**Example 1:**
    
    
    **Input:** matrix = [[5,2],[1,6]], k = 1
    **Output:** 7
    **Explanation:** The value of coordinate (0,1) is 5 XOR 2 = 7, which is the largest value.
    

**Example 2:**
    
    
    **Input:** matrix = [[5,2],[1,6]], k = 2
    **Output:** 5
    **Explanation:** The value of coordinate (0,0) is 5 = 5, which is the 2nd largest value.
    

**Example 3:**
    
    
    **Input:** matrix = [[5,2],[1,6]], k = 3
    **Output:** 4
    **Explanation:** The value of coordinate (1,0) is 5 XOR 1 = 4, which is the 3rd largest value.

**Constraints:**

  * `m == matrix.length`
  * `n == matrix[i].length`
  * `1 <= m, n <= 1000`
  * `0 <= matrix[i][j] <= 10^6`
  * `1 <= k <= m * n`

---

## ☕ Java Solutions

### 💡 Approach 1: || Easy To Understand || Heap + Bit Manipulation + 2D - Prefix Sum ||  — [`Solution1738_FindKthLargestXorCoordinateValue_Approach1.java`](./Solution1738_FindKthLargestXorCoordinateValue_Approach1.java)

#### 📝 Explanation

**Complexity**

- Time complexity: O(m * n + (m * n)log(k))
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(k)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/find-kth-largest-xor-coordinate-value/solutions/8307196/)_

```java
import java.util.*;

public class Solution1738_FindKthLargestXorCoordinateValue_Approach1 {
    public int kthLargestValue(int[][] mat, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        convertPrefixGrid(mat);
        for(int i = 0 ; i < mat.length ; i++){
            for(int j = 0 ; j < mat[0].length ; j++){
                pq.offer(mat[i][j]);
                if(pq.size() > k){
                    pq.poll();
                }
            }
        }
        return pq.peek();
    }
    private void convertPrefixGrid(int[][]mat){
        for(int i = 1 ; i < mat[0].length ; i++){
            mat[0][i] ^= mat[0][i - 1];
        }
        for(int i = 1 ; i < mat.length ; i++){
            mat[i][0] ^= mat[i - 1][0];
        }
        for(int i = 1 ; i < mat.length ; i++){
            for(int j = 1 ; j < mat[0].length ; j++){
                mat[i][j] = mat[i][j] ^ mat[i - 1][j] ^ mat[i][j - 1] ^ mat[i - 1][j - 1]; 
            }
        }
    }
}
```

### 💡 Approach 2: [JAVA] Simple Prefix Sum + Sorting | Easy Code — [`Solution1738_FindKthLargestXorCoordinateValue_Approach2.java`](./Solution1738_FindKthLargestXorCoordinateValue_Approach2.java)

```java
import java.util.*;

/*
Note:
    I always write my solutions in this detailed, story-like style because:
        1. It forces me to understand *why* each step works, not just *how*.
        2. It helps future readers (and myself) recall the reasoning process.
        3. It documents both the dead ends and the final approach,
            showing the evolution of thought.
        4. It’s more than just code—it’s a guided explanation, almost like a tutorial.

        If you find this style useful, please consider giving an upvote ❤️
        so others can benefit from this explanation too!
*/

public class Solution1738_FindKthLargestXorCoordinateValue_Approach2 {
    public int kthLargestValue(int[][] M, int k) {

        /*
            We maintain a dp[i][j], which strores the xor value upto (i,j).
            Now for the i+1, row, we maintain a temp variable, which stores the xor upto
            jth element in that row.
            So now dp[i+1][j] = dp[i][j] ^ temp ;

            Then simply store each dp[i][j] value in a array, and return the Kth largest.
        */

        int m = M.length ;
        int n = M[0].length ;

        int[][] dp = new int[m][n] ;

        int len = m * n ;
        int[] res = new int[len] ;
        int idx = 0 ;

        int curr = 0 ;
        for(int c = 0 ; c < n ; c++)
        {
            curr ^= M[0][c] ;
            dp[0][c] = curr ;
            res[idx++] = curr ;
        }

        for(int r = 1 ; r < m ; r++)
        {
            int temp = 0 ;
            for(int c = 0 ; c < n ; c++)
            {
                temp ^= M[r][c] ;
                int val = temp^dp[r-1][c] ;
                dp[r][c] = val ;
                res[idx++] = val ;
            }
        }

        Arrays.sort(res) ;

        return res[len - k] ;
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1738_FindKthLargestXorCoordinateValue_Approach1Test.java`](../../../../../../test/java/leetcode/heaps/lc_1738_find_kth_largest_xor_coordinate_value/java/Solution1738_FindKthLargestXorCoordinateValue_Approach1Test.java)
- [`Solution1738_FindKthLargestXorCoordinateValue_Approach2Test.java`](../../../../../../test/java/leetcode/heaps/lc_1738_find_kth_largest_xor_coordinate_value/java/Solution1738_FindKthLargestXorCoordinateValue_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
