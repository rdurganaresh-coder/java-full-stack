[← Back to Dynamic Programming](../../README.md)

# 🧩 #85 — Maximal Rectangle (Python)

## 📖 Problem Statement

Given a `rows x cols` binary `matrix` filled with `0`'s and `1`'s, find the largest rectangle containing only `1`'s and return _its area_.

**Example 1:**

![](../java/images/lc_0085_maximal_rectangle_img1.jpg)
    
    
    **Input:** matrix = [["1","0","1","0","0"],["1","0","1","1","1"],["1","1","1","1","1"],["1","0","0","1","0"]]
    **Output:** 6
    **Explanation:** The maximal rectangle is shown in the above picture.
    

**Example 2:**
    
    
    **Input:** matrix = [["0"]]
    **Output:** 0
    

**Example 3:**
    
    
    **Input:** matrix = [["1"]]
    **Output:** 1
    

**Constraints:**

  * `rows == matrix.length`
  * `cols == matrix[i].length`
  * `1 <= rows, cols <= 200`
  * `matrix[i][j]` is `'0'` or `'1'`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0085_MaximalRectangle_Approach1_test.py`](../../../../../../test/python/dp/lc_0085_maximal_rectangle/Solution0085_MaximalRectangle_Approach1_test.py) · [`Solution0085_MaximalRectangle_Approach2_test.py`](../../../../../../test/python/dp/lc_0085_maximal_rectangle/Solution0085_MaximalRectangle_Approach2_test.py) · [`Solution0085_MaximalRectangle_Approach3_test.py`](../../../../../../test/python/dp/lc_0085_maximal_rectangle/Solution0085_MaximalRectangle_Approach3_test.py)

### 🐍 Python 1: Row-wise Prefix Width + Vertical Expansion  — [`Solution0085_MaximalRectangle_Approach1.py`](./Solution0085_MaximalRectangle_Approach1.py)

#### 📝 Explanation

**Problem Understanding**

You are given a 2D binary matrix where each cell contains either `0` or `1`.

Your goal is to find the **maximum area of a rectangle** that:
- Consists only of `1`s
- Uses **contiguous rows and contiguous columns**

A rectangle is valid if **every cell inside it is `1`**.

---

**Fundamental Observation**

Any rectangle in a matrix can be uniquely described by:
- Its **rightmost column**
- Its **topmost row**
- Its **bottommost row**
- Its **width**, which must be valid for every row inside the rectangle

So instead of searching all rectangles directly, we change perspective:
- Fix a column
- Find all rectangles that end at that column

This drastically reduces the search space.

---

**High-Level Strategy**

The algorithm works in two main stages:

1. Convert each cell into information about **horizontal continuity**
2. For each column, grow rectangles **vertically** while adjusting width

This avoids brute force enumeration of rectangles.

---

**Stage 1: Row-wise Prefix Width Transformation**

**What are we storing?**

After transformation, each cell at position `(i, j)` stores:

> The number of consecutive `1`s ending at `(i, j)` when moving left

So the matrix no longer means just `0` or `1`.

It means:
- `0` → no rectangle can end here
- positive number → maximum possible width of a rectangle ending here

---

**How the transformation works**

We process each row independently.

For a row:
- Start from column `1`
- If current cell is `1`, add the value of the previous column

This builds cumulative horizontal widths.

---

**Example**

Original row:
1 1 1 0 1 1

After transformation:

1 2 3 0 1 2

Meaning:
- At column 2, you can have a width of 3
- At column 5, you can have a width of 2

Each cell now acts as a **potential right boundary of a rectangle**.

---

**Why This Transformation is Powerful**

Because now:
- Every rectangle has a **right edge**
- That right edge corresponds to some column `j`
- The width of the rectangle is limited by these prefix values

So we only need to think vertically from here.

---

**Stage 2: Column-wise Vertical Expansion**

Now we iterate column by column.

For a fixed column `j`, we examine all rows.

Each row `i` is treated as a **reference row** inside a rectangle.

---

**If the width at (i, j) is zero**

- This means the cell is `0`
- No rectangle can end here
- We skip this cell entirely

---

**If the width at (i, j) is positive**

This means:
- A rectangle of width = `matrix[i][j]` can exist at this row

Now we try to extend this rectangle **vertically**.

---

**Vertical Expansion: Core Logic**

When expanding vertically, two things change:
- Height increases
- Width can only stay the same or decrease

Why width can decrease:
- Every row must support the rectangle
- The rectangle width is limited by the **minimum horizontal width** among all rows included

---

**Downward Expansion (Important Detail)**

Starting from row `i`, move downward:

For each row `k`:
- Ensure `matrix[k][j] > 0`
- Update current width as:
  - currentWidth = minimum of previous width and matrix[k][j]
- Height becomes `k - i + 1`
- Area is `currentWidth * height`

We update the global maximum area at each step.

The moment we hit a zero:
- The rectangle can no longer be extended
- We stop expanding downward

---

**Upward Expansion (Equally Important)**

We repeat the exact same logic upward:

Starting from row `i`, move upward:

- Update width using minimum
- Increase height
- Update area

This ensures we capture rectangles that:
- Start above `i`
- End at `i`
- Or fully surround `i`

---

**Why We Expand Both Up and Down**

Because the optimal rectangle that includes row `i`:
- Might start above
- Might start below
- Might include rows on both sides

If we only expanded one direction, some valid rectangles would be missed.

---

**Why the Minimum Width Rule is Correct**

Consider a rectangle spanning multiple rows.

If even one row has fewer consecutive `1`s:
- The rectangle cannot be wider than that row

So the correct width is always:
- The minimum width across all included rows

This guarantees correctness.

---

**Completeness of the Algorithm**

This algorithm is complete because:

- Every rectangle has a rightmost column
- That column is processed
- Every row inside that column is considered
- Vertical expansion enumerates all valid heights
- Width is correctly constrained

Therefore:
- No valid rectangle is missed
- No invalid rectangle is counted

---

**Time Complexity Analysis**

Let:
- M = number of rows
- N = number of columns

Operations:
- Prefix width computation: M times N
- For each column:
  - For each row:
    - Expand upward and downward in worst case M steps

Total time complexity:
- Proportional to N times M times M
- This is quadratic in rows for each column

---

**Space Complexity Analysis**

- The matrix is modified in place
- No additional data structures are used
- Only constant extra variables

Auxiliary space usage is constant.

---

**Code Implementation**

_Explanation source: [original post](https://leetcode.com/problems/maximal-rectangle/solutions/7484798/)_

```python
class Solution0085_MaximalRectangle_Approach1:
    def maximalRectangle(self, matrix: List[List[str]]) -> int:
        if not matrix or not matrix[0]:
            return 0

        M = len(matrix)
        N = len(matrix[0])

        # Convert characters to integers
        for i in range(M):
            for j in range(N):
                matrix[i][j] = int(matrix[i][j])

        # Row-wise prefix widths
        for i in range(M):
            for j in range(1, N):
                if matrix[i][j] == 1:
                    matrix[i][j] += matrix[i][j - 1]

        Ans = 0

        # Fix each column
        for j in range(N):
            for i in range(M):
                width = matrix[i][j]
                if width == 0:
                    continue

                # Expand downward
                currWidth = width
                k = i
                while k < M and matrix[k][j] > 0:
                    currWidth = min(currWidth, matrix[k][j])
                    height = k - i + 1
                    Ans = max(Ans, currWidth * height)
                    k += 1

                # Expand upward
                currWidth = width
                k = i
                while k >= 0 and matrix[k][j] > 0:
                    currWidth = min(currWidth, matrix[k][j])
                    height = i - k + 1
                    Ans = max(Ans, currWidth * height)
                    k -= 1

        return Ans
