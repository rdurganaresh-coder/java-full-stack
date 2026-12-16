[← Back to Trees & Tries](../../README.md)

# 🧩 #3093 — Longest Common Suffix Queries (Python)

## 📖 Problem Statement

You are given two arrays of strings `wordsContainer` and `wordsQuery`.

For each `wordsQuery[i]`, you need to find a string from `wordsContainer` that has the **longest common suffix** with `wordsQuery[i]`. If there are two or more strings in `wordsContainer` that share the longest common suffix, find the string that is the **smallest** in length. If there are two or more such strings that have the **same** smallest length, find the one that occurred **earlier** in `wordsContainer`.

Return _an array of integers_`ans` _, where_`ans[i]`_is the index of the string in_`wordsContainer` _that has the**longest common suffix** with _`wordsQuery[i]`_._

**Example 1:**

**Input:** wordsContainer = ["abcd","bcd","xbcd"], wordsQuery = ["cd","bcd","xyz"]

**Output:** [1,1,1]

**Explanation:**

Let's look at each `wordsQuery[i]` separately:

  * For `wordsQuery[0] = "cd"`, strings from `wordsContainer` that share the longest common suffix `"cd"` are at indices 0, 1, and 2. Among these, the answer is the string at index 1 because it has the shortest length of 3.
  * For `wordsQuery[1] = "bcd"`, strings from `wordsContainer` that share the longest common suffix `"bcd"` are at indices 0, 1, and 2. Among these, the answer is the string at index 1 because it has the shortest length of 3.
  * For `wordsQuery[2] = "xyz"`, there is no string from `wordsContainer` that shares a common suffix. Hence the longest common suffix is `""`, that is shared with strings at index 0, 1, and 2. Among these, the answer is the string at index 1 because it has the shortest length of 3.



**Example 2:**

**Input:** wordsContainer = ["abcdefgh","poiuygh","ghghgh"], wordsQuery = ["gh","acbfgh","acbfegh"]

**Output:** [2,0,2]

**Explanation:**

Let's look at each `wordsQuery[i]` separately:

  * For `wordsQuery[0] = "gh"`, strings from `wordsContainer` that share the longest common suffix `"gh"` are at indices 0, 1, and 2. Among these, the answer is the string at index 2 because it has the shortest length of 6.
  * For `wordsQuery[1] = "acbfgh"`, only the string at index 0 shares the longest common suffix `"fgh"`. Hence it is the answer, even though the string at index 2 is shorter.
  * For `wordsQuery[2] = "acbfegh"`, strings from `wordsContainer` that share the longest common suffix `"gh"` are at indices 0, 1, and 2. Among these, the answer is the string at index 2 because it has the shortest length of 6.



**Constraints:**

  * `1 <= wordsContainer.length, wordsQuery.length <= 10^4`
  * `1 <= wordsContainer[i].length <= 5 * 10^3`
  * `1 <= wordsQuery[i].length <= 5 * 10^3`
  * `wordsContainer[i]` consists only of lowercase English letters.
  * `wordsQuery[i]` consists only of lowercase English letters.
  * Sum of `wordsContainer[i].length` is at most `5 * 10^5`.
  * Sum of `wordsQuery[i].length` is at most `5 * 10^5`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3093_LongestCommonSuffixQueries_Approach1_test.py`](../../../../../../test/python/trees/lc_3093_longest_common_suffix_queries/Solution3093_LongestCommonSuffixQueries_Approach1_test.py) · [`Solution3093_LongestCommonSuffixQueries_Approach2_test.py`](../../../../../../test/python/trees/lc_3093_longest_common_suffix_queries/Solution3093_LongestCommonSuffixQueries_Approach2_test.py) · [`Solution3093_LongestCommonSuffixQueries_Approach3_test.py`](../../../../../../test/python/trees/lc_3093_longest_common_suffix_queries/Solution3093_LongestCommonSuffixQueries_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3093_LongestCommonSuffixQueries_Approach1.py`](./Solution3093_LongestCommonSuffixQueries_Approach1.py)

```python
class TrieNode:
    def __init__(self):
        self.children = {}
        self.min_len = float("inf")
        self.idx = float("inf")


class Trie:
    def __init__(self):
        self.root = TrieNode()

    def insert(self, s: str, idx: int):
        node = self.root
        if len(s) < node.min_len:
            node.min_len = len(s)
            node.idx = idx

        for ch in s:
            c = ch
            if c not in node.children:
                node.children[c] = TrieNode()
            node = node.children[c]

            if len(s) < node.min_len:
                node.min_len = len(s)
                node.idx = idx

    def query(self, s: str) -> int:
        node = self.root

        for ch in s:
            if ch in node.children:
                node = node.children[ch]
            else:
                break

        return node.idx


class Solution3093_LongestCommonSuffixQueries_Approach1:
    def stringIndices(
        self, wordsContainer: List[str], wordsQuery: List[str]
    ) -> List[int]:
        trie = Trie()

        for i, word in enumerate(wordsContainer):
            reversed_word = word[::-1]
            trie.insert(reversed_word, i)

        res = []
        for query in wordsQuery:
            reversed_query = query[::-1]
            res.append(trie.query(reversed_query))

        return res
```

### 🐍 Python 2: 351ms | Beats 92.59% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution3093_LongestCommonSuffixQueries_Approach2.py`](./Solution3093_LongestCommonSuffixQueries_Approach2.py)

