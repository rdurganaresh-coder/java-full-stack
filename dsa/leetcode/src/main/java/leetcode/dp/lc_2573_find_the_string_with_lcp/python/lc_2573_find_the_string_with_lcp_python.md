[← Back to Dynamic Programming](../../README.md)

# 🧩 #2573 — Find the String with LCP (Python)

## 📖 Problem Statement

We define the `lcp` matrix of any **0-indexed** string `word` of `n` lowercase English letters as an `n x n` grid such that:

  * `lcp[i][j]` is equal to the length of the **longest common prefix** between the substrings `word[i,n-1]` and `word[j,n-1]`.



Given an `n x n` matrix `lcp`, return the alphabetically smallest string `word` that corresponds to `lcp`. If there is no such string, return an empty string.

A string `a` is lexicographically smaller than a string `b` (of the same length) if in the first position where `a` and `b` differ, string `a` has a letter that appears earlier in the alphabet than the corresponding letter in `b`. For example, `"aabd"` is lexicographically smaller than `"aaca"` because the first position they differ is at the third letter, and `'b'` comes before `'c'`.

**Example 1:**
    
    
    **Input:** lcp = [[4,0,2,0],[0,3,0,1],[2,0,2,0],[0,1,0,1]]
    **Output:** "abab"
    **Explanation:** lcp corresponds to any 4 letter string with two alternating letters. The lexicographically smallest of them is "abab".
    

**Example 2:**
    
    
    **Input:** lcp = [[4,3,2,1],[3,3,2,1],[2,2,2,1],[1,1,1,1]]
    **Output:** "aaaa"
    **Explanation:** lcp corresponds to any 4 letter string with a single distinct letter. The lexicographically smallest of them is "aaaa". 
    

**Example 3:**
    
    
    **Input:** lcp = [[4,3,2,1],[3,3,2,1],[2,2,2,1],[1,1,1,3]]
    **Output:** ""
    **Explanation:** lcp[3][3] cannot be equal to 3 since word[3,...,3] consists of only a single letter; Thus, no answer exists.
    

**Constraints:**

  * `1 <= n == ``lcp.length == ``lcp[i].length` `<= 1000`
  * `0 <= lcp[i][j] <= n`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2573_FindTheStringWithLcp_Approach1_test.py`](../../../../../../test/python/dp/lc_2573_find_the_string_with_lcp/Solution2573_FindTheStringWithLcp_Approach1_test.py) · [`Solution2573_FindTheStringWithLcp_Approach2_test.py`](../../../../../../test/python/dp/lc_2573_find_the_string_with_lcp/Solution2573_FindTheStringWithLcp_Approach2_test.py) · [`Solution2573_FindTheStringWithLcp_Approach3_test.py`](../../../../../../test/python/dp/lc_2573_find_the_string_with_lcp/Solution2573_FindTheStringWithLcp_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2573_FindTheStringWithLcp_Approach1.py`](./Solution2573_FindTheStringWithLcp_Approach1.py)

```python
class Solution2573_FindTheStringWithLcp_Approach1:
    def findTheString(self, lcp: List[List[int]]) -> str:
        n = len(lcp)
        word = [""] * n
        current = ord("a")

        # construct the string starting from 'a' to 'z' sequentially
        for i in range(n):
            if not word[i]:
                if current > ord("z"):
                    return ""
                word[i] = chr(current)
                for j in range(i + 1, n):
                    if lcp[i][j]:
                        word[j] = word[i]
                current += 1

        # verify if the constructed string meets the LCP matrix requirements
        for i in range(n - 1, -1, -1):
            for j in range(n - 1, -1, -1):
                if word[i] != word[j]:
                    if lcp[i][j]:
                        return ""
                else:
                    if i == n - 1 or j == n - 1:
                        if lcp[i][j] != 1:
                            return ""
                    else:
                        if lcp[i][j] != lcp[i + 1][j + 1] + 1:
                            return ""

        return "".join(word)
```

