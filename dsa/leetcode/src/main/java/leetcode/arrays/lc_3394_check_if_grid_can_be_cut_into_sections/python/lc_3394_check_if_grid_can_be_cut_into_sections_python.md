[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #3394 — Check if Grid can be Cut into Sections (Python)

## 📖 Problem Statement

You are given an integer `n` representing the dimensions of an `n x n` grid, with the origin at the bottom-left corner of the grid. You are also given a 2D array of coordinates `rectangles`, where `rectangles[i]` is in the form `[start_x, start_y, end_x, end_y]`, representing a rectangle on the grid. Each rectangle is defined as follows:

  * `(start_x, start_y)`: The bottom-left corner of the rectangle.
  * `(end_x, end_y)`: The top-right corner of the rectangle.



**Note** that the rectangles do not overlap. Your task is to determine if it is possible to make **either two horizontal or two vertical cuts** on the grid such that:

  * Each of the three resulting sections formed by the cuts contains **at least** one rectangle.
  * Every rectangle belongs to **exactly** one section.



Return `true` if such cuts can be made; otherwise, return `false`.

**Example 1:**

**Input:** n = 5, rectangles = [[1,0,5,2],[0,2,2,4],[3,2,5,3],[0,4,4,5]]

**Output:** true

**Explanation:**

![](../java/images/lc_3394_check_if_grid_can_be_cut_into_sections_img1.png)

The grid is shown in the diagram. We can make horizontal cuts at `y = 2` and `y = 4`. Hence, output is true.

**Example 2:**

**Input:** n = 4, rectangles = [[0,0,1,1],[2,0,3,4],[0,2,2,3],[3,0,4,3]]

**Output:** true

**Explanation:**

![](../java/images/lc_3394_check_if_grid_can_be_cut_into_sections_img2.png)

We can make vertical cuts at `x = 2` and `x = 3`. Hence, output is true.

**Example 3:**

**Input:** n = 4, rectangles = [[0,2,2,4],[1,0,3,2],[2,2,3,4],[3,0,4,2],[3,2,4,4]]

**Output:** false

**Explanation:**

We cannot make two horizontal or two vertical cuts that satisfy the conditions. Hence, output is false.

**Constraints:**

  * `3 <= n <= 10^9`
  * `3 <= rectangles.length <= 10^5`
  * `0 <= rectangles[i][0] < rectangles[i][2] <= n`
  * `0 <= rectangles[i][1] < rectangles[i][3] <= n`
  * No two rectangles overlap.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3394_CheckIfGridCanBeCutIntoSections_Approach1_test.py`](../../../../../../test/python/arrays/lc_3394_check_if_grid_can_be_cut_into_sections/Solution3394_CheckIfGridCanBeCutIntoSections_Approach1_test.py) · [`Solution3394_CheckIfGridCanBeCutIntoSections_Approach2_test.py`](../../../../../../test/python/arrays/lc_3394_check_if_grid_can_be_cut_into_sections/Solution3394_CheckIfGridCanBeCutIntoSections_Approach2_test.py) · [`Solution3394_CheckIfGridCanBeCutIntoSections_Approach3_test.py`](../../../../../../test/python/arrays/lc_3394_check_if_grid_can_be_cut_into_sections/Solution3394_CheckIfGridCanBeCutIntoSections_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3394_CheckIfGridCanBeCutIntoSections_Approach1.py`](./Solution3394_CheckIfGridCanBeCutIntoSections_Approach1.py)

```python
class Solution3394_CheckIfGridCanBeCutIntoSections_Approach1:
    def checkValidCuts(self, n: int, rectangles: list[list[int]]) -> bool:
        # Check if valid cuts can be made in a specific dimension
        def _check_cuts(rectangles: list[list[int]], dim: int) -> bool:
            gap_count = 0

            # Sort rectangles by their starting coordinate in the given dimension
            rectangles.sort(key=lambda rect: rect[dim])

            # Track the furthest ending coordinate seen so far
            furthest_end = rectangles[0][dim + 2]

            for i in range(1, len(rectangles)):
                rect = rectangles[i]

                # If current rectangle starts after the furthest end we've seen,
                # we found a gap where a cut can be made
                if furthest_end <= rect[dim]:
                    gap_count += 1

                # Update the furthest ending coordinate
                furthest_end = max(furthest_end, rect[dim + 2])

            # We need at least 2 gaps to create 3 sections
            return gap_count >= 2

        # Try both horizontal and vertical cuts
        return _check_cuts(rectangles, 0) or _check_cuts(rectangles, 1)
```

