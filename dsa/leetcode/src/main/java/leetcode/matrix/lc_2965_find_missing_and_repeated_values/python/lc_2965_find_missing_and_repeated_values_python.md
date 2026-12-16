[← Back to Matrices & Grids](../../README.md)

# 🧩 #2965 — Find Missing and Repeated Values (Python)

## 📖 Problem Statement

You are given a **0-indexed** 2D integer matrix `grid` of size `n * n` with values in the range `[1, n^2]`. Each integer appears **exactly once** except `a` which appears **twice** and `b` which is **missing**. The task is to find the repeating and missing numbers `a` and `b`.

Return _a**0-indexed** integer array _`ans` _of size_`2` _where_`ans[0]`_equals to_`a` _and_`ans[1]`_equals to_`b` _._

**Example 1:**
    
    
    **Input:** grid = [[1,3],[2,2]]
    **Output:** [2,4]
    **Explanation:** Number 2 is repeated and number 4 is missing so the answer is [2,4].
    

**Example 2:**
    
    
    **Input:** grid = [[9,1,7],[8,9,2],[3,4,6]]
    **Output:** [9,5]
    **Explanation:** Number 9 is repeated and number 5 is missing so the answer is [9,5].
    

**Constraints:**

  * `2 <= n == grid.length == grid[i].length <= 50`
  * `1 <= grid[i][j] <= n * n`
  * For all `x` that `1 <= x <= n * n` there is exactly one `x` that is not equal to any of the grid members.
  * For all `x` that `1 <= x <= n * n` there is exactly one `x` that is equal to exactly two of the grid members.
  * For all `x` that `1 <= x <= n * n` except two of them there is exactly one pair of `i, j` that `0 <= i, j <= n - 1` and `grid[i][j] == x`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2965_FindMissingAndRepeatedValues_Approach1_test.py`](../../../../../../test/python/matrix/lc_2965_find_missing_and_repeated_values/Solution2965_FindMissingAndRepeatedValues_Approach1_test.py) · [`Solution2965_FindMissingAndRepeatedValues_Approach2_test.py`](../../../../../../test/python/matrix/lc_2965_find_missing_and_repeated_values/Solution2965_FindMissingAndRepeatedValues_Approach2_test.py) · [`Solution2965_FindMissingAndRepeatedValues_Approach3_test.py`](../../../../../../test/python/matrix/lc_2965_find_missing_and_repeated_values/Solution2965_FindMissingAndRepeatedValues_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2965_FindMissingAndRepeatedValues_Approach1.py`](./Solution2965_FindMissingAndRepeatedValues_Approach1.py)

```python
class Solution2965_FindMissingAndRepeatedValues_Approach1:
    def findMissingAndRepeatedValues(self, grid: List[List[int]]) -> List[int]:
        n = len(grid)
        freq = {}

        # Store frequency of each number in the grid
        for row in grid:
            for num in row:
                freq[num] = freq.get(num, 0) + 1

        # Check numbers from 1 to n^2 to find missing and repeated values
        for num in range(1, n * n + 1):
            if num not in freq:
                missing = num  # Number not present in grid
            elif freq[num] == 2:
                repeat = num  # Number appears twice

        return [repeat, missing]
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2965_FindMissingAndRepeatedValues_Approach2.py`](./Solution2965_FindMissingAndRepeatedValues_Approach2.py)

```python
class Solution2965_FindMissingAndRepeatedValues_Approach2:
    def findMissingAndRepeatedValues(self, grid: List[List[int]]) -> List[int]:
        # Get grid dimensions
        n = len(grid)
        total = n * n

        # Calculate actual sums from grid
        sum_val = sum(num for row in grid for num in row)
        sqr_sum = sum(num * num for row in grid for num in row)

        # Calculate differences from expected sums
        # Expected sum: n(n+1)/2, Expected square sum: n(n+1)(2n+1)/6
        sum_diff = sum_val - total * (total + 1) // 2
        sqr_diff = sqr_sum - total * (total + 1) * (2 * total + 1) // 6

        # Using math: If x is repeated and y is missing
        # sum_diff = x - y
        # sqr_diff = x² - y²
        repeat = (sqr_diff // sum_diff + sum_diff) // 2
        missing = (sqr_diff // sum_diff - sum_diff) // 2

        return [repeat, missing]
```

### 🐍 Python 3: ✔️ Counting & Math | Python | C++ | Java | JS | C# | Go | Swift — [`Solution2965_FindMissingAndRepeatedValues_Approach3.py`](./Solution2965_FindMissingAndRepeatedValues_Approach3.py)

#### 📝 Explanation

**📚 Solution 1 (Counting)**

**Intuition**

The key insight is that we can use a **counting approach**. If we count the frequency of each number, the one **with frequency 2** is our **repeated number**, and the one **with frequency 0** is our **missing number**.

**Approach**

1. Calculate the total number of elements expected (n²)
2. Create a frequency counter for numbers 1 to n²
3. Iterate through the grid and count the occurrences of each number
4. Identify the number that appears twice (frequency = 2) as 'a'
5. Identify the number that is missing (frequency = 0) as 'b'
6. Return [a, b]

**Complexity**

- Time complexity: O(n²)

- Space complexity: O(n²)

**📚 Solution 2 (Math)**

**Intuition**

We can use **math** to solve this problem with O(1) memory. The key insight is that we can use **sum and sum of squares** to identify the repeated and missing values without counting frequencies.

**Approach**

Let's consider the mathematical relationships:
  1. Let S be the sum of all numbers from 1 to n²
  2. Let P be the sum of squares of all numbers from 1 to n²
  3. Let S' be the actual sum of the grid elements
  4. Let P' be the actual sum of squares of the grid elements

The differences between these values can help us identify the repeated number `a` and the missing number `b`:
  - S' - S = a - b (difference between actual sum and expected sum)
  - P' - P = a² - b² = (a - b) * (a + b) (difference between actual sum of squares and expected sum of squares)

**Now from these two equations, we can find `a` and `b`.**

**Complexity**

- Time complexity: O(n²)

- Space complexity: O(1)

_Explanation source: [original post](https://leetcode.com/problems/find-missing-and-repeated-values/solutions/6503987/)_

```python
class Solution2965_FindMissingAndRepeatedValues_Approach3:
    def findMissingAndRepeatedValues(self, grid: List[List[int]]) -> List[int]:
        n = len(grid)
        size = n * n

        count = [0] * (size + 1)

        for i in range(n):
            for j in range(n):
                count[grid[i][j]] += 1

        a, b = -1, -1

        for num in range(1, size + 1):
            if count[num] == 2:
                a = num
            elif count[num] == 0:
                b = num

        return [a, b]
```
