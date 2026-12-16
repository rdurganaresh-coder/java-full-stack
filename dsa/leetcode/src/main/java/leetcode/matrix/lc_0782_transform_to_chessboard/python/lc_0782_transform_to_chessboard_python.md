[← Back to Matrices & Grids](../../README.md)

# 🧩 #782 — Transform to Chessboard (Python)

## 📖 Problem Statement

You are given an `n x n` binary grid `board`. In each move, you can swap any two rows with each other, or any two columns with each other.

Return _the minimum number of moves to transform the board into a**chessboard board**_. If the task is impossible, return `-1`.

A **chessboard board** is a board where no `0`'s and no `1`'s are 4-directionally adjacent.

**Example 1:**

![](../java/images/lc_0782_transform_to_chessboard_img1.jpg)
    
    
    **Input:** board = [[0,1,1,0],[0,1,1,0],[1,0,0,1],[1,0,0,1]]
    **Output:** 2
    **Explanation:** One potential sequence of moves is shown.
    The first move swaps the first and second column.
    The second move swaps the second and third row.
    

**Example 2:**

![](../java/images/lc_0782_transform_to_chessboard_img2.jpg)
    
    
    **Input:** board = [[0,1],[1,0]]
    **Output:** 0
    **Explanation:** Also note that the board with 0 in the top left corner, is also a valid chessboard.
    

**Example 3:**

![](../java/images/lc_0782_transform_to_chessboard_img3.jpg)
    
    
    **Input:** board = [[1,0],[1,0]]
    **Output:** -1
    **Explanation:** No matter what sequence of moves you make, you cannot end with a valid chessboard.
    

**Constraints:**

  * `n == board.length`
  * `n == board[i].length`
  * `2 <= n <= 30`
  * `board[i][j]` is either `0` or `1`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0782_TransformToChessboard_Approach1_test.py`](../../../../../../test/python/matrix/lc_0782_transform_to_chessboard/Solution0782_TransformToChessboard_Approach1_test.py) · [`Solution0782_TransformToChessboard_Approach2_test.py`](../../../../../../test/python/matrix/lc_0782_transform_to_chessboard/Solution0782_TransformToChessboard_Approach2_test.py) · [`Solution0782_TransformToChessboard_Approach3_test.py`](../../../../../../test/python/matrix/lc_0782_transform_to_chessboard/Solution0782_TransformToChessboard_Approach3_test.py)

### 🐍 Python 1: Transform to Chessboard — Bit Manipulation & Pattern Validation for Grid Transformation. — [`Solution0782_TransformToChessboard_Approach1.py`](./Solution0782_TransformToChessboard_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/transform-to-chessboard/solutions/7718753/)_

```python
class Solution0782_TransformToChessboard_Approach1:
    def movesToChessboard(self, board: List[List[int]]) -> int:
        n = len(board)

        def fn(vals): 
            """Return min moves to transform to chessboard."""
            total = odd = 0 
            for i, x in enumerate(vals): 
                if vals[0] == x: 
                    total += 1
                    if i&1: odd += 1
                elif vals[0] ^ x != (1 << n) - 1: return inf
            ans = inf 
            if len(vals) <= 2*total <= len(vals)+1: ans = min(ans, odd)
            if len(vals)-1 <= 2*total <= len(vals): ans = min(ans, total - odd)
            return ans 

        rows, cols = [0]*n, [0]*n
        for i in range(n): 
            for j in range(n): 
                if board[i][j]: 
                    rows[i] ^= 1 << j 
                    cols[j] ^= 1 << i
        ans = fn(rows) + fn(cols)
        return ans if ans < inf else -1
