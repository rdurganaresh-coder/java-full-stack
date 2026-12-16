<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1967 — Number of Strings That Appear as Substrings in Word

### *Strings · Array, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1967** | 🟢 Easy | Array, String | [`Solution1967_NumberOfStringsThatAppearAsSubstringsInWord_Approach1.java`](./Solution1967_NumberOfStringsThatAppearAsSubstringsInWord_Approach1.java) · [`Solution1967_NumberOfStringsThatAppearAsSubstringsInWord_Approach2.java`](./Solution1967_NumberOfStringsThatAppearAsSubstringsInWord_Approach2.java) · [`Solution1967_NumberOfStringsThatAppearAsSubstringsInWord_Approach3.java`](./Solution1967_NumberOfStringsThatAppearAsSubstringsInWord_Approach3.java) | [Open Problem](https://leetcode.com/problems/number-of-strings-that-appear-as-substrings-in-word/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array of strings `patterns` and a string `word`, return _the**number** of strings in _`patterns` _that exist as a**substring** in _`word`.

A **substring** is a contiguous sequence of characters within a string.

**Example 1:**
    
    
    **Input:** patterns = ["a","abc","bc","d"], word = "abc"
    **Output:** 3
    **Explanation:**
    - "a" appears as a substring in "_a_ bc".
    - "abc" appears as a substring in "_abc_ ".
    - "bc" appears as a substring in "a _bc_ ".
    - "d" does not appear as a substring in "abc".
    3 of the strings in patterns appear as a substring in word.
    

**Example 2:**
    
    
    **Input:** patterns = ["a","b","c"], word = "aaaaabbbbb"
    **Output:** 2
    **Explanation:**
    - "a" appears as a substring in "a _a_ aaabbbbb".
    - "b" appears as a substring in "aaaaabbbb _b_ ".
    - "c" does not appear as a substring in "aaaaabbbbb".
    2 of the strings in patterns appear as a substring in word.
    

**Example 3:**
    
    
    **Input:** patterns = ["a","a","a"], word = "ab"
    **Output:** 3
    **Explanation:** Each of the patterns appears as a substring in word "_a_ b".
    

**Constraints:**

  * `1 <= patterns.length <= 100`
  * `1 <= patterns[i].length <= 100`
  * `1 <= word.length <= 100`
  * `patterns[i]` and `word` consist of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1967_NumberOfStringsThatAppearAsSubstringsInWord_Approach1.java`](./Solution1967_NumberOfStringsThatAppearAsSubstringsInWord_Approach1.java)

```java
import java.util.*;

public class Solution1967_NumberOfStringsThatAppearAsSubstringsInWord_Approach1 {

    public int numOfStrings(String[] patterns, String word) {
        int res = 0;
        for (String pattern : patterns) {
            if (check(pattern, word)) {
                res++;
            }
        }
        return res;
    }

