<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #3567 — Minimum Absolute Difference in Sliding Submatrix

### *Matrices & Grids · Array, Sorting, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3567** | 🟡 Medium | Array, Sorting, Matrix | [`Solution3567_MinimumAbsoluteDifferenceInSlidingSubmatrix_Approach1.java`](./Solution3567_MinimumAbsoluteDifferenceInSlidingSubmatrix_Approach1.java) · [`Solution3567_MinimumAbsoluteDifferenceInSlidingSubmatrix_Approach2.java`](./Solution3567_MinimumAbsoluteDifferenceInSlidingSubmatrix_Approach2.java) · [`Solution3567_MinimumAbsoluteDifferenceInSlidingSubmatrix_Approach3.java`](./Solution3567_MinimumAbsoluteDifferenceInSlidingSubmatrix_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-absolute-difference-in-sliding-submatrix/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an `m x n` integer matrix `grid` and an integer `k`.

For every contiguous `k x k` **submatrix** of `grid`, compute the **minimum absolute** difference between any two **distinct** values within that **submatrix**.

Return a 2D array `ans` of size `(m - k + 1) x (n - k + 1)`, where `ans[i][j]` is the minimum absolute difference in the submatrix whose top-left corner is `(i, j)` in `grid`.

**Note** : If all elements in the submatrix have the same value, the answer will be 0.

A submatrix `(x1, y1, x2, y2)` is a matrix that is formed by choosing all cells `matrix[x][y]` where `x1 <= x <= x2` and `y1 <= y <= y2`. 

**Example 1:**

**Input:** grid = [[1,8],[3,-2]], k = 2

**Output:** [[2]]

**Explanation:**

  * There is only one possible `k x k` submatrix: `[[1, 8], [3, -2]]`.
  * Distinct values in the submatrix are `[1, 8, 3, -2]`.
  * The minimum absolute difference in the submatrix is `|1 - 3| = 2`. Thus, the answer is `[[2]]`.



**Example 2:**

**Input:** grid = [[3,-1]], k = 1

**Output:** [[0,0]]

**Explanation:**

  * Both `k x k` submatrix has only one distinct element.
  * Thus, the answer is `[[0, 0]]`.



**Example 3:**

**Input:** grid = [[1,-2,3],[2,3,5]], k = 2

**Output:** [[1,2]]

**Explanation:**

  * There are two possible `k × k` submatrix: 
    * Starting at `(0, 0)`: `[[1, -2], [2, 3]]`. 
      * Distinct values in the submatrix are `[1, -2, 2, 3]`.
      * The minimum absolute difference in the submatrix is `|1 - 2| = 1`.
    * Starting at `(0, 1)`: `[[-2, 3], [3, 5]]`. 
      * Distinct values in the submatrix are `[-2, 3, 5]`.
      * The minimum absolute difference in the submatrix is `|3 - 5| = 2`.
  * Thus, the answer is `[[1, 2]]`.



**Constraints:**

  * `1 <= m == grid.length <= 30`
  * `1 <= n == grid[i].length <= 30`
  * `-10^5 <= grid[i][j] <= 10^5`
  * `1 <= k <= min(m, n)`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3567_MinimumAbsoluteDifferenceInSlidingSubmatrix_Approach1.java`](./Solution3567_MinimumAbsoluteDifferenceInSlidingSubmatrix_Approach1.java)

```java
import java.util.*;

public class Solution3567_MinimumAbsoluteDifferenceInSlidingSubmatrix_Approach1 {

