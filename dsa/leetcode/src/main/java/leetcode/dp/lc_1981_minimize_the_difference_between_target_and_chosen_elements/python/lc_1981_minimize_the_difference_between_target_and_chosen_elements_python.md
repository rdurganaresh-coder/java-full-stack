[← Back to Dynamic Programming](../../README.md)

# 🧩 #1981 — Minimize the Difference Between Target and Chosen Elements (Python)

## 📖 Problem Statement

You are given an `m x n` integer matrix `mat` and an integer `target`.

Choose one integer from **each row** in the matrix such that the **absolute difference** between `target` and the **sum** of the chosen elements is **minimized**.

Return _the**minimum absolute difference**_.

The **absolute difference** between two numbers `a` and `b` is the absolute value of `a - b`.

**Example 1:**

![](../java/images/lc_1981_minimize_the_difference_between_target_and_chosen_elements_img1.png)
    
    
    **Input:** mat = [[1,2,3],[4,5,6],[7,8,9]], target = 13
    **Output:** 0
    **Explanation:** One possible choice is to:
    - Choose 1 from the first row.
    - Choose 5 from the second row.
    - Choose 7 from the third row.
    The sum of the chosen elements is 13, which equals the target, so the absolute difference is 0.
    

**Example 2:**

![](../java/images/lc_1981_minimize_the_difference_between_target_and_chosen_elements_img2.png)
    
    
    **Input:** mat = [[1],[2],[3]], target = 100
    **Output:** 94
    **Explanation:** The best possible choice is to:
    - Choose 1 from the first row.
    - Choose 2 from the second row.
    - Choose 3 from the third row.
    The sum of the chosen elements is 6, and the absolute difference is 94.
    

**Example 3:**

![](../java/images/lc_1981_minimize_the_difference_between_target_and_chosen_elements_img3.png)
    
    
    **Input:** mat = [[1,2,9,8,7]], target = 6
    **Output:** 1
    **Explanation:** The best choice is to choose 7 from the first row.
    The absolute difference is 1.
    

**Constraints:**

  * `m == mat.length`
  * `n == mat[i].length`
  * `1 <= m, n <= 70`
  * `1 <= mat[i][j] <= 70`
  * `1 <= target <= 800`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1981_MinimizeTheDifferenceBetweenTargetAndChosenElements_Approach1_test.py`](../../../../../../test/python/dp/lc_1981_minimize_the_difference_between_target_and_chosen_elements/Solution1981_MinimizeTheDifferenceBetweenTargetAndChosenElements_Approach1_test.py) · [`Solution1981_MinimizeTheDifferenceBetweenTargetAndChosenElements_Approach2_test.py`](../../../../../../test/python/dp/lc_1981_minimize_the_difference_between_target_and_chosen_elements/Solution1981_MinimizeTheDifferenceBetweenTargetAndChosenElements_Approach2_test.py)

### 🐍 Python 1: Top-Down DP (Memoization) + Pruning + Duplicate Skipping | Python — [`Solution1981_MinimizeTheDifferenceBetweenTargetAndChosenElements_Approach1.py`](./Solution1981_MinimizeTheDifferenceBetweenTargetAndChosenElements_Approach1.py)

#### 📝 Explanation

**Intuition**

We need to choose exactly one element from each row such that the absolute difference between the selected sum and the target is minimized.

Instead of maintaining the current sum, we recursively keep track of the **remaining target** after selecting elements from each row. At every row, we try every possible value and recursively solve the remaining rows. Since many states repeat, we use memoization to cache the results.

To further optimize the solution, we:
- Sort each row and skip duplicate values.
- Prune recursive calls when the remaining target has already gone below zero and its absolute value exceeds the current best answer.

---

**Approach**

- Sort every row to efficiently skip duplicate values.
- Define a recursive function `func(i, ans)` where:
  - `i` is the current row (processed from bottom to top).
  - `ans` is the remaining target after choosing values from processed rows.
- Base Case:
  - If all rows have been processed (`i < 0`), return `abs(ans)`, which is the absolute difference from the original target.
- Use a dictionary to memoize `(i, ans)` states.
- For every value in the current row:
  - Skip duplicate values.
  - Recurse for the previous row with the updated remaining target.
  - Keep the minimum difference obtained.
- Use pruning to terminate branches that cannot improve the current best answer.

---

**Complexity**

- **Time complexity:** `O(m × T × n)`

  Where:
  - `m` = number of rows
  - `n` = number of columns
  - `T` = number of unique memoized target states

- **Space complexity:** `O(m × T)`

  For the memoization dictionary and recursion stack.

---

_Explanation source: [original post](https://leetcode.com/problems/minimize-the-difference-between-target-and-chosen-elements/solutions/8428657/)_

```python
class Solution1981_MinimizeTheDifferenceBetweenTargetAndChosenElements_Approach1:
    def minimizeTheDifference(self, mat: List[List[int]], target: int):
        dp={}
        self.mini=float("inf")
        for row in mat:
            row.sort()
        def func(i,ans):
            if i<0:
                self.mini=min(self.mini, abs(ans))
                return abs(ans)
            if (i,ans) in dp:
                return dp[(i,ans)]
            if ans<0 and abs(ans)>self.mini:
                return float("inf")
            take=float("inf")
            for z in range(len(mat[i])):
                if z>0 and mat[i][z]==mat[i][z-1]:
                    continue
                take=min(take,func(i-1,ans-mat[i][z]))
                if take==0:
                    break
            dp[(i,ans)]=take
            return take
        return func(len(mat)-1,target)