    private boolean check(String pattern, String word) {
        int m = pattern.length();
        int n = word.length();
        for (int i = 0; i + m <= n; i++) {
            boolean flag = true;
            for (int j = 0; j < m; j++) {
                if (word.charAt(i + j) != pattern.charAt(j)) {
                    flag = false;
                    break;
                }
            }
            if (flag) {
                return true;
            }
        }
        return false;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1967_NumberOfStringsThatAppearAsSubstringsInWord_Approach2.java`](./Solution1967_NumberOfStringsThatAppearAsSubstringsInWord_Approach2.java)

```java
import java.util.*;

public class Solution1967_NumberOfStringsThatAppearAsSubstringsInWord_Approach2 {

    public int numOfStrings(String[] patterns, String word) {
        int res = 0;
        for (String pattern : patterns) {
            if (check(pattern, word)) {
                res++;
            }
        }
        return res;
    }

    private boolean check(String pattern, String word) {
        int m = pattern.length();
        int n = word.length();

        // generate the prefix array of the pattern
        int[] pi = new int[m];
        for (int i = 1, j = 0; i < m; i++) {
            while (j > 0 && pattern.charAt(i) != pattern.charAt(j)) {
                j = pi[j - 1];
            }
            if (pattern.charAt(i) == pattern.charAt(j)) {
                j++;
            }
            pi[i] = j;
        }

        // using prefix arrays for matching
        for (int i = 0, j = 0; i < n; i++) {
            while (j > 0 && word.charAt(i) != pattern.charAt(j)) {
                j = pi[j - 1];
            }
            if (word.charAt(i) == pattern.charAt(j)) {
                j++;
            }
            if (j == m) {
                return true;
            }
        }
        return false;
    }
}
```

### 💡 Approach 3: Aho-Corasick Algorithm | Trie + FSM | Linear Time Complexity — [`Solution1967_NumberOfStringsThatAppearAsSubstringsInWord_Approach3.java`](./Solution1967_NumberOfStringsThatAppearAsSubstringsInWord_Approach3.java)

#### 📝 Explanation

**Aho–Corasick Automaton**

Instead of searching for each word one by one (which is too slow), **Aho-Corasick** builds a special kind of finite state machine based on the patterns you want to find.

It achieves this in three main steps:

- **Build a Trie:** It organizes all your target words into **a trie** where every branch represents a character.

- **Add Failure Links** (Suffix Links): When the search hits a dead end, failure links tell the algorithm exactly where to "backtrack" so it doesn't have to restart from the beginning of the text.
  - It jumps to the longest possible prefix that matches a suffix of the current string.

- **Add Output Links:** When a pattern is found, output links quickly report any other shorter patterns that might be nested inside it without breaking the search momentum.

<div align=center>

</div>

The automaton stores every pattern in a trie and augments it with **failure links**, allowing the text to be scanned only once.

Whenever we reach a state while scanning `word`, we can identify every pattern that ends at the current position.

---

**Approach**

* Insert every string in `patterns` into a trie.

  * Each terminal node records how many patterns end there.
  * Duplicate patterns naturally accumulate at the same terminal node.

* Build the automaton using a breadth-first traversal.

  * Compute a **failure link** for every node.
  * A failure link points to the longest proper suffix that is also a trie prefix.
  * Also establish **output links** so that terminal nodes along the failure chain can be visited efficiently.

* Scan `word` from left to right.

  * Follow the automaton transition for each character.
  * The current state represents the longest suffix of the processed text that is also a trie prefix.
  * Visit the current terminal node and every terminal node reachable through its output links to report all matching patterns ending at the current position.

* Since the problem only asks whether each pattern appears **at least once**, count each terminal node only the first time it is visited. Any later occurrences of the same pattern are ignored.

---

**Complexity Analysis**

* **Time complexity:** **O(P + M)**
  * $P$ = the sum of the lengths of all strings in `patterns`
  * $M$ = the length of `word`

* **Space complexity:** **O(P)**

  * The trie, failure links, output links, and BFS queue together require linear space in the total length of the patterns.

<div align=center>

_Explanation source: [original post](https://leetcode.com/problems/number-of-strings-that-appear-as-substrings-in-word/solutions/8364334/)_

```java
import java.util.*;

public class Solution1967_NumberOfStringsThatAppearAsSubstringsInWord_Approach3 {
    class Node {
        Node[] c = new Node[26];
        Node f;
        Node l;
        int n = 0;
    }

    public int numOfStrings(String[] patterns, String word) {
        Node root = new Node();
        
        for (int i = 0; i < patterns.length; i++) {
            Node curr = root;
            String p = patterns[i];
            
            for (int j = 0; j < p.length(); j++) {
                int x = p.charAt(j) - 97;
                
                if (curr.c[x] == null)
                    curr.c[x] = new Node();
                    
                curr = curr.c[x];
            }
            
            curr.n++;
        }
        
        Node[] q = new Node[10005];
        int hd = 0;
        int tl = 0;
        
        for (int i = 0; i < 26; i++) {
            if (root.c[i] == null) {
                root.c[i] = root;
                continue;
            }
            
            root.c[i].f = root;
            root.c[i].l = null;
            q[tl] = root.c[i];
            tl++;
        }
        
        while (hd < tl) {
            Node curr = q[hd];
            hd++;
            
            for (int i = 0; i < 26; i++) {
                if (curr.c[i] == null) {
                    curr.c[i] = curr.f.c[i];
                    continue;
                }
                
                curr.c[i].f = curr.f.c[i];
                
                if (curr.c[i].f.n == 0)
                    curr.c[i].l = curr.c[i].f.l;
                else
                    curr.c[i].l = curr.c[i].f;
                    
                q[tl] = curr.c[i];
                tl++;
            }
        }
        
        Node curr = root;
        int res = 0;
        
        for (int i = 0; i < word.length(); i++) {
            int x = word.charAt(i) - 97;
            curr = curr.c[x];
            
            Node m = curr;
            
            while (m != null) {
                res += m.n;
                m.n = 0;
                
                Node tmp = m.l;
                m.l = null;
                m = tmp;
            }
        }
        
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1967_NumberOfStringsThatAppearAsSubstringsInWord_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_1967_number_of_strings_that_appear_as_substrings_in_word/java/Solution1967_NumberOfStringsThatAppearAsSubstringsInWord_Approach1Test.java)
- [`Solution1967_NumberOfStringsThatAppearAsSubstringsInWord_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_1967_number_of_strings_that_appear_as_substrings_in_word/java/Solution1967_NumberOfStringsThatAppearAsSubstringsInWord_Approach2Test.java)
- [`Solution1967_NumberOfStringsThatAppearAsSubstringsInWord_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_1967_number_of_strings_that_appear_as_substrings_in_word/java/Solution1967_NumberOfStringsThatAppearAsSubstringsInWord_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
