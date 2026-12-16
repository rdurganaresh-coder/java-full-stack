[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #3531 — Count Covered Buildings (Python)

## 📖 Problem Statement

You are given a positive integer `n`, representing an `n x n` city. You are also given a 2D grid `buildings`, where `buildings[i] = [x, y]` denotes a **unique** building located at coordinates `[x, y]`.

A building is **covered** if there is at least one building in all **four** directions: left, right, above, and below.

Return the number of **covered** buildings.

**Example 1:**

![](../java/images/lc_3531_count_covered_buildings_img1.jpg)

**Input:** n = 3, buildings = [[1,2],[2,2],[3,2],[2,1],[2,3]]

**Output:** 1

**Explanation:**

  * Only building `[2,2]` is covered as it has at least one building: 
    * above (`[1,2]`)
    * below (`[3,2]`)
    * left (`[2,1]`)
    * right (`[2,3]`)
  * Thus, the count of covered buildings is 1.



**Example 2:**

![](../java/images/lc_3531_count_covered_buildings_img2.jpg)

**Input:** n = 3, buildings = [[1,1],[1,2],[2,1],[2,2]]

**Output:** 0

**Explanation:**

  * No building has at least one building in all four directions.



**Example 3:**

![](../java/images/lc_3531_count_covered_buildings_img3.jpg)

**Input:** n = 5, buildings = [[1,3],[3,2],[3,3],[3,5],[5,3]]

**Output:** 1

**Explanation:**

  * Only building `[3,3]` is covered as it has at least one building: 
    * above (`[1,3]`)
    * below (`[5,3]`)
    * left (`[3,2]`)
    * right (`[3,5]`)
  * Thus, the count of covered buildings is 1.



**Constraints:**

  * `2 <= n <= 10^5`
  * `1 <= buildings.length <= 10^5 `
  * `buildings[i] = [x, y]`
  * `1 <= x, y <= n`
  * All coordinates of `buildings` are **unique**.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3531_CountCoveredBuildings_Approach1_test.py`](../../../../../../test/python/arrays/lc_3531_count_covered_buildings/Solution3531_CountCoveredBuildings_Approach1_test.py) · [`Solution3531_CountCoveredBuildings_Approach2_test.py`](../../../../../../test/python/arrays/lc_3531_count_covered_buildings/Solution3531_CountCoveredBuildings_Approach2_test.py) · [`Solution3531_CountCoveredBuildings_Approach3_test.py`](../../../../../../test/python/arrays/lc_3531_count_covered_buildings/Solution3531_CountCoveredBuildings_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3531_CountCoveredBuildings_Approach1.py`](./Solution3531_CountCoveredBuildings_Approach1.py)

```python
class Solution3531_CountCoveredBuildings_Approach1:
    def countCoveredBuildings(self, n: int, buildings: List[List[int]]) -> int:
        max_row = [0] * (n + 1)
        min_row = [n + 1] * (n + 1)
        max_col = [0] * (n + 1)
        min_col = [n + 1] * (n + 1)

        for p in buildings:
            x, y = p[0], p[1]
            max_row[y] = max(max_row[y], x)
            min_row[y] = min(min_row[y], x)
            max_col[x] = max(max_col[x], y)
            min_col[x] = min(min_col[x], y)

        res = 0
        for p in buildings:
            x, y = p[0], p[1]
            if (
                x > min_row[y]
                and x < max_row[y]
                and y > min_col[x]
                and y < max_col[x]
            ):
                res += 1

        return res
```

### 🐍 Python 2: Full Dry run | Simple O(n) Solution — [`Solution3531_CountCoveredBuildings_Approach2.py`](./Solution3531_CountCoveredBuildings_Approach2.py)

#### 📝 Explanation

---

**🧠 Intuition**

Imagine the city as a giant grid where a few cells contain buildings.
A building at `(x, y)` is *covered* only if it has:

* someone to its **left** on the same row
* someone to its **right** on the same row
* someone **above** on the same column
* someone **below** on the same column

At first this sounds like we need to check each neighbor manually, but that would be too slow.
The key insight is that **all the “middle” buildings in a row or column don't matter individually.**

Only the **extreme values** matter:

* In a row `y`, only the **minimum x** (topmost) and **maximum x** (bottommost) matter.
* In a column `x`, only the **minimum y** (leftmost) and **maximum y** (rightmost) matter.

Everything between those extremes is automatically inside the “sandwich.”

