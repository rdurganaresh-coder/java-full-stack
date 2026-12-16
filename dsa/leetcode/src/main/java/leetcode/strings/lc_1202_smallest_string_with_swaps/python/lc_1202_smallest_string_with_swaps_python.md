[← Back to Strings](../../README.md)

# 🧩 #1202 — Smallest String With Swaps (Python)

## 📖 Problem Statement

You are given a string `s`, and an array of pairs of indices in the string `pairs` where `pairs[i] = [a, b]` indicates 2 indices(0-indexed) of the string.

You can swap the characters at any pair of indices in the given `pairs` **any number of times**.

Return the lexicographically smallest string that `s` can be changed to after using the swaps.

**Example 1:**
    
    
    **Input:** s = "dcab", pairs = [[0,3],[1,2]]
    **Output:** "bacd"
    **Explaination:** 
    Swap s[0] and s[3], s = "bcad"
    Swap s[1] and s[2], s = "bacd"
    

**Example 2:**
    
    
    **Input:** s = "dcab", pairs = [[0,3],[1,2],[0,2]]
    **Output:** "abcd"
    **Explaination:**
    Swap s[0] and s[3], s = "bcad"
    Swap s[0] and s[2], s = "acbd"
    Swap s[1] and s[2], s = "abcd"

**Example 3:**
    
    
    **Input:** s = "cba", pairs = [[0,1],[1,2]]
    **Output:** "abc"
    **Explaination:**
    Swap s[0] and s[1], s = "bca"
    Swap s[1] and s[2], s = "bac"
    Swap s[0] and s[1], s = "abc"
    

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `0 <= pairs.length <= 10^5`
  * `0 <= pairs[i][0], pairs[i][1] < s.length`
  * `s` only contains lower case English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1202_SmallestStringWithSwaps_Approach1_test.py`](../../../../../../test/python/strings/lc_1202_smallest_string_with_swaps/Solution1202_SmallestStringWithSwaps_Approach1_test.py) · [`Solution1202_SmallestStringWithSwaps_Approach2_test.py`](../../../../../../test/python/strings/lc_1202_smallest_string_with_swaps/Solution1202_SmallestStringWithSwaps_Approach2_test.py) · [`Solution1202_SmallestStringWithSwaps_Approach3_test.py`](../../../../../../test/python/strings/lc_1202_smallest_string_with_swaps/Solution1202_SmallestStringWithSwaps_Approach3_test.py)

### 🐍 Python 1: ✅ Union and Sort | DSU | Beats 100% — [`Solution1202_SmallestStringWithSwaps_Approach1.py`](./Solution1202_SmallestStringWithSwaps_Approach1.py)

#### 📝 Explanation

**Pairs Make Groups**

A pair can be used any number of times, and pairs chain.

So positions that are linked through pairs, directly or through other positions, form a group, and inside a group the letters can be put in any order. The smallest string gives every group its letters in increasing order, from left to right.

**Find the Groups, Hand Out the Letters**

**The standard part: DSU.**
Every index starts as its own group. Each pair joins two groups with , and  returns the root of an index's group: two indices are in one group exactly when they have the same root. Rank and path halving keep the trees low, so both stay fast.

**The twist: every group is a stack.**
The code never stores which indices belong to a group. Each group's letters are sorted with the largest first, so the smallest one is on top. Then the indices go from left to right, and each one takes the top letter of its group.

**Complexity**
Let $$n$$ be the length of  and $$m$$ the number of pairs.

**Time** $$O(n \log n + m \cdot \alpha(n))$$
With rank and path halving, all calls of  and  take $$O((n + m) \cdot \alpha(n))$$, where $$\alpha$$ is the inverse Ackermann function. Sorting the groups takes at most $$O(n \log n)$$, which is reached when all letters are in one group.

**Space** $$O(n)$$

**Bonus: NumPy | Beats 100%**

No DSU and no loop over the pairs. Two tricks replace them.

**1. All pairs at once.**
As before,  is the root of the group of , and here the root is the smallest index of the group. One round has two moves.

**Join.**
Take the two roots of every pair. The larger root joins the smaller one, and a root with several smaller neighbours joins the smallest of them.

**Point.**
Everybody has to point at their new root. The step  replaces "my root" by "my root's root", and it repeats until nothing changes.

A root that is still a root two rounds later has taken in another root in between. So the number of roots with work left at least halves every two rounds, and there are $$O(\log n)$$ rounds.

**2. Two sorts hand out the letters.**
The stable  lists the positions group by group, each group from left to right. The sorted keys list the letters group by group too, each group in increasing order: the group is the high part of a key and the letter is the low part. Both lists go through the groups in the same order, so the first position of a group gets its smallest letter, the second one the next letter.

**Complexity**

**Time** $$O((m + n \log n) \cdot \log n)$$
There are $$O(\log n)$$ rounds. A round looks at every pair once and needs $$O(\log n)$$ steps of , each over $$n$$ indices.

**Space** $$O(n + m)$$

The bound is higher than in the main solution, but every step works on whole arrays in C, so this version is much faster.

_Explanation source: [original post](https://leetcode.com/problems/smallest-string-with-swaps/solutions/8631237/)_

```python
class DSU:
    def __init__(self, n: int):
        self.parent = list(range(n))
        self.rank = [0] * n

    def find(self, x: int) -> int:
        parent = self.parent
        while parent[x] != x:
            parent[x] = x = parent[parent[x]]
        return x

    def union(self, x: int, y: int) -> None:
        x, y = self.find(x), self.find(y)
        if x == y:
            return
        if self.rank[x] < self.rank[y]:
            x, y = y, x
        self.parent[y] = x  # lower tree goes under the higher one
        if self.rank[x] == self.rank[y]:
            self.rank[x] += 1


