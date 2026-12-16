<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #363 — Max Sum of Rectangle No Larger Than K

### *Binary Search · Array, Binary Search, Matrix, Prefix Sum, Ordered Set*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#363** | 🔴 Hard | Array, Binary Search, Matrix, Prefix Sum, Ordered Set | [`Solution0363_MaxSumOfRectangleNoLargerThanK.java`](./Solution0363_MaxSumOfRectangleNoLargerThanK.java) | [Open Problem](https://leetcode.com/problems/max-sum-of-rectangle-no-larger-than-k/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an `m x n` matrix `matrix` and an integer `k`, return _the max sum of a rectangle in the matrix such that its sum is no larger than_ `k`.

It is **guaranteed** that there will be a rectangle with a sum no larger than `k`.

**Example 1:**

![](./images/lc_0363_max_sum_of_rectangle_no_larger_than_k_img1.jpg)
    
    
    **Input:** matrix = [[1,0,1],[0,-2,3]], k = 2
    **Output:** 2
    **Explanation:** Because the sum of the blue rectangle [[0, 1], [-2, 3]] is 2, and 2 is the max number no larger than k (k = 2).
    

**Example 2:**
    
    
    **Input:** matrix = [[2,2,-1]], k = 3
    **Output:** 3
    

**Constraints:**

  * `m == matrix.length`
  * `n == matrix[i].length`
  * `1 <= m, n <= 100`
  * `-100 <= matrix[i][j] <= 100`
  * `-10^5 <= k <= 10^5`



**Follow up:** What if the number of rows is much larger than the number of columns?

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution0363_MaxSumOfRectangleNoLargerThanK.java`](./Solution0363_MaxSumOfRectangleNoLargerThanK.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**: There are probably too many rectangles (and thus too many cells to add) to brute force this.  But if we can speed up the computation of the sum of a given rectangle, then can we expect to reach an answer without TLE?  We can get a sense of this from the limits.  The max width and height of the matrix are both 100.  Let\'s take these maxima as the worst case.  So we have 100 choices of starting row and thus 100x101/2 choices of starting row and height.  Similarly, we have 100x101/2 choices for starting column and width.  So we have 25502500 total rectangles to compute in the worst case.  This is about 2.5x10^7.  If we can keep the computation of each rectangle O[1] then we\'ll have O\\[m^2 n^2\\] for our overall runtime.  What if we track the bottom right sums of the complete rectangles (ending at height-1, width-1, inclusive) at a given (r0, c0)?  (This is actually more of a suffix sum than a prefix sum, but let\'s see where it goes.)  Then, we have a way to compute the sum of a rectangle (r0, c0, rf, cf).  (Here, `r0` means initial (top) row, `rf` = final (bottom) row, `c0` = initial (left) column and `cf` = final (right) column).  We can visualize this to see it:

The entire rectangle (r0, c0, height, width) is comprised of four inner rectangles.  And if we precompute the entire rectangles (\\*, \\*, height, width) then we can say that:

target rectangle = (r0, c0, height, width) - (r0, cf+1, height, width) - (rf+1, c0, height, width) + (rf+1, cf+1, height, width)

Note that we are adding in the lower-right rectangle again because we have subtracted it away twice, so we add it back in to ensure our sum is correct.

So, we can see, if we precompute the sum for every rectangle (\\*, \\*, height, width), we can compute the sum of every rectangle (\\*, \\*, \\*, \\*) with two subtractions and an addition.  This keeps us under 10^8 operations and might be fast enough to complete within the time limit.

**Buillding up the  bottom-right sums**:  We take advantage of the same identity, building the sum up from m, n right-to-left and bottom-to-top.  We\'ll use a sum matrix of size \\[m+1\\]\\[n+1\\] in order to have zeros at the extremes and not worry about range checking in our sums matrix.  If our matrix name for sums is `brsum` for "bottom-right sum", and if we notice that our new sum at (r, c) is the value at (r, c) plus the sum to the right, plus the sum below, minus the sum below-and-right (we have to subtract it because it got added twice), we have

**Optimizations**: First, if we encounter the value k in the matrix at (r, c), then we have a 1x1 rectangle with sum k - this means our answer is k and we can simply return early.  Second, as we are computing all sums for all possible rectangles, if we encounter k as a rectangle sum, we can also return early, as there is no way to improve upon this.

**Code**: O\\[m\\*n\\] space, O\\[m^2\\*n^2\\] time.  Runtimes around ~230ms plus or minus 20ms, faster than about 75 or 80% as of May 2022.  Not the most optimal algorithm, but completes well within the time limit.

**Note**: Could we go faster with other approaches?  Yes, we could, if the effort is worth the runtime reduction.  But my goal for this solution was to find something we could be expected to remember (or develop easily from first principles) and implement quickly and accurately, which handles the constraints we are given, including time.  As someone who hires engineers and engineering managers, I would be quite satisfied with this approach combined with a mention that Kadane\'s algorithm could probably be used to go faster, but some research and experimentation would be necessary.  In the information age, I don\'t think we need to memorize everything.  Knowing things exist and being able to assimilate new information is often more than sufficient.  And sometimes understanding when perfect is the enemy of good is a useful skill.

Thanks for reading, and happy coding!

_Explanation source: [original post](https://leetcode.com/problems/max-sum-of-rectangle-no-larger-than-k/solutions/2088522/)_

```java
import java.util.*;

public class Solution0363_MaxSumOfRectangleNoLargerThanK {
    public int maxSumSubmatrix(int[][] matrix, int k) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0363_MaxSumOfRectangleNoLargerThanKTest.java`](../../../../../../test/java/leetcode/binary_search/lc_0363_max_sum_of_rectangle_no_larger_than_k/java/Solution0363_MaxSumOfRectangleNoLargerThanKTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
