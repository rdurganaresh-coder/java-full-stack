[← Back to Strings](../../README.md)

# 🧩 #944 — Delete Columns to Make Sorted (Python)

## 📖 Problem Statement

You are given an array of `n` strings `strs`, all of the same length.

The strings can be arranged such that there is one on each line, making a grid.

  * For example, `strs = ["abc", "bce", "cae"]` can be arranged as follows:


    
    
    abc
    bce
    cae
    

You want to **delete** the columns that are **not sorted lexicographically**. In the above example (**0-indexed**), columns 0 (`'a'`, `'b'`, `'c'`) and 2 (`'c'`, `'e'`, `'e'`) are sorted, while column 1 (`'b'`, `'c'`, `'a'`) is not, so you would delete column 1.

Return _the number of columns that you will delete_.

**Example 1:**
    
    
    **Input:** strs = ["cba","daf","ghi"]
    **Output:** 1
    **Explanation:** The grid looks as follows:
      cba
      daf
      ghi
    Columns 0 and 2 are sorted, but column 1 is not, so you only need to delete 1 column.
    

**Example 2:**
    
    
    **Input:** strs = ["a","b"]
    **Output:** 0
    **Explanation:** The grid looks as follows:
      a
      b
    Column 0 is the only column and is sorted, so you will not delete any columns.
    

**Example 3:**
    
    
    **Input:** strs = ["zyx","wvu","tsr"]
    **Output:** 3
    **Explanation:** The grid looks as follows:
      zyx
      wvu
      tsr
    All 3 columns are not sorted, so you will delete all 3.
    

**Constraints:**

  * `n == strs.length`
  * `1 <= n <= 100`
  * `1 <= strs[i].length <= 1000`
  * `strs[i]` consists of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0944_DeleteColumnsToMakeSorted_Approach1_test.py`](../../../../../../test/python/strings/lc_0944_delete_columns_to_make_sorted/Solution0944_DeleteColumnsToMakeSorted_Approach1_test.py) · [`Solution0944_DeleteColumnsToMakeSorted_Approach2_test.py`](../../../../../../test/python/strings/lc_0944_delete_columns_to_make_sorted/Solution0944_DeleteColumnsToMakeSorted_Approach2_test.py)

### 🐍 Python 1: Columnwise transversal|beats 100% — [`Solution0944_DeleteColumnsToMakeSorted_Approach1.py`](./Solution0944_DeleteColumnsToMakeSorted_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Columnwise transversal.
If the column[j] is not sorted, then there exists some i such that `str[i][j]>str[i+1][j]`

**Approach**

<!-- Describe your approach to solving the problem. -->
1. let `n=|strs|`, `m=|strs[0]|`, `cnt=0`
2. Proceed the double loop as follows:

3. return `cnt`
4. C code.
5. The Python code is written in 1-line which uses the trick `zip(*str)` to transpose the matrix in solving [867. Transpose Matrix](https://leetcode.com/problems/transpose-matrix/solutions/4383965/easy-transpose-c-c-python-zip-1-line/)
[Please turn on the English subtitles if necessary]
6. `sum` & `sorted` are used, the time complexity increases, but the elasped time is much shorter than double loop solution. (P.S. this solution is same with an old version of 1-line solution 2 years ago, supposed a variant from 1 solution of @Lee)
7. Add 2nd Py3 1-liner which is slow but with less TC $O(nm)$.
8. Thanks to @Sergei for his comments, a rowwise solution is implemented in C++.

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(nm)$
Py3: $O(mn\log n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(1)$
Py3: $O(n)$
**Code|C,C++ 0ms**

**Py3 1-liner|23ms beats 98.99%**

**2nd Py3|64ms**

**C++ rowwise transversal|0ms**

_Explanation source: [original post](https://leetcode.com/problems/delete-columns-to-make-sorted/solutions/7424981/)_

```python
class Solution0944_DeleteColumnsToMakeSorted_Approach1:
    def minDeletionSize(self, strs: List[str]) -> int:
        return sum(list(col)!=sorted(col) for col in zip(*strs))
```

### 🐍 Python 2: 🌟 0ms | Beats 100.00% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution0944_DeleteColumnsToMakeSorted_Approach2.py`](./Solution0944_DeleteColumnsToMakeSorted_Approach2.py)

#### 📝 Explanation

**🌟 Daily LeetCode Solutions + Explanation : [Join Now](https://t.me/code_with_aarzoo)**

---

---

**Approach**

1. All strings have the same length.
   So the number of columns is `len(strs[0])`.

2. I loop through each column from left to right.

3. For every column, I compare characters row by row:

   * If `strs[row][col] > strs[row + 1][col]`
   * Then this column is **not sorted**.

4. As soon as I find one violation in a column:

   * I increase the delete count.
   * I stop checking that column and move to the next one.

5. Finally, I return the total delete count.

---

_Explanation source: [original post](https://leetcode.com/problems/delete-columns-to-make-sorted/solutions/7425293/)_

```python
class Solution0944_DeleteColumnsToMakeSorted_Approach2:
    def minDeletionSize(self, strs):
        rows = len(strs)
        cols = len(strs[0])
        deletions = 0

        for c in range(cols):
            for r in range(rows - 1):
                if strs[r][c] > strs[r + 1][c]:
                    deletions += 1
                    break

        return deletions
```
