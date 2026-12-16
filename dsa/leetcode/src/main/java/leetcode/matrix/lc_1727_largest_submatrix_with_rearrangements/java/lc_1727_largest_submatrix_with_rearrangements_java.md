<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #1727 — Largest Submatrix With Rearrangements

### *Matrices & Grids · Array, Greedy, Sorting, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1727** | 🟡 Medium | Array, Greedy, Sorting, Matrix | [`Solution1727_LargestSubmatrixWithRearrangements_Approach1.java`](./Solution1727_LargestSubmatrixWithRearrangements_Approach1.java) · [`Solution1727_LargestSubmatrixWithRearrangements_Approach2.java`](./Solution1727_LargestSubmatrixWithRearrangements_Approach2.java) · [`Solution1727_LargestSubmatrixWithRearrangements_Approach3.java`](./Solution1727_LargestSubmatrixWithRearrangements_Approach3.java) | [Open Problem](https://leetcode.com/problems/largest-submatrix-with-rearrangements/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a binary matrix `matrix` of size `m x n`, and you are allowed to rearrange the **columns** of the `matrix` in any order.

Return _the area of the largest submatrix within_`matrix` _where**every** element of the submatrix is _`1` _after reordering the columns optimally._

**Example 1:**

![](./images/lc_1727_largest_submatrix_with_rearrangements_img1.png)
    
    
    **Input:** matrix = [[0,0,1],[1,1,1],[1,0,1]]
    **Output:** 4
    **Explanation:** You can rearrange the columns as shown above.
    The largest submatrix of 1s, in bold, has an area of 4.
    

**Example 2:**

![](./images/lc_1727_largest_submatrix_with_rearrangements_img2.png)
    
    
    **Input:** matrix = [[1,0,1,0,1]]
    **Output:** 3
    **Explanation:** You can rearrange the columns as shown above.
    The largest submatrix of 1s, in bold, has an area of 3.
    

**Example 3:**
    
    
    **Input:** matrix = [[1,1,0],[1,0,1]]
    **Output:** 2
    **Explanation:** Notice that you must rearrange entire columns, and there is no way to make a submatrix of 1s larger than an area of 2.
    

**Constraints:**

  * `m == matrix.length`
  * `n == matrix[i].length`
  * `1 <= m * n <= 10^5`
  * `matrix[i][j]` is either `0` or `1`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1727_LargestSubmatrixWithRearrangements_Approach1.java`](./Solution1727_LargestSubmatrixWithRearrangements_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

Using sort for width.

---

**Solution Video**

These days, many people watch my video more than 70% of whole time, which is good to my channel reputation. Thank you!

I\'m creating this video or post with the goal of ensuring that viewers, whether they read the post or watch the video, won\'t waste their time. I\'m confident that if you spend 10 minutes watching the video, you\'ll grasp the understanding of this problem.

\u25A0 Timeline of the video

`0:05` How we can move columns
`1:09` Calculate height
`2:48` Calculate width
`4:10` Let\'s make sure it works
`5:40` Demonstrate how it works
`7:44` Coding
`9:59` Time Complexity and Space Complexity
`10:35` Summary of the algorithm with my solution code

**\u2B50\uFE0F\u2B50\uFE0F Don\'t forget to subscribe to my channel! \u2B50\uFE0F\u2B50\uFE0F**

My first goal is 10,000 (It\'s far from done \uD83D\uDE05)
Thank you for your support!

---

**Approach**

**How we think about a solution**

We should return the largest square in the metrix. Simply formula is

Let\'s think about this.

Since we can rearrange the matrix by entire columns, we can consider entire columns as a height.

**How can we rearrange the matrix?**

For example, we can move entire columns at index 2 to left.

We can\'t move part of columns like this.

**Calculate height at each column.**

In the end

In my solution code, we iterate through each row one by one, then calculate heights. It\'s not difficult. When current number is `1`, add height from above row to current place. You can check it later in my solution code.

**Calculate width at each row.**

Next, we need to think about width. We know that if each number is greater than `0`, it means that there is at least `1` in each position, so we can consider non zero position as `1` length for width.

Since we can rearrange the matrix by entire columns, we can sort each row to move zero position to small index(left side).

In the solution code, we sort each row one by one but image of entire matrix after sorting is like this.

After sorting, all zeros in each row move to left side, that means we have some numbers on the right side, so we can consider right side as part of width.

Calculation of each postion
Height is each number.
Width is length of row - current column index

**Are you sure sorting works?**

Somebody is wondering "Are you sure sorting works?"

Let\'s focus on `[0,2,3]`. This means at `column index 1`, there is `2` heights and at `column index 2`(different column index from `column index 1`), there are `3` heights.

So we are sure that we can create this matrix.

That\'s why at `matrix[2][1]`, we calculate `2`(= height from `matrix[1][1]` to `matrix[2][1]`) * `2`(= width from `matrix[2][1]` to `matrix[2][2]`).

Sorting enables the creation of heights from right to left in descending order. In other words, we are sure after `column index 1`, we have `at least 2 height or more`(in this case, we have `3 heights`), so definitely we can calculate size of the square(in this case, `2 * 2`).

Thank you sorting algorithm!
Let\'s wrap up the coding part quickly and grab a beer! lol

---

**Algorithm Overview**

1. Calculate Heights:
2. Calculate Maximum Area:

**Detailed Explanation**

1. **Calculate Heights:**

**Explanation:**
- This part iterates through each row (starting from the second row) and each column.
- If the current element is 1 (`matrix[i][j] == 1`), it adds the value from the previous row to the current element.
- This creates a cumulative sum of heights for each column, forming a "height matrix."

2. **Calculate Maximum Area:**

**Explanation:**
- This part initializes `res` to 0, which will store the maximum area.
- It then iterates through each row of the matrix.
- For each row, it sorts the heights in ascending order. This is crucial for calculating the maximum area.
- It iterates through the sorted heights and calculates the area for each height and its corresponding width.
- The maximum area is updated in the variable `res` if a larger area is found.

---

**Complexity**

- Time complexity: $$O(row * col * log(col))$$
Sort each row and each row has length of col.

- Space complexity: $$O(log col)$$ or $$O(col)$$
Except matrix. The sort() operation on the heights array utilizes a temporary working space, which can be estimated as $$O(log col)$$ or $$O(col)$$ in the worst case.

---

Thank you for reading my post.

\u25A0 Twitter
https://twitter.com/CodingNinjaAZ

**My next daily coding challenge post and video.**

post
https://leetcode.com/problems/number-of-ways-to-divide-a-long-corridor/solutions/4340183/video-give-me-7-minutes-how-we-think-about-a-solution/

video

\u25A0 Timeline of the video

`0:05` Return 0
`0:38` Think about a case where we can put dividers
`4:44` Coding
`7:18` Time Complexity and Space Complexity
`7:33` Summary of the algorithm with my solution code

**My previous daily coding challenge post and video.**

post
https://leetcode.com/problems/sum-of-absolute-differences-in-a-sorted-array/solutions/4329227/video-give-me-10-minutes-how-we-think-about-a-solution/

video

\u25A0 Timeline of the video

`0:05` How we can solve this question
`1:56` Calculate left total
`6:32` Calculate right total
`11:12` Create answers
`11:51` Coding
`14:14` Time Complexity and Space Complexity
`14:39` Summary of the algorithm with my solution code

_Explanation source: [original post](https://leetcode.com/problems/largest-submatrix-with-rearrangements/solutions/4331142/)_

```java
import java.util.*;

