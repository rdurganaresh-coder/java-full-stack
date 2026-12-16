[← Back to Dynamic Programming](../../README.md)

# 🧩 #1411 — Number of Ways to Paint N × 3 Grid (Python)

## 📖 Problem Statement

You have a `grid` of size `n x 3` and you want to paint each cell of the grid with exactly one of the three colors: **Red** , **Yellow,** or **Green** while making sure that no two adjacent cells have the same color (i.e., no two cells that share vertical or horizontal sides have the same color).

Given `n` the number of rows of the grid, return _the number of ways_ you can paint this `grid`. As the answer may grow large, the answer **must be** computed modulo `10^9 + 7`.

**Example 1:**

![](../java/images/lc_1411_number_of_ways_to_paint_n_3_grid_img1.png)
    
    
    **Input:** n = 1
    **Output:** 12
    **Explanation:** There are 12 possible way to paint the grid as shown.
    

**Example 2:**
    
    
    **Input:** n = 5000
    **Output:** 30228214
    

**Constraints:**

  * `n == grid.length`
  * `1 <= n <= 5000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1411_NumberOfWaysToPaintN3Grid_Approach1_test.py`](../../../../../../test/python/dp/lc_1411_number_of_ways_to_paint_n_3_grid/Solution1411_NumberOfWaysToPaintN3Grid_Approach1_test.py) · [`Solution1411_NumberOfWaysToPaintN3Grid_Approach2_test.py`](../../../../../../test/python/dp/lc_1411_number_of_ways_to_paint_n_3_grid/Solution1411_NumberOfWaysToPaintN3Grid_Approach2_test.py) · [`Solution1411_NumberOfWaysToPaintN3Grid_Approach3_test.py`](../../../../../../test/python/dp/lc_1411_number_of_ways_to_paint_n_3_grid/Solution1411_NumberOfWaysToPaintN3Grid_Approach3_test.py)

### 🐍 Python 1: Just check it out 👀 — you won’t be disappointed 🔥 | Beats 100%  — [`Solution1411_NumberOfWaysToPaintN3Grid_Approach1.py`](./Solution1411_NumberOfWaysToPaintN3Grid_Approach1.py)

#### 📝 Explanation

**Intuition**

Let's break down the problem step by step:

- **What we need**: Paint n×3 grid with 3 colors (Red, Yellow, Green) where no adjacent cells share same color
- **Key observation 1**: For any row, there are only 2 pattern types based on color distribution
- **Pattern Type 1 (Alternating)**: Colors alternate - like RYR, YRY, GRG, RGR, YGY, GYG → 6 patterns
- **Pattern Type 2 (All Different)**: All different colors - like RGB, RGY, YRG, YGR, GRY, GYR → 6 patterns
- **Critical insight**: Each pattern type can transition to next row in specific ways
- **The trick**: Track count of each pattern type, not individual patterns → saves space!

**Why only 2 types matter?**
- Alternating patterns (6 total): first and last columns same, middle different (denoted as x)
- All different patterns (6 total): all three columns different (denoted as y)
- Both types have 6 variations each, total = 12 ways for first row

---

**Approach**

Breaking down the solution into clear steps:

**Step 1: Identify Pattern Types**
- **Type x (Alternating)**: 6 patterns (first and last column same)
- **Type y (All Different)**: 6 patterns (all three columns different)
- First row: `x = 6`, `y = 6`

**Step 2: Find Transition Rules**
- **x (Alternating) → next row**: Can form 3 Alternating + 2 All Different patterns
- **y (All Different) → next row**: Can form 2 Alternating + 2 All Different patterns

**Step 3: Dynamic Programming**
- For each row from 2 to n:
  - `new_x = (3 × x + 2 × y) % MOD`
  - `new_y = (2 × x + 2 × y) % MOD`
  - Update counts for next iteration

**Step 4: Calculate Final Answer**
- Total ways = `x + y`

**Why this works:**
- We only track pattern type counts, not individual patterns
- Transition rules are mathematically derived from valid color combinations
- DP builds answer row by row in O(n) time

---

**Algorithms Used**

**Primary Technique:** Dynamic Programming + Pattern Recognition

**Breakdown:**
- **Pattern Classification**: Group 12 patterns into 2 types (x: Alternating and y: All Different)
- **State Transition**: Calculate next row possibilities from current row
- **Space Optimization**: Only track 2 variables instead of all 12 patterns

