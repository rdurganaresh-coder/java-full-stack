<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #2452 — Words Within Two Edits of Dictionary

### *Trees & Tries · Array, String, Trie*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2452** | 🟡 Medium | Array, String, Trie | [`Solution2452_WordsWithinTwoEditsOfDictionary_Approach1.java`](./Solution2452_WordsWithinTwoEditsOfDictionary_Approach1.java) · [`Solution2452_WordsWithinTwoEditsOfDictionary_Approach2.java`](./Solution2452_WordsWithinTwoEditsOfDictionary_Approach2.java) · [`Solution2452_WordsWithinTwoEditsOfDictionary_Approach3.java`](./Solution2452_WordsWithinTwoEditsOfDictionary_Approach3.java) | [Open Problem](https://leetcode.com/problems/words-within-two-edits-of-dictionary/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two string arrays, `queries` and `dictionary`. All words in each array comprise of lowercase English letters and have the same length.

In one **edit** you can take a word from `queries`, and change any letter in it to any other letter. Find all words from `queries` that, after a **maximum** of two edits, equal some word from `dictionary`.

Return _a list of all words from_`queries` _,__that match with some word from_`dictionary` _after a maximum of**two edits**_. Return the words in the **same order** they appear in `queries`.

**Example 1:**
    
    
    **Input:** queries = ["word","note","ants","wood"], dictionary = ["wood","joke","moat"]
    **Output:** ["word","note","wood"]
    **Explanation:**
    - Changing the 'r' in "word" to 'o' allows it to equal the dictionary word "wood".
    - Changing the 'n' to 'j' and the 't' to 'k' in "note" changes it to "joke".
    - It would take more than 2 edits for "ants" to equal a dictionary word.
    - "wood" can remain unchanged (0 edits) and match the corresponding dictionary word.
    Thus, we return ["word","note","wood"].
    

**Example 2:**
    
    
    **Input:** queries = ["yes"], dictionary = ["not"]
    **Output:** []
    **Explanation:**
    Applying any two edits to "yes" cannot make it equal to "not". Thus, we return an empty array.
    

**Constraints:**

  * `1 <= queries.length, dictionary.length <= 100`
  * `n == queries[i].length == dictionary[j].length`
  * `1 <= n <= 100`
  * All `queries[i]` and `dictionary[j]` are composed of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2452_WordsWithinTwoEditsOfDictionary_Approach1.java`](./Solution2452_WordsWithinTwoEditsOfDictionary_Approach1.java)

```java
import java.util.*;

public class Solution2452_WordsWithinTwoEditsOfDictionary_Approach1 {

    public List<String> twoEditWords(String[] queries, String[] dictionary) {
        List<String> ans = new ArrayList<>();
        for (String query : queries) {
            for (String s : dictionary) {
                int dis = 0;
                for (int i = 0; i < query.length(); i++) {
                    if (query.charAt(i) != s.charAt(i)) {
                        dis++;
                    }
                }
                if (dis <= 2) {
                    ans.add(query);
                    break;
                }
            }
        }
        return ans;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2452_WordsWithinTwoEditsOfDictionary_Approach2.java`](./Solution2452_WordsWithinTwoEditsOfDictionary_Approach2.java)

```java
import java.util.*;

public class Solution2452_WordsWithinTwoEditsOfDictionary_Approach2 {

    static class TrieNode {

        TrieNode[] child = new TrieNode[26];
        boolean isEnd = false;
    }

    TrieNode root = new TrieNode();

    void insert(String word) {
        TrieNode node = root;
        for (char c : word.toCharArray()) {
            int idx = c - 'a';
            if (node.child[idx] == null) node.child[idx] = new TrieNode();
            node = node.child[idx];
        }
        node.isEnd = true;
    }

    boolean dfs(String word, int i, TrieNode node, int cnt) {
        if (cnt > 2 || node == null) return false;

        if (i == word.length()) return node.isEnd;

        int idx = word.charAt(i) - 'a';

        // no changes made
        if (node.child[idx] != null) {
            if (dfs(word, i + 1, node.child[idx], cnt)) return true;
        }

        // made changes
        if (cnt < 2) {
            for (int c = 0; c < 26; c++) {
                if (c == idx) continue;
                if (node.child[c] != null) {
                    if (dfs(word, i + 1, node.child[c], cnt + 1)) return true;
                }
            }
        }

        return false;
    }

    public List<String> twoEditWords(String[] queries, String[] dictionary) {
        for (String w : dictionary) insert(w);

        List<String> res = new ArrayList<>();
        for (String q : queries) {
            if (dfs(q, 0, root, 0)) {
                res.add(q);
            }
        }
        return res;
    }
}
```

### 💡 Approach 3: ⚡️Solution of the Day || 🎯95.46% Beats || ✅ Step by Step Explanation — [`Solution2452_WordsWithinTwoEditsOfDictionary_Approach3.java`](./Solution2452_WordsWithinTwoEditsOfDictionary_Approach3.java)

#### 📝 Explanation

**Intuition**

All words have the same length, so the only thing that matters is:

👉 **How many positions differ between two words?**

This is basically checking a simplified version of Hamming Distance.

- If differences ≤ 2 → valid
- If differences > 2 → reject immediately

So for every query word:

- Compare it with every dictionary word
- Count mismatches
- Stop early if mismatches exceed 2

**Approach (Step-by-step)**

**1. Loop through each query**

For every word in `queries`, try to match it with some word in `dictionary`.

---

**2. Compare with each dictionary word**

For each pair:

- Initialize `edit = 0`
- Compare characters one by one

---

**3. Count mismatches**

---

**4. Early break optimization**

This avoids unnecessary comparisons once it's already invalid.

**5. If valid → add to result**

Break ensures:
👉 Once a match is found, no need to check other dictionary words

---

**Key Insight**

You're not transforming strings.

You're just checking if transformation is possible within `2 edits`.

---

**Final Takeaway**

This problem is not about editing strings — it's about:

👉 Counting differences efficiently and stopping early

---
**Visual Diagram**

---

**Complexity**

- Time complexity:
$$O(Q∗M∗N)$$

- Space complexity:
$$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/words-within-two-edits-of-dictionary/solutions/8041680/)_

```java
import java.util.*;

public class Solution2452_WordsWithinTwoEditsOfDictionary_Approach3 {
    boolean hasMatch(String query, String[] dictionary) {
        boolean found = false;
        for (String dict : dictionary) {
            int diffMax = 2;
            for (int i=0;i<dict.length();i++) {
                if (dict.charAt(i) != query.charAt(i)) {
                    diffMax--;
                }
                if (diffMax < 0) {
                    break;
                }
            }
            if (diffMax >= 0) {
                return true;
            }
        }

        return found;
    }

    public List<String> twoEditWords(String[] queries, String[] dictionary) {

        List<String> result = new ArrayList<>();
        for (String query : queries) {
            if (hasMatch(query, dictionary)) {
                result.add(query);
            }
        }

        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2452_WordsWithinTwoEditsOfDictionary_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_2452_words_within_two_edits_of_dictionary/java/Solution2452_WordsWithinTwoEditsOfDictionary_Approach1Test.java)
- [`Solution2452_WordsWithinTwoEditsOfDictionary_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_2452_words_within_two_edits_of_dictionary/java/Solution2452_WordsWithinTwoEditsOfDictionary_Approach2Test.java)
- [`Solution2452_WordsWithinTwoEditsOfDictionary_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_2452_words_within_two_edits_of_dictionary/java/Solution2452_WordsWithinTwoEditsOfDictionary_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
