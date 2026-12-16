[← Back to Strings](../../README.md)

# 🧩 #1061 — Lexicographically Smallest Equivalent String (Python)

## 📖 Problem Statement

You are given two strings of the same length `s1` and `s2` and a string `baseStr`.

We say `s1[i]` and `s2[i]` are equivalent characters.

  * For example, if `s1 = "abc"` and `s2 = "cde"`, then we have `'a' == 'c'`, `'b' == 'd'`, and `'c' == 'e'`.



Equivalent characters follow the usual rules of any equivalence relation:

  * **Reflexivity:** `'a' == 'a'`.
  * **Symmetry:** `'a' == 'b'` implies `'b' == 'a'`.
  * **Transitivity:** `'a' == 'b'` and `'b' == 'c'` implies `'a' == 'c'`.



For example, given the equivalency information from `s1 = "abc"` and `s2 = "cde"`, `"acd"` and `"aab"` are equivalent strings of `baseStr = "eed"`, and `"aab"` is the lexicographically smallest equivalent string of `baseStr`.

Return _the lexicographically smallest equivalent string of_`baseStr` _by using the equivalency information from_`s1` _and_`s2`.

**Example 1:**
    
    
    **Input:** s1 = "parker", s2 = "morris", baseStr = "parser"
    **Output:** "makkek"
    **Explanation:** Based on the equivalency information in s1 and s2, we can group their characters as [m,p], [a,o], [k,r,s], [e,i].
    The characters in each group are equivalent and sorted in lexicographical order.
    So the answer is "makkek".
    

**Example 2:**
    
    
    **Input:** s1 = "hello", s2 = "world", baseStr = "hold"
    **Output:** "hdld"
    **Explanation:** Based on the equivalency information in s1 and s2, we can group their characters as [h,w], [d,e,o], [l,r].
    So only the second letter 'o' in baseStr is changed to 'd', the answer is "hdld".
    

**Example 3:**
    
    
    **Input:** s1 = "leetcode", s2 = "programs", baseStr = "sourcecode"
    **Output:** "aauaaaaada"
    **Explanation:** We group the equivalent characters in s1 and s2 as [a,o,e,r,s,c], [l,p], [g,t] and [d,m], thus all letters in baseStr except 'u' and 'd' are transformed to 'a', the answer is "aauaaaaada".
    

