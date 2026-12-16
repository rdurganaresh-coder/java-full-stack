<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #212 — Word Search II

### *Trees & Tries · Array, String, Backtracking, Trie, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#212** | 🔴 Hard | Array, String, Backtracking, Trie, Matrix | [`Solution0212_WordSearchIi.java`](./Solution0212_WordSearchIi.java) | [Open Problem](https://leetcode.com/problems/word-search-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an `m x n` `board` of characters and a list of strings `words`, return _all words on the board_.

Each word must be constructed from letters of sequentially adjacent cells, where **adjacent cells** are horizontally or vertically neighboring. The same letter cell may not be used more than once in a word.

**Example 1:**

![](./images/lc_0212_word_search_ii_img1.jpg)
    
    
    **Input:** board = [["o","a","a","n"],["e","t","a","e"],["i","h","k","r"],["i","f","l","v"]], words = ["oath","pea","eat","rain"]
    **Output:** ["eat","oath"]
    

**Example 2:**

![](./images/lc_0212_word_search_ii_img2.jpg)
    
    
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

## ☕ Java Solutions

### 💡 Approach 1: NeetCode Optimal Java — [`Solution0212_WordSearchIi.java`](./Solution0212_WordSearchIi.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

<h2>Backtracking + Trie</h2>
<hr>

Intuitively, start from every cell and try to build a word in the dictionary. `Backtracking (dfs)` is the powerful way to exhaust every possible ways. Apparently, we need to do `pruning` when current character is not in any word.

1. How do we instantly know the current character is invalid? `HashMap`?
2. How do we instantly know what\'s the next valid character? `LinkedList`?
3. But the next character can be chosen from a list of characters. `"Mutil-LinkedList"`?

Combing them, `Trie` is the natural choice. Notice that:

1. `TrieNode` is all we need. `search` and `startsWith` are useless.
2. No need to store character at TrieNode. `c.next[i] != null` is enough.
3. Never use `c1 + c2 + c3`. Use `StringBuilder`.
4. No need to use `O(n^2)` extra space `visited[m][n].`
5. No need to use `StringBuilder`. Storing `word` itself at leaf node is enough.
6. No need to use `HashSet` to de-duplicate. Use "one time search" trie.

