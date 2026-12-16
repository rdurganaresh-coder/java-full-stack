[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #1812 — Determine Color of a Chessboard Square (Python)

## 📖 Problem Statement

You are given `coordinates`, a string that represents the coordinates of a square of the chessboard. Below is a chessboard for your reference.

![](../java/images/lc_1812_determine_color_of_a_chessboard_square_img1.png)

Return `true` _if the square is white, and_`false` _if the square is black_.

The coordinate will always represent a valid chessboard square. The coordinate will always have the letter first, and the number second.

**Example 1:**
    
    
    **Input:** coordinates = "a1"
    **Output:** false
    **Explanation:** From the chessboard above, the square with coordinates "a1" is black, so return false.
    

**Example 2:**
    
    
    **Input:** coordinates = "h3"
    **Output:** true
    **Explanation:** From the chessboard above, the square with coordinates "h3" is white, so return true.
    

**Example 3:**
    
    
    **Input:** coordinates = "c7"
    **Output:** false
    

**Constraints:**

  * `coordinates.length == 2`
  * `'a' <= coordinates[0] <= 'h'`
  * `'1' <= coordinates[1] <= '8'`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1812_DetermineColorOfAChessboardSquare_test.py`](../../../../../../test/python/math_bits/lc_1812_determine_color_of_a_chessboard_square/Solution1812_DetermineColorOfAChessboardSquare_test.py)

### 🐍 Python 1: 🧼 Simple & Clean Solution | 🧠 Easy Explanation | ☝️ One-Liner | 🥇 Beats 100% | ⚡ Efficient — [`Solution1812_DetermineColorOfAChessboardSquare.py`](./Solution1812_DetermineColorOfAChessboardSquare.py)

#### 📝 Explanation

**Intuition**

This problem asks us to determine if a chess square is white or black based on its algebraic notation (like "a1", "h8"). The key insight is that chess squares follow a checkerboard pattern where the color alternates. We can use the mathematical relationship between the column letter and row number to determine the color without needing to memorize the board layout.

**Approach**

We'll use the coordinate sum parity method:
1. **Extract coordinates**: Get the column letter and row number from the input string
2. **Convert to numbers**: Use ASCII value of the letter and the integer value of the row
3. **Calculate difference**: Subtract row number from column's ASCII value
4. **Parity check**: If the difference is even, the square is black; if odd, the square is white
5. **Return result**: True for white squares, False for black squares

This approach leverages the mathematical pattern that adjacent squares always have different colors, creating a predictable alternating pattern.

**Complexity**

- Time complexity: $$O(1)$$
  We perform only constant-time operations: ASCII conversion, subtraction, and modulo.

- Space complexity: $$O(1)$$
  We use only a few variables for intermediate calculations.

**One Liner Solution**

_Explanation source: [original post](https://leetcode.com/problems/determine-color-of-a-chessboard-square/solutions/7143339/)_

```python
class Solution1812_DetermineColorOfAChessboardSquare:
    def squareIsWhite(self, coordinates: str) -> bool:
        column = ord(coordinates[0])
        row = int(coordinates[1])

        return (column - row) % 2 == 1
```
