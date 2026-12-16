[← Back to Strings](../../README.md)

# 🧩 #1625 — Lexicographically Smallest String After Applying Operations (Python)

## 📖 Problem Statement

You are given a string `s` of **even length** consisting of digits from `0` to `9`, and two integers `a` and `b`.

You can apply either of the following two operations any number of times and in any order on `s`:

  * Add `a` to all odd indices of `s` **(0-indexed)**. Digits post `9` are cycled back to `0`. For example, if `s = "3456"` and `a = 5`, `s` becomes `"3951"`.
  * Rotate `s` to the right by `b` positions. For example, if `s = "3456"` and `b = 1`, `s` becomes `"6345"`.



Return _the**lexicographically smallest** string you can obtain by applying the above operations any number of times on_ `s`.

A string `a` is lexicographically smaller than a string `b` (of the same length) if in the first position where `a` and `b` differ, string `a` has a letter that appears earlier in the alphabet than the corresponding letter in `b`. For example, `"0158"` is lexicographically smaller than `"0190"` because the first position they differ is at the third letter, and `'5'` comes before `'9'`.

**Example 1:**
    
    
    **Input:** s = "5525", a = 9, b = 2
    **Output:** "2050"
    **Explanation:** We can apply the following operations:
    Start:  "5525"
    Rotate: "2555"
    Add:    "2454"
    Add:    "2353"
    Rotate: "5323"
    Add:    "5222"
    Add:    "5121"
    Rotate: "2151"
    Add:    "2050"​​​​​
    There is no way to obtain a string that is lexicographically smaller than "2050".
    

**Example 2:**
    
    
    **Input:** s = "74", a = 5, b = 1
    **Output:** "24"
    **Explanation:** We can apply the following operations:
    Start:  "74"
    Rotate: "47"
    ​​​​​​​Add:    "42"
    ​​​​​​​Rotate: "24"​​​​​​​​​​​​
    There is no way to obtain a string that is lexicographically smaller than "24".
    

**Example 3:**
    
    
    **Input:** s = "0011", a = 4, b = 2
    **Output:** "0011"
    **Explanation:** There are no sequence of operations that will give us a lexicographically smaller string than "0011".
    

**Constraints:**

  * `2 <= s.length <= 100`
  * `s.length` is even.
  * `s` consists of digits from `0` to `9` only.
  * `1 <= a <= 9`
  * `1 <= b <= s.length - 1`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1625_LexicographicallySmallestStringAfterApplyingOperations_Approach1_test.py`](../../../../../../test/python/strings/lc_1625_lexicographically_smallest_string_after_applying_operations/Solution1625_LexicographicallySmallestStringAfterApplyingOperations_Approach1_test.py) · [`Solution1625_LexicographicallySmallestStringAfterApplyingOperations_Approach2_test.py`](../../../../../../test/python/strings/lc_1625_lexicographically_smallest_string_after_applying_operations/Solution1625_LexicographicallySmallestStringAfterApplyingOperations_Approach2_test.py) · [`Solution1625_LexicographicallySmallestStringAfterApplyingOperations_Approach3_test.py`](../../../../../../test/python/strings/lc_1625_lexicographically_smallest_string_after_applying_operations/Solution1625_LexicographicallySmallestStringAfterApplyingOperations_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1625_LexicographicallySmallestStringAfterApplyingOperations_Approach1.py`](./Solution1625_LexicographicallySmallestStringAfterApplyingOperations_Approach1.py)

```python
class Solution1625_LexicographicallySmallestStringAfterApplyingOperations_Approach1:
    def findLexSmallestString(self, s: str, a: int, b: int) -> str:
        n = len(s)
        vis = [False] * n
        res = s
        # double the length of s for convenience in extracting the rotated string t
        s = s + s
        i = 0
        while not vis[i]:
            vis[i] = True
            for j in range(10):
                k_limit = 0 if b % 2 == 0 else 9
                for k in range(k_limit + 1):
                    # before each accumulation, re-truncate t
                    t = list(s[i : i + n])
                    for p in range(1, n, 2):
                        t[p] = str((int(t[p]) + j * a) % 10)
                    for p in range(0, n, 2):
                        t[p] = str((int(t[p]) + k * a) % 10)
                    t_str = "".join(t)
                    if t_str < res:
                        res = t_str
            i = (i + b) % n
        return res
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1625_LexicographicallySmallestStringAfterApplyingOperations_Approach2.py`](./Solution1625_LexicographicallySmallestStringAfterApplyingOperations_Approach2.py)

```python
class Solution1625_LexicographicallySmallestStringAfterApplyingOperations_Approach2:
    def findLexSmallestString(self, s: str, a: int, b: int) -> str:
        n = len(s)
        res = s
        s = s + s
        g = math.gcd(b, n)
        for i in range(0, n, g):
            for j in range(10):
                k_limit = 0 if b % 2 == 0 else 9
                for k in range(k_limit + 1):
                    t = list(s[i : i + n])
                    for p in range(1, n, 2):
                        t[p] = str((int(t[p]) + j * a) % 10)
                    for p in range(0, n, 2):
                        t[p] = str((int(t[p]) + k * a) % 10)
                    t_str = "".join(t)
                    if t_str < res:
                        res = t_str
        return res
```

### 🐍 Python 3: Official Editorial #3 — [`Solution1625_LexicographicallySmallestStringAfterApplyingOperations_Approach3.py`](./Solution1625_LexicographicallySmallestStringAfterApplyingOperations_Approach3.py)

```python
class Solution1625_LexicographicallySmallestStringAfterApplyingOperations_Approach3:
    def findLexSmallestString(self, s: str, a: int, b: int) -> str:
        n = len(s)
        res = s
        s = s + s
        g = math.gcd(b, n)

        def add(t, start):
            original = int(t[start])
            min_val, times = 10, 0
            for i in range(10):
                added = (original + i * a) % 10
                if added < min_val:
                    min_val = added
                    times = i
            t_list = list(t)
            for i in range(start, n, 2):
                t_list[i] = str((int(t_list[i]) + times * a) % 10)
            return "".join(t_list)

        for i in range(0, n, g):
            t = s[i : i + n]
            t = add(t, 1)
            if b % 2:
                t = add(t, 0)
            if t < res:
                res = t
        return res
```