For more explanations, check out [dietpepsi\'s blog][1].

<hr>
<h2>Code Optimization</h2>
<hr>

UPDATE: Thanks to @dietpepsi we further improved from `17ms` to `15ms`.

1. `59ms`: Use `search` and `startsWith` in Trie class like [this popular solution.][2]
2. `33ms`: Remove Trie class which unnecessarily starts from `root` in every `dfs` call.
3. `30ms`: Use `w.toCharArray()` instead of `w.charAt(i)`.
4. `22ms`: Use `StringBuilder` instead of `c1 + c2 + c3`.
5. `20ms`: Remove `StringBuilder` completely by storing `word` instead of `boolean` in TrieNode.
6. `20ms`: Remove `visited[m][n]` completely by modifying `board[i][j] = \'#\'` directly.
7. `18ms`: check validity, e.g., `if(i > 0) dfs(...)`, before going to the next `dfs`.
8. `17ms`: De-duplicate `c - a` with one variable `i`.
9. `15ms`: Remove `HashSet` completely. dietpepsi\'s idea is awesome.

The final run time is `15ms`. Hope it helps!

<hr>

    public List<String> findWords(char[][] board, String[] words) {
        List<String> res = new ArrayList<>();
        TrieNode root = buildTrie(words);
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                dfs (board, i, j, root, res);
            }
        }
        return res;
    }

    public void dfs(char[][] board, int i, int j, TrieNode p, List<String> res) {
        char c = board[i][j];
        if (c == \'#\' || p.next[c - \'a\'] == null) return;
        p = p.next[c - \'a\'];
        if (p.word != null) {   // found one
            res.add(p.word);
            p.word = null;     // de-duplicate
        }

        board[i][j] = \'#\';
        if (i > 0) dfs(board, i - 1, j ,p, res);
        if (j > 0) dfs(board, i, j - 1, p, res);
        if (i < board.length - 1) dfs(board, i + 1, j, p, res);
        if (j < board[0].length - 1) dfs(board, i, j + 1, p, res);
        board[i][j] = c;
    }

    public TrieNode buildTrie(String[] words) {
        TrieNode root = new TrieNode();
        for (String w : words) {
            TrieNode p = root;
            for (char c : w.toCharArray()) {
                int i = c - \'a\';
                if (p.next[i] == null) p.next[i] = new TrieNode();
                p = p.next[i];
           }
           p.word = w;
        }
        return root;
    }

    class TrieNode {
        TrieNode[] next = new TrieNode[26];
        String word;
    }

**Interview Friendly Version**

As many folks asked, also attached my go-to version without many well thought optimizations. This version may be better for a quick solution in an interview.

  [1]: http://algobox.org/word-search-ii/
  [2]: https://leetcode.com/discuss/36337/my-simple-and-clean-java-code-using-dfs-and-trie

_Explanation source: [original post](https://leetcode.com/problems/word-search-ii/solutions/59780/)_

```java
import java.util.*;

public class Solution0212_WordSearchIi {

    private static int COLS;
    private static int ROWS;
    private Trie currentTrie;

    public List<String> findWords(char[][] board, String[] words) {
        Trie root = new Trie();
        for (String word : words) {
            root.addWord(word);
        }

        ROWS = board.length;
        COLS = board[0].length;
        HashSet<String> res = new HashSet<>();
        HashSet<String> visit = new HashSet<>();

        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                dfs(r, c, root, "", res, visit, board, root);
            }
        }
        return new ArrayList<>(res);
    }

    public void dfs(
        int r,
        int c,
        Trie node,
        String word,
        HashSet<String> res,
        HashSet<String> visit,
        char[][] board,
        Trie root
    ) {
        if (
            r < 0 ||
            c < 0 ||
            r == ROWS ||
            c == COLS ||
            !node.children.containsKey(board[r][c]) ||
            node.children.get(board[r][c]).refs < 1 ||
            visit.contains(r + "-" + c)
        ) {
            return;
        }

        visit.add(r + "-" + c);
        node = node.children.get(board[r][c]);
        word += board[r][c];
        if (node.isWord) {
            node.isWord = false;
            res.add(word);
            root.removeWord(word);
        }

        dfs(r + 1, c, node, word, res, visit, board, root);
        dfs(r - 1, c, node, word, res, visit, board, root);
        dfs(r, c + 1, node, word, res, visit, board, root);
        dfs(r, c - 1, node, word, res, visit, board, root);
        visit.remove(r + "-" + c);
    }

    class Trie {

        public HashMap<Character, Trie> children;
        public boolean isWord;
        public int refs = 0;

        public Trie() {
            children = new HashMap<>();
        }

        public void addWord(String word) {
            currentTrie = this;
            currentTrie.refs += 1;
            for (int i = 0; i < word.length(); i++) {
                char currentCharacter = word.charAt(i);
                if (!currentTrie.children.containsKey(currentCharacter)) {
                    currentTrie.children.put(currentCharacter, new Trie());
                }
                currentTrie = currentTrie.children.get(currentCharacter);
                currentTrie.refs += 1;
            }
            currentTrie.isWord = true;
        }

        public void removeWord(String word) {
            currentTrie = this;
            currentTrie.refs -= 1;
            for (int i = 0; i < word.length(); i++) {
                char currentCharacter = word.charAt(i);
                if (currentTrie.children.containsKey(currentCharacter)) {
                    currentTrie = currentTrie.children.get(currentCharacter);
                    currentTrie.refs -= 1;
                }
            }
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0212_WordSearchIiTest.java`](../../../../../../test/java/leetcode/trees/lc_0212_word_search_ii/java/Solution0212_WordSearchIiTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
