[← Back to Strings](../../README.md)

# 🧩 #2301 — Match Substring After Replacement (Python)

## 📖 Problem Statement

You are given two strings `s` and `sub`. You are also given a 2D character array `mappings` where `mappings[i] = [old_i, new_i]` indicates that you may perform the following operation **any** number of times:

  * **Replace** a character `old_i` of `sub` with `new_i`.



Each character in `sub` **cannot** be replaced more than once.

Return `true` _if it is possible to make_`sub` _a substring of_`s` _by replacing zero or more characters according to_`mappings`. Otherwise, return `false`.

A **substring** is a contiguous non-empty sequence of characters within a string.

**Example 1:**
    
    
    **Input:** s = "fool3e7bar", sub = "leet", mappings = [["e","3"],["t","7"],["t","8"]]
    **Output:** true
    **Explanation:** Replace the first 'e' in sub with '3' and 't' in sub with '7'.
    Now sub = "l3e7" is a substring of s, so we return true.

**Example 2:**
    
    
    **Input:** s = "fooleetbar", sub = "f00l", mappings = [["o","0"]]
    **Output:** false
    **Explanation:** The string "f00l" is not a substring of s and no replacements can be made.
    Note that we cannot replace '0' with 'o'.
    

**Example 3:**
    
    
    **Input:** s = "Fool33tbaR", sub = "leetd", mappings = [["e","3"],["t","7"],["t","8"],["d","b"],["p","b"]]
    **Output:** true
    **Explanation:** Replace the first and second 'e' in sub with '3' and 'd' in sub with 'b'.
    Now sub = "l33tb" is a substring of s, so we return true.
    
    

**Constraints:**

  * `1 <= sub.length <= s.length <= 5000`
  * `0 <= mappings.length <= 1000`
  * `mappings[i].length == 2`
  * `old_i != new_i`
  * `s` and `sub` consist of uppercase and lowercase English letters and digits.
  * `old_i` and `new_i` are either uppercase or lowercase English letters or digits.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2301_MatchSubstringAfterReplacement_Approach1_test.py`](../../../../../../test/python/strings/lc_2301_match_substring_after_replacement/Solution2301_MatchSubstringAfterReplacement_Approach1_test.py) · [`Solution2301_MatchSubstringAfterReplacement_Approach2_test.py`](../../../../../../test/python/strings/lc_2301_match_substring_after_replacement/Solution2301_MatchSubstringAfterReplacement_Approach2_test.py) · [`Solution2301_MatchSubstringAfterReplacement_Approach3_test.py`](../../../../../../test/python/strings/lc_2301_match_substring_after_replacement/Solution2301_MatchSubstringAfterReplacement_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2301_MatchSubstringAfterReplacement_Approach1.py`](./Solution2301_MatchSubstringAfterReplacement_Approach1.py)

```python
class Solution2301_MatchSubstringAfterReplacement_Approach1:
    def matchReplacement(
        self, s: str, sub: str, mappings: List[List[str]]
    ) -> bool:
        n = len(s)
        m = len(sub)
        mapping = defaultdict(set)
        for p in mappings:
            mapping[p[0]].add(p[1])
        for i in range(n - m + 1):
            for j in range(m):
                if s[i + j] != sub[j] and s[i + j] not in mapping[sub[j]]:
                    break
                if j == m - 1:
                    return True
        return False
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2301_MatchSubstringAfterReplacement_Approach2.py`](./Solution2301_MatchSubstringAfterReplacement_Approach2.py)

```python
class Solution2301_MatchSubstringAfterReplacement_Approach2:
    def matchReplacement(self, s: str, sub: str, mappings: List[List[str]]) -> bool:
        def idx(c):
            if '0' <= c <= '9':
                return ord(c) - ord('0')
            if 'A' <= c <= 'Z':
                return ord(c) - ord('A') + 10
            return ord(c) - ord('a') + 36

        n, m = len(s), len(sub)
        allowed = [1 << i for i in range(62)]

        for a, b in mappings:
            allowed[idx(a)] |= 1 << idx(b)

        for i in range(n - m + 1):
            for j in range(m):
                if not (allowed[idx(sub[j])] & (1 << idx(s[i + j]))):
                    break
                if j == m - 1:
                    return True

        return False
```

### 🐍 Python 3: 🔑 One-Time Replacement: Slide to Match — [`Solution2301_MatchSubstringAfterReplacement_Approach3.py`](./Solution2301_MatchSubstringAfterReplacement_Approach3.py)

#### 📝 Explanation

**Replacement Map Insight**

Precompute `can_map[a][b]` for mapped and self pairs.

$$can_{sub[j]}[s[i+j]] = true$$

with $i$ start, $j$ offset.

> One mapped char shows the invariant: if the lookup is true, \`j\` advances.

> **Build Matrix, Scan Windows**
>
> Set `can_map[c][c]`, add mappings. For each `i`, count `j` while the pair is allowed; stop at mismatch.

**Every Position Edge** — Every matched position has a valid self or mapping edge.

**Trace `a3c`**

**Input:** `s="a3c", sub="aac", mappings=[["a","3"]]`

$i=0,j=0$: `a` self; $j=1$: `a`→`3`; $j=2$: `c` self; $j=3$.

**Output:** `true`

*Follow \`j\` while each pair is allowed; final \`j=3\` returns true.*

> **Cost at a glance:** time $O(n*m + k)$, space $O(1)$.

n=|s|, m=|sub|, k=mappings; matrix O(k), scans O(n*m). Fixed 128×128 matrix; no stack.

**Implementation**

**One Lookup**

Fixed-size map gives $O(1)$ lookup per window char.

_Explanation source: [original post](https://leetcode.com/problems/match-substring-after-replacement/solutions/8639605/)_

```python
class Solution2301_MatchSubstringAfterReplacement_Approach3:
    def matchReplacement(self, s: str, sub: str, mappings: list[list[str]]) -> bool:
        can_map = [[False] * 128 for _ in range(128)]
        for c in range(128):
            can_map[c][c] = True
        for old, new in mappings:
            can_map[ord(old)][ord(new)] = True

        n, m = len(s), len(sub)
        for i in range(n - m + 1):
            j = 0
            while j < m and can_map[ord(sub[j])][ord(s[i + j])]:
                j += 1
            if j == m:
                return True
        return False
```