```

### 🐍 Python 2: [EXPLAINED] ✅ Histogram + Monotonic Stack  ✅ ⚡ Time: O(m × n) Space: O(n) ⚡ BEATS 💯 — [`Solution0085_MaximalRectangle_Approach2.py`](./Solution0085_MaximalRectangle_Approach2.py)

#### 📝 Explanation

Primarily coded in **`Java`**. Time/Space complexity for other codes may vary.

**What this code does?**

> 1. The problem is to find the **largest rectangle containing only `'1'`s** in a binary matrix.
> 2. The solution uses the **Histogram + Monotonic Stack** approach.
> 3. Each matrix row is treated as the **base of a histogram**.
> 4. An array `hist[]` stores the height of **consecutive `'1'`s** for each column.
> 5. For the first row, `hist[j]` is set to `1` if the cell is `'1'`, otherwise `0`.
> 6. For subsequent rows, `hist[j]` is incremented if the cell is `'1'`, else reset to `0`.
> 7. After building `hist[]` for a row, the problem reduces to **Largest Rectangle in Histogram**.
> 8. A **monotonic increasing stack** stores column indices based on histogram heights.
> 9. When a smaller height is encountered, bars are popped to compute rectangle areas.
> 10. Rectangle width is calculated using the **nearest smaller elements** on the left and right.
> 11. A **sentinel height `0`** is added to flush remaining bars from the stack.
> 12. The maximum area for each row is compared against the global answer.
> 13. Each histogram bar is pushed and popped **at most once**.
> 14. **Time Complexity:** `O(m × n)` where `m` is rows and `n` is columns.
> 15. **Space Complexity:** `O(n)` for the histogram array and stack.

_Explanation source: [original post](https://leetcode.com/problems/maximal-rectangle/solutions/7484644/)_

```python
class Solution0085_MaximalRectangle_Approach2:
    def area(self, heights: List[int]) -> int:
        stack = []
        maxArea = 0
        n = len(heights)

        for i in range(n + 1):
            h = 0 if i == n else heights[i]
            while stack and h < heights[stack[-1]]:
                height = heights[stack.pop()]
                width = i if not stack else i - stack[-1] - 1
                maxArea = max(maxArea, height * width)
            stack.append(i)

        return maxArea

    def maximalRectangle(self, matrix: List[List[str]]) -> int:
        if not matrix:
            return 0

        m, n = len(matrix), len(matrix[0])
        hist = [0] * n
        ans = 0

        for i in range(m):
            for j in range(n):
                if matrix[i][j] == '1':
                    hist[j] += 1
                else:
                    hist[j] = 0
            ans = max(ans, self.area(hist))

        return ans