### 🐍 Python 2: ✔️ Sorting | Python | C++ | Java | JS | C# | Go | Rust | Kotlin | Swift — [`Solution3394_CheckIfGridCanBeCutIntoSections_Approach2.py`](./Solution3394_CheckIfGridCanBeCutIntoSections_Approach2.py)

#### 📝 Explanation

**SUPPORT BY UPVOTING THE POST ⬆️**

**Intuition**

We need to check if we can split the grid into at least two separate sections using either a vertical or horizontal cut. A valid cut means no rectangle connects both sections.

**Approach**

1. **Extract intervals** from rectangles:
    - **X-intervals** for vertical cuts `[x1, x2]`.
    - **Y-intervals** for horizontal cuts `[y1, y2]`.
2. **Sort the intervals** by their start points.
3. **Merge overlapping intervals** while tracking the farthest endpoint `max_end`.
    - If a new interval starts after `max_end`, increment `sections` (indicating separation).
4. If `sections ≥ 2`, return `True`.
5. Apply this check to both **X and Y intervals** and return `True` if either succeeds.

**Complexity**

- Time complexity: `O(n log n)`

- Space complexity: `O(n)`

_Explanation source: [original post](https://leetcode.com/problems/check-if-grid-can-be-cut-into-sections/solutions/6575954/)_

```python
class Solution3394_CheckIfGridCanBeCutIntoSections_Approach2:
    def checkValidCuts(self, n: int, rectangles: List[List[int]]) -> bool:
        def check(intervals):
            intervals.sort()

            sections = 0
            max_end = intervals[0][1]

            for start, end in intervals:
                if max_end <= start:
                    sections += 1
                max_end = max(max_end, end)

            return sections >= 2

        x_intervals = [[rect[0], rect[2]] for rect in rectangles]
        y_intervals = [[rect[1], rect[3]] for rect in rectangles]

        return check(x_intervals) or check(y_intervals)
```

### 🐍 Python 3: Line Sweep X &Y+Radix sort vs Merge Intervals||17ms Beats 100% — [`Solution3394_CheckIfGridCanBeCutIntoSections_Approach3.py`](./Solution3394_CheckIfGridCanBeCutIntoSections_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
1st approach uses Line sweep, the info pair `(x, isStart)` is packed into an `unsigned`
`std::sort` is used, it can be replaced by other faster sorting method.
Other method like `merge intervals` will be made if having time
2nd C++ is based on 1st approach by replacing `std::sort` by my own radix sort.
3rd C++ is using merge intervals which is also fast.
4th C++ is using merge intervals + radix sort which has the elaped time 17ms.
Python code is also done
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Declare the global variables `const int N=200000; unsigned X[N], Y[N];` where the pair `(x, isStart)` is compressed by `(x<<1)+isSart`
2. define thefunction `bool cut3(unsigned* X, int M)` to judge whether the compressed info `X` on the intervals can be cutted into more than 3 disjoint parts
3. In `bool checkValidCuts(int n, vector<vector<int>>& rectangles)`, let ` m=rectangles.size(), M=m*2`
4. Proceed a loop as follows

5. `cut3(X, M) || cut3(Y, M)` is the answer
6. 2nd C++ replaces `std::sort` by `radix_sort` where 256 buckets are in use, at most 4 rounds it can sort the array.
7.  3rd C++ uses the method of merging intervals which uses `std::sort` & beats 100% with the elasped time 47ms
8. Radix sort is of course applicable for the method of merge intervals which runs in 17ms & the fastest one.
9. Python code is done beats 99.77%.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n\log n)\to O(n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(n)$
**Code||C++ 55ms Beats 98.47%**

**Line Sweep with Radix sort||33ms beats 100%**

**3rd C++ using merge interval+ std::sort||47ms beats 100%**

**4th C++ using merge intervals + radix sort||17ms**

**Python code| using merge intervals 147ms beats 99.77%**

_Explanation source: [original post](https://leetcode.com/problems/check-if-grid-can-be-cut-into-sections/solutions/6575829/)_

```python
class Solution3394_CheckIfGridCanBeCutIntoSections_Approach3:
    def checkValidCuts(self, n: int, rectangles: List[List[int]]) -> bool:
        def cut3(i):
            rectangles.sort(key=itemgetter(i))
            b, cnt=rectangles[0][i+2], 0
            for r in rectangles[1:]:
                c=r[i]
                d=r[i+2]
                if c<b:
                    b=max(b, d)
                else:
                    cnt+=1
                    b=d
                if cnt>=2: return True
            return False
        return cut3(0) or cut3(1)
```
