<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #720 — Longest Word in Dictionary

### *Trees & Tries · Array, Hash Table, String, Trie, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#720** | 🟡 Medium | Array, Hash Table, String, Trie, Sorting | [`Solution0720_LongestWordInDictionary_Approach1.java`](./Solution0720_LongestWordInDictionary_Approach1.java) · [`Solution0720_LongestWordInDictionary_Approach2.java`](./Solution0720_LongestWordInDictionary_Approach2.java) · [`Solution0720_LongestWordInDictionary_Approach3.java`](./Solution0720_LongestWordInDictionary_Approach3.java) | [Open Problem](https://leetcode.com/problems/longest-word-in-dictionary/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array of strings `words` representing an English Dictionary, return _the longest word in_ `words` _that can be built one character at a time by other words in_ `words`.

If there is more than one possible answer, return the longest word with the smallest lexicographical order. If there is no answer, return the empty string.

Note that the word should be built from left to right with each additional character being added to the end of a previous word. 

**Example 1:**
    
    
    **Input:** words = ["w","wo","wor","worl","world"]
    **Output:** "world"
    **Explanation:** The word "world" can be built one character at a time by "w", "wo", "wor", and "worl".
    

**Example 2:**
    
    
    **Input:** words = ["a","banana","app","appl","ap","apply","apple"]
    **Output:** "apple"
    **Explanation:** Both "apply" and "apple" can be built from other words in the dictionary. However, "apple" is lexicographically smaller than "apply".
    

**Constraints:**

  * `1 <= words.length <= 1000`
  * `1 <= words[i].length <= 30`
  * `words[i]` consists of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0720_LongestWordInDictionary_Approach1.java`](./Solution0720_LongestWordInDictionary_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

We will use `Trie`, also called `Prefix tree`, structure to solve the problem.
If you don\'t know what the `Trie` is, then complete this problem first https://leetcode.com/problems/implement-trie-prefix-tree/

First of all, let\'s define our node of tree:

\tclass TreeNode {
\t\tTreeNode[] children = new TreeNode[26];
\t\tString word;

\t\tTreeNode () {}
\t}

As said in constraints, words contains lowercase letters only; That\'s why we can simply use array `TreeNode[26]` to store node children. To compute the index we will use next trick - `index = character - \'a\'`.
We need to, somehow, check is the node represents a word. So, let\'s store in each `TreeNode` field `word`. If node is representing the word, then value of word will be in the field `word`, otherwise field will be empty.

How to insert a word into our `Trie`? - Using `current` as pointer of node. If `current` don\'t have `character` in his children, just put new `TreeNode` to `current` children.
We have to put word character by character into Tree. There are 2 cases:
- 1) We already have the character -  just set `current` to `current.children[c - \'a\']`
- 2) We don\'t have the character yet - put it into `current.children` and then set `current` to `current.children[c - \'a\']`

At the end of inserting operation we need to take node, represanting the last character of a word, and set it `word` field to whole word.

The code below insert word into our `Trie`:

