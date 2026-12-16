[← Back to Backtracking](../../README.md)

# 🧩 #52 — N-Queens II (Python)

## 📖 Problem Statement

The **n-queens** puzzle is the problem of placing `n` queens on an `n x n` chessboard such that no two queens attack each other.

Given an integer `n`, return _the number of distinct solutions to the**n-queens puzzle**_.

**Example 1:**

![](../java/images/lc_0052_n_queens_ii_img1.jpg)
    
    
    **Input:** n = 4
    **Output:** 2
    **Explanation:** There are two distinct solutions to the 4-queens puzzle as shown.
    

**Example 2:**
    
    
    **Input:** n = 1
    **Output:** 1
    

**Constraints:**

  * `1 <= n <= 9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0052_NQueensIi_Approach1_test.py`](../../../../../../test/python/backtracking/lc_0052_n_queens_ii/Solution0052_NQueensIi_Approach1_test.py) · [`Solution0052_NQueensIi_Approach2_test.py`](../../../../../../test/python/backtracking/lc_0052_n_queens_ii/Solution0052_NQueensIi_Approach2_test.py) · [`Solution0052_NQueensIi_Approach3_test.py`](../../../../../../test/python/backtracking/lc_0052_n_queens_ii/Solution0052_NQueensIi_Approach3_test.py)

### 🐍 Python 1: 🙂 don't open — [`Solution0052_NQueensIi_Approach1.py`](./Solution0052_NQueensIi_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:O(1)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/n-queens-ii/solutions/7375362/)_

```python
class Solution0052_NQueensIi_Approach1:
    def totalNQueens(self, n: int) -> int:
        if n==1 :
            return 1
        elif n==2 or n==3:
            return 0
        elif n==4:
            return 2
        elif n==5:
            return 10
        elif n==6:
            return 4
        elif n==7:
            return 40
        elif n==8:
            return 92
        else:
            return 352
```

### 🐍 Python 2: 🚀 Very Easy Explanation Beginner Friendly 100% Beats | C++ | C | Python | Java | Javascript — [`Solution0052_NQueensIi_Approach2.py`](./Solution0052_NQueensIi_Approach2.py)

#### 📝 Explanation

**Intuition**

The main idea is to place queens row by row.

For every row, we try placing a queen in each column. A queen can only be placed if there is no other queen in the same column or on either diagonal.

Instead of checking the complete board every time, we use three boolean arrays:

- `col[j]` checks whether column `j` already contains a queen.
- `ld[n - 1 + i - j]` checks the left diagonal.
- `rd[i + j]` checks the right diagonal.

This lets us check whether a position is safe in constant time.

**Approach**

We use backtracking and place one queen in each row.

For every column in the current row:

1. Check whether the column and both diagonals are free.
2. If they are free, mark them as occupied.
3. Recursively place a queen in the next row.
4. After returning, unmark them so we can try another position.
5. When `i == n`, all queens have been placed successfully, so we increment the answer.

The diagonal indexes are:

- Left diagonal: `n - 1 + i - j`
- Right diagonal: `i + j`

**Complexity**

- Time complexity:

$$O(N!)$$

The backtracking explores possible queen placements, while invalid states are pruned using the column and diagonal arrays.

- Space complexity:

$$O(N)$$

The column and diagonal arrays require linear space, and the recursion depth is at most `N`.

_Explanation source: [original post](https://leetcode.com/problems/n-queens-ii/solutions/8484357/)_

```python
class Solution0052_NQueensIi_Approach2:
    def totalNQueens(self, n: int) -> int:
        ld = [False] * (2 * n - 1)
        rd = [False] * (2 * n - 1)
        col = [False] * n

        ans = 0

        def placeQueen(row):
            nonlocal ans

            if row == n:
                ans += 1
                return

            for j in range(n):
                leftDiagonal = n - 1 + row - j
                rightDiagonal = row + j

                if col[j] or ld[leftDiagonal] or rd[rightDiagonal]:
                    continue

                col[j] = True
                ld[leftDiagonal] = True
                rd[rightDiagonal] = True

                placeQueen(row + 1)

                col[j] = False
                ld[leftDiagonal] = False
                rd[rightDiagonal] = False

        placeQueen(0)

        return ans
```

### 🐍 Python 3: NeetCode Python — [`Solution0052_NQueensIi_Approach3.py`](./Solution0052_NQueensIi_Approach3.py)

```python
class Solution0052_NQueensIi_Approach3:

    def totalNQueens(self, n: int) -> int:

        answer = 0



        cols = set()

        posdiag = set()

        negdiag = set()



        def backtrack(i):

            if i == n:

                nonlocal answer

                answer += 1

                return

            

            for j in range(n):

                if j in cols or (i+j) in posdiag or (i-j) in negdiag:

                    continue



                cols.add(j)

                posdiag.add(i+j)

                negdiag.add(i-j)



                backtrack(i+1)

                

                cols.remove(j)

                posdiag.remove(i+j)

                negdiag.remove(i-j)

        

        backtrack(0)

        return answer
```
