[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2157 — Groups of Strings (Python)

## 📖 Problem Statement

You are given a **0-indexed** array of strings `words`. Each string consists of **lowercase English letters** only. No letter occurs more than once in any string of `words`.

Two strings `s1` and `s2` are said to be **connected** if the set of letters of `s2` can be obtained from the set of letters of `s1` by any **one** of the following operations:

  * Adding exactly one letter to the set of the letters of `s1`.
  * Deleting exactly one letter from the set of the letters of `s1`.
  * Replacing exactly one letter from the set of the letters of `s1` with any letter, **including** itself.



The array `words` can be divided into one or more non-intersecting **groups**. A string belongs to a group if any **one** of the following is true:

  * It is connected to **at least one** other string of the group.
  * It is the **only** string present in the group.



Note that the strings in `words` should be grouped in such a manner that a string belonging to a group cannot be connected to a string present in any other group. It can be proved that such an arrangement is always unique.

Return _an array_ `ans` _of size_ `2` _where:_

  * `ans[0]` _is the**maximum number** of groups_ `words` _can be divided into, and_
  * `ans[1]` _is the**size of the largest** group_.



**Example 1:**
    
    
    **Input:** words = ["a","b","ab","cde"]
    **Output:** [2,3]
    **Explanation:**
    - words[0] can be used to obtain words[1] (by replacing 'a' with 'b'), and words[2] (by adding 'b'). So words[0] is connected to words[1] and words[2].
    - words[1] can be used to obtain words[0] (by replacing 'b' with 'a'), and words[2] (by adding 'a'). So words[1] is connected to words[0] and words[2].
    - words[2] can be used to obtain words[0] (by deleting 'b'), and words[1] (by deleting 'a'). So words[2] is connected to words[0] and words[1].
    - words[3] is not connected to any string in words.
    Thus, words can be divided into 2 groups ["a","b","ab"] and ["cde"]. The size of the largest group is 3.  
    

**Example 2:**
    
    
    **Input:** words = ["a","ab","abc"]
    **Output:** [1,3]
    **Explanation:**
    - words[0] is connected to words[1].
    - words[1] is connected to words[0] and words[2].
    - words[2] is connected to words[1].
    Since all strings are connected to each other, they should be grouped together.
    Thus, the size of the largest group is 3.
    

**Constraints:**

  * `1 <= words.length <= 2 * 10^4`
  * `1 <= words[i].length <= 26`
  * `words[i]` consists of lowercase English letters only.
  * No letter occurs more than once in `words[i]`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2157_GroupsOfStrings_Approach1_test.py`](../../../../../../test/python/math_bits/lc_2157_groups_of_strings/Solution2157_GroupsOfStrings_Approach1_test.py) · [`Solution2157_GroupsOfStrings_Approach2_test.py`](../../../../../../test/python/math_bits/lc_2157_groups_of_strings/Solution2157_GroupsOfStrings_Approach2_test.py)

### 🐍 Python 1: 🚀 TS RECORD SPEED. Bitmask DFS for Groups of Strings. Beats 100%🏆| Hash Table Inspired — [`Solution2157_GroupsOfStrings_Approach1.py`](./Solution2157_GroupsOfStrings_Approach1.py)

#### 📝 Explanation

**Intuition**

Each word can be represented as a **bitmask** (an integer where each of the 26 bits corresponds to a letter of the alphabet: 1 if the letter is present, 0 if not).
Example:
- `"a"` → `000...001`
- `"b"` → `000...010`
- `"ab"` → `000...011`

With this representation, the operations become very simple:
- Add a letter → turn on one bit.
- Remove a letter → turn off one bit.
- Replace a letter → turn off one bit and turn on another.

Thus, instead of working with strings, we work with integers and bit operations, turning the problem into finding **connected components** in a graph where nodes are masks and edges are one-bit transformations.

---

**Approach**

1. Convert every word into a 26-bit mask.
2. Store frequencies of masks in a map (so duplicates are merged into one node).
3. Traverse the graph using **DFS**:
   - From a mask, generate neighbors by:
     - Removing one letter → `mask ^ (1 << i)`
     - Adding one letter → `mask | (1 << i)`
     - Replacing one letter → `(mask ^ (1 << i)) | (1 << j)`
   - Only continue traversal if the neighbor mask exists in the map and has not been visited.
4. For each connected component, compute its total size by summing counts of its masks.
5. The number of groups = number of connected components.
6. The size of the largest group = maximum size among components.

---

**Complexity**

- Time complexity:
  - Building masks: $$O(n · L)$$, where $$L ≤ 26$$.
  - DFS traversal: for each mask we may try up to $$26^2$$ neighbors, but only existing ones matter.
  - Overall: $$O(n · 26^2)$$ in the worst case, but very fast in practice due to constant-time bit operations.

- Space complexity:
  - Storing masks, counts, and visited set: $$O(n)$$.

_Explanation source: [original post](https://leetcode.com/problems/groups-of-strings/solutions/7104470/)_

```python
class Solution2157_GroupsOfStrings_Approach1:
    def groupStrings(self, words: List[str]) -> List[int]:
        def to_mask(word: str) -> int:
            mask = 0
            for char in word:
                mask |= 1 << (ord(char) - ord("a"))
            return mask

        masks = [to_mask(w) for w in words]
        mask_count = Counter(masks)
        visited = set()

        def dfs(cur: int) -> int:
            stack = [cur]
            size = 0
            while stack:
                node = stack.pop()
                if node in visited:
                    continue
                visited.add(node)
                size += mask_count[node]

                for i in range(26):
                    if node & (1 << i):
                        neighbor = node ^ (1 << i)
                        if neighbor in mask_count and neighbor not in visited:
                            stack.append(neighbor)
                for i in range(26):
                    if not (node & (1 << i)):
                        neighbor = node | (1 << i)
                        if neighbor in mask_count and neighbor not in visited:
                            stack.append(neighbor)
                for i in range(26):
                    if node & (1 << i):
                        for j in range(26):
                            if not (node & (1 << j)):
                                neighbor = (node ^ (1 << i)) | (1 << j)
                                if neighbor in mask_count and neighbor not in visited:
                                    stack.append(neighbor)
            return size

        groups, max_group = 0, 0
        for m in mask_count:
            if m not in visited:
                groups += 1
                max_group = max(max_group, dfs(m))

        return [groups, max_group]
```

### 🐍 Python 2: Python3 Solution: Bitmask + DSU — [`Solution2157_GroupsOfStrings_Approach2.py`](./Solution2157_GroupsOfStrings_Approach2.py)

#### 📝 Explanation

**Intuition**

When we see the word "groups", we immediately think of DSU. We want to group together connected words.

**Approach**

We start by making a hashmap of $word: index$ pairs, so that if two words are connected, we can look them up in the dictionary in O(1) time and run DSU union on the two indices.

We find each possible add/delete mask for every bitmask, and if that new mask is in our hashmap, we union the two indices while keeping track of the number of groups in our DSU.

Then, we do the same with replace.

In the end, our DSU will keep track of the number of groups and we also keep track of size, so we can return max(dsu.size).

**Complexity**

- Time complexity:
$$O(n * 26 * 26)$$

- Space complexity:
$$O(n)$$

_Explanation source: [original post](https://leetcode.com/problems/groups-of-strings/solutions/7301416/)_

```python
class DSU: 
    def __init__(self, n: int) -> None: 
        self.parent = list(range(n))
        self.size = [1] * n
        self.num_groups = n

    def find(self, i: int) -> int: 
        if self.parent[i] == i: 
            return i

        self.parent[i] = self.find(self.parent[i])
        return self.parent[i]

    def union(self, i: int, j: int) -> bool: 
        root_i = self.find(i)
        root_j = self.find(j)

        if root_i == root_j: 
            return False

        if self.size[root_i] > self.size[root_j]:
            self.parent[root_j] = root_i
            self.size[root_i] += self.size[root_j]
        else: 
            self.parent[root_i] = root_j
            self.size[root_j] += self.size[root_i]

        return True

class Solution2157_GroupsOfStrings_Approach2:
    def groupStrings(self, words: List[str]) -> List[int]:
        mask_to_idx = {}

        dsu = DSU(len(words))

        def get_mask(word: str) -> int: 
            mask = 0
            for ch in word: 
                bit_position = ord(ch) - ord('a')
                mask = mask | 1 << bit_position

            return mask

        for i in range(len(words)):
            mask = get_mask(words[i]) 

            if mask in mask_to_idx: 
                if dsu.union(i, mask_to_idx[mask]):
                    dsu.num_groups -= 1
            else: 
                mask_to_idx[mask] = i

        for original_mask, i in mask_to_idx.items(): 
            for j in range(26):
                if (original_mask & (1 << j)) == 0:
                    neighbor_mask = original_mask | (1 << j)

                    if neighbor_mask in mask_to_idx:
                        if dsu.union(i, mask_to_idx[neighbor_mask]):
                            dsu.num_groups -= 1

            for j in range(26):
                if (original_mask & (1 << j)) != 0:
                    neighbor_mask = original_mask ^ (1 << j)

                    if neighbor_mask in mask_to_idx:
                        if dsu.union(i, mask_to_idx[neighbor_mask]):
                            dsu.num_groups -= 1

            for j in range(26):
                if (original_mask & (1 << j)) != 0:
                    for k in range(26):
                        if (original_mask & (1 << k)) == 0:
                            neighbor_mask = (original_mask ^ (1 << j)) | (1 << k)

                            if neighbor_mask in mask_to_idx:
                                if dsu.union(i, mask_to_idx[neighbor_mask]):
                                    dsu.num_groups -= 1    

        return [dsu.num_groups, max(dsu.size)]
```
