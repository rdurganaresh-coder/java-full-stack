[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #168 — Excel Sheet Column Title (Python)

## 📖 Problem Statement

Given an integer `columnNumber`, return _its corresponding column title as it appears in an Excel sheet_.

For example:
    
    
    A -> 1
    B -> 2
    C -> 3
    ...
    Z -> 26
    AA -> 27
    AB -> 28 
    ...
    

**Example 1:**
    
    
    **Input:** columnNumber = 1
    **Output:** "A"
    

**Example 2:**
    
    
    **Input:** columnNumber = 28
    **Output:** "AB"
    

**Example 3:**
    
    
    **Input:** columnNumber = 701
    **Output:** "ZY"
    

**Constraints:**

  * `1 <= columnNumber <= 2^31 - 1`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0168_ExcelSheetColumnTitle_Approach1_test.py`](../../../../../../test/python/math_bits/lc_0168_excel_sheet_column_title/Solution0168_ExcelSheetColumnTitle_Approach1_test.py) · [`Solution0168_ExcelSheetColumnTitle_Approach2_test.py`](../../../../../../test/python/math_bits/lc_0168_excel_sheet_column_title/Solution0168_ExcelSheetColumnTitle_Approach2_test.py) · [`Solution0168_ExcelSheetColumnTitle_Approach3_test.py`](../../../../../../test/python/math_bits/lc_0168_excel_sheet_column_title/Solution0168_ExcelSheetColumnTitle_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0168_ExcelSheetColumnTitle_Approach1.py`](./Solution0168_ExcelSheetColumnTitle_Approach1.py)

```python
class Solution0168_ExcelSheetColumnTitle_Approach1:
    def convertToTitle(self, columnNumber: int) -> str:
        ans = ""
        while columnNumber > 0:
            columnNumber -= 1
            # Get the last character and append it at the end of string.
            ans += chr(columnNumber % 26 + ord("A"))
            columnNumber //= 26

        # Reverse it, as we appended characters in reverse order.
        return ans[::-1]
```

### 🐍 Python 2: Video Solution — [`Solution0168_ExcelSheetColumnTitle_Approach2.py`](./Solution0168_ExcelSheetColumnTitle_Approach2.py)

#### 📝 Explanation

**Intuition**

Convert to base 26 system.

**Solution Video**

---

**Approach**

This is based on Python. Other might be different a bit.

**Initialization:**
- Initialize an empty string `res` to store the resulting column title.

**Conversion Loop:**
- Enter a loop while `columnNumber` is greater than 0.
    - Decrement `columnNumber` by 1 to account for 1-based indexing in column titles.
    - Calculate the remainder of `columnNumber` divided by 26. This remainder will represent the position of the current letter in the alphabet (0 to 25).
    - Convert the calculated remainder to its corresponding uppercase letter using `chr((columnNumber % 26) + ord("A"))`.
    - Add the calculated letter to the beginning of the `res` string.
    - Update `columnNumber` by performing integer division (floor division) by 26. This shifts to the next position in the column title.

**Return:**
- Return the final `res` string, which represents the column title in Excel sheet notation.

This algorithm processes a given column number and converts it into its corresponding column title using a base-26 numbering system.

**Complexity**

- Time complexity:O(log26 n)
n is a given column number.

- Space complexity: O(log26 n)

---

Thank you for reading my post.

_Explanation source: [original post](https://leetcode.com/problems/excel-sheet-column-title/solutions/6756602/)_

```python
class Solution0168_ExcelSheetColumnTitle_Approach2:
    def convertToTitle(self, columnNumber: int) -> str:
        res = ""

        while columnNumber > 0:
            columnNumber -= 1
            res = chr((columnNumber % 26) + ord("A")) + res
            columnNumber //= 26

        return res
```

### 🐍 Python 3: NeetCode Python — [`Solution0168_ExcelSheetColumnTitle_Approach3.py`](./Solution0168_ExcelSheetColumnTitle_Approach3.py)

```python
class Solution0168_ExcelSheetColumnTitle_Approach3:
    def convertToTitle(self, columnNumber: int) -> str:
        # Time: O(logn) - Log base 26 of n
        res = ""
        while columnNumber > 0:
            remainder = (columnNumber - 1) % 26
            res += chr(ord('A') + remainder)
            columnNumber = (columnNumber - 1) // 26

        return res[::-1] # reverse output
```