    public int[][] minAbsDiff(int[][] grid, int k) {
        int m = grid.length;
        int n = grid[0].length;
        int[][] res = new int[m - k + 1][n - k + 1];
        for (int i = 0; i + k <= m; i++) {
            for (int j = 0; j + k <= n; j++) {
                List<Integer> kgrid = new ArrayList<>();
                for (int x = i; x < i + k; x++) {
                    for (int y = j; y < j + k; y++) {
                        kgrid.add(grid[x][y]);
                    }
                }
                int kmin = Integer.MAX_VALUE;
                Collections.sort(kgrid);
                for (int t = 1; t < kgrid.size(); t++) {
                    if (kgrid.get(t).equals(kgrid.get(t - 1))) {
                        continue;
                    }
                    kmin = Math.min(kmin, kgrid.get(t) - kgrid.get(t - 1));
                }
                if (kmin != Integer.MAX_VALUE) {
                    res[i][j] = kmin;
                }
            }
        }
        return res;
    }
}
```

### 💡 Approach 2: Begineer Friendly ✨ | With Dry Run  — [`Solution3567_MinimumAbsoluteDifferenceInSlidingSubmatrix_Approach2.java`](./Solution3567_MinimumAbsoluteDifferenceInSlidingSubmatrix_Approach2.java)

#### 📝 Explanation

**Intuition**

... For each valid top-left corner `(i,j)`, we need the minimum absolute difference between any two distinct values in the `k x k` window.
... The trick is to sort the elements. After sorting, the minimum difference always occurs between adjacent elements.
... Removing duplicates before scanning avoids false zero differences from repeated values.

---

**Approach**

**Step 1: Iterate over all valid top-left corners**
Loop `i` from `0` to `m-k` and `j` from `0` to `n-k`. Each `(i,j)` is the top-left of a valid `k x k` submatrix.

**Step 2: Collect, sort, deduplicate**
Gather all `k*k` elements into a vector `v`, sort it, then remove duplicates with `unique`. Now adjacent elements in `v` are the closest possible pairs.

**Step 3: Find min difference**
If `v.size() <= 1`, answer is `0`. Otherwise scan adjacent pairs `v[p+1] - v[p]` and track the minimum.

---

**Dry Run**

**Submatrix at (0,0):** top-left corner = (0,0)

**Submatrix at (0,1):** top-left corner = (0,1)

**Answer = [[1, 2]] ✓**

---

**Complexity**

- Time complexity: $$O((m-k+1) \times (n-k+1) \times k^2 \log k)$$ ... for each of the `(m-k+1)(n-k+1)` submatrices, we collect `k^2` elements and sort them.

- Space complexity: $$O(k^2)$$ ... the temporary vector `v` holds at most `k^2` elements at a time.

`NOTE: this is not the most optimal solution possible but it works well with the given constraints in problem statement and is begineer friendly at the same time`
---

_Explanation source: [original post](https://leetcode.com/problems/minimum-absolute-difference-in-sliding-submatrix/solutions/7670954/)_

```java
import java.util.*;

