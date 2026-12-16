[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #779 — K-th Symbol in Grammar (Python)

## 📖 Problem Statement

We build a table of `n` rows (**1-indexed**). We start by writing `0` in the `1^st` row. Now in every subsequent row, we look at the previous row and replace each occurrence of `0` with `01`, and each occurrence of `1` with `10`.

  * For example, for `n = 3`, the `1^st` row is `0`, the `2^nd` row is `01`, and the `3^rd` row is `0110`.



Given two integer `n` and `k`, return the `k^th` (**1-indexed**) symbol in the `n^th` row of a table of `n` rows.

**Example 1:**
    
    
    **Input:** n = 1, k = 1
    **Output:** 0
    **Explanation:** row 1: _0_
    

**Example 2:**
    
    
    **Input:** n = 2, k = 1
    **Output:** 0
    **Explanation:** 
    row 1: 0
    row 2: _0_ 1
    

**Example 3:**
    
    
    **Input:** n = 2, k = 2
    **Output:** 1
    **Explanation:** 
    row 1: 0
    row 2: 0 _1_
    

**Constraints:**

  * `1 <= n <= 30`
  * `1 <= k <= 2^n - 1`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0779_KThSymbolInGrammar_Approach1_test.py`](../../../../../../test/python/math_bits/lc_0779_k_th_symbol_in_grammar/Solution0779_KThSymbolInGrammar_Approach1_test.py) · [`Solution0779_KThSymbolInGrammar_Approach2_test.py`](../../../../../../test/python/math_bits/lc_0779_k_th_symbol_in_grammar/Solution0779_KThSymbolInGrammar_Approach2_test.py) · [`Solution0779_KThSymbolInGrammar_Approach3_test.py`](../../../../../../test/python/math_bits/lc_0779_k_th_symbol_in_grammar/Solution0779_KThSymbolInGrammar_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0779_KThSymbolInGrammar_Approach1.py`](./Solution0779_KThSymbolInGrammar_Approach1.py)

```python
class Solution0779_KThSymbolInGrammar_Approach1:
    def depthFirstSearch(self, n: int, k: int, rootVal: int) -> int:
        if n == 1:
            return rootVal

        totalNodes = 2 ** (n - 1)

        # Target node will be present in the right half sub-tree of the current root node.
        if k > (totalNodes / 2):
            nextRootVal = 1 if rootVal == 0 else 0
            return self.depthFirstSearch(n - 1, k - (totalNodes / 2), nextRootVal)
        # Otherwise, the target node is in the left sub-tree of the current root node.
        else:
            nextRootVal = 0 if rootVal == 0 else 1
            return self.depthFirstSearch(n - 1, k, nextRootVal)

    def kthGrammar(self, n: int, k: int) -> int:
        return self.depthFirstSearch(n, k, 0)
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0779_KThSymbolInGrammar_Approach2.py`](./Solution0779_KThSymbolInGrammar_Approach2.py)

```python
class Solution0779_KThSymbolInGrammar_Approach2:
    def recursion(self, n: int, k: int) -> int:
        # First row will only have one symbol '0'.
        if n == 1:
            return 0

        total_elements = 2 ** (n - 1)
        half_elements = total_elements // 2

        # If the target is present in the right half, we switch to the respective left half symbol.
        if k > half_elements:
            return 1 - self.recursion(n, k - half_elements)

        # Otherwise, we switch to the previous row.
        return self.recursion(n - 1, k)

    def kthGrammar(self, n: int, k: int) -> int:
        return self.recursion(n, k)
```

### 🐍 Python 3: Official Editorial #3 — [`Solution0779_KThSymbolInGrammar_Approach3.py`](./Solution0779_KThSymbolInGrammar_Approach3.py)

```python
class Solution0779_KThSymbolInGrammar_Approach3:
    def kthGrammar(self, n: int, k: int) -> int:
        if n == 1:
            return 0

        # We assume the symbol at the target position is '1'.
        symbol = 1

        for curr_row in range(n, 1, -1):
            total_elements = 2 ** (curr_row - 1)
            half_elements = total_elements // 2

            # If 'k' lies in the right half symbol, then we flip over to the respective left half symbol.
            if k > half_elements:
                # Flip the symbol.
                symbol = 1 - symbol
                # Change the position after flipping.
                k -= half_elements

        # We reached the 1st row; if the symbol is not '0', we started with the wrong symbol.
        if symbol != 0:
            # Thus, the start symbol was '0', not '1'.
            return 0

        # The start symbol was indeed what we started with, a '1'.
        return 1
```
