[← Back to Dynamic Programming](../../README.md)

# 🧩 #943 — Find the Shortest Superstring (Python)

## 📖 Problem Statement

Given an array of strings `words`, return _the smallest string that contains each string in_ `words` _as a substring_. If there are multiple valid strings of the smallest length, return **any of them**.

You may assume that no string in `words` is a substring of another string in `words`.

**Example 1:**
    
    
    **Input:** words = ["alex","loves","leetcode"]
    **Output:** "alexlovesleetcode"
    **Explanation:** All permutations of "alex","loves","leetcode" would also be accepted.
    

**Example 2:**
    
    
    **Input:** words = ["catg","ctaagt","gcta","ttca","atgcatc"]
    **Output:** "gctaagttcatgcatc"
    

**Constraints:**

  * `1 <= words.length <= 12`
  * `1 <= words[i].length <= 20`
  * `words[i]` consists of lowercase English letters.
  * All the strings of `words` are **unique**.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0943_FindTheShortestSuperstring_Approach1_test.py`](../../../../../../test/python/dp/lc_0943_find_the_shortest_superstring/Solution0943_FindTheShortestSuperstring_Approach1_test.py) · [`Solution0943_FindTheShortestSuperstring_Approach2_test.py`](../../../../../../test/python/dp/lc_0943_find_the_shortest_superstring/Solution0943_FindTheShortestSuperstring_Approach2_test.py) · [`Solution0943_FindTheShortestSuperstring_Approach3_test.py`](../../../../../../test/python/dp/lc_0943_find_the_shortest_superstring/Solution0943_FindTheShortestSuperstring_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0943_FindTheShortestSuperstring_Approach1.py`](./Solution0943_FindTheShortestSuperstring_Approach1.py)

```python
class Solution0943_FindTheShortestSuperstring_Approach1(object):
    def shortestSuperstring(self, A):
        N = len(A)

        # Populate overlaps
        overlaps = [[0] * N for _ in xrange(N)]
        for i, x in enumerate(A):
            for j, y in enumerate(A):
                if i != j:
                    for ans in xrange(min(len(x), len(y)), -1, -1):
                        if x.endswith(y[:ans]):
                            overlaps[i][j] = ans
                            break

        # dp[mask][i] = most overlap with mask, ending with ith element
        dp = [[0] * N for _ in xrange(1<<N)]
        parent = [[None] * N for _ in xrange(1<<N)]
        for mask in xrange(1, 1 << N):
            for bit in xrange(N):
                if (mask >> bit) & 1:
                    # Let's try to find dp[mask][bit].  Previously, we had
                    # a collection of items represented by pmask.
                    pmask = mask ^ (1 << bit)
                    if pmask == 0: continue
                    for i in xrange(N):
                        if (pmask >> i) & 1:
                            # For each bit i in pmask, calculate the value
                            # if we ended with word i, then added word 'bit'.
                            value = dp[pmask][i] + overlaps[i][bit]
                            if value > dp[mask][bit]:
                                dp[mask][bit] = value
                                parent[mask][bit] = i

        # Answer will have length sum(len(A[i]) for i) - max(dp[-1])
        # Reconstruct answer:

        # Follow parents down backwards path that retains maximum overlap
        perm = []
        mask = (1<<N) - 1
        i = max(xrange(N), key = dp[-1].__getitem__)
        while i is not None:
            perm.append(i)
            mask, i = mask ^ (1<<i), parent[mask][i]

        # Reverse path to get forwards direction; add all remaining words
        perm = perm[::-1]
        seen = [False] * N
        for x in perm:
            seen[x] = True
        perm.extend([i for i in xrange(N) if not seen[i]])

        # Reconstruct answer given perm = word indices in left to right order
        ans = [A[perm[0]]]
        for i in xrange(1, len(perm)):
            overlap = overlaps[perm[i-1]][perm[i]]
            ans.append(A[perm[i]][overlap:])

        return "".join(ans)
```

