[← Back to Trees & Tries](../../README.md)

# 🧩 #212 — Word Search II (Python)

## 📖 Problem Statement

Given an `m x n` `board` of characters and a list of strings `words`, return _all words on the board_.

Each word must be constructed from letters of sequentially adjacent cells, where **adjacent cells** are horizontally or vertically neighboring. The same letter cell may not be used more than once in a word.

**Example 1:**

![](../java/images/lc_0212_word_search_ii_img1.jpg)
    
    
    **Input:** board = [["o","a","a","n"],["e","t","a","e"],["i","h","k","r"],["i","f","l","v"]], words = ["oath","pea","eat","rain"]
    **Output:** ["eat","oath"]
    

**Example 2:**

![](../java/images/lc_0212_word_search_ii_img2.jpg)
    
    
    **Input:** board = [["a","b"],["c","d"]], words = ["abcb"]
    **Output:** []
    

**Constraints:**

  * `m == board.length`
  * `n == board[i].length`
  * `1 <= m, n <= 12`
  * `board[i][j]` is a lowercase English letter.
  * `1 <= words.length <= 3 * 10^4`
  * `1 <= words[i].length <= 10`
  * `words[i]` consists of lowercase English letters.
  * All the strings of `words` are unique.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0212_WordSearchIi_Approach1_test.py`](../../../../../../test/python/trees/lc_0212_word_search_ii/Solution0212_WordSearchIi_Approach1_test.py) · [`Solution0212_WordSearchIi_Approach2_test.py`](../../../../../../test/python/trees/lc_0212_word_search_ii/Solution0212_WordSearchIi_Approach2_test.py)

### 🐍 Python 1: Simple | Logic Based | DFS + Trie + Backtracking — [`Solution0212_WordSearchIi_Approach1.py`](./Solution0212_WordSearchIi_Approach1.py)

#### 📝 Explanation

**Runtime**

**High-level idea**

- Build a Trie(Tree node) from all words listed

- For every cell in the board, do DFS:

    - Walk along the board following Trie edges (characters)

    - When a Trie node marks a complete word, record that word

    - Use a visited mark so a cell is not reused in the same path

    - Backtrack after exploring neighbors

    - Optionally prune empty Trie branches to speed up later searches

**Summary**

_Explanation source: [original post](https://leetcode.com/problems/word-search-ii/solutions/7367107/)_

```python
class TrieNode:
    def __init__(self):
        self.children = {}
        self.is_end_of_word = False

class Trie:
    def __init__(self):
        self.root = TrieNode()

    def insert(self, word):
        node = self.root
        for char in word:
            if char not in node.children:
                node.children[char] = TrieNode()
            node = node.children[char]
        node.is_end_of_word = True

class Solution0212_WordSearchIi_Approach1:
    def findWords(self, board, words):
        trie = Trie()
        for word in words:
            trie.insert(word)

        self.result = set()
        self.rows, self.cols = len(board), len(board[0])
        self.visited = set()

        def backtrack(r, c, node, path):
            if node.is_end_of_word:
                self.result.add(path)
                node.is_end_of_word = False 

            self.visited.add((r, c))
            for dr, dc in [(0, 1), (1, 0), (0, -1), (-1, 0)]:  
                new_r, new_c = r + dr, c + dc
                if 0 <= new_r < self.rows and 0 <= new_c < self.cols and (new_r, new_c) not in self.visited:
                    next_char = board[new_r][new_c]
                    if next_char in node.children:
                        backtrack(new_r, new_c, node.children[next_char], path + next_char)

            self.visited.remove((r, c))

        for r in range(self.rows):
            for c in range(self.cols):
                start_char = board[r][c]
                if start_char in trie.root.children:
                    backtrack(r, c, trie.root.children[start_char], start_char)

        return list(self.result)
```

### 🐍 Python 2: NeetCode Python — [`Solution0212_WordSearchIi_Approach2.py`](./Solution0212_WordSearchIi_Approach2.py)

```python
class TrieNode:
    def __init__(self):
        self.children = {}
        self.isWord = False
        self.refs = 0

    def addWord(self, word):
        cur = self
        cur.refs += 1
        for c in word:
            if c not in cur.children:
                cur.children[c] = TrieNode()
            cur = cur.children[c]
            cur.refs += 1
        cur.isWord = True

    def removeWord(self, word):
        cur = self
        cur.refs -= 1
        for c in word:
            if c in cur.children:
                cur = cur.children[c]
                cur.refs -= 1


class Solution0212_WordSearchIi_Approach2:
    def findWords(self, board: List[List[str]], words: List[str]) -> List[str]:
        root = TrieNode()
        for w in words:
            root.addWord(w)

        ROWS, COLS = len(board), len(board[0])
        res, visit = set(), set()

        def dfs(r, c, node, word):
            if (
                r not in range(ROWS) 
                or c not in range(COLS)
                or board[r][c] not in node.children
                or node.children[board[r][c]].refs < 1
                or (r, c) in visit
            ):
                return

            visit.add((r, c))
            node = node.children[board[r][c]]
            word += board[r][c]
            if node.isWord:
                node.isWord = False
                res.add(word)
                root.removeWord(word)

            dfs(r + 1, c, node, word)
            dfs(r - 1, c, node, word)
            dfs(r, c + 1, node, word)
            dfs(r, c - 1, node, word)
            visit.remove((r, c))

        for r in range(ROWS):
            for c in range(COLS):
                dfs(r, c, root, "")

        return list(res)
```
