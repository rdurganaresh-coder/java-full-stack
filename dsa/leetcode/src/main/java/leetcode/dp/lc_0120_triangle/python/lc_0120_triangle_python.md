[← Back to Dynamic Programming](../../README.md)

# 🧩 #120 — Triangle (Python)

## 📖 Problem Statement

Given a `triangle` array, return _the minimum path sum from top to bottom_.

For each step, you may move to an adjacent number of the row below. More formally, if you are on index `i` on the current row, you may move to either index `i` or index `i + 1` on the next row.

**Example 1:**
    
    
    **Input:** triangle = [[2],[3,4],[6,5,7],[4,1,8,3]]
    **Output:** 11
    **Explanation:** The triangle looks like:
       _2_
      _3_ 4
     6 _5_ 7
    4 _1_ 8 3
    The minimum path sum from top to bottom is 2 + 3 + 5 + 1 = 11 (underlined above).
    

**Example 2:**
    
    
    **Input:** triangle = [[-10]]
    **Output:** -10
    

**Constraints:**

  * `1 <= triangle.length <= 200`
  * `triangle[0].length == 1`
  * `triangle[i].length == triangle[i - 1].length + 1`
  * `-10^4 <= triangle[i][j] <= 10^4`



**Follow up:** Could you do this using only `O(n)` extra space, where `n` is the total number of rows in the triangle?

---

## 🐍 Python Solutions

**Python tests:** [`Solution0120_Triangle_Approach1_test.py`](../../../../../../test/python/dp/lc_0120_triangle/Solution0120_Triangle_Approach1_test.py) · [`Solution0120_Triangle_Approach2_test.py`](../../../../../../test/python/dp/lc_0120_triangle/Solution0120_Triangle_Approach2_test.py) · [`Solution0120_Triangle_Approach3_test.py`](../../../../../../test/python/dp/lc_0120_triangle/Solution0120_Triangle_Approach3_test.py)

### 🐍 Python 1: recursive DP vs iterative DP with O(1) space|beats 100% — [`Solution0120_Triangle_Approach1.py`](./Solution0120_Triangle_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Use recursion with memo to solve.
Later try other approach when having time.
Leetcode said:
> Follow up: Could you do this using only O(n) extra space, where n is the total number of rows in the triangle?

The iterative one is simple which reuses `triangle` as the state matrix; that's just O(1) space
[The film shows how to do it. Please turn on the English subtitles if necessary]

Since someone has problems with the extra space O(1) by reusing `triangle`, make one  iterative version using $O(n)$ extra  space without reusing `triangle`.
**Approach**

<!-- Describe your approach to solving the problem. -->

1. let `vector<vector<int>> dp` be the member variable.
2. Declare `n` as a member variable.
3. define the recursive function `findMin(int i, int j, vector<vector<int>>& t)` to find the value for `dp[i][j]` as follows:

4. In `int minimumTotal(vector<vector<int>>& triangle)` let `n=|triangle|`
5. Assign the initial values for `dp` with `INT_MAX`
6. Initialize `ans = INT_MAX`
7. Proceed a loop to find the min by using `ans = min(ans, findMin(n - 1, j, triangle))` for j=0 to n-1
8. return `ans`
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n^2)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(n^2)\to O(1)$
**Code iterative C++ with space O(1)|0ms |Py3 code done in flim**

**Code||recursive C++ 0ms**

**C++ O(n) space||0ms**