```

### 🐍 Python 2: DFS + Optimisation / Pruning — [`Solution1981_MinimizeTheDifferenceBetweenTargetAndChosenElements_Approach2.py`](./Solution1981_MinimizeTheDifferenceBetweenTargetAndChosenElements_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Given the constraints of this problem, it's not unrealistic to expect that we can use DP / recursion to (intelligently) brute-force the solution. Recursively, we can take a number in each row, and ask for the reduced problem of `target - mat[i][j]` for the next recursive call, starting at the next row.

The difficulty is with the complexity: we would need to try every row (`i`) for every column (`j`), with all possible target sums (`k`), giving $O(i*j*k)$ which would technically pass, although there are improvements that can be made:

**Approach**

<!-- Describe your approach to solving the problem. -->
- Base Approach: $\forall i\forall j\forall k: f(i,k) = min(f(i+1, k - j))$
- Remove Duplicates: There is no point reconsidering duplicates in a row, as they will lead to the same solution
- Binary Search: The maximum value in a row we can use is bound by the target. I.e., if our target is 14, there is no point considering values greater than 14 in a particular row. By sorting each row, we can perform a binary search to find the maximum value of `j`
- Prefix Sums: If our target every goes negative, then we may as well choose all of the smallest values to minimise the 'damage'. Keeping a prefix sum of all the smallest values lets us work out $\sum_i^Mmat[i][0]$ efficiently
- Caching/Memoisation: there is no point in recalculating similar functions. We should cache all of our function results

These techniques will improve the average run time, but not the complexity (i.e., the worst-case performance)

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(m*n*k)$$ - We need to consider every row in the matrix, for every column, for every target value

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(m*k)$$ - we cache all values for each row, for each target value

_Explanation source: [original post](https://leetcode.com/problems/minimize-the-difference-between-target-and-chosen-elements/solutions/6324571/)_

```python
class Solution1981_MinimizeTheDifferenceBetweenTargetAndChosenElements_Approach2:
    def minimizeTheDifference(self, mat: List[List[int]], target: int) -> int:
        M = len(mat)
        # remove duplicates and sort row for binary search
        for i in range(M):
            mat[i] = sorted(set(mat[i]))

        # prefix array for getting smallest sum at index onwards
        pref = [0]
        for i in range(M):
            pref.append(pref[-1] + mat[i][0])

        @cache
        def dfs(i, curr):
            if i == M:
                return abs(curr)
            if curr < 0:
                rest = pref[-1] - pref[i]
                return abs(curr - rest)

            ans = float("inf")
            N = len(mat[i])
            maxIdx = min(N-1, bisect_right(mat[i], curr))
            for j in range(maxIdx, -1, -1):
                ans = min(ans, dfs(i+1, curr - mat[i][j]))
            return ans

        return dfs(0, target)
```