```

### 🐍 Python 2: Efficient Solution for Transforming a Binary Matrix into a Chessboard — [`Solution0782_TransformToChessboard_Approach2.py`](./Solution0782_TransformToChessboard_Approach2.py)

#### 📝 Explanation

**Intuition**

Check if rows and columns follow the chessboard pattern, then count minimum swaps to fix them.

**Approach**

- Validate if rows and columns can form a chessboard pattern (each line is equal or inverse).
- Count minimum swaps needed to alternate bits starting with 0 or 1.
- Sum row and column swaps for the final result.

**Complexity**

- Time complexity: $$O(n^2)$$ (processing all rows and columns)
- Space complexity: $$O(n^2)$$ (for board storage)

_Explanation source: [original post](https://leetcode.com/problems/transform-to-chessboard/solutions/7051547/)_

```python
class Solution0782_TransformToChessboard_Approach2:
    def isValid(self, lines):
        n = len(lines)
        first = lines[0]
        inv_first = [1 - x for x in first]
        count = 0

        for line in lines:
            if line != first and line != inv_first:
                return False
            if line == first:
                count += 1

        return n // 2 <= count <= (n + 1) // 2

    def count_swaps(self, line, start_bit):
        return sum((bit != (i %2 ^ start_bit)) for i, bit in enumerate(line))

    def minSwaps(self, line):
        n = len(line)
        ones = sum(line)

        if abs( n - 2 * ones) > 1:
            return -1

        if n % 2 == 0:
            return min(self.count_swaps(line, 0), self.count_swaps(line, 1)) // 2
        else:
            expected_start = 1 if ones * 2 > n else 0
            return self.count_swaps(line, expected_start) // 2

    def movesToChessboard(self, board: List[List[int]]) -> int:
        n = len(board)
        rows = board
        cols = list(map(list, zip(*board)))

        if not self.isValid(rows) or not self.isValid(cols):
            return -1

        row_swap = self.minSwaps(rows[0])
        col_swaps = self.minSwaps([row[0] for row in board])

        if row_swap == -1 or col_swaps == -1:
            return -1

        return row_swap + col_swaps
```

### 🐍 Python 3: Optimal Approach Explained — [`Solution0782_TransformToChessboard_Approach3.py`](./Solution0782_TransformToChessboard_Approach3.py)

#### 📝 Explanation

**General Idea**

- Use maths conditions and deductions to eliminate invalid boards, then compare patterns with what we expect, then count swaps needed to fix mismatches, and minimise over possibilities.
- See the code for details on each condition including examples.
**Approach**

- Swapping the columns doesn't change the ordering of the columns, so row ordering can only be changed together. So there can only be a maximum of 2 orderings since the chessboard has only 2 orderings. Swapping the columns can then fix the order. Same reasoning for the columns. So we can check this directly.
- After this, we can check more conditions and narrow down the patterns we see and then get to a point where we can count the mismatches between what we expect to see in the patterns and what we have, then deduce the swaps. And because swapping a row then a col is commutative, we can assume swapping rows first, then cols to simplify this approach.

**Complexity**

- Time complexity: $$O(n^2)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/transform-to-chessboard/solutions/7286251/)_

```python
class Solution0782_TransformToChessboard_Approach3:
    def movesToChessboard(self, board: List[List[int]]) -> int:
        n = len(board)
        total_moves = 0

        row_unique_pattern_counts = Counter(map(tuple, board))
        col_unique_pattern_counts = Counter(zip(*board))

        for counts in (row_unique_pattern_counts, col_unique_pattern_counts):
            # Swapping cols only affects the orderings of all rows at the same time
            #      => If there are say 3 or more rows, that are different, no amount of column swapping can fix this 
            #      => Unique row patterns need to be 2 (and same for column patterns by symmetry)
            if len(counts) != 2:
                return -1

            # The frequency of those rows should be equal if n is even or one should be greater by 1
            # E.g. in the case n = 5, there must be 3 rows with the same pattern and 2 of a different pattern
            if sorted(counts.values()) != [n // 2, (n + 1) // 2]:
                return -1

            # Each bit must be opposite in the patterns, if there is the same bit, i.e. 1 on top of a 1
            # then swapping columns won't be able to fix these rows
            pattern1, pattern2 = counts
            for bit1, bit2 in zip(pattern1, pattern2):
                if bit1 == bit2:
                    return -1

            # If we have more 1s than 0s (i.e. count(1s) > n // 2) in any pattern, we choose the first here
            # then we should expect to start with a 1, or a 0 if there aren't more 1s.
            # if n is even though, we can start with either a 0 or a 1 and get a valid pattern
            possible_start_bits = [int(pattern1.count(1) > n // 2)] if n % 2 == 1 else [0, 1]

            # Now for each possible start bit we check if the pattern has the bits we expect, alternating
            # we use i % 2 to get alternating bits and we add start (start + i) % 2 to account for starting at a 1 or not
            # If we have 2 mismatches, then 1 swap will fix them, hence we use mismatches // 2
            min_swaps = math.inf
            for start_bit in possible_start_bits:
                mismatches = 0
                for i, bit in enumerate(pattern1):
                    expected_bit = (start_bit + i) % 2
                    if bit != expected_bit:
                        mismatches += 1
                min_swaps = min(min_swaps, mismatches // 2)

            total_moves += min_swaps

        return total_moves
```