_Explanation source: [original post](https://leetcode.com/problems/triangle/solutions/7221419/)_

```python
class Solution0120_Triangle_Approach1:
    def minimumTotal(self, t: List[List[int]]) -> int:
        n=len(t)
        for i in range(1, n):
            t[i][0]+=t[i-1][0]
            t[i][i]+=t[i-1][i-1]
            for j in range(1, i):
                t[i][j]+=min(t[i-1][j], t[i-1][j-1])
        return min(t[-1])
```

### 🐍 Python 2: [Python] In-place DP with Explanation — [`Solution0120_Triangle_Approach2.py`](./Solution0120_Triangle_Approach2.py)

#### 📝 Explanation

**Intuition**

We can use the $triangle$ array to perform our DP. This allows us to use $O(1)$ auxiliary space. Why?

- For any given coordinate in the triangle $(x, y)$ (where $0 \leq x < N$ and $0 \leq y \leq x$), the minimum path sum of the path that ends up on $(x, y)$ is given by **$triangle[x][y]$ plus the minimum path sum of the previous coordinate**.
- Once we compute the minimum path sum at $(x, y)$, we **no longer require the standalone value for $(x, y)$ to perform any calculation**. Instead, per above, we will use the minimum sum.

Which coordinates are considered "previous" to any given coordinate $(x, y)$? Since we can move to $(x+1, y)$ or $(x+1, y+1)$ from any $(x, y)$ in $triangle$, we can use this information in reverse: **For any given coordinate $(x, y)$, its "previous" coordinates are either $(x-1, y-1)$ or $(x-1, y)$**.

**Approaches**

**Top-Down Approach**

From the discussion above, we can implement a top-down DP using the following pseudocode:

1. For each row in $triangle$, calculate the minimum sum at each element.
2. Return the minimum sum from the last row (i.e. $\min(triangle[-1])$).

**TC: $O(N^2)$**, since we visit each element in the array
**SC: $O(1)$**, as discussed above.

**Bottom-Up Approach**

We can use the same pseudocode but implement it in reverse. This saves on the min check at the end (which runs in $O(n)$ time), since we know that **the last element for a bottom-up approach has to be $triangle[0][0]$, and therefore that is where our answer is stored**.

**TC: $O(N^2)$**, as discussed above.
**SC: $O(1)$**, as discussed above.

---

_Explanation source: [original post](https://leetcode.com/problems/triangle/solutions/2144882/)_

```python
class Solution0120_Triangle_Approach2:
    def minimumTotal(self, triangle: List[List[int]]) -> int:
        for i in range(1, len(triangle)):    # for each row in triangle (skipping the first),
            for j in range(i + 1):           # loop through each element in the row
                triangle[i][j] += min(triangle[i - 1][j - (j == i)],  # minimum sum from coordinate (x-1, y)
                                      triangle[i - 1][j - (j > 0)])   # minimum sum from coordinate (x-1, y-1)
        return min(triangle[-1])  # obtain minimum sum from last row
```

### 🐍 Python 3: ⚡||Bottom-Up DP Magic || Look at My Solution, Won’t Disappoint|| Beginner-Friendly ||⚡ — [`Solution0120_Triangle_Approach3.py`](./Solution0120_Triangle_Approach3.py)

#### 📝 Explanation

**Intuition**

The problem asks us to find the minimum path sum from the top of a triangle to the bottom. At each step, you may move to **adjacent numbers in the row below**.

A brute-force approach would try **all possible paths** (exponential complexity), but we can do better with **Dynamic Programming**.

Instead of working top-down (which requires exploring many redundant paths), we can work **bottom-up**, reusing already computed optimal results.

---

**Approach**

- Start from the **second last row** and move upward.
- For each cell `(i, j)`, compute: `triangle[i][j] + min(triangle[i+1][j], triangle[i+1][j+1])`
- After processing all rows, `triangle[0][0]` will contain the minimum path sum.

This way, we update the triangle **in-place**, achieving optimal space efficiency.

---

**Algorithm**

1. Let `n` = number of rows in the triangle.
2. Iterate from the **second last row (n-2)** up to the top (row 0).
3. For each element `(i, j)` in row `i`:
   - Get two possible paths:
     - Down: `triangle[i+1][j]`
     - Diagonal Right: `triangle[i+1][j+1]`
   - Update: `triangle[i][j] = triangle[i][j] + min(triangle[i+1][j], triangle[i+1][j+1])`
4. Continue until row `0` is processed.
5. Answer = `triangle[0][0]`.

---

**Complexity**

- **Time Complexity**: O(n²) where n = number of rows. Each element is processed once.
- **Space Complexity**:
  - O(1) if updated in-place
  - O(n) if an auxiliary DP array is used

---

**Detailed Dry Run**

**Input Triangle:**

**Step-by-Step Execution**

**Initial State:**

**STEP 1: Process Row 2 (i=2)**
- Position (2,0): `6 + min(4, 1) = 6 + 1 = 7`
- Position (2,1): `5 + min(1, 8) = 5 + 1 = 6`
- Position (2,2): `7 + min(8, 3) = 7 + 3 = 10`

**STEP 2: Process Row 1 (i=1)**
- Position (1,0): `3 + min(7, 6) = 3 + 6 = 9`
- Position (1,1): `4 + min(6, 10) = 4 + 6 = 10`

**STEP 3: Process Row 0 (i=0)**
- Position (0,0): `2 + min(9, 10) = 2 + 9 = 11`

**Visual Processing Flow**

**Minimum Path Sum = 11**
**Optimal Path: 2 → 3 → 5 → 1** (following positions (0,0) → (1,0) → (2,1) → (3,1))

---

**Animated Visualization**

**Step-by-Step Algorithm Animation**

---

**Edge Cases**

| Case | Input | Output | Explanation |
|------|-------|--------|-------------|
| Single Element | `[[1]]` | `1` | Only one path exists |
| Two Rows | `[[2], [3,4]]` | `5` | 2 + min(3,4) = 5 |
| Negative Numbers | `[[-1], [2,3], [1,-1,-3]]` | `-1` | Path: -1→3→(-3) = -1 |
| All Negatives | `[[-1], [-2,-3], [-4,-5,-6]]` | `-9` | Choose least negative path |
| Large Values | `[[100], [-42,999]]` | `58` | 100 + (-42) = 58 |

_Explanation source: [original post](https://leetcode.com/problems/triangle/solutions/7221498/)_

```python
class Solution0120_Triangle_Approach3:
    def minimumTotal(self, triangle: List[List[int]]) -> int:
        for i in range(len(triangle) - 2, -1, -1):
            for j in range(len(triangle[i])):
                triangle[i][j] += min(triangle[i+1][j], triangle[i+1][j+1])
        return triangle[0][0]
```