class Solution1202_SmallestStringWithSwaps_Approach1:
    def smallestStringWithSwaps(self, s: str, pairs: list[list[int]]) -> str:
        dsu = DSU(len(s))
        for x, y in pairs:
            dsu.union(x, y)

        root = list(map(dsu.find, range(len(s))))  # root[i]: the root of i's group
        letters = defaultdict(list)  # letters[root]: the letters of its group
        for r, ch in zip(root, s):
            letters[r].append(ch)
        for chars in letters.values():
            chars.sort(reverse=True)  # the smallest letter ends on top
        return ''.join(letters[r].pop() for r in root)
```

### 🐍 Python 2: God is Great 542 — [`Solution1202_SmallestStringWithSwaps_Approach2.py`](./Solution1202_SmallestStringWithSwaps_Approach2.py)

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

_Explanation source: [original post](https://leetcode.com/problems/smallest-string-with-swaps/solutions/8631376/)_

```python
class UnionFind:
    def __init__(self, size: int):
        self.root = [i for i in range(size)]
        self.rank = [1 for _ in range(size)]

    def find(self, x: int) -> int:
        if x == self.root[x]:
            return x

        self.root[x] = self.find(self.root[x])
        return self.root[x]

    def union(self, x: int, y: int) -> None:
        root_x, root_y = self.find(x), self.find(y)
        if root_x != root_y:
            if self.rank[root_x] > self.rank[root_y]:
                self.root[root_y] = root_x
            elif self.rank[root_x] < self.rank[root_y]:
                self.root[root_x] = root_y
            else:
                self.root[root_y] = root_x
                self.rank[root_x] += 1

    def connected(self, x: int, y: int) -> bool:
        return self.find(x) == self.find(y)

class Solution1202_SmallestStringWithSwaps_Approach2:
    def smallestStringWithSwaps(self, s: str, pairs: List[List[int]]) -> str:
        n = len(s)
        uf = UnionFind(n)
        for x, y in pairs:
            uf.union(x, y)

        alias = defaultdict(list)
        for i in range(n):
            root = uf.find(i)
            alias[root].append(s[i])
        for i in alias:
            alias[i].sort(reverse=True)

        res = []
        for i in range(n):
            res.append(alias[uf.find(i)].pop())

        return ''.join(res)
```

### 🐍 Python 3: 🌟 43ms | Beats 47.98% || Easy Approach || C++, Java, JavaScript, TypeScript, Python3, Go — [`Solution1202_SmallestStringWithSwaps_Approach3.py`](./Solution1202_SmallestStringWithSwaps_Approach3.py)

#### 📝 Explanation

---

**Approach**

1. Use **Union-Find** to group indices that can be connected through swaps.
2. Group the characters and their indices by their component root.
3. Sort the characters in ascending order and the indices in increasing order.
4. Place the sorted characters back into the sorted indices.
5. Return the updated string.

---

_Explanation source: [original post](https://leetcode.com/problems/smallest-string-with-swaps/solutions/8631356/)_

```python
class Solution1202_SmallestStringWithSwaps_Approach3:
    def smallestStringWithSwaps(self, s: str, pairs: list[list[int]]) -> str:
        n = len(s)
        parent = list(range(n))
        rank = [0] * n
        def find(x):
            if parent[x] != x:
                parent[x] = find(parent[x])
            return parent[x]
        def unite(x, y):
            px, py = find(x), find(y)
            if px == py:
                return
            if rank[px] < rank[py]:
                px, py = py, px
            parent[py] = px
            if rank[px] == rank[py]:
                rank[px] += 1
        for a, b in pairs:
            unite(a, b)
        chars = {}
        indices = {}
        for i in range(n):
            root = find(i)
            if root not in chars:
                chars[root] = []
                indices[root] = []
            chars[root].append(s[i])
            indices[root].append(i)
        arr = list(s)
        for root in chars:
            ch = sorted(chars[root])
            idx = sorted(indices[root])
            for i in range(len(ch)):
                arr[idx[i]] = ch[i]
        return ''.join(arr)
```
