[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #3274 — Check if Two Chessboard Squares Have the Same Color (Python)

## 📖 Problem Statement

You are given two strings, `coordinate1` and `coordinate2`, representing the coordinates of a square on an `8 x 8` chessboard.

Below is the chessboard for reference.

![](../java/images/lc_3274_check_if_two_chessboard_squares_have_the_same_color_img1.png)

Return `true` if these two squares have the same color and `false` otherwise.

The coordinate will always represent a valid chessboard square. The coordinate will always have the letter first (indicating its column), and the number second (indicating its row).

**Example 1:**

**Input:** coordinate1 = "a1", coordinate2 = "c3"

**Output:** true

**Explanation:**

Both squares are black.

**Example 2:**

**Input:** coordinate1 = "a1", coordinate2 = "h3"

**Output:** false

**Explanation:**

Square `"a1"` is black and `"h3"` is white.

**Constraints:**

  * `coordinate1.length == coordinate2.length == 2`
  * `'a' <= coordinate1[0], coordinate2[0] <= 'h'`
  * `'1' <= coordinate1[1], coordinate2[1] <= '8'`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3274_CheckIfTwoChessboardSquaresHaveTheSameColor_Approach1_test.py`](../../../../../../test/python/math_bits/lc_3274_check_if_two_chessboard_squares_have_the_same_color/Solution3274_CheckIfTwoChessboardSquaresHaveTheSameColor_Approach1_test.py) · [`Solution3274_CheckIfTwoChessboardSquaresHaveTheSameColor_Approach2_test.py`](../../../../../../test/python/math_bits/lc_3274_check_if_two_chessboard_squares_have_the_same_color/Solution3274_CheckIfTwoChessboardSquaresHaveTheSameColor_Approach2_test.py)

### 🐍 Python 1: Python3, C++ || 2 lines, even-odd parity || T/S 90% / 89% — [`Solution3274_CheckIfTwoChessboardSquaresHaveTheSameColor_Approach1.py`](./Solution3274_CheckIfTwoChessboardSquaresHaveTheSameColor_Approach1.py)

#### 📝 Explanation

Here's the intuition:

The rows are integer-labeled, 1 through 8, and the character-labeled, `a` through `h`. If we replace the column numbers with their respective `ord` values, the columns would be labeled 97 though 104.

From the image, we can see that the row coordinate and column coordinate of each black square has the *same* even-odd parity (both odd of both even), and while the the row coordinate and column coordinate of each white square has *different* even-odd parities.

The rest of the story is left to the reader.

_____

Here's the code:

[https://leetcode.com/problems/check-if-two-chessboard-squares-have-the-same-color/submissions/1374950067/](https://leetcode.com/problems/check-if-two-chessboard-squares-have-the-same-color/submissions/1374950067/)

I could be wrong, but I think that time complexity is *O*(1) and space complexity is *O*(1).

_Explanation source: [original post](https://leetcode.com/problems/check-if-two-chessboard-squares-have-the-same-color/solutions/5718208/)_

```python
class Solution3274_CheckIfTwoChessboardSquaresHaveTheSameColor_Approach1:
    def checkTwoChessboards(self, coordinate1: str, coordinate2: str) -> bool:

        isBlack = lambda x: (ord(x[0]) + int(x[1])) %2 == 0

        return isBlack(coordinate1) == isBlack(coordinate2)
```

### 🐍 Python 2: 🧼 Clean & Simple 3-Line Code ✨ | 🧠 Easy to Understand 📘 | 🚀 Quick & Effective Solution ✅ — [`Solution3274_CheckIfTwoChessboardSquaresHaveTheSameColor_Approach2.py`](./Solution3274_CheckIfTwoChessboardSquaresHaveTheSameColor_Approach2.py)

#### 📝 Explanation

**Intuition**

This problem asks us to determine if two chessboard coordinates have the same color (both black or both white). The key insight is that chessboard colors follow a pattern: if we sum the ASCII value of the column letter and the row number, squares with even sums have one color and squares with odd sums have the opposite color.

**Approach**

We'll use the mathematical property of chessboard coloring:
1. Convert each coordinate to a numeric representation by adding:
   - ASCII value of the column letter (a=97, b=98, etc.)
   - The row number (1, 2, 3, etc.)
2. Check the parity (even/odd) of each sum
3. Two squares have the same color if both sums are even OR both sums are odd
4. Return true if parities match, false otherwise

This approach leverages the alternating color pattern inherent in chessboard design where adjacent squares always have different colors.

**Complexity**

- Time complexity: $$O(1)$$
  We perform only constant-time operations: ASCII conversion, addition, and modulo operations.

- Space complexity: $$O(1)$$
  We use only a few variables to store intermediate calculations.

_Explanation source: [original post](https://leetcode.com/problems/check-if-two-chessboard-squares-have-the-same-color/solutions/7136955/)_

```python
class Solution3274_CheckIfTwoChessboardSquaresHaveTheSameColor_Approach2(object):
    def checkTwoChessboards(self, coordinate1, coordinate2):
        c1 = ord(coordinate1[0]) + int(coordinate1[1])
        c2 = ord(coordinate2[0]) + int(coordinate2[1])

        return c1 % 2 ==  c2 % 2
```
