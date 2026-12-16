<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #1292 — Maximum Side Length of a Square with Sum Less than or Equal to Threshold

### *Binary Search · Array, Binary Search, Matrix, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1292** | 🟡 Medium | Array, Binary Search, Matrix, Prefix Sum | [`Solution1292_MaximumSideLengthOfASquareWithSumLessThanOrEqualToThreshold_Approach1.java`](./Solution1292_MaximumSideLengthOfASquareWithSumLessThanOrEqualToThreshold_Approach1.java) · [`Solution1292_MaximumSideLengthOfASquareWithSumLessThanOrEqualToThreshold_Approach2.java`](./Solution1292_MaximumSideLengthOfASquareWithSumLessThanOrEqualToThreshold_Approach2.java) · [`Solution1292_MaximumSideLengthOfASquareWithSumLessThanOrEqualToThreshold_Approach3.java`](./Solution1292_MaximumSideLengthOfASquareWithSumLessThanOrEqualToThreshold_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-side-length-of-a-square-with-sum-less-than-or-equal-to-threshold/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a `m x n` matrix `mat` and an integer `threshold`, return _the maximum side-length of a square with a sum less than or equal to_`threshold` _or return_`0` _if there is no such square_.

**Example 1:**

![](./images/lc_1292_maximum_side_length_of_a_square_with_sum_less_than_or_equal_to_img1.png)
    
    
    **Input:** mat = [[1,1,3,2,4,3,2],[1,1,3,2,4,3,2],[1,1,3,2,4,3,2]], threshold = 4
    **Output:** 2
    **Explanation:** The maximum side length of square with sum less than or equal to 4 is 2 as shown.
    

**Example 2:**
    
    
    **Input:** mat = [[2,2,2,2,2],[2,2,2,2,2],[2,2,2,2,2],[2,2,2,2,2],[2,2,2,2,2]], threshold = 1
    **Output:** 0
    

**Constraints:**

  * `m == mat.length`
  * `n == mat[i].length`
  * `1 <= m, n <= 300`
  * `0 <= mat[i][j] <= 10^4`
  * `0 <= threshold <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1292_MaximumSideLengthOfASquareWithSumLessThanOrEqualToThreshold_Approach1.java`](./Solution1292_MaximumSideLengthOfASquareWithSumLessThanOrEqualToThreshold_Approach1.java)

```java
import java.util.*;

public class Solution1292_MaximumSideLengthOfASquareWithSumLessThanOrEqualToThreshold_Approach1 {

    public int maxSideLength(int[][] mat, int threshold) {
        int m = mat.length;
        int n = mat[0].length;
        int[][] P = new int[m + 1][n + 1];
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                P[i][j] =
                    P[i - 1][j] +
                    P[i][j - 1] -
                    P[i - 1][j - 1] +
                    mat[i - 1][j - 1];
            }
        }

        int l = 1;
        int r = Math.min(m, n);
        int ans = 0;
        while (l <= r) {
            int mid = (l + r) / 2;
            boolean find = false;
            for (int i = 1; i <= m - mid + 1; i++) {
                for (int j = 1; j <= n - mid + 1; j++) {
                    int sum =
                        P[i + mid - 1][j + mid - 1] -
                        P[i - 1][j + mid - 1] -
                        P[i + mid - 1][j - 1] +
                        P[i - 1][j - 1];
                    if (sum <= threshold) {
                        find = true;
                        break;
                    }
                }
                if (find) break;
            }
            if (find) {
                ans = mid;
                l = mid + 1;
            } else {
                r = mid - 1;
            }
        }
        return ans;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1292_MaximumSideLengthOfASquareWithSumLessThanOrEqualToThreshold_Approach2.java`](./Solution1292_MaximumSideLengthOfASquareWithSumLessThanOrEqualToThreshold_Approach2.java)

```java
import java.util.*;

public class Solution1292_MaximumSideLengthOfASquareWithSumLessThanOrEqualToThreshold_Approach2 {

    private int getRect(int[][] P, int x1, int y1, int x2, int y2) {
        return P[x2][y2] - P[x1 - 1][y2] - P[x2][y1 - 1] + P[x1 - 1][y1 - 1];
    }

    public int maxSideLength(int[][] mat, int threshold) {
        int m = mat.length;
        int n = mat[0].length;
        int[][] P = new int[m + 1][n + 1];
        for (int i = 1; i <= m; ++i) {
            for (int j = 1; j <= n; ++j) {
                P[i][j] =
                    P[i - 1][j] +
                    P[i][j - 1] -
                    P[i - 1][j - 1] +
                    mat[i - 1][j - 1];
            }
        }

        int r = Math.min(m, n);
        int ans = 0;
        for (int i = 1; i <= m; ++i) {
            for (int j = 1; j <= n; ++j) {
                for (int c = ans + 1; c <= r; ++c) {
                    if (
                        i + c - 1 <= m &&
                        j + c - 1 <= n &&
                        getRect(P, i, j, i + c - 1, j + c - 1) <= threshold
                    ) {
                        ++ans;
                    } else {
                        break;
                    }
                }
            }
        }
        return ans;
    }
}
```