**Constraints:**

  * `1 <= s1.length, s2.length, baseStr <= 1000`
  * `s1.length == s2.length`
  * `s1`, `s2`, and `baseStr` consist of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1061_LexicographicallySmallestEquivalentString_Approach1_test.py`](../../../../../../test/python/strings/lc_1061_lexicographically_smallest_equivalent_string/Solution1061_LexicographicallySmallestEquivalentString_Approach1_test.py) · [`Solution1061_LexicographicallySmallestEquivalentString_Approach2_test.py`](../../../../../../test/python/strings/lc_1061_lexicographically_smallest_equivalent_string/Solution1061_LexicographicallySmallestEquivalentString_Approach2_test.py) · [`Solution1061_LexicographicallySmallestEquivalentString_Approach3_test.py`](../../../../../../test/python/strings/lc_1061_lexicographically_smallest_equivalent_string/Solution1061_LexicographicallySmallestEquivalentString_Approach3_test.py)

### 🐍 Python 1: CPP / JAVA / PYTHON ||🫅DFS ||😊100% beats ||👍easy to understand  — [`Solution1061_LexicographicallySmallestEquivalentString_Approach1.py`](./Solution1061_LexicographicallySmallestEquivalentString_Approach1.py)

#### 📝 Explanation

**🫅FOR CPP🫅**

**💡 Intuition**

When characters are considered equivalent (e.g., `a = b` and `b = c`), you can think of them as nodes in a graph where each character is connected to its equivalents.
To find the smallest lexicographical representation of a character in a group, you can perform **DFS** to discover all connected characters and return the smallest among them.

---

**🛠️ Approach**

1. **Build the Graph:**
   - Treat each equivalence (like `s1[i] = s2[i]`) as an undirected edge between two characters.
   - Use an adjacency list `adj` to store these edges.

2. **DFS Traversal:**
   - For each character in `baseStr`, run a DFS to find all characters in the same equivalence group.
   - Among those characters, select the **lexicographically smallest character**.

3. **Construct the Result:**
   - Replace each character in `baseStr` with its smallest equivalent character obtained from the DFS traversal.
   - Append it to the result string.

---

**⏱️ Complexity**

- **Time Complexity:**
  $$O(N + M \cdot 26)$$
  Where:
  - \( N \) = length of `s1` / `s2` (for building the graph)
  - \( M \) = length of `baseStr`
  - Each DFS runs at most 26 steps (for each letter)

- **Space Complexity:**
  $$O(26 + N)$$
  For adjacency list and visited array.

---

**✅ Code (C++)**

---
**🫅FOR JAVA🫅**

**💡 Intuition**

Characters are said to be equivalent if they appear at the same index in `s1` and `s2`. So we can treat this as a graph where each character is a node and an edge connects two equivalent characters.

To build the smallest equivalent string from `baseStr`, for each character, find the lexicographically smallest character in its equivalence group.

---

**🛠️ Approach**

1. Build an undirected graph using characters from `s1` and `s2`.
2. For each character in `baseStr`, perform DFS to find all characters connected to it.
3. Among the connected characters, select the smallest lexicographical character.
4. Replace the character in `baseStr` with this smallest character and build the result.

---

**⏱️ Complexity**

- **Time Complexity:** $$O(N + M \cdot 26)$$
  - \(N\) = Length of `s1` / `s2`
  - \(M\) = Length of `baseStr`

- **Space Complexity:** $$O(26 + N)$$
  For the adjacency list and visited array.

---

**✅ Java Code**

---
**🫅FOR PYTHON🫅**

**💡 Intuition**

We treat each equivalence (`s1[i] = s2[i]`) as a connection in an undirected graph. For each character in `baseStr`, we want to find the smallest lexicographically equivalent character using DFS traversal on this graph.

---

**🛠️ Approach**

1. Construct an adjacency list using characters from `s1` and `s2`.
2. For each character in `baseStr`, perform DFS to explore its entire equivalence class.
3. Track the lexicographically smallest character in each DFS traversal and use it to build the result string.

---

**⏱️ Complexity**

- **Time Complexity:** $$O(N + M \cdot 26)$$
  - \(N\) = length of `s1`/`s2`
  - \(M\) = length of `baseStr`

- **Space Complexity:** $$O(26 + N)$$
  For adjacency list and visited set.

---

**✅ Python Code**

_Explanation source: [original post](https://leetcode.com/problems/lexicographically-smallest-equivalent-string/solutions/6812060/)_

```python
from collections import defaultdict

class Solution1061_LexicographicallySmallestEquivalentString_Approach1(object):
    def smallestEquivalentString(self, s1, s2, baseStr):
        """
        :type s1: str
        :type s2: str
        :type baseStr: str
        :rtype: str
        """
        adj = defaultdict(list)

        # Step 1: Build the graph
        for a, b in zip(s1, s2):
            adj[a].append(b)
            adj[b].append(a)

        def dfs(ch, visited):
            visited.add(ch)
            min_ch = ch
            for nei in adj[ch]:
                if nei not in visited:
                    candidate = dfs(nei, visited)
                    min_ch = min(min_ch, candidate)
            return min_ch

        result = []
        for ch in baseStr:
            visited = set()
            result.append(dfs(ch, visited))

        return ''.join(result)
