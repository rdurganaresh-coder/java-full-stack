<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #745 — Prefix and Suffix Search

### *Trees & Tries · Array, Hash Table, String, Design, Trie*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#745** | 🔴 Hard | Array, Hash Table, String, Design, Trie | [`Solution0745_PrefixAndSuffixSearch_Approach1.java`](./Solution0745_PrefixAndSuffixSearch_Approach1.java) · [`Solution0745_PrefixAndSuffixSearch_Approach2.java`](./Solution0745_PrefixAndSuffixSearch_Approach2.java) · [`Solution0745_PrefixAndSuffixSearch_Approach3.java`](./Solution0745_PrefixAndSuffixSearch_Approach3.java) | [Open Problem](https://leetcode.com/problems/prefix-and-suffix-search/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Design a special dictionary that searches the words in it by a prefix and a suffix.

Implement the `WordFilter` class:

  * `WordFilter(string[] words)` Initializes the object with the `words` in the dictionary.
  * `f(string pref, string suff)` Returns _the index of the word in the dictionary,_ which has the prefix `pref` and the suffix `suff`. If there is more than one valid index, return **the largest** of them. If there is no such word in the dictionary, return `-1`.



**Example 1:**
    
    
    **Input**
    ["WordFilter", "f"]
    [[["apple"]], ["a", "e"]]
    **Output**
    [null, 0]
    **Explanation**
    WordFilter wordFilter = new WordFilter(["apple"]);
    wordFilter.f("a", "e"); // return 0, because the word at index 0 has prefix = "a" and suffix = "e".
    

**Constraints:**

  * `1 <= words.length <= 10^4`
  * `1 <= words[i].length <= 7`
  * `1 <= pref.length, suff.length <= 7`
  * `words[i]`, `pref` and `suff` consist of lowercase English letters only.
  * At most `10^4` calls will be made to the function `f`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0745_PrefixAndSuffixSearch_Approach1.java`](./Solution0745_PrefixAndSuffixSearch_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Logic**

The logic behind my approach is quite straightforward! Simply construct two tries: `rootP` and `rootS` each representing the root nodes of a **prefix trie** and a **suffix trie**.

Building these two tries doesn\'t take too much effort. First, let\'s discuss how our `TrieNode` class will work.

The `words` set is particularly important. Basically, in our prefix trie, at each TrieNode we will store all words associated with the current prefix in the words set. We will do the same for the suffix trie. This is what it would look like for the words `["apple", "agile"]` with prefix "a" and suffix "ple":

As you can see, all we really need to do is collect the words associated with the ends of the prefix and suffix and find the common word with the largest index. To keep track of indexes, we\'ll simply use a map `indexes` that will store the largest index for each word.

Awesome, now we have everything we need to start coding!
___

_Explanation source: [original post](https://leetcode.com/problems/prefix-and-suffix-search/solutions/2164117/)_

```java
import java.util.*;

public class Solution0745_PrefixAndSuffixSearch_Approach1 {
    class WordFilter {
        TrieNode trie1, trie2;
        public WordFilter(String[] words) {
            trie1 = new TrieNode();
            trie2 = new TrieNode();
            int wt = 0;
            for (String word: words) {
                char[] ca = word.toCharArray();
    
                TrieNode cur = trie1;
                cur.weight.add(wt);
                for (char letter: ca) {
                    if (cur.children[letter - 'a'] == null) {
                        cur.children[letter - 'a'] = new TrieNode();
                    }
                    cur = cur.children[letter - 'a'];
                    cur.weight.add(wt);
                }
    
                cur = trie2;
                cur.weight.add(wt);
                for (int j = ca.length - 1; j >= 0; --j) {
                    char letter = ca[j];
                    if (cur.children[letter - 'a'] == null) {
                        cur.children[letter - 'a'] = new TrieNode();
                    }
                    cur = cur.children[letter - 'a'];
                    cur.weight.add(wt);
                }
                wt++;
            }
        }
    
        public int f(String prefix, String suffix) {
            TrieNode cur1 = trie1, cur2 = trie2;
            for (char letter: prefix.toCharArray()) {
                if (cur1.children[letter - 'a'] == null) {
                    return -1;
                }
                cur1 = cur1.children[letter - 'a'];
            }
            char[] ca = suffix.toCharArray();
            for (int j = ca.length - 1; j >= 0; --j) {
                char letter = ca[j];
                if (cur2.children[letter - 'a'] == null) {
                    return -1;
                }
                cur2 = cur2.children[letter - 'a'];
            }
    
            int ans = -1;
            for (int w1: cur1.weight) {
                if (w1 > ans && cur2.weight.contains(w1)) {
                    ans = w1;
                }
            }
    
            return ans;
        }
    }
    