So once we know:

Checking whether `(x, y)` is covered becomes a constant-time condition:

A building inside both boundaries is covered from all four sides.

This reduces the entire problem to just recording extremes and performing simple comparisons.

---
---

**🔍 Dry Run (Short & Clear)**

Take the green building at **(3,3)**.

**Row 3 buildings**

(3,1), (3,2), (3,3), (3,4)
→ row_min = 1, row_max = 4
→ 1 < 3 < 4 ✔ (it has left + right buildings)

**Column 3 buildings**

(1,3), (3,3), (5,3)
→ col_min = 1, col_max = 5
→ 1 < 3 < 5 ✔ (it has above + below buildings)

Since (3,3) lies strictly between the extremes in *both* its row and column, it is fully covered.

Every other building touches a boundary in either its row or column, so none of them can have all four neighbors.

**Result: only 1 building is covered.**

---

**💻 Code (Python)**

---

**🎯 Takeaway**

The trick is realizing that the *existence* of neighbors in the four directions doesn't require knowing **who** the neighbors are. it only matters that you're **not the extreme** in your row or column.

Once you eliminate all the intermediate values and keep only the boundary information, the problem becomes clean and efficient.

_Explanation source: [original post](https://leetcode.com/problems/count-covered-buildings/solutions/7405713/)_

```python
class Solution3531_CountCoveredBuildings_Approach2:
    def countCoveredBuildings(self, n: int, b: List[List[int]]) -> int:
        rmax = [0] * (n + 1)
        rmin = [n + 1] * (n + 1)
        cmax = [0] * (n + 1)
        cmin = [n + 1] * (n + 1)

        # Track extreme buildings for each row and column
        for x, y in b:
            rmax[y] = max(rmax[y], x)
            rmin[y] = min(rmin[y], x)
            cmax[x] = max(cmax[x], y)
            cmin[x] = min(cmin[x], y)

        ans = 0

        # A building is covered only if it's strictly inside both extremes
        for x, y in b:
            if rmin[y] < x < rmax[y] and cmin[x] < y < cmax[x]:
                ans += 1

        return ans
```

### 🐍 Python 3: Find min max for each x & y|8ms beats 100% — [`Solution3531_CountCoveredBuildings_Approach3.py`](./Solution3531_CountCoveredBuildings_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Look at the constraints
> 2 <= n <= 10^5
1 <= x, y <= n

No need for using hashmap, arrays are good for use. For each `(x, y)` in `buildings` it's to find min, max for every x & for every y.

Each point (a, b) is in fact the meet of vertical line x=a & horizontal line y=b.  (a, b) is covered iff `xMin[b]<a<xMax[b] & yMin[a]<b<yMax[a]`
**Approach**

<!-- Describe your approach to solving the problem. -->
1. let `SZ=100001`; declare the arrays `int xMin[SZ], xMax[SZ], yMin[SZ], yMax[SZ]` as global variables; it will save the allocation for each time.
2. Initialize `M=0, N=0` as max for all x, & max for  all y.
3. Use a loop to find `M=max(x, M), N=max(y, N)` for (x, y) in `buildings`
4. Reset the arrays as needs:

5. Use a loop to find `xMin[y], xMax[y], yMin[x], yMax[x]` for every x, y
6. Set `cnt=0`
7. Proceed a loop:

8. Add a C code.
9. Following the suggestion by @Sergei, changing logical `&&` to bitwiswe `&`; C++ code is even faster.
10. Add a Python code
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(|buildings|+M+N)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(100001)$
**Code|C++ 11ms->8ms**

_Explanation source: [original post](https://leetcode.com/problems/count-covered-buildings/solutions/7405711/)_

```python
class Solution3531_CountCoveredBuildings_Approach3:
    def countCoveredBuildings(self, n: int, buildings: List[List[int]]) -> int:
        xMax, yMax=[0]*(n+1), [0]*(n+1)
        xMin, yMin=[1<<31]*(n+1), [1<<31]*(n+1)

        for x, y in buildings:
            xMin[y]=min(xMin[y], x)
            xMax[y]=max(xMax[y], x)
            yMin[x]=min(yMin[x], y)
            yMax[x]=max(yMax[x], y)

        cnt=0
        for x, y in buildings:
            coverX=(xMin[y]<x & x<xMax[y])
            coverY=(yMin[x]<y & y<yMax[x])
            cnt+=(coverX & coverY)
        return cnt
```
