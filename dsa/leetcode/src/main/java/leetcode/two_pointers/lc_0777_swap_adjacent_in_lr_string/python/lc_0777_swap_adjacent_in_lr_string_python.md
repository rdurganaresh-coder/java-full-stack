[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #777 — Swap Adjacent in LR String (Python)

## 📖 Problem Statement

In a string composed of `'L'`, `'R'`, and `'X'` characters, like `"RXXLRXRXL"`, a move consists of either replacing one occurrence of `"XL"` with `"LX"`, or replacing one occurrence of `"RX"` with `"XR"`. Given the starting string `start` and the ending string `result`, return `True` if and only if there exists a sequence of moves to transform `start` to `result`.

**Example 1:**
    
    
    **Input:** start = "RXXLRXRXL", result = "XRLXXRRLX"
    **Output:** true
    **Explanation:** We can transform start to result following these steps:
    RXXLRXRXL ->
    XRXLRXRXL ->
    XRLXRXRXL ->
    XRLXXRRXL ->
    XRLXXRRLX
    

**Example 2:**
    
    
    **Input:** start = "X", result = "L"
    **Output:** false
    

**Constraints:**

  * `1 <= start.length <= 10^4`
  * `start.length == result.length`
  * Both `start` and `result` will only consist of characters in `'L'`, `'R'`, and `'X'`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0777_SwapAdjacentInLrString_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_0777_swap_adjacent_in_lr_string/Solution0777_SwapAdjacentInLrString_Approach1_test.py) · [`Solution0777_SwapAdjacentInLrString_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_0777_swap_adjacent_in_lr_string/Solution0777_SwapAdjacentInLrString_Approach2_test.py) · [`Solution0777_SwapAdjacentInLrString_Approach3_test.py`](../../../../../../test/python/two_pointers/lc_0777_swap_adjacent_in_lr_string/Solution0777_SwapAdjacentInLrString_Approach3_test.py)

### 🐍 Python 1: Simple and Easy Explained || aao chill kr k dekhe || java || C++|| python  — [`Solution0777_SwapAdjacentInLrString_Approach1.py`](./Solution0777_SwapAdjacentInLrString_Approach1.py)

#### 📝 Explanation

**🧠 Intuition(Thoda Chill Style mein):-**

<!-- Describe your first thoughts on how to solve this problem. -->

Soch lo tumhare paas 2 strings hain — start aur result.
Ye strings sirf 'L', 'R', aur 'X' se bani hoti hain:

- 'L' → lazy banda, sirf left ja sakta hai 😴

- 'R' → racer type banda, sirf right bhaagta hai 🏃‍♂️

- 'X' → khaali seat, bas chill kar rahi hai 😎

Ab tumhe check karna hai:
Kya hum start ko result mein convert kar sakte hain, bina rules todhe?

**✅ Approach:-**

<!-- Describe your approach to solving the problem. -->
1) Do pointer lo, i for start, aur j for result.

2) Jab tak dono strings finish nahi hote:

   - 'X' mil jaaye? Kya tension? Skip karo — vo toh side character hai 😅

    - Jab real characters milte hain (i.e. 'L' ya 'R'), tab:

       - Agar start[i] != result[j] → mismatch hai bhai! Return false ❌

       - Agar character 'L' hai aur j > i → Bhai ye left jaane wala banda right chala gaya? Rule break! ❌

       - Agar 'R' hai aur j < i → Racer peeche kaise aa gaya? Rule break again! ❌

3)  Agar koi ek pointer end pe pahuch gaya aur doosra nahi — mismatch hai → return false.

4) Agar sab kuch sahi chala, no rule break, no mismatch → return true ✅
Matlab transformation is valid!

**Complexity**

- Time complexity:O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/swap-adjacent-in-lr-string/solutions/6929618/)_

```python
class Solution0777_SwapAdjacentInLrString_Approach1:
    def canTransform(self, start: str, result: str) -> bool:
        n = len(start)
        i = j = 0

        while i < n or j < n:
            while i < n and start[i] == 'X':
                i += 1
            while j < n and result[j] == 'X':
                j += 1

            if (i == n) ^ (j == n):
                return False

            if i < n and j < n:

                if start[i] != result[j]:
                    return False

                if start[i] == 'L' and j > i:
                    return False

                if start[i] == 'R' and j < i:
                    return False

            i += 1
            j += 1

        return True
```

### 🐍 Python 2: ✅ One Line Solution — [`Solution0777_SwapAdjacentInLrString_Approach2.py`](./Solution0777_SwapAdjacentInLrString_Approach2.py)

#### 📝 Explanation

(Disclaimer: this is not an example to follow in a real project - it is written for fun and training mostly)

**Code #1**

Time complexity: $$O(n)$$. Space complexity: $$O(1)$$.

<!--
**Code #1.1**

Time complexity: $$O(n)$$. Space complexity: $$O(1)$$.

-->

**Code #2**

Time complexity: $$O(n)$$. Space complexity: $$O(n)$$.

---
See also similar solution: [2337. Move Pieces to Obtain a String](https://leetcode.com/problems/move-pieces-to-obtain-a-string/solutions/6115924/one-line-solution/)

---

(Disclaimer 2: code above is just a product of fantasy packed into one line, it is not claimed to be 'true' oneliners - please, remind about drawbacks only if you know how to make it better)

_Explanation source: [original post](https://leetcode.com/problems/swap-adjacent-in-lr-string/solutions/6421848/)_

```python
class Solution0777_SwapAdjacentInLrString_Approach2:
    def canChange(self, s: str, t: str) -> bool:
        return (f:=lambda q:(p for p in enumerate(q) if p[1]!='X')) and all(c==w and (i<=j,i>=j)[c=='L'] for (i,c),(j,w) in zip_longest(f(s),f(t),fillvalue=(0,'')))
```

### 🐍 Python 3: Python3 | Two Pointers | Simple and Easy | O(N) and O(1) — [`Solution0777_SwapAdjacentInLrString_Approach3.py`](./Solution0777_SwapAdjacentInLrString_Approach3.py)

#### 📝 Explanation

**Approach**

1. An R symbol can only move right whereas L symbol can move only left. If the index of the respective R in start is greater than index of the respective R in result, then R cannot be moved, Hence return False. Similarly for L. Also check if the subsequence of LR is same in both.

**Complexity**

- Time complexity:
O(N)

- Space complexity:
O(1)

_Explanation source: [original post](https://leetcode.com/problems/swap-adjacent-in-lr-string/solutions/7041161/)_

```python
class Solution0777_SwapAdjacentInLrString_Approach3:
    def canTransform(self, start: str, result: str) -> bool:

        i, j = 0, 0

        n = len(start)

        while i < n or j < n:

            while i < n and start[i] == 'X': i+=1
            while j < n and result[j] == 'X': j+=1

            if (i == n or j ==n ) and (i!=n or j!=n):
                return False

            if i == n and j == n:
                return True

            if start[i] != result[j]:
                return False

            if start[i] == 'R':
                if i > j:
                    return False

            if start[i] == 'L':
                if i < j:
                    return False

            i+=1
            j+=1


        return True
```
