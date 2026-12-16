[← Back to Dynamic Programming](../../README.md)

# 🧩 #1397 — Find All Good Strings (Python)

## 📖 Problem Statement

Given the strings `s1` and `s2` of size `n` and the string `evil`, return _the number of**good** strings_.

A **good** string has size `n`, it is alphabetically greater than or equal to `s1`, it is alphabetically smaller than or equal to `s2`, and it does not contain the string `evil` as a substring. Since the answer can be a huge number, return this **modulo** `10^9 + 7`.

**Example 1:**
    
    
    **Input:** n = 2, s1 = "aa", s2 = "da", evil = "b"
    **Output:** 51 
    **Explanation:** There are 25 good strings starting with 'a': "aa","ac","ad",...,"az". Then there are 25 good strings starting with 'c': "ca","cc","cd",...,"cz" and finally there is one good string starting with 'd': "da". 
    

**Example 2:**
    
    
    **Input:** n = 8, s1 = "leetcode", s2 = "leetgoes", evil = "leet"
    **Output:** 0 
    **Explanation:** All strings greater than or equal to s1 and smaller than or equal to s2 start with the prefix "leet", therefore, there is not any good string.
    

**Example 3:**
    
    
    **Input:** n = 2, s1 = "gx", s2 = "gz", evil = "x"
    **Output:** 2
    

**Constraints:**

  * `s1.length == n`
  * `s2.length == n`
  * `s1 <= s2`
  * `1 <= n <= 500`
  * `1 <= evil.length <= 50`
  * All strings consist of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1397_FindAllGoodStrings_Approach1_test.py`](../../../../../../test/python/dp/lc_1397_find_all_good_strings/Solution1397_FindAllGoodStrings_Approach1_test.py) · [`Solution1397_FindAllGoodStrings_Approach2_test.py`](../../../../../../test/python/dp/lc_1397_find_all_good_strings/Solution1397_FindAllGoodStrings_Approach2_test.py) · [`Solution1397_FindAllGoodStrings_Approach3_test.py`](../../../../../../test/python/dp/lc_1397_find_all_good_strings/Solution1397_FindAllGoodStrings_Approach3_test.py)

### 🐍 Python 1: python3 — [`Solution1397_FindAllGoodStrings_Approach1.py`](./Solution1397_FindAllGoodStrings_Approach1.py)

```python
class Solution1397_FindAllGoodStrings_Approach1:
    def findGoodStrings(self, n: int, s1: str, s2: str, evil: str) -> int:
        mod = 10 ** 9 + 7
        def convert_str_to_num(s: str) -> int:
            return ord(s) - ord("a")

        num1, num2, evil_num = list(map(convert_str_to_num, s1)), tuple(map(convert_str_to_num, s2)), tuple(map(convert_str_to_num, evil))
        def prefix_function(tup: tuple) -> List[int]:
            l = len(tup)
            lps = [0 for _ in range(l)]
            for i in range(1, l):
                j = lps[i - 1]
                while j > 0 and tup[i] != tup[j]: j = lps[j - 1]
                if tup[i] == tup[j]: j += 1
                lps[i] = j
            return lps

        kmp = prefix_function(evil_num)

        @cache
        def dp(pos: int, tight: True, match_number: int, num: tuple) -> int:
            if match_number == len(evil_num): return 0
            if pos == n: return 1
            res = 0
            bound = num[pos] if tight else 26
            for i in range(bound + 1):
                if i == 26: continue
                new_tight = i == bound
                j = match_number
                while j > 0 and evil_num[j] != i:
                    j = kmp[j - 1]
                if evil_num[j] == i: j += 1
                res = (res + dp(pos + 1, new_tight, j, num))
            return res % mod

        i = n - 1
        while i >= 0 and num1[i] == 0:
            num1[i] = 25
            i -= 1
        if i >= 0: num1[i] -= 1
        else: return dp(0, True, 0, num2) % mod

        return (dp(0, True, 0, num2) - dp(0, True, 0, tuple(num1))) % mod
```

### 🐍 Python 2: Find All Good Strings — Digit DP & KMP-Based Pattern Avoidance Optimization. — [`Solution1397_FindAllGoodStrings_Approach2.py`](./Solution1397_FindAllGoodStrings_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/find-all-good-strings/solutions/7952447/)_

```python
from functools import lru_cache

class Solution1397_FindAllGoodStrings_Approach2:
    def findGoodStrings(self, n: int, s1: str, s2: str, evil: str) -> int:
        MOD = 10**9 + 7
        m = len(evil)

        # Precompute KMP failure function for fast transitions
        lps = [0] * m
        for i in range(1, m):
            j = lps[i - 1]
            while j > 0 and evil[i] != evil[j]:
                j = lps[j - 1]
            if evil[i] == evil[j]:
                lps[i] = j + 1

        @lru_cache(None)
        def get_next_state(curr_match, char):
            """Determines the next 'evil' match length using KMP logic."""
            while curr_match > 0 and char != evil[curr_match]:
                curr_match = lps[curr_match - 1]
            if char == evil[curr_match]:
                curr_match += 1
            return curr_match

        @lru_cache(None)
        def dp(idx, e_idx, tight_lo, tight_hi):
            # If we matched the whole 'evil' string, this path is 'bad'
            if e_idx == m:
                return 0
            # If we reached the end, we've found 1 'good' string
            if idx == n:
                return 1

            res = 0
            # Determine the range of characters allowed by s1 and s2
            lower = s1[idx] if tight_lo else 'a'
            upper = s2[idx] if tight_hi else 'z'

            for char_code in range(ord(lower), ord(upper) + 1):
                c = chr(char_code)

                # Calculate next state parameters
                next_e_idx = get_next_state(e_idx, c)
                next_tight_lo = tight_lo and (c == lower)
                next_tight_hi = tight_hi and (c == upper)

                res = (res + dp(idx + 1, next_e_idx, next_tight_lo, next_tight_hi)) % MOD

            return res

        return dp(0, 0, True, True)
```

### 🐍 Python 3: NeetCode Python — [`Solution1397_FindAllGoodStrings_Approach3.py`](./Solution1397_FindAllGoodStrings_Approach3.py)

```python
class Solution1397_FindAllGoodStrings_Approach3:
    def findGoodStrings(self, n: int, s1: str, s2: str, evil: str) -> int:
        a = ord('a')
        z = ord('z')
        
        arr_e = list(map(ord, evil))
        len_e = len(evil)
        next = [0] * len_e

        for i in range(1, len_e):
            j = next[i - 1]
            while j > 0 and evil[i] != evil[j]:
                j = next[j - 1]
            if evil[i] == evil[j]:
                next[i] = j + 1

        def good(s):
            arr = list(map(ord, s))
            len_a = len(arr)
            memo = {}

            def f(i, skip, reach, e):
                key = (i, skip, reach, e)
                if key in memo:
                    return memo[key]

                if e == len_e:
                    return 0
                if i == len_a:
                    return 0 if skip else 1

                limit = arr[i] if reach else z
                ans = 0

                if skip:
                    ans += f(i + 1, True, False, 0)

                for c in range(a, limit + 1):
                    ee = e
                    while ee > 0 and arr_e[ee] != c:
                        ee = next[ee - 1] 

                    if arr_e[ee] == c:
                        ee += 1

                    ans += f(i + 1, False, reach and c == limit, ee)

                memo[key] = ans % int(1e9 + 7)
                return memo[key]

            return f(0, True, True, 0)

        return (good(s2) - good(s1) + int(evil not in s1)) % int(1e9 + 7)
```