```

### 🐍 Python 3: Monotonic Stack vs DP|beats 100% — [`Solution0085_MaximalRectangle_Approach3.py`](./Solution0085_MaximalRectangle_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Done before. Revise the old codes & resubmit.

Similar to solving 84. Largest Rectangle in Histogram.

2nd approach uses the old DP solution for [LC 84. Largest Rectangle in Histogram](https://leetcode.com/problems/largest-rectangle-in-histogram/solutions/5041231/monotonic-stack-vs-dp37ms-beats-9998-by-3ucng/).
**Approach**

<!-- Describe your approach to solving the problem. -->
In this question, one has to build the histogram (`h` in code) for each row.
The part for monotonic stack is almost the same like in solving Leetcode 84. Largest Rectangle in Histogram

The pattern for monotonic stack is used for many Leetcode's hard questions for which the variant is applied to LC 84 & LC 85 as follows

The following is generated by random data to show the maxArea for the histogram `h`. The green area is in fact the cells with '1' which are connected to the cells '1' in the row for considering.

[Please turn on english subtitles. Solving [42. Trapping Rain Water](https://leetcode.com/problems/trapping-rain-water/solutions/5010020/monotonic-stack-vs-priority-queueusing-pyplot-explain3ms-beats-9910/) use a similar way of monotonic stack, in the film is shown how to use pyplot.bar to visualize the data, especially for the area computing.]

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(row\times col)$$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(col)$$
**Code Monotonic Stack||C++ 0ms**

**Python Code|26ms Beats 97.63%**

**C++ using DP solution for LC 84||0ms**

_Explanation source: [original post](https://leetcode.com/problems/maximal-rectangle/solutions/7484657/)_

```python
class Solution0085_MaximalRectangle_Approach3:
    def maximalRectangle(self, matrix: List[List[str]]) -> int:
        r, c=len(matrix), len(matrix[0])
        if r==1 and c==1:
            if matrix[0][0]=='1': return 1
            else: return 0
        h=[0]*(c+1)
        maxArea=0

        for i, row  in enumerate(matrix):
            st=[-1] 
            row.append('0')
            for j, x in enumerate(row):
                # build h
                if x=='1': h[j]+=1
                else: h[j]=0
                # mononotonic stack has at leat element -1
                while len(st)>1 and (j==c or h[j]<h[st[-1]]):
                    m=st[-1]
                    st.pop()
                    w=j-st[-1]-1
                    area=h[m]*w
                    maxArea=max(maxArea, area)
                st.append(j)
        return maxArea
```