public class Solution1727_LargestSubmatrixWithRearrangements_Approach1 {
    public int largestSubmatrix(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;
        int ans = 0;
        
        for (int row = 0; row < m; row++) {
            for (int col = 0; col < n; col++) {
                if (matrix[row][col] != 0 && row > 0) {
                    matrix[row][col] += matrix[row - 1][col];
                }
            }
            
            int[] currRow = matrix[row].clone();
            Arrays.sort(currRow);
            for (int i = 0; i < n; i++) {
                ans = Math.max(ans, currRow[i] * (n - i));
            }
        }
        
        return ans;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1727_LargestSubmatrixWithRearrangements_Approach2.java`](./Solution1727_LargestSubmatrixWithRearrangements_Approach2.java)

```java
import java.util.*;

public class Solution1727_LargestSubmatrixWithRearrangements_Approach2 {
    public int largestSubmatrix(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;
        int[] prevRow = new int[n];
        int ans = 0;
        
        for (int row = 0; row < m; row++) {
            int[] currRow = matrix[row].clone();
            for (int col = 0; col < n; col++) {
                if (currRow[col] != 0) {
                    currRow[col] += prevRow[col];
                }
            }
            
            int[] sortedRow = currRow.clone();
            Arrays.sort(sortedRow);
            for (int i = 0; i < n; i++) {
                ans = Math.max(ans, sortedRow[i] * (n - i));
            }
            
            prevRow = currRow;
        }
        
        return ans;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1727_LargestSubmatrixWithRearrangements_Approach3.java`](./Solution1727_LargestSubmatrixWithRearrangements_Approach3.java)

```java
import java.util.*;

public class Solution1727_LargestSubmatrixWithRearrangements_Approach3 {
    public int largestSubmatrix(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;
        List<Pair<Integer,Integer>> prevHeights = new ArrayList();
        int ans = 0;
        
        for (int row = 0; row < m; row++) {
            List<Pair<Integer,Integer>> heights = new ArrayList();
            boolean[] seen = new boolean[n];
            
            for (Pair<Integer, Integer> pair : prevHeights) {
                int height = pair.getKey();
                int col = pair.getValue();
                if (matrix[row][col] == 1) {
                    heights.add(new Pair(height + 1, col));
                    seen[col] = true;
                }
            }
            
            for (int col = 0; col < n; col++) {
                if (seen[col] == false && matrix[row][col] == 1) {
                    heights.add(new Pair(1, col));
                }
            }
            
            for (int i = 0; i < heights.size(); i++) {
                ans = Math.max(ans, heights.get(i).getKey() * (i + 1));
            }

            prevHeights = heights;
        }
        
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1727_LargestSubmatrixWithRearrangements_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_1727_largest_submatrix_with_rearrangements/java/Solution1727_LargestSubmatrixWithRearrangements_Approach1Test.java)
- [`Solution1727_LargestSubmatrixWithRearrangements_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_1727_largest_submatrix_with_rearrangements/java/Solution1727_LargestSubmatrixWithRearrangements_Approach2Test.java)
- [`Solution1727_LargestSubmatrixWithRearrangements_Approach3Test.java`](../../../../../../test/java/leetcode/matrix/lc_1727_largest_submatrix_with_rearrangements/java/Solution1727_LargestSubmatrixWithRearrangements_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