### 🐍 Python 2: Bitmask DP | Travelling Salesman Problem | Python — [`Solution0943_FindTheShortestSuperstring_Approach2.py`](./Solution0943_FindTheShortestSuperstring_Approach2.py)

#### 📝 Explanation

**Intuition**

Maximize the overlap to get minimum string length

**Approach**

Use bitmask DP like TSP: precompute overlaps, then build the optimal ordering of words by maximizing overlap to minimize the final string length

**Complexity**

- Time complexity: O(n^2 * 2^n * L + n^2 * L^2)
  - Overlap Computation:
  Total pairs - n^2
  Per pair - O(L^2) comparision
  Total Overlap Cost: O(n^2 * L^2)
  - Step2 - DP
  for loops - 2^n * n * n
  per loop - O(L) string candidate
  Total DP cost - O(n^2 * 2^n * L)

- Space complexity: O(2^n * n^2 * L)
Total DP states - 2^n * n
per dp state - n*L

_Explanation source: [original post](https://leetcode.com/problems/find-the-shortest-superstring/solutions/8345064/)_

```python
class Solution0943_FindTheShortestSuperstring_Approach2:
    def shortestSuperstring(self, words: List[str]) -> str:
        n = len(words)
        overlap = [[0] * n for _ in range(n)]

        def get_overlap(a, b):
            max_olap = 0
            for k in range(1, min(len(a), len(b)) + 1):
                if a[-k:] == b[:k]:
                    max_olap = max(max_olap, k)
            return max_olap

        for i in range(n):
            for j in range(n):
                if i != j:
                    overlap[i][j] = get_overlap(words[i], words[j])

        dp = [[""]*n for i in range(1<<n)]
        for i in range(n):
            dp[1<<i][i] = words[i]

        for mask in range(1<<n):
            for u in range(n):
                if not (mask & 1<<u):
                    continue
                for v in range(n):
                    if mask & (1<< v):
                        continue
                    new_mask = mask | (1<<v)
                    candidate = dp[mask][u] + words[v][overlap[u][v]:]
                    if dp[new_mask][v] == "" or len(candidate) < len(dp[new_mask][v]):
                        dp[new_mask][v] = candidate

        short_string = ""
        for candidate in dp[(1<<n)-1]:
            if short_string == "" or len(candidate) < len(short_string):
                short_string = candidate
        return short_string
```

### 🐍 Python 3: Find the Shortest Superstring — Bitmask DP & Traveling Salesman Optimization. — [`Solution0943_FindTheShortestSuperstring_Approach3.py`](./Solution0943_FindTheShortestSuperstring_Approach3.py)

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

_Explanation source: [original post](https://leetcode.com/problems/find-the-shortest-superstring/solutions/7760410/)_

```python
class Solution0943_FindTheShortestSuperstring_Approach3:
    def shortestSuperstring(self, words: List[str]) -> str:
        mp = {}
        n = len(words)
        for i in range(n):
            for j in range(n):
                if i == j: continue
                w1, w2 = words[i], words[j]
                w = 0
                for k in range(1, min(len(w2), len(w1))):
                    if w1[-k:] == w2[:k]: w = k
                mp[(i, j)] = w


        ref = {}
        @cache
        def recursive(pv, msk):
            nonlocal n
            if msk == (1<<n)-1: return 0
            x = -inf
            t = -1
            for j in range(n):
                if 1<<j & msk: continue
                a = recursive(j, msk|1<<j) + (mp[(pv, j)] if pv != -1 else 0)
                if a > x: 
                    x = a
                    t = j
            ref[(pv, msk)] = t
            return x

        res = recursive(-1, 0)

        # print(sum(len(e) for e in words), res)
        ar = []
        pv, msk = -1, 0
        while msk != (1<<n)-1:
            nxt = ref[(pv, msk)]
            ar.append(nxt)
            msk |= 1<<nxt
            pv = nxt
        # print(ar)

        ans = [words[ar[0]]]
        for i in range(1, len(ar)):
            x = mp[(ar[i-1], ar[i])]
            ans.append(words[ar[i]][x:])
        return ''.join(ans)
```