### 🐍 Python 2: ⚡️Solution of the Day || 🎯97.68% Beats || ✅ Step by Step Explanation — [`Solution2573_FindTheStringWithLcp_Approach2.py`](./Solution2573_FindTheStringWithLcp_Approach2.py)

#### 📝 Explanation

**Intuition**

This is a classic **string reconstruction + consistency checking** problem. The key is to understand what the **LCP matrix** is forcing about the string.

**Approach**

**Step 1: Build groups (Union-Find / DSU)**

If `lcp[i][j] > 0`, then:

So we:

- Treat each index as a node
- Union `i` and `j` if `lcp[i][j] > 0`

This forms equivalence groups → same characters.

---

**Step 2: Assign characters (greedy lexicographically smallest)**

- Each connected component gets one character
- Assign smallest possible `('a', 'b', 'c', …)`

---

**Step 3: Construct the string**

For each index:

`word[i] = assigned character of its group`

---
**Step 4: Validate the LCP matrix**

Now recompute LCP from the built string:

Efficient way:

Traverse from bottom-right.

If mismatch → return `""`

---
**Important Validations**

Before even building:

1. `lcp[i][i] == n - i`
1. `lcp[i][j] == lcp[j][i]`(symmetry)

---

>  Provided Solutions are belongs to LeetCode. Thank you LC !!.

---

**Complexity**

- Time complexity:
$$O(n²)$$

- Space complexity:
$$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/find-the-string-with-lcp/solutions/7706197/)_

```python
class Solution2573_FindTheStringWithLcp_Approach2:
    def findTheString(self, lcp: List[List[int]]) -> str:
        n = len(lcp)
        word = [""] * n
        current = ord("a")

        for i in range(n):
            if not word[i]:
                if current > ord("z"):
                    return ""
                word[i] = chr(current)
                for j in range(i + 1, n):
                    if lcp[i][j]:
                        word[j] = word[i]
                current += 1

        for i in range(n - 1, -1, -1):
            for j in range(n - 1, -1, -1):
                if word[i] != word[j]:
                    if lcp[i][j]:
                        return ""
                else:
                    if i == n - 1 or j == n - 1:
                        if lcp[i][j] != 1:
                            return ""
                    else:
                        if lcp[i][j] != lcp[i + 1][j + 1] + 1:
                            return ""

        return "".join(word)
```

### 🐍 Python 3: 2 Approaches (DSU + Greedy) | Easiest Explanation | C++ / Java / Python — [`Solution2573_FindTheStringWithLcp_Approach3.py`](./Solution2573_FindTheStringWithLcp_Approach3.py)

#### 📝 Explanation

**Note:** The **DSU (Union-Find) approach** is a bit longer but usually easier to understand because it explicitly groups indices that must share the same character. If you prefer a **shorter and more direct solution**, you can skip to **Approach 2 (Greedy)** which builds the string in fewer lines while using the same LCP properties.

**Intuition**

We are given an `n × n` matrix `lcp`.
`lcp[i][j]` represents the **length of the longest common prefix between the suffixes**:

* `word[i ... n-1]`
* `word[j ... n-1]`

The string `word` itself is missing. Our task is to **reconstruct the lexicographically smallest string** that could produce this LCP matrix.

Important properties of any valid LCP matrix:

1. A suffix compared with itself matches completely:

2. If two suffixes share at least one prefix character:

then the first characters must be the same:

3. The LCP relationship follows this recurrence:

So the plan is:

1. Build a candidate string that respects equality relationships.
2. Recompute the LCP matrix from the string.
3. If it matches the given matrix, return the string. Otherwise return `""`.

---

**Approach 1 — DSU (Union-Find)**

**Idea**

If `lcp[i][j] > 0`, then the suffixes starting at `i` and `j` share at least one prefix character.
Therefore:

This means some indices of the string must have the **same character**.
We can group such indices using **Disjoint Set Union (DSU)**.

After grouping indices, we assign characters to each group.
Finally we verify whether the constructed string actually produces the given LCP matrix.

---

**Steps**