---

**Complexity**

- Time complexity: $$O(n)$$

- Space complexity: $$O(1)$$

---

**Alternative Approaches & Optimizations**

**Other techniques to solve this problem:**
1. Matrix Exponentiation - O(log n) time using matrix multiplication
2. Recursive DP with Memoization - O(n) time but O(n) space
3. Brute Force with Backtracking - O(3^(3n)) time (too slow)
4. State Machine DP - Track all 12 patterns separately
5. Combinatorics Formula - Direct mathematical formula (complex derivation)

_Explanation source: [original post](https://leetcode.com/problems/number-of-ways-to-paint-n-3-grid/solutions/7460568/)_

```python
class Solution1411_NumberOfWaysToPaintN3Grid_Approach1:
    def numOfWays(self, n: int) -> int:
        MOD = 1000000007
        x, y = 6, 6

        for i in range(2, n + 1):
            new_x = (3 * x + 2 * y) % MOD
            new_y = (2 * x + 2 * y) % MOD
            x, y = new_x, new_y

        return (x + y) % MOD
```

### 🐍 Python 2: ✅ CLEAN CODE ✅ ⚡ Time: O(N) Space: O(1) ⚡ EXPLAINED — [`Solution1411_NumberOfWaysToPaintN3Grid_Approach2.py`](./Solution1411_NumberOfWaysToPaintN3Grid_Approach2.py)

#### 📝 Explanation

Primarily coded in **Java**. Time/Space complexity for other codes may vary. Have used AI for this creation.

**What this code does?**

> 1. The code counts how many ways to color an n × 3 grid using 3 colors.
> 2. Adjacent cells (horizontal or vertical) cannot have the same color.
> 2. Each row can only be colored in two valid pattern types.
> 2. Pattern A (ABA): first and third cells have the same color.
> 2. Pattern B (ABC): all three cells have different colors.
> 2. A stores the number of ways ending with pattern ABA.
> 2. B stores the number of ways ending with pattern ABC.
> 2. For each new row, valid transitions update A and B.
> 2. The final answer is A + B, modulo 1e9 + 7.

_Explanation source: [original post](https://leetcode.com/problems/number-of-ways-to-paint-n-3-grid/solutions/7460522/)_

```python
class Solution1411_NumberOfWaysToPaintN3Grid_Approach2(object):
    def numOfWays(self, n):
        MOD = 10**9 + 7
        A = B = 6

        for _ in range(2, n + 1):
            A, B = (2*A + 2*B) % MOD, (2*A + 3*B) % MOD

        return (A + B) % MOD
```

### 🐍 Python 3: Python 3 || linear transformation on R2  || T/S: 99% / 84% — [`Solution1411_NumberOfWaysToPaintN3Grid_Approach3.py`](./Solution1411_NumberOfWaysToPaintN3Grid_Approach3.py)

#### 📝 Explanation

Here's the intuition:
- The computation is an iterative process; that is, we can determine `numOfWays(n)`if we know certain information about the *n - 1* level.
- The top row for *n - 1* has two possibilities: a) the colors are of the form *abc* (all three colors) or *aba* (two of the three colors). The actual colors do not matter, only the patterns.
- The transformation to move from *n - 1* to *n* is to apply this *linear transformation*:

- Here, `x` is the count of *aba* and `y` is the count of *abc*. (A few moments with example 1 and some scratch paper will convince the interested reader.)

____

[https://leetcode.com/problems/number-of-ways-to-paint-n-3-grid/submissions/1439220844/](https://leetcode.com/problems/number-of-ways-to-paint-n-3-grid/submissions/1439220844/)

I could be wrong, but I think that time complexity is *O*(*N*) and space complexity is *O*(1), in which *N* ~ `n`.

_Explanation source: [original post](https://leetcode.com/problems/number-of-ways-to-paint-n-3-grid/solutions/5637437/)_

```python
class Solution1411_NumberOfWaysToPaintN3Grid_Approach3:
    def numOfWays(self, n: int, x = 0, y = 3, mod = 1_000_000_007) -> int:

        for _ in range(n):
            x, y = (3*x + 2*y) %mod, (2*x + 2*y)  %mod

        return (x+y) %mod
```
