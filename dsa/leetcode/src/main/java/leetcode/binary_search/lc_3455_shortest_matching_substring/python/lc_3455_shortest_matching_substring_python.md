[← Back to Binary Search](../../README.md)

# 🧩 #3455 — Shortest Matching Substring (Python)

## 📖 Problem Statement

You are given a string `s` and a pattern string `p`, where `p` contains **exactly two** `'*'` characters.

The `'*'` in `p` matches any sequence of zero or more characters.

Return the length of the **shortest** substring in `s` that matches `p`. If there is no such substring, return -1.

**Note:** The empty substring is considered valid. 

**Example 1:**

**Input:** s = "abaacbaecebce", p = "ba*c*ce"

**Output:** 8

**Explanation:**

The shortest matching substring of `p` in `s` is `"_**ba**_ e _**c**_ eb _**ce**_ "`.

**Example 2:**

**Input:** s = "baccbaadbc", p = "cc*baa*adb"

**Output:** -1

**Explanation:**

There is no matching substring in `s`.

**Example 3:**

**Input:** s = "a", p = "**"

**Output:** 0

**Explanation:**

The empty substring is the shortest matching substring.

**Example 4:**

**Input:** s = "madlogic", p = "*adlogi*"

**Output:** 6

**Explanation:**

The shortest matching substring of `p` in `s` is `"**_adlogi_** "`.

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `2 <= p.length <= 10^5`
  * `s` contains only lowercase English letters.
  * `p` contains only lowercase English letters and exactly two `'*'`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3455_ShortestMatchingSubstring_Approach1_test.py`](../../../../../../test/python/binary_search/lc_3455_shortest_matching_substring/Solution3455_ShortestMatchingSubstring_Approach1_test.py) · [`Solution3455_ShortestMatchingSubstring_Approach2_test.py`](../../../../../../test/python/binary_search/lc_3455_shortest_matching_substring/Solution3455_ShortestMatchingSubstring_Approach2_test.py) · [`Solution3455_ShortestMatchingSubstring_Approach3_test.py`](../../../../../../test/python/binary_search/lc_3455_shortest_matching_substring/Solution3455_ShortestMatchingSubstring_Approach3_test.py)

### 🐍 Python 1: KMP with no Binary Search — [`Solution3455_ShortestMatchingSubstring_Approach1.py`](./Solution3455_ShortestMatchingSubstring_Approach1.py)

#### 📝 Explanation

Edit: After some thinking, I realized binary search can be removed and the solution can be done using 3 pointers. I have kept the original solution at the bottom and the better and simpler solution at the top.

**Intuition**

Split `p` by `*` into `a, b and c` strings.
Find `lps` of `a, b and c` in `s` using KMP or Z-algo.
For a index `i` in `lps_a`, find index `j` in `lps_b` such that gap between `i` and `j` is atleast `nb`. Similarly find index `k` in `lps_c` such that gap between `j` and `k` is `nc`.

**Better and Simpler Code without Binary Search**

**Original Code with Binary Search**

_Explanation source: [original post](https://leetcode.com/problems/shortest-matching-substring/solutions/6426082/)_

```python
class Solution3455_ShortestMatchingSubstring_Approach1:
    def shortestMatchingSubstring(self, s: str, p: str) -> int:
        # KMP
        # Time Complexity: O(n + m)
        # Space Complexity: O(n + m)
        def lps(s):
            n = len(s)
            lps = [0] * n
            j = 0
            for i in range(1, n):
                while j and s[i] != s[j]:
                    j = lps[j-1]
                if s[i] == s[j]:
                    j += 1
                    lps[i] = j
            return lps
        a, b, c = p.split('*')
        na, nb, nc = len(a), len(b), len(c)
        lps_a, lps_b, lps_c = lps(a + '$' + s)[na+1:], lps(b + '$' + s)[nb+1:], lps(c + '$' + s)[nc+1:]
        ans = inf
        i = j = k = 0
        try:
            while i + nb + nc < len(lps_a):
                while lps_a[i] != na:
                    i += 1
                while j < i + nb or lps_b[j] != nb:
                    j += 1
                while k < j + nc or lps_c[k] != nc:
                    k += 1
                ans = min(ans, k - i + na)
                i += 1
        except:
            pass
        return -1 if ans is inf else ans