\tprivate void insert(String word) {
\t\tTreeNode current = root;
\t\tfor (char c : word.toCharArray()) {
\t\t\tif (current.children[c - \'a\'] == null)
\t\t\t\tcurrent.children[c - \'a\'] = new TreeNode();
\t\t\tcurrent = current.children[c - \'a\'];
\t\t}
\t\tcurrent.word = word;
\t}

As we defined our `TreeNode` and `insert` function, let\'s fill it by all words, we have in input:

\tfor (String w : words)
\t\t\t\tinsert(w);

Now we have all words in our `Trie` and just have to iterate over the whole tree and find the longest word.
We will use `Depth-First Search` to iterate over it.
As said in the problem defenition, we should build each word `character by character`. It means, if we have character, which isn\'t word - we should stop `DFS` for this branch of our `Trie`.
If current `TreeNode` have word - then check is it the longest word, we are looking for.

Next code describes `DFS`, looking for the longest word:

\tprivate void dfs(TreeNode node) {
\t\tif (node == null)
\t\t\treturn;

\t\tif (node.word != null) {
\t\t\tif (node.word.length() > result.length())
\t\t\t\tresult = node.word;
\t\t\telse if (node.word.length() == result.length() && node.word.compareTo(result) < 0)
\t\t\t\tresult = node.word;
\t\t}

\t\tfor (TreeNode child : node.children)
\t\t\tif (child != null && child.word != null)
\t\t\t\tdfs(child);
\t}

Enjoy ;)
The whole solution:

\tclass Solution {
\t\tprivate TreeNode root;
\t\tprivate String result = "";

\t\tpublic String longestWord(String[] words) {
\t\t\troot = new TreeNode();

\t\t\tfor (String w : words)
\t\t\t\tinsert(w);

\t\t\tdfs(root);

\t\t\treturn result;
\t\t}

\t\tprivate void dfs(TreeNode node) {
\t\t\tif (node == null)
\t\t\t\treturn;

\t\t\tif (node.word != null) {
\t\t\t\tif (node.word.length() > result.length())
\t\t\t\t\tresult = node.word;
\t\t\t\telse if (node.word.length() == result.length() && node.word.compareTo(result) < 0)
\t\t\t\t\tresult = node.word;
\t\t\t}

\t\t\tfor (TreeNode child : node.children)
\t\t\t\tif (child != null && child.word != null)
\t\t\t\t\tdfs(child);
\t\t}

\t\tprivate void insert(String word) {
\t\t\tTreeNode current = root;
\t\t\tfor (char c : word.toCharArray()) {
\t\t\t\tif (current.children[c - \'a\'] == null)
\t\t\t\t\tcurrent.children[c - \'a\'] = new TreeNode();
\t\t\t\tcurrent = current.children[c - \'a\'];
\t\t\t}
\t\t\tcurrent.word = word;
\t\t}

\t}

\tclass TreeNode {
\t\tTreeNode[] children = new TreeNode[26];
\t\tString word;

\t\tTreeNode () {}
\t}

_Explanation source: [original post](https://leetcode.com/problems/longest-word-in-dictionary/solutions/634793/)_

```java
import java.util.*;

public class Solution0720_LongestWordInDictionary_Approach1 {
    public String longestWord(String[] words) {
        String ans = "";
        Set<String> wordset = new HashSet();
        for (String word: words) {
            wordset.add(word);
        }
        for (String word: words) {
            if (word.length() > ans.length() ||
                    word.length() == ans.length() && word.compareTo(ans) < 0) {
                boolean good = true;
                for (int k = 1; k < word.length(); ++k) {
                    if (!wordset.contains(word.substring(0, k))) {
                        good = false;
                        break;
                    }
                }
                if (good) {
                    ans = word;
                }
            }    
        }
        return ans;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0720_LongestWordInDictionary_Approach2.java`](./Solution0720_LongestWordInDictionary_Approach2.java)

```java
import java.util.*;

public class Solution0720_LongestWordInDictionary_Approach2 {
    public String longestWord(String[] words) {
        Set<String> wordset = new HashSet();
        for (String word: words) {
            wordset.add(word);
        }
        Arrays.sort(words, (a, b) -> a.length() == b.length()
                    ? a.compareTo(b) : b.length() - a.length());
        for (String word: words) {
            boolean good = true;
            for (int k = 1; k < word.length(); ++k) {
                if (!wordset.contains(word.substring(0, k))) {
                    good = false;
                    break;
                }
            }
            if (good) {
                return word;
            }
        }

        return "";
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution0720_LongestWordInDictionary_Approach3.java`](./Solution0720_LongestWordInDictionary_Approach3.java)

```java
import java.util.*;

public class Solution0720_LongestWordInDictionary_Approach3 {
    public String longestWord(String[] words) {
        Trie trie = new Trie();
        int index = 0;
        for (String word: words) {
            trie.insert(word, ++index); //indexed by 1
        }
        trie.words = words;
        return trie.dfs();
    }
}
class Node {
    char c;
    HashMap<Character, Node> children = new HashMap();
    int end;
    public Node(char c){
        this.c = c;
    }
}

class Trie {
    Node root;
    String[] words;
    public Trie() {
        root = new Node('0');
    }

    public void insert(String word, int index) {
        Node cur = root;
        for (char c: word.toCharArray()) {
            cur.children.putIfAbsent(c, new Node(c));
            cur = cur.children.get(c);
        }
        cur.end = index;
    }

    public String dfs() {
        String ans = "";
        Stack<Node> stack = new Stack();
        stack.push(root);
        while (!stack.empty()) {
            Node node = stack.pop();
            if (node.end > 0 || node == root) {
                if (node != root) {
                    String word = words[node.end - 1];
                    if (word.length() > ans.length() ||
                            word.length() == ans.length() && word.compareTo(ans) < 0) {
                        ans = word;
                    }
                }
                for (Node nei: node.children.values()) {
                    stack.push(nei);
                }
            }
        }
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0720_LongestWordInDictionary_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_0720_longest_word_in_dictionary/java/Solution0720_LongestWordInDictionary_Approach1Test.java)
- [`Solution0720_LongestWordInDictionary_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_0720_longest_word_in_dictionary/java/Solution0720_LongestWordInDictionary_Approach2Test.java)
- [`Solution0720_LongestWordInDictionary_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_0720_longest_word_in_dictionary/java/Solution0720_LongestWordInDictionary_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
