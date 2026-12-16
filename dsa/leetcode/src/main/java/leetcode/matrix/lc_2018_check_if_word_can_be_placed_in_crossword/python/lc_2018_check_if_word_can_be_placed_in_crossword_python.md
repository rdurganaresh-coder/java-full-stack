[← Back to Matrices & Grids](../../README.md)

# 🧩 #2018 — Check if Word Can Be Placed In Crossword (Python)

## 📖 Problem Statement

You are given an `m x n` matrix `board`, representing the**current** state of a crossword puzzle. The crossword contains lowercase English letters (from solved words), `' '` to represent any **empty** cells, and `'#'` to represent any **blocked** cells.

A word can be placed**horizontally** (left to right **or** right to left) or **vertically** (top to bottom **or** bottom to top) in the board if:

  * It does not occupy a cell containing the character `'#'`.
  * The cell each letter is placed in must either be `' '` (empty) or **match** the letter already on the `board`.
  * There must not be any empty cells `' '` or other lowercase letters **directly left or right****** of the word if the word was placed **horizontally**.
  * There must not be any empty cells `' '` or other lowercase letters **directly above or below** the word if the word was placed **vertically**.



Given a string `word`, return `true` _if_`word` _can be placed in_`board` _, or_`false` _**otherwise**_.

**Example 1:**

![](../java/images/lc_2018_check_if_word_can_be_placed_in_crossword_img1.png)
    
    
    **Input:** board = [["#", " ", "#"], [" ", " ", "#"], ["#", "c", " "]], word = "abc"
    **Output:** true
    **Explanation:** The word "abc" can be placed as shown above (top to bottom).
    

**Example 2:**

![](../java/images/lc_2018_check_if_word_can_be_placed_in_crossword_img2.png)
    
    
    **Input:** board = [[" ", "#", "a"], [" ", "#", "c"], [" ", "#", "a"]], word = "ac"
    **Output:** false
    **Explanation:** It is impossible to place the word because there will always be a space/letter above or below it.

**Example 3:**

![](../java/images/lc_2018_check_if_word_can_be_placed_in_crossword_img3.png)
    
    
    **Input:** board = [["#", " ", "#"], [" ", " ", "#"], ["#", " ", "c"]], word = "ca"
    **Output:** true
    **Explanation:** The word "ca" can be placed as shown above (right to left). 
    

**Constraints:**

  * `m == board.length`
  * `n == board[i].length`
  * `1 <= m * n <= 2 * 10^5`
  * `board[i][j]` will be `' '`, `'#'`, or a lowercase English letter.
  * `1 <= word.length <= max(m, n)`
  * `word` will contain only lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2018_CheckIfWordCanBePlacedInCrossword_Approach1_test.py`](../../../../../../test/python/matrix/lc_2018_check_if_word_can_be_placed_in_crossword/Solution2018_CheckIfWordCanBePlacedInCrossword_Approach1_test.py) · [`Solution2018_CheckIfWordCanBePlacedInCrossword_Approach2_test.py`](../../../../../../test/python/matrix/lc_2018_check_if_word_can_be_placed_in_crossword/Solution2018_CheckIfWordCanBePlacedInCrossword_Approach2_test.py)

### 🐍 Python 1: Python 3   ||   7 lines, with a brief explanation   ||   T/S: 89%  / 21% — [`Solution2018_CheckIfWordCanBePlacedInCrossword_Approach1.py`](./Solution2018_CheckIfWordCanBePlacedInCrossword_Approach1.py)

#### 📝 Explanation

Here's the intuition:

The problem reduces to finding all vertical or horizontal lines of consecutive cells with elements that consist of letters or spaces only and that are the same length as`word`. We can further reduce the problem by only considering whether the rows, left-to-right, allow the word to be placed. We achieve this reduction by considering both`word`and its reverse, and by considering the rows of both`board`and its tranpose`zip(*board)`

[https://leetcode.com/problems/check-if-word-can-be-placed-in-crossword/submissions/1285339517/](https://leetcode.com/problems/check-if-word-can-be-placed-in-crossword/submissions/1285339517/)

I could be wrong, but I think that time complexity is *O*(*N* ^2) and space complexity is *O*(*N*), in which *N* ~  `m*n`.

_Explanation source: [original post](https://leetcode.com/problems/check-if-word-can-be-placed-in-crossword/solutions/3455152/)_

```python
class Solution2018_CheckIfWordCanBePlacedInCrossword_Approach1:
    def placeWordInCrossword(self, board: List[List[str]], word: str) -> bool:

        n, words = len(word), [word,word[::-1]]

        for brd  in (board, zip(*board)):

            brd = chain(*[''.join(row).split('#') for row in brd])

            for s, w in product(brd,words):
                if len(s) == n and all(s[i] in [' ', w[i]] for i in range(n)):
                    return True

        return  False
```

### 🐍 Python 2: Python3 | Strings | Row / Column Matching | O(n*m) — [`Solution2018_CheckIfWordCanBePlacedInCrossword_Approach2.py`](./Solution2018_CheckIfWordCanBePlacedInCrossword_Approach2.py)

#### 📝 Explanation

**Approach**

1. Consider every row and every column, independently and check if word can be fit in this row / column.
2. Our word can be placed only in the cells of empty value or character value. Find the left and right index of this segment and note down the character indexes.
3. Now check if the length of this segment is equal to the word length and if this word can be placed from left to right or viceversa

**Complexity**

- Time complexity:
O(n*m)

- Space complexity:
O(max(n, m))

_Explanation source: [original post](https://leetcode.com/problems/check-if-word-can-be-placed-in-crossword/solutions/6874545/)_

```python
class Solution2018_CheckIfWordCanBePlacedInCrossword_Approach2:
    def placeWordInCrossword(self, board: List[List[str]], word: str) -> bool:

        n = len(board)
        m = len(board[0])

        def can_word_fit(arr, word, left_idx, right_idx, cur):

            if len(cur) == 0:
                return True

            # Fit the word left to right
            can_fit = True

            for idx in cur:
                if arr[idx] != word[idx-left_idx]:
                    can_fit = False
                    break

            if can_fit:
                return True

            # Fit right to left

            for idx in cur:
                if arr[idx] != word[right_idx - idx]:
                    return False

            return True

        def check_word_fits(arr, word):
            # Function used to check if word can be fit in particular row / column
            sz = len(arr)
            i = sz-1
            cur = []

            while i >= 0:

                # last index where word could end / start
                right_idx = i
                while i>=0 and (arr[i] == ' ' or arr[i].isalpha()):
                    if arr[i].isalpha():
                        cur.append(i)
                    i-=1

                # start index where word could start / end
                left_idx = i+1

                if (left_idx <= right_idx and (right_idx - left_idx + 1) == len(word) 
                and can_word_fit(arr, word, left_idx, right_idx, cur)):
                    return True

                cur.clear()
                i-=1

            return False

        for i in range(n):
            if check_word_fits(board[i], word):
                return True

        for j in range(m):
            if check_word_fits([board[i][j] for i in range(n)], word):
                return True

        return False
```
