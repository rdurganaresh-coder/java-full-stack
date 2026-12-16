<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #820 — Short Encoding of Words

### *Trees & Tries · Array, Hash Table, String, Trie*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#820** | 🟡 Medium | Array, Hash Table, String, Trie | [`Solution0820_ShortEncodingOfWords_Approach1.java`](./Solution0820_ShortEncodingOfWords_Approach1.java) · [`Solution0820_ShortEncodingOfWords_Approach2.java`](./Solution0820_ShortEncodingOfWords_Approach2.java) | [Open Problem](https://leetcode.com/problems/short-encoding-of-words/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A **valid encoding** of an array of `words` is any reference string `s` and array of indices `indices` such that:

  * `words.length == indices.length`
  * The reference string `s` ends with the `'#'` character.
  * For each index `indices[i]`, the **substring** of `s` starting from `indices[i]` and up to (but not including) the next `'#'` character is equal to `words[i]`.



Given an array of `words`, return _the**length of the shortest reference string** _`s` _possible of any**valid encoding** of _`words` _._

**Example 1:**
    
    
    **Input:** words = ["time", "me", "bell"]
    **Output:** 10
    **Explanation:** A valid encoding would be s = "time#bell#" and indices = [0, 2, 5].
    words[0] = "time", the substring of s starting from indices[0] = 0 to the next '#' is underlined in "_time_ #bell#"
    words[1] = "me", the substring of s starting from indices[1] = 2 to the next '#' is underlined in "ti _me_ #bell#"
    words[2] = "bell", the substring of s starting from indices[2] = 5 to the next '#' is underlined in "time#_bell_ #"
    

**Example 2:**
    
    
    **Input:** words = ["t"]
    **Output:** 2
    **Explanation:** A valid encoding would be s = "t#" and indices = [0].
    

**Constraints:**

  * `1 <= words.length <= 2000`
  * `1 <= words[i].length <= 7`
  * `words[i]` consists of only lowercase letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0820_ShortEncodingOfWords_Approach1.java`](./Solution0820_ShortEncodingOfWords_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Logic**

The main trick here is that words that share a <ins>common suffix</ins> can likely be included in the same encoding. For example, the words "time" and "me" can both fit into "time".

However, this rule is not always true! For example: "time", "atime", and "btime" cannot all be fit into one encoding. With this in mind, let\'s just see what would happen if we drew this as a suffix trie:

As you can see, it isn\'t possible to just take the sum of nodes the nodes. The problem here stems from the fact that we can\'t always use the same suffix multiple times. Although, notice how if we only had one *leaf node* after \'t\', we could use the same suffix. Alas, since there\'s also a \'b\', resulting in two leaf nodes, we have to use the suffix "time" at least twice. But hey, isn\'t that a relationship? Yes, it is! In fact, that\'s the key to how we\'ll solve the problem.

**Key Observation:**
The key observation here is that, given a suffix trie of all our words;
> The number of letters in our final encoding is equal to the sum of heights at our leaf nodes.
> The number of #\'s needed to split our words is equal to the number of leaf nodes.

Observe this in the below illustration (I\'ve added a couple of extra words to emphasise the point):

___
**How this works in code**

It\'s quite simple!

**Building the trie:**
First, we\'ll construct our suffix trie by using a `TrieNode` class and inserting words <ins>backwards</ins> into our trie.
As we build our trie, we\'ll keep track of heights for each `TrieNode`.

**Depth-first search:**
Once our trie is built, we\'ll simply traverse the trie using DFS in order to get to the leaf nodes.
Once we\'re at the leaf nodes, we simply add to our size the current height to account for the number of letters. We\'ll also add an extra 1 to account for the #s.
We\'ll do this iteratively using a stack.

That\'s it! We\'re ready to start coding :)
___

_Explanation source: [original post](https://leetcode.com/problems/short-encoding-of-words/solutions/2172391/)_

```java
import java.util.*;

public class Solution0820_ShortEncodingOfWords_Approach1 {
    public int minimumLengthEncoding(String[] words) {
        Set<String> good = new HashSet(Arrays.asList(words));
        for (String word: words) {
            for (int k = 1; k < word.length(); ++k)
                good.remove(word.substring(k));
        }

        int ans = 0;
        for (String word: good)
            ans += word.length() + 1;
        return ans;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0820_ShortEncodingOfWords_Approach2.java`](./Solution0820_ShortEncodingOfWords_Approach2.java)

```java
import java.util.*;

public class Solution0820_ShortEncodingOfWords_Approach2 {
    public int minimumLengthEncoding(String[] words) {
        TrieNode trie = new TrieNode();
        Map<TrieNode, Integer> nodes = new HashMap();

        for (int i = 0; i < words.length; ++i) {
            String word = words[i];
            TrieNode cur = trie;
            for (int j = word.length() - 1; j >= 0; --j)
                cur = cur.get(word.charAt(j));
            nodes.put(cur, i);
        }

        int ans = 0;
        for (TrieNode node: nodes.keySet()) {
            if (node.count == 0)
                ans += words[nodes.get(node)].length() + 1;
        }
        return ans;

    }
}

class TrieNode {
    TrieNode[] children;
    int count;
    TrieNode() {
        children = new TrieNode[26];
        count = 0;
    }
    public TrieNode get(char c) {
        if (children[c-'a'] == null) {
            children[c-'a'] = new TrieNode();
            count++;
        }
        return children[c - 'a'];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0820_ShortEncodingOfWords_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_0820_short_encoding_of_words/java/Solution0820_ShortEncodingOfWords_Approach1Test.java)
- [`Solution0820_ShortEncodingOfWords_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_0820_short_encoding_of_words/java/Solution0820_ShortEncodingOfWords_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