### 💡 Approach 3: Prefix + Binary Search — [`Solution1292_MaximumSideLengthOfASquareWithSumLessThanOrEqualToThreshold_Approach3.java`](./Solution1292_MaximumSideLengthOfASquareWithSumLessThanOrEqualToThreshold_Approach3.java)

#### 📝 Explanation

**🟦 Maximum Side Length of a Square with Sum ≤ Threshold**

**🧠 Intuition**

The problem asks us to find the **largest possible square submatrix** whose **sum of elements does not exceed a given threshold**.

A brute-force approach would be to:
- Try all possible square sizes
- Try all positions for each square
- Compute the sum every time

But this would be **too slow**, because recalculating sums repeatedly costs a lot.

So the key ideas are:
1. **Use Prefix Sum** → so we can compute the sum of any submatrix in `O(1)`
2. **Binary Search on square size** → because if a square of size `k` is valid, then all sizes `< k` are also valid

This combination gives us an efficient and clean solution.

---

**🚀 Approach**

**🔹 Step 1: Build a 2D Prefix Sum Matrix**

We convert the original matrix into a prefix sum matrix `pref` where:

pref[i][j] = sum of all elements in rectangle (0,0) → (i,j)

This allows us to calculate the sum of any submatrix using the formula:

` sum = pref[x2][y2] -  pref[x1-1][y2] - pref[x2][y1-1] + pref[x1-1][y1-1] `

This calculation works in **constant time**.

---

**🔹 Step 2: Check if a Square of Size `k` is Valid**

For a given side length `k`, we:
- Slide a `k × k` window across the matrix
- Use the prefix sum formula to compute the sum
- If **any** such square has sum `≤ threshold`, then size `k` is valid

This logic is implemented in the helper function `isValid()`.

---

**🔹 Step 3: Binary Search on the Answer**

- The smallest possible square size is `1`
- The largest possible square size is `min(n, m)`

Using binary search:
- If a square of size `mid` is valid → try larger sizes
- Otherwise → try smaller sizes

This reduces the number of checks dramatically.

---

**⏱️ Complexity**

**✅ Time Complexity**

- Prefix sum construction: **O(n × m)**
- Each validity check: **O(n × m)**
- Binary search over sizes: **O(log(min(n, m)))**

📌 **Total Time Complexity:**
**O(N × M × K^2)**

---

**✅ Space Complexity**

- Prefix sum matrix: **O(n × m)**

📌 **Total Space Complexity:**
**O(n × m)**

---

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/maximum-side-length-of-a-square-with-sum-less-than-or-equal-to-threshold/solutions/7505949/)_

```java
import java.util.*;

public class Solution1292_MaximumSideLengthOfASquareWithSumLessThanOrEqualToThreshold_Approach3 {

    private boolean isValid(int[][] pref, int k, int limit) {
        int n = pref.length;
        int m = pref[0].length;

        for (int i = k - 1; i < n; i++) {
            for (int j = k - 1; j < m; j++) {
                int x1 = i - k + 1;
                int y1 = j - k + 1;

                int sum = pref[i][j];
                if (x1 > 0) sum -= pref[x1 - 1][j];
                if (y1 > 0) sum -= pref[i][y1 - 1];
                if (x1 > 0 && y1 > 0) sum += pref[x1 - 1][y1 - 1];

                if (sum <= limit)
                    return true;
            }
        }
        return false;
    }

    public int maxSideLength(int[][] mat, int threshold) {
        int n = mat.length;
        int m = mat[0].length;

        int[][] pref = new int[n][m];

        // Copy matrix
        for (int i = 0; i < n; i++)
            System.arraycopy(mat[i], 0, pref[i], 0, m);

        // Row-wise prefix sum
        for (int i = 0; i < n; i++)
            for (int j = 1; j < m; j++)
                pref[i][j] += pref[i][j - 1];

        // Column-wise prefix sum
        for (int j = 0; j < m; j++)
            for (int i = 1; i < n; i++)
                pref[i][j] += pref[i - 1][j];

        int low = 1, high = Math.min(n, m);
        int ans = 0;

        while (low <= high) {
            int mid = (low + high) / 2;
            if (isValid(pref, mid, threshold)) {
                ans = mid;
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1292_MaximumSideLengthOfASquareWithSumLessThanOrEqualToThreshold_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_1292_maximum_side_length_of_a_square_with_sum_less_than_or_equal_to/java/Solution1292_MaximumSideLengthOfASquareWithSumLessThanOrEqualToThreshold_Approach1Test.java)
- [`Solution1292_MaximumSideLengthOfASquareWithSumLessThanOrEqualToThreshold_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_1292_maximum_side_length_of_a_square_with_sum_less_than_or_equal_to/java/Solution1292_MaximumSideLengthOfASquareWithSumLessThanOrEqualToThreshold_Approach2Test.java)
- [`Solution1292_MaximumSideLengthOfASquareWithSumLessThanOrEqualToThreshold_Approach3Test.java`](../../../../../../test/java/leetcode/binary_search/lc_1292_maximum_side_length_of_a_square_with_sum_less_than_or_equal_to/java/Solution1292_MaximumSideLengthOfASquareWithSumLessThanOrEqualToThreshold_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
