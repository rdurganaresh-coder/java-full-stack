[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2579 — Count Total Number of Colored Cells (Python)

## 📖 Problem Statement

There exists an infinitely large two-dimensional grid of uncolored unit cells. You are given a positive integer `n`, indicating that you must do the following routine for `n` minutes:

  * At the first minute, color **any** arbitrary unit cell blue.
  * Every minute thereafter, color blue **every** uncolored cell that touches a blue cell.



Below is a pictorial representation of the state of the grid after minutes 1, 2, and 3.

![](../java/images/lc_2579_count_total_number_of_colored_cells_img1.png)

Return _the number of**colored cells** at the end of _`n` _minutes_.

**Example 1:**
    
    
    **Input:** n = 1
    **Output:** 1
    **Explanation:** After 1 minute, there is only 1 blue cell, so we return 1.
    

**Example 2:**
    
    
    **Input:** n = 2
    **Output:** 5
    **Explanation:** After 2 minutes, there are 4 colored cells on the boundary and 1 in the center, so we return 5. 
    

**Constraints:**

  * `1 <= n <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2579_CountTotalNumberOfColoredCells_Approach1_test.py`](../../../../../../test/python/math_bits/lc_2579_count_total_number_of_colored_cells/Solution2579_CountTotalNumberOfColoredCells_Approach1_test.py) · [`Solution2579_CountTotalNumberOfColoredCells_Approach2_test.py`](../../../../../../test/python/math_bits/lc_2579_count_total_number_of_colored_cells/Solution2579_CountTotalNumberOfColoredCells_Approach2_test.py) · [`Solution2579_CountTotalNumberOfColoredCells_Approach3_test.py`](../../../../../../test/python/math_bits/lc_2579_count_total_number_of_colored_cells/Solution2579_CountTotalNumberOfColoredCells_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2579_CountTotalNumberOfColoredCells_Approach1.py`](./Solution2579_CountTotalNumberOfColoredCells_Approach1.py)

```python
class Solution2579_CountTotalNumberOfColoredCells_Approach1:
    def coloredCells(self, n: int) -> int:
        num_blue_cells = 1
        addend = 4

        # Iterate n - 1 times
        while n - 1:

            # Add and update current multiple of 4
            num_blue_cells += addend
            addend += 4
            n -= 1

        return num_blue_cells
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2579_CountTotalNumberOfColoredCells_Approach2.py`](./Solution2579_CountTotalNumberOfColoredCells_Approach2.py)

```python
class Solution2579_CountTotalNumberOfColoredCells_Approach2:
    def coloredCells(self, n: int) -> int:
        return 1 + n * (n - 1) * 2
```

### 🐍 Python 3: ✔️ Arithmetic Sequence | Python | C++ |  Java | JS | C# | Go | Swift | Kotlin — [`Solution2579_CountTotalNumberOfColoredCells_Approach3.py`](./Solution2579_CountTotalNumberOfColoredCells_Approach3.py)

#### 📝 Explanation

**Solution**

- **Minute 1:**
    - Only the center cell is colored
    - Total cells: 1
    - Added cells: 0
- **Minute 2:**
    - 4 cells are added around the center
    - Total cells: 5 (1 + 4)
    - Added cells: 4
- **Minute 3:**
    - 8 additional cells are added around the previous region
    - Total cells: 13 (1 + 4 * 3)
    - Added cells: 8
- **Minute 4:**
    - 12 additional cells are added around the previous region
    - Total cells: 25 (1 + 4 * 6)
    - Added cells: 12

---

---

**The pattern of added cells follows an arithmetic sequence:** `4, 8, 12, 16, ...`
  - This sequence can be represented as `4 * (1, 2, 3, 4, ...)`
  - For minute n, the number of added cells is `4 * (n-1)`
  - The total number of added cells is the sum of this sequence: `4 * (1 + 2 + ... + (n-1))`
  - This sum is calculated by the formula: `4 * ((n-1) * n / 2)`

**Therefore, the total number of cells at minute n is:** `1 + 4 * (n * (n-1) / 2)`

**Complexity**

- Time complexity: O(1)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/count-total-number-of-colored-cells/solutions/6499078/)_

```python
class Solution2579_CountTotalNumberOfColoredCells_Approach3:
    def coloredCells(self, n: int) -> int:
        return 1 + 4 * n * (n-1) // 2
```