```

### 🐍 Python 2: Two (or Three) Pointers | No KMP Implementation Needed | Clean Code | Python  — [`Solution3455_ShortestMatchingSubstring_Approach2.py`](./Solution3455_ShortestMatchingSubstring_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
First, split `p` by `"*"`.
Then, maintain two (or three) pointers of each split to there current position in `s`.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Split `p` by `"*"`.
2. Get the positions (start indices) of each split of p in `s`.
3. Maintain a pointer to the current position in `s` of each split, move them from left to right, and check for valid combination of these positions.

<!-- # Complexity -->
<!-- - Time complexity: -->
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

<!-- - Space complexity: -->
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/shortest-matching-substring/solutions/6426112/)_

```python
class Solution3455_ShortestMatchingSubstring_Approach2:
    def shortestMatchingSubstring(self, s: str, p: str) -> int:
        # Split pattern by "*""
        p_splits = [sp for sp in p.split("*") if sp != ""]
        num_splits = len(p_splits)
        if num_splits == 0:
            # p == "**"
            return 0
        elif num_splits == 1:
            # there is only one substring we need to match in s, so we simply find if the substring in s or not
            return len(p_splits[0]) if p_splits[0] in s else -1

        # for each splits of p, we record all the occurrence of start indices in s
        splits_indices = []
        for sub in p_splits:
            splits_indices.append([i for i in range(len(s)) if s.startswith(sub, i)])

        # for each split, we maintain a pointer to which position it is currently pointing to
        inds = [0] * (num_splits)
        minLen = float("inf")
        for first_ind in range(len(splits_indices[0])):
            inds[0] = first_ind

            for i in range(1, num_splits):
                # for each split, we need to make sure its current position is latter than the previous split
                while inds[i] < len(splits_indices[i]) and (
                    splits_indices[i][inds[i]]
                    < splits_indices[i - 1][inds[i - 1]] + len(p_splits[i - 1])
                ):
                    inds[i] += 1

                # move out of bound, so we can do a early return here
                if inds[i] >= len(splits_indices[i]):
                    return minLen if minLen != float("inf") else -1

            # if we find a valid group of indices, 
            # the length of the current matched substring would be :
            # the position of the ending index of last split + 1 - the start index of the first split
            minLen = min(
                minLen,
                splits_indices[-1][inds[-1]]
                + len(p_splits[-1])
                - splits_indices[0][inds[0]],
            )

        return minLen if minLen != float("inf") else -1
```

### 🐍 Python 3: Casework for number of splits and KMP to find occurences — [`Solution3455_ShortestMatchingSubstring_Approach3.py`](./Solution3455_ShortestMatchingSubstring_Approach3.py)

```python
def compute_lps(pattern):
    lps = [0] * len(pattern)
    j = 0
    i = 1

    while i < len(pattern):
        if pattern[i] == pattern[j]:
            j += 1
            lps[i] = j
            i += 1
        else:
            if j != 0:
                j = lps[j - 1]
            else:
                lps[i] = 0
                i += 1
    return lps

def kmp(text, pattern):
    n, m = len(text), len(pattern)
    lps = compute_lps(pattern)

    occurrences = []
    i = 0
    j = 0

    while i < n:
        if pattern[j] == text[i]:
            i += 1
            j += 1

        if j == m:
            occurrences.append(i - j)
            j = lps[j - 1]

        elif i < n and pattern[j] != text[i]:
            if j != 0:
                j = lps[j - 1]
            else:
                i += 1

    return occurrences

class Solution3455_ShortestMatchingSubstring_Approach3:
    def shortestMatchingSubstring(self, s: str, p: str) -> int:
        if p == '**':
            return 0
        n = len(s)
        m = len(p)
        p = p.split("*")
        p = [el for el in p if el]
        if len(p) == 1:
            if p[0] in s:
                return len(p[0])
            return -1
        if len(p) == 2:
            res = float('inf')
            a = kmp(s, p[0])
            b = kmp(s, p[1])
            a.sort()
            i = 0
            for j in b:
                while i < len(a) and a[i] + len(p[0]) - 1 < j:
                    res = min(res, j + len(p[1]) - a[i])
                    i += 1
            if res == float('inf'):
                res = -1
            return res
        a = kmp(s, p[0])
        b = kmp(s, p[1])
        c = kmp(s, p[2])
        res = float('inf')
        for i in b:
            curr = len(p[0]) + len(p[1]) + len(p[2])
            f = i
            l = f + len(p[1]) - 1
            beg = 0
            end = len(a) - 1
            e = False
            while beg <= end:
                mid = (beg + end) // 2
                if a[mid] + len(p[0]) - 1 < f:
                    e = True
                    beg = mid + 1
                else:
                    end = mid - 1
            if not e:
                continue
            curr += f - a[beg - 1] - len(p[0])
            beg = 0
            end = len(c) - 1
            e = False
            while beg <= end:
                mid = (beg + end) // 2
                if c[mid] > l:
                    e = True
                    end = mid - 1
                else:
                    beg = mid + 1
            if not e:
                continue
            curr += c[end + 1] - l - 1
            res = min(res, curr)
        if res == float('inf'):
            return -1
        return res
```
