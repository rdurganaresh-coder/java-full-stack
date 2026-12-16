[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #3240 — Minimum Number of Flips to Make Binary Grid Palindromic II (Python)

## 📖 Problem Statement

You are given an `m x n` binary matrix `grid`.

A row or column is considered **palindromic** if its values read the same forward and backward.

You can **flip** any number of cells in `grid` from `0` to `1`, or from `1` to `0`.

Return the **minimum** number of cells that need to be flipped to make **all** rows and columns **palindromic** , and the total number of `1`'s in `grid` **divisible** by `4`.

**Example 1:**

**Input:** grid = [[1,0,0],[0,1,0],[0,0,1]]

**Output:** 3

**Explanation:**

![](../java/images/lc_3240_minimum_number_of_flips_to_make_binary_grid_palindromic_ii_img1.png)

**Example 2:**

**Input:** grid = [[0,1],[0,1],[0,0]]

**Output:** 2

**Explanation:**

![](../java/images/lc_3240_minimum_number_of_flips_to_make_binary_grid_palindromic_ii_img2.png)

**Example 3:**

**Input:** grid = [[1],[1]]

**Output:** 2

**Explanation:**

![](../java/images/lc_3240_minimum_number_of_flips_to_make_binary_grid_palindromic_ii_img3.png)

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `1 <= m * n <= 2 * 10^5`
  * `0 <= grid[i][j] <= 1`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3240_MinimumNumberOfFlipsToMakeBinaryGridPalindromicIi_test.py`](../../../../../../test/python/two_pointers/lc_3240_minimum_number_of_flips_to_make_binary_grid_palindromic_ii/Solution3240_MinimumNumberOfFlipsToMakeBinaryGridPalindromicIi_test.py)

### 🐍 Python 1: O(m*n) Time O(1) Space || In-Depth Explanation — [`Solution3240_MinimumNumberOfFlipsToMakeBinaryGridPalindromicIi.py`](./Solution3240_MinimumNumberOfFlipsToMakeBinaryGridPalindromicIi.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
I copied this answer from an already written solution from another user, but I hope to give a better explanation.

This is my first solution post so let me know how I did. I'm open to criticism. Thanks :)

**Approach**

<!-- Describe your approach to solving the problem. -->
We will separate this problem into 3 parts
1. Dealing with quadrants
2. Dealing with middle row if there are odd # rows / middle column if there are odd # columns
3. Dealing with middle square if there are odd # rows and odd # columns

**1. Dealing with quadrants**

This part is easier to understand than part 2 so you can skip to part 2 if needed.
The `ans` variable will keep track of the amount of flips needed.
We divide the grid into quadrants that are divided by the middle row and middle column. Each point in the upper left quadrant needs to be equal to another point in the quadrant on the right and another point in the quadrant below it. Those two points should also be equal to a point in the bottom right quadrant. Thus, all 4 of these points need to be the same to have valid palindromes in rows and columns.
The way we iterate through groups of 4 points to compare can be visualized in the below image. The green dots represents the starting point of the iteration for each quadrant.

The first group of 4 to compare is in each corner of the grid, moving toward the middle column, and then moving to the next row until you reach the middle row.

There are four cases to handle when comparing the 4 points
1. if they add up to 4 or 0, nothing needs to be done since they are already the same
2. if they add up to 3, you need to flip the one point that is 0 to a 1. `ans+=1`
3. if they add up to 2, you need to flip two points that are 1's to 0's (or 0's to 1's doesn't matter). `ans+=2`
4. if they add up to 1, you need to flip the one point that is 1 to a 0. `ans+=1`

(2. and 3. are combined in the code)
**2. Dealing with middle row if there are odd # rows / middle column if there are odd # columns**

I think this part of the problem was a bit trickier for me to understand even after looking at the answer for a long time.

If the length of the row is odd, there will be a middle column. Same with length of col having a middle row.

**Note** Each part of the approach is independent**

Before getting into details for this part, a good thing to remember is that each part of the approach is independent when you think of the remainder. The amount of 1's we add up in part 1 will be divisible by 4 on its own, and the The amount of 1's we add up in part 2 will be divisible by 4 on its own. We ignore the middle square if there is one which will be handled in part 3.

Lets consider a single row with the same basic rules.
- We need to find the minimal flips to make it a palindrome
- ones are divisible by 4.

[1,1,1,0,0,1,0,1,1,1,1,1]

We compare the left and right position value and with each iteration go toward the middle. We will introduce 2 new variables:
- `palinOnes` will keep track of pairs of 1 and 1 that are already on the grid.
- `onechange` will keep track of pairs of 1 and 0 or 0 and 1 aka left != right

There are 3 possible combinations to compare the two points and ways to deal with it.
1. 0 and 0 - We don't need to do anything because it is already palindromic and will not affect amount of 1's
2. 1 and 1 - It is palindromic already, good, but there's a chance it could make the amount of 1's  have a remainder of 2. (it cannot cause a remainder of 1 or 3 because they come in pairs)
--`palinOnes+=2`
3. left != right (0 and 1 or 1 and 0) - You have two possibilities:
--The best thing to do is to flip the 1 to 0 to make a 0 and 0 pair. It is only one flip and the amount of 1's doesn't change, so the remainder won't change, which is good.
--If you flip them to be both 1's, it is also only one flip, but you risk having a remainder at the end.
--`onechange+=1`
--`ans+=1`

So how do you deal with a potential remainder?
It turns out that (even though we usually flip the pairs of 0 and 1 to 0 and 0), flipping a single 0 and 1 pair to 1 and 1 can fix the remainder of 2 issue caused by pairs of 1's (like in case 2). Here is a visualization of how this works below.

So all we need to do is add up the amount of `palinOnes`, and see if the remainder is equal to 2. As long as `onechange > 0`, we don't have to do anything, because at least one of the 0 and 1 pairs will "fix" the remainder.

Of course if there is no 0 and 1 pair available to fix the remainder (`onechange==0`), we have to flip at least one of the 1 and 1 pairs.
->`ans+=2`

**3. Dealing with middle square if there are odd # rows and odd # columns**

If there is a middle square (`if n%2==1 and m%2==1`) it should always have a value of 0 because if it has a value of 1, there will be a remainder. So if the middle square is 1, we flip it and increment `ans+=1`

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(M∗N)$$

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/minimum-number-of-flips-to-make-binary-grid-palindromic-ii/solutions/7126407/)_

```python
class Solution3240_MinimumNumberOfFlipsToMakeBinaryGridPalindromicIi:
    def minFlips(self, grid: List[List[int]]) -> int:
        m = len(grid)
        n = len(grid[0])
        ans = 0

        #1. Dealing with quadrants
        for i in range(m//2):
            for j in range(n//2):
                ones = grid[i][j] + grid[m-1-i][j] + grid[i][n-1-j] + grid[m-1-i][n-1-j]

                if ones==2 or ones==3:
                    ans+=(4-ones)
                elif ones==1:
                    ans+=1

        if (m%2)==0 and (n%2)==0:
            return ans


        #2. Dealing with middle row if there are odd # rows / middle column if there are odd # columns
        palinOnes = 0
        onechange = 0
        if m%2==1:
            for j in range(n//2):
                if grid[m//2][j]==1 and grid[m//2][n-1-j]==1:
                    palinOnes+=2
                elif grid[m//2][j] != grid[m//2][n-1-j]:
                    onechange += 1
                    ans+=1

        if n%2==1:
            for i in range(m//2):
                if grid[i][n//2]==1 and grid[m-1-i][n//2]==1:
                    palinOnes+=2
                elif grid[i][n//2] != grid[m-1-i][n//2]:
                    onechange += 1
                    ans+=1
        if palinOnes % 4 == 2 and onechange==0:
            ans+=2


        #3. Dealing with middle square if there are odd # rows and odd # columns
        if n%2==1 and m%2==1:
            if grid[m//2][n//2] == 1:
                ans+=1

        return ans
```