    class TrieNode {
        TrieNode[] children;
        Set<Integer> weight;
        public TrieNode() {
            children = new TrieNode[26];
            weight = new HashSet();
        }
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0745_PrefixAndSuffixSearch_Approach2.java`](./Solution0745_PrefixAndSuffixSearch_Approach2.java)

```java
import java.util.*;

public class Solution0745_PrefixAndSuffixSearch_Approach2 {
    class WordFilter {
        TrieNode trie;
        public WordFilter(String[] words) {
            trie = new TrieNode();
            int wt = 0;
            for (String word: words) {
                TrieNode cur = trie;
                cur.weight = wt;
                int L = word.length();
                char[] chars = word.toCharArray();
                for (int i = 0; i < L; ++i) {
    
                    TrieNode tmp = cur;
                    for (int j = i; j < L; ++j) {
                        int code = (chars[j] - '`') * 27;
                        if (tmp.children.get(code) == null) {
                            tmp.children.put(code, new TrieNode());
                        }
                        tmp = tmp.children.get(code);
                        tmp.weight = wt;
                    }
    
                    tmp = cur;
                    for (int k = L - 1 - i; k >= 0; --k) {
                        int code = (chars[k] - '`');
                        if (tmp.children.get(code) == null) {
                            tmp.children.put(code, new TrieNode());
                        }
                        tmp = tmp.children.get(code);
                        tmp.weight = wt;
                    }
    
                    int code = (chars[i] - '`') * 27 + (chars[L - 1 - i] - '`');
                    if (cur.children.get(code) == null) {
                        cur.children.put(code, new TrieNode());
                    }
                    cur = cur.children.get(code);
                    cur.weight = wt;
    
                }
                wt++;
            }
        }
    
        public int f(String prefix, String suffix) {
            TrieNode cur = trie;
            int i = 0, j = suffix.length() - 1;
            while (i < prefix.length() || j >= 0) {
                char c1 = i < prefix.length() ? prefix.charAt(i) : '`';
                char c2 = j >= 0 ? suffix.charAt(j) : '`';
                int code = (c1 - '`') * 27 + (c2 - '`');
                cur = cur.children.get(code);
                if (cur == null) {
                    return -1;
                }
                i++;
                j--;
            }
            return cur.weight;
        }
    }
    
    class TrieNode {
        Map<Integer, TrieNode> children;
        int weight;
        public TrieNode() {
            children = new HashMap();
            weight = 0;
        }
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution0745_PrefixAndSuffixSearch_Approach3.java`](./Solution0745_PrefixAndSuffixSearch_Approach3.java)

```java
import java.util.*;

public class Solution0745_PrefixAndSuffixSearch_Approach3 {
    class WordFilter {
        TrieNode trie;
        public WordFilter(String[] words) {
            trie = new TrieNode();
            for (int weight = 0; weight < words.length; ++weight) {
                String word = words[weight] + "{";
                for (int i = 0; i < word.length(); ++i) {
                    TrieNode cur = trie;
                    cur.weight = weight;
                    for (int j = i; j < 2 * word.length() - 1; ++j) {
                        int k = word.charAt(j % word.length()) - 'a';
                        if (cur.children[k] == null) {
                            cur.children[k] = new TrieNode();
                        }
                        cur = cur.children[k];
                        cur.weight = weight;
                    }
                }
            }
        }
        public int f(String prefix, String suffix) {
            TrieNode cur = trie;
            for (char letter: (suffix + '{' + prefix).toCharArray()) {
                if (cur.children[letter - 'a'] == null) {
                    return -1;
                }
                cur = cur.children[letter - 'a'];
            }
            return cur.weight;
        }
    }
    
    class TrieNode {
        TrieNode[] children;
        int weight;
        public TrieNode() {
            children = new TrieNode[27];
            weight = 0;
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0745_PrefixAndSuffixSearch_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_0745_prefix_and_suffix_search/java/Solution0745_PrefixAndSuffixSearch_Approach1Test.java)
- [`Solution0745_PrefixAndSuffixSearch_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_0745_prefix_and_suffix_search/java/Solution0745_PrefixAndSuffixSearch_Approach2Test.java)
- [`Solution0745_PrefixAndSuffixSearch_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_0745_prefix_and_suffix_search/java/Solution0745_PrefixAndSuffixSearch_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