```

### 🐍 Python 2: UnionFind vs DFS for the equivalent relation|beats 100% — [`Solution1061_LexicographicallySmallestEquivalentString_Approach2.py`](./Solution1061_LexicographicallySmallestEquivalentString_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Since this question is a problem given by an equivalent relation, it is very suitable to solve by using UnionFind. C++ & Python are made.

Later try other approaches. DFS is done, but borrows the idea from UnionFind.
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Define the simple UnionFind class for which the representative (root) for the connected component is the smallest one as follows

2. Use the special but simple Union Find class with members `root`,  `Find`, `Union`! The very crucial fact is that **every letter in a connected component shares a common root(the smallest one), i.e. x is equivalent to y** $\iff$ Find(x-'a')==Find(y-'a') $\iff$ root[x-'a']==root[y-'a']
3. In `string smallestEquivalentString(string& s1, string& s2, string& baseStr)` declare the UnionFind object `G(26)`
4. let `n=|s1|, m=|baseStr|`
5. Proceed `G.Union(s1[i]-'a', s2[i]-'a')` to connect for i
6. the string `ans` is given by `ans[i]='a'+G.Find(baseStr[i]-'a')` for i
7. return `ans`
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n+m)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(26)$
**Code UnionFind|C++ 0ms**

**UnionFind is good for solving some LC questions**

[[1971. Find if Path Exists in Graph](https://leetcode.com/problems/find-if-path-exists-in-graph/solutions/5052126/union-find-is-good-vs-dfs-vs-bfs-193ms-beats-99-93/) Please turn on English subtitles]
**DFS**

1. DFS is done; the key function is in the following

2. All vertices in component should be update with `for(int j: component) root[j]=x;` where `x=dfs(i, component)`
**C++ 0ms |Python 5ms**

**python| UnionFind**

_Explanation source: [original post](https://leetcode.com/problems/lexicographically-smallest-equivalent-string/solutions/6812007/)_

```python
class UnionFind:
    def __init__(self, N):
        self.root = list(range(N))

    def Find(self, x):
        if self.root[x] != x:
            self.root[x] = self.Find(self.root[x])  # path compression
        return self.root[x]

    def Union(self, x, y):
        x = self.Find(x)
        y = self.Find(y)
        if x==y: return 
        if y > x:
            self.root[y]=x
        else:
            self.root[x]=y
class Solution1061_LexicographicallySmallestEquivalentString_Approach2:
    def smallestEquivalentString(self, s1: str, s2: str, baseStr: str) -> str:
        G=UnionFind(26)
        n, m=len(s1), len(baseStr)
        for i in range(n):
            G.Union(ord(s1[i])-97, ord(s2[i])-97)
        ans=""
        for x in baseStr:
            ans+=(chr(G.Find(ord(x)-97)+97))
        return ans
```

### 🐍 Python 3: Beats 100% with BFS & DFS Clean Approach || Very Easy Explained + illustration + video — [`Solution1061_LexicographicallySmallestEquivalentString_Approach3.py`](./Solution1061_LexicographicallySmallestEquivalentString_Approach3.py)

#### 📝 Explanation

**Video Explanation**

**Video Notes**

**Short Explanation**

🔹 Step 1: Build the Graph of Equivalences
We first create an adjacency list for all 26 lowercase letters. For each pair of characters (s1[i], s2[i]), we create an undirected edge between the two corresponding nodes. This helps us group characters that are directly or indirectly equivalent.

🔹 Step 2: Use DFS to Find Connected Components
We perform DFS on each unvisited character. All characters visited during a single DFS call belong to the same connected component. We collect these characters into a group.

🔹 Step 3: Find the Smallest Character in the Group
Once we have the full group, we identify the smallest character (lexicographically) in that group. This will act as the representative character for every node in the group.

🔹 Step 4: Assign Representative to All Members of the Group
We store the smallest character as the representative for each node in the group using a rep array.

🔹 Step 5: Build the Final Transformed String
Now, we construct the result by going through each character in baseStr. If the character has a representative in rep, we use it; otherwise, we use the original character.

🔹 DFS Function Used in Step 2
This helper function performs the actual traversal and grouping of connected characters.

**Complexity**

- Time complexity: O((M + N) + 26)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(N + 26)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/lexicographically-smallest-equivalent-string/solutions/6812452/)_

```python
class Solution1061_LexicographicallySmallestEquivalentString_Approach3:
    def dfs(self, node, adj, visited, group):
        visited[node] = True
        group.append(node)
        for nei in adj[node]:
            if not visited[nei]:
                self.dfs(nei, adj, visited, group)

    def smallestEquivalentString(self, s1: str, s2: str, baseStr: str) -> str:
        adj = [[] for _ in range(26)]

        # Step 1: Build graph
        for a, b in zip(s1, s2):
            u = ord(a) - ord('a')
            v = ord(b) - ord('a')
            adj[u].append(v)
            adj[v].append(u)

        visited = [False] * 26
        rep = [None] * 26

        # Step 2: Find connected components
        for i in range(26):
            if not visited[i]:
                group = []
                self.dfs(i, adj, visited, group)

                min_char = min(chr(idx + ord('a')) for idx in group)
                for idx in group:
                    rep[idx] = min_char

        # Step 3: Build result
        return ''.join(rep[ord(ch) - ord('a')] if rep[ord(ch) - ord('a')] else ch for ch in baseStr)
```