**1. Validate the diagonal**

For a valid LCP matrix:

If this condition fails, no string can generate this matrix.

---

**2. Group indices using DSU**

If

then `word[i]` and `word[j]` must be the same.
So we **union** these indices.

This creates groups of positions that must share a character.

---

**3. Assign characters to groups**

Each DSU group receives a character:

The first group gets `'a'`, the second `'b'`, etc.

This ensures the final string is **lexicographically smallest**.

---

**4. Check zero constraints**

If

then the first characters of the suffixes differ, so:

If our constructed string violates this, the matrix is invalid.

---

**5. Recompute LCP using DP**

We compute the LCP matrix for the constructed string using the recurrence rule.

If the computed matrix equals the given matrix, we return the string.

Otherwise, return an empty string.

---

**Complexity**

Time Complexity

* DSU grouping: `O(n²)`
* LCP verification: `O(n²)`

Space Complexity

for storing the computed LCP matrix.

---

**Code (DSU Approach)**

---

**Approach 2 — Greedy Construction**

**Idea**

The LCP matrix already tells us which indices must share characters.

Instead of using DSU, we can assign characters **directly while scanning the string**.

If

then

So when we assign a character to `word[i]`, we can propagate the same character to all `j` where `lcp[i][j] > 0`.

---

**Steps**

**1. Check diagonal validity**

Again we ensure:

If this fails, return `""`.

---

**2. Construct the string greedily**

We process indices from left to right.

If `word[i]` is not assigned:

* assign the next available letter (`a`, `b`, `c`, ...)
* for all `j > i` where `lcp[i][j] > 0`, assign the same letter to `word[j]`

This directly enforces the equality constraints.

---

**3. Recompute the LCP matrix**

We compute the LCP matrix using the DP recurrence.

---

**4. Compare matrices**

If the computed matrix equals the input matrix, return the string.
Otherwise return `""`.

---

**Complexity**

Time Complexity

Space Complexity

---

**Code (Greedy Approach)**

_Explanation source: [original post](https://leetcode.com/problems/find-the-string-with-lcp/solutions/7705959/)_

```python
class Solution2573_FindTheStringWithLcp_Approach3:
    class DSU:
        def __init__(self, n):
            self.parent = list(range(n))
            self.rank = [0] * n

        def findPar(self, x):
            if self.parent[x] != x:
                self.parent[x] = self.findPar(self.parent[x])
            return self.parent[x]

        def unite(self, x, y):
            px = self.findPar(x)
            py = self.findPar(y)

            if px == py:
                return

            if self.rank[px] < self.rank[py]:
                self.parent[px] = py
            elif self.rank[px] > self.rank[py]:
                self.parent[py] = px
            else:
                self.parent[px] = py
                self.rank[py] += 1

    def compute(self, word, dp):
        n = len(word)
        for i in range(n - 1, -1, -1):
            for j in range(n - 1, -1, -1):
                if word[i] == word[j]:
                    if i + 1 < n and j + 1 < n:
                        dp[i][j] = 1 + dp[i + 1][j + 1]
                    else:
                        dp[i][j] = 1
                else:
                    dp[i][j] = 0

    def findTheString(self, lcp):
        n = len(lcp)
        dsu = self.DSU(n)

        for i in range(n):
            if lcp[i][i] != n - i:
                return ""

        for i in range(n):
            for j in range(i + 1, n):
                if lcp[i][j] > 0:
                    dsu.unite(i, j)

        grp = [''] * n
        word = ['?'] * n
        c = ord('a')

        for i in range(n):
            p = dsu.findPar(i)
            if grp[p] == '':
                if c > ord('z'):
                    return ""
                grp[p] = chr(c)
                c += 1
            word[i] = grp[p]

        for i in range(n):
            for j in range(n):
                if lcp[i][j] == 0 and word[i] == word[j]:
                    return ""

        dp = [[0] * n for _ in range(n)]
        self.compute(word, dp)

        if dp == lcp:
            return "".join(word)
        return ""
```
