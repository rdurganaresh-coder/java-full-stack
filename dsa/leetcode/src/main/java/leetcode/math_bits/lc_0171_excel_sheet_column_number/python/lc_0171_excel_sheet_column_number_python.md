[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #171 — Excel Sheet Column Number (Python)

## 📖 Problem Statement

Given a string `columnTitle` that represents the column title as appears in an Excel sheet, return _its corresponding column number_.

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
    
    
    **Input:** columnTitle = "A"
    **Output:** 1
    

**Example 2:**
    
    
    **Input:** columnTitle = "AB"
    **Output:** 28
    

**Example 3:**
    
    
    **Input:** columnTitle = "ZY"
    **Output:** 701
    

**Constraints:**

  * `1 <= columnTitle.length <= 7`
  * `columnTitle` consists only of uppercase English letters.
  * `columnTitle` is in the range `["A", "FXSHRXW"]`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0171_ExcelSheetColumnNumber_test.py`](../../../../../../test/python/math_bits/lc_0171_excel_sheet_column_number/Solution0171_ExcelSheetColumnNumber_test.py)

### 🐍 Python 1: Excel Base-26 Magic Explained (Very Easy) ⚡ — [`Solution0171_ExcelSheetColumnNumber.py`](./Solution0171_ExcelSheetColumnNumber.py)

#### 📝 Explanation

**Intuition**

This is a **positional number system** problem, exactly like decimal and binary. In decimal, `321` means `3*10^2 + 2*10^1 + 1*10^0`. In binary, `1010` means `1*2^3 + 0*2^2 + 1*2^1 + 0*2^0`. Excel columns follow the same idea but with base 26 and letters: `A=1, B=2, ..., Z=26`.

For example, `CBA` becomes `3, 2, 1`, so value is:
`3*26^2 + 2*26^1 + 1*26^0`.

The left-to-right update `ans = ans*26 + value` is just a compact way to build that positional value step by step.

**Approach**

1. Initialize `ans = 0`.
2. Traverse each character from left to right.
3. Convert character to number:
- `A -> 1`, `B -> 2`, ..., `Z -> 26`.
4. Update running answer:
- `ans = ans * 26 + currentValue`.
5. Return `ans`.

Why multiply first?
- Multiplying by 26 shifts previous digits one position left (exactly like multiplying by 10 in decimal parsing).
- Then we add current digit value at the new least-significant place.

Quick mini walkthrough for `AB`:
- Start `ans=0`
- `A(1)`: `ans = 0*26 + 1 = 1`
- `B(2)`: `ans = 1*26 + 2 = 28`
So `AB = 28`.

**Complexity**

- **Time complexity**: `O(n)` — we scan each character once.
- **Space complexity**: `O(1)` — only a few variables are used.

- Important detail: this is not a standard 0-based alphabet system (`A=0`), it is **1-based** (`A=1`).
- That is why `A` becomes `1` (not `0`) and `Z` becomes `26`.
- The exact same parsing pattern appears in many base-conversion style problems.

_Explanation source: [original post](https://leetcode.com/problems/excel-sheet-column-number/solutions/7698712/)_

```python
class Solution0171_ExcelSheetColumnNumber:
    def titleToNumber(self, columnTitle: str) -> int:
        ans = 0

        # Read left to right like normal positional numbers.
        for ch in columnTitle:
            # Shift existing value one base-26 place to the left,
            # then add current letter value (A=1 ... Z=26).
            ans = ans * 26 + (ord(ch) - ord('A') + 1)

        return ans
```