// Added using AI
public class Solution3567_MinimumAbsoluteDifferenceInSlidingSubmatrix_Approach2 {
    public int[][] minAbsDiff(int[][] grid, int k) {
        int m = grid.length, n = grid[0].length;
        int[][] ans = new int[m - k + 1][n - k + 1];

        for (int i = 0; i <= m - k; i++) {
            for (int j = 0; j <= n - k; j++) {
                List<Integer> v = new ArrayList<>();
                for (int x = i; x < i + k; x++)
                    for (int y = j; y < j + k; y++)
                        v.add(grid[x][y]);

                Collections.sort(v);
                int mn = Integer.MAX_VALUE;
                int prev = v.get(0);
                for (int p = 1; p < v.size(); p++) {
                    if (v.get(p) != prev)
                        mn = Math.min(mn, v.get(p) - prev);
                    prev = v.get(p);
                }
                ans[i][j] = (mn == Integer.MAX_VALUE) ? 0 : mn;
            }
        }
        return ans;
    }
}
```

### 💡 Approach 3: Minimum Absolute Difference in K×K Subgrid (Brute Force + Sorting) — [`Solution3567_MinimumAbsoluteDifferenceInSlidingSubmatrix_Approach3.java`](./Solution3567_MinimumAbsoluteDifferenceInSlidingSubmatrix_Approach3.java)

#### 📝 Explanation

**💡 Intuition**

Is problem mein hume har k x k subgrid ke andar se minimum absolute difference nikalna hai kisi bhi do different elements ke beech.

Matlab:

1. Har possible k x k window uthao

1. Uske elements ko compare karo

1. Sabse chhota difference nikaalo (duplicate values ignore karte hue)

**⚙️ Approach**

Step-by-step samajhte hain:

1. Result matrix banate hain
Size hoga: (n - k + 1) x (m - k + 1)
Kyunki utni hi subgrids possible hain.

1. Special Case
Agar k == 1:

    - Har subgrid mein sirf ek element hoga

    - Isliye answer automatically 0 hoga (difference possible hi nahi)

3. Har subgrid ke liye loop chalao

    - Top-left corner (i, j) fix karo

    - Ek temporary array arr banao size k*k

4. Subgrid ke elements collect karo

    - Nested loop se k x k elements uthao aur array mein daalo

5. Array sort karo

    - Sorting se adjacent elements ka difference check karna easy ho jata hai

6. Minimum difference find karo

    - Adjacent elements ka difference nikaalo

    - Agar duplicate hai (arr[l] == arr[l-1]), ignore karo

    - Minimum update karte jao

7. Edge Case handle karo

    - Agar sab elements same hain → min update nahi hoga

    - Toh us case mein answer 0 set kar do

8. Result matrix mein store karo

**⏱️ Complexity**

***- Time complexity:***

Har subgrid ke liye:

k*k elements collect → O(k²)

Sorting → O(k² log(k²))

Total subgrids ≈ (n-k+1)*(m-k+1)

👉 Final:
$$O(n * m * k² log(k²))$$

***Space complexity:***

Temporary array of size k*k

$$👉 O(k²)$$

_Explanation source: [original post](https://leetcode.com/problems/minimum-absolute-difference-in-sliding-submatrix/solutions/7671667/)_

```java
import java.util.*;

public class Solution3567_MinimumAbsoluteDifferenceInSlidingSubmatrix_Approach3 {
    public int[][] minAbsDiff(int[][] grid, int k) {
        int n = grid.length;
        int m = grid[0].length;
        int[][] result = new int[n-k+1][m-k+1];
        if(k==1)return result;
        for(int i=0; i<n-k+1; i++){
            for(int j=0; j<m-k+1; j++){
                int[] arr = new int[k*k];
                int idx=0;
                for(int start =i; start<i+k; start++){
                    for(int end = j; end<j+k; end++){
                        arr[idx++]=grid[start][end];
                    }
                }
                Arrays.sort(arr);
                int min=Integer.MAX_VALUE;
                for(int l=1; l<k*k; l++){
                    if(arr[l]!=arr[l-1]){
                     min  = Math.min(min,Math.abs(arr[l]-arr[l-1]));                       
                    }

                }
                if (min == Integer.MAX_VALUE) {
    min = 0;
}
                result[i][j]=min;
            }
        }
        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3567_MinimumAbsoluteDifferenceInSlidingSubmatrix_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_3567_minimum_absolute_difference_in_sliding_submatrix/java/Solution3567_MinimumAbsoluteDifferenceInSlidingSubmatrix_Approach1Test.java)
- [`Solution3567_MinimumAbsoluteDifferenceInSlidingSubmatrix_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_3567_minimum_absolute_difference_in_sliding_submatrix/java/Solution3567_MinimumAbsoluteDifferenceInSlidingSubmatrix_Approach2Test.java)
- [`Solution3567_MinimumAbsoluteDifferenceInSlidingSubmatrix_Approach3Test.java`](../../../../../../test/java/leetcode/matrix/lc_3567_minimum_absolute_difference_in_sliding_submatrix/java/Solution3567_MinimumAbsoluteDifferenceInSlidingSubmatrix_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