#### 📝 Explanation

---

**Approach**

My strategy is to build a highly optimized Trie where every single node keeps track of the "best" container string index that passes through it.

First, I initialize a root node. This root node will keep track of the absolute best string in the entire container, which acts as our fallback answer if a query matches nothing at all.

Then, I loop through the container strings. For each string, I traverse it backwards character by character. If a character path does not exist in the tree, I create a new node. As I step into each node, I check if the current string is "better" (shorter length, or same length but earlier index) than the string that currently owns that node. If it is, I update the node's record.

Finally, I process the queries. For each query, I traverse it backwards. I walk down the Trie following the characters until I hit a dead end. The node where I stop already contains the pre-computed index of the best possible answer. I grab that index and move to the next query.

---

_Explanation source: [original post](https://leetcode.com/problems/longest-common-suffix-queries/solutions/8298054/)_

```python
class TrieNode:
    __slots__ = ['children', 'bestLen', 'bestIdx']

    def __init__(self):
        self.children = {}
        self.bestLen = float('inf')
        self.bestIdx = float('inf')

class Solution3093_LongestCommonSuffixQueries_Approach2:
    def stringIndices(self, wordsContainer: List[str], wordsQuery: List[str]) -> List[int]:
        root = TrieNode()

        for i, word in enumerate(wordsContainer):
            n = len(word)
            curr = root

            if n < curr.bestLen or (n == curr.bestLen and i < curr.bestIdx):
                curr.bestLen = n
                curr.bestIdx = i

            for char in reversed(word):
                if char not in curr.children:
                    curr.children[char] = TrieNode()

                curr = curr.children[char]

                if n < curr.bestLen or (n == curr.bestLen and i < curr.bestIdx):
                    curr.bestLen = n
                    curr.bestIdx = i

        ans = []

        for query in wordsQuery:
            curr = root

            for char in reversed(query):
                if char not in curr.children:
                    break
                curr = curr.children[char]

            ans.append(curr.bestIdx)

        return ans
```

### 🐍 Python 3: Reverse Trie for Longest Common Suffix | Index based Trie implementation |video solution available — [`Solution3093_LongestCommonSuffixQueries_Approach3.py`](./Solution3093_LongestCommonSuffixQueries_Approach3.py)

#### 📝 Explanation

**Intuition**

Steps:
1. We need to find the longest common suffix for every query string with the container strings.
2. Since this is a string matching problem, Trie is a natural choice because Trie helps us efficiently match characters one by one.
But Trie is designed for prefix matching, not suffix matching.
3. So we reverse all strings.
   Example:
   "abcd" → "dcba"
   "xbcd" → "dcbx"
4. After reversing:
   * common suffix becomes common prefix
   * so the problem now becomes: "Find the longest common prefix"
5. We build a Trie using all reversed container strings.
6. At every Trie node we store:
   * the index of the smallest length word passing through that node
   * if lengths are equal, store the earlier index
7. Why do we store answer at every node?
   Because while processing a query:
   * traversal may stop midway
   * the current node represents the longest matched suffix
   * so the best answer for that suffix should already be stored there
8. We also update the root node.
   This handles the case where:
   * no suffix matches at all
   * common suffix becomes ""
9. For every query:
    * reverse the query
    * traverse the Trie character by character
    * stop when path breaks
    * return the stored index of the last valid node
10. To avoid MLE:
    * instead of pointer based Trie
    * we use index based Trie with vector<Node>
11. In this implementation:
    * child[c] stores the index of the next node
    * nodes are stored continuously inside a vector
    * this avoids pointer overhead and heap fragmentation
    *
Time Complexity: O(N + M)

where:
* N = total characters in wordsContainer
* M = total characters in wordsQuery

Space Complexity: O(N)

_Explanation source: [original post](https://leetcode.com/problems/longest-common-suffix-queries/solutions/8298115/)_

```python
class Node:
    def __init__(self):
        self.child = [-1] * 26
        self.idx = -1

class Solution3093_LongestCommonSuffixQueries_Approach3:
    # update best index according to:
    # 1. smaller length
    # 2. earlier index
    def updateIndex(self,storedIdx,newIdx,wordsContainer):
        if storedIdx == -1:
            return newIdx

        oldLen = len(wordsContainer[storedIdx])
        newLen = len(wordsContainer[newIdx])

        if newLen < oldLen:
            return newIdx

        if newLen == oldLen and newIdx < storedIdx:
            return newIdx

        return storedIdx

    def stringIndices(self, wordsContainer: List[str], wordsQuery: List[str]) -> List[int]:
        trie = [Node()]  # root node

        # build reverse trie
        for i in range(len(wordsContainer)):
            word = wordsContainer[i][::-1]

            node = 0

            # update root answer
            trie[node].idx = self.updateIndex(trie[node].idx,i,wordsContainer)

            for ch in word:
                c = ord(ch) - ord('a')

                if trie[node].child[c] == -1:
                    trie[node].child[c] = len(trie)
                    trie.append(Node())

                node = trie[node].child[c]

                trie[node].idx = self.updateIndex(trie[node].idx,i,wordsContainer)

        ans = []

        # process queries
        for query in wordsQuery:
            query = query[::-1]

            node = 0

            for ch in query:
                c = ord(ch) - ord('a')

                if trie[node].child[c] == -1:
                    break

                node = trie[node].child[c]

            ans.append(trie[node].idx)

        return ans
```
