<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #3093 — Longest Common Suffix Queries

### *Trees & Tries · Array, String, Trie*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3093** | 🔴 Hard | Array, String, Trie | [`Solution3093_LongestCommonSuffixQueries_Approach1.java`](./Solution3093_LongestCommonSuffixQueries_Approach1.java) · [`Solution3093_LongestCommonSuffixQueries_Approach2.java`](./Solution3093_LongestCommonSuffixQueries_Approach2.java) · [`Solution3093_LongestCommonSuffixQueries_Approach3.java`](./Solution3093_LongestCommonSuffixQueries_Approach3.java) | [Open Problem](https://leetcode.com/problems/longest-common-suffix-queries/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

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

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3093_LongestCommonSuffixQueries_Approach1.java`](./Solution3093_LongestCommonSuffixQueries_Approach1.java)

```java
import java.util.*;

class TrieNode {

    TrieNode[] children = new TrieNode[26];
    int minLen = Integer.MAX_VALUE;
    int idx = Integer.MAX_VALUE;

    TrieNode() {
        for (int i = 0; i < 26; i++) {
            children[i] = null;
        }
    }
}

class Trie {

    TrieNode root = new TrieNode();

    void insert(String s, int idx) {
        int len = s.length();
        TrieNode node = root;

        if (len < node.minLen) {
            node.minLen = len;
            node.idx = idx;
        }

        for (char ch : s.toCharArray()) {
            int c = ch - 'a';
            if (node.children[c] == null) {
                node.children[c] = new TrieNode();
            }
            node = node.children[c];

            if (len < node.minLen) {
                node.minLen = len;
                node.idx = idx;
            }
        }
    }

    int query(String s) {
        TrieNode node = root;

        for (char ch : s.toCharArray()) {
            int c = ch - 'a';
            if (node.children[c] != null) {
                node = node.children[c];
            } else {
                break;
            }
        }

        return node.idx;
    }
}

public class Solution3093_LongestCommonSuffixQueries_Approach1 {

    public int[] stringIndices(String[] wordsContainer, String[] wordsQuery) {
        Trie trie = new Trie();

        for (int i = 0; i < wordsContainer.length; i++) {
            String reversed = new StringBuilder(wordsContainer[i])
                .reverse()
                .toString();
            trie.insert(reversed, i);
        }

        int[] res = new int[wordsQuery.length];
        for (int i = 0; i < wordsQuery.length; i++) {
            String query = wordsQuery[i];
            String reversed = new StringBuilder(query).reverse().toString();
            res[i] = trie.query(reversed);
        }

        return res;
    }
}
```

### 💡 Approach 2: 351ms | Beats 92.59% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution3093_LongestCommonSuffixQueries_Approach2.java`](./Solution3093_LongestCommonSuffixQueries_Approach2.java)

#### 📝 Explanation

---

**Approach**

My strategy is to build a highly optimized Trie where every single node keeps track of the "best" container string index that passes through it.

First, I initialize a root node. This root node will keep track of the absolute best string in the entire container, which acts as our fallback answer if a query matches nothing at all.

Then, I loop through the container strings. For each string, I traverse it backwards character by character. If a character path does not exist in the tree, I create a new node. As I step into each node, I check if the current string is "better" (shorter length, or same length but earlier index) than the string that currently owns that node. If it is, I update the node's record.

Finally, I process the queries. For each query, I traverse it backwards. I walk down the Trie following the characters until I hit a dead end. The node where I stop already contains the pre-computed index of the best possible answer. I grab that index and move to the next query.

---

_Explanation source: [original post](https://leetcode.com/problems/longest-common-suffix-queries/solutions/8298054/)_

```java
import java.util.*;

public class Solution3093_LongestCommonSuffixQueries_Approach2 {
    class TrieNode {
        TrieNode[] children = new TrieNode[26];
        int bestLen = Integer.MAX_VALUE;
        int bestIdx = Integer.MAX_VALUE;
    }

    public int[] stringIndices(String[] wordsContainer, String[] wordsQuery) {
        TrieNode root = new TrieNode();
        
        for (int i = 0; i < wordsContainer.length; i++) {
            String word = wordsContainer[i];
            int len = word.length();
            TrieNode curr = root;
            
            if (len < curr.bestLen || (len == curr.bestLen && i < curr.bestIdx)) {
                curr.bestLen = len;
                curr.bestIdx = i;
            }
            
            for (int j = len - 1; j >= 0; j--) {
                int charIdx = word.charAt(j) - 'a';
                
                if (curr.children[charIdx] == null) {
                    curr.children[charIdx] = new TrieNode();
                }
                
                curr = curr.children[charIdx];
                
                if (len < curr.bestLen || (len == curr.bestLen && i < curr.bestIdx)) {
                    curr.bestLen = len;
                    curr.bestIdx = i;
                }
            }
        }
        
        int[] ans = new int[wordsQuery.length];
        
        for (int i = 0; i < wordsQuery.length; i++) {
            String query = wordsQuery[i];
            int len = query.length();
            TrieNode curr = root;
            
            for (int j = len - 1; j >= 0; j--) {
                int charIdx = query.charAt(j) - 'a';
                if (curr.children[charIdx] == null) {
                    break;
                }
                curr = curr.children[charIdx];
            }
            ans[i] = curr.bestIdx;
        }
        
        return ans;
    }
}
```

### 💡 Approach 3: Reverse Trie for Longest Common Suffix | Index based Trie implementation |video solution available — [`Solution3093_LongestCommonSuffixQueries_Approach3.java`](./Solution3093_LongestCommonSuffixQueries_Approach3.java)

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

```java
import java.util.*;

public class Solution3093_LongestCommonSuffixQueries_Approach3 {

    static class Node {
        int[] child;
        int idx;

        Node() {
            child = new int[26];
            Arrays.fill(child, -1);
            idx = -1;
        }
    }

    List<Node> trie = new ArrayList<>();

    // update best index according to:
    // 1. smaller length
    // 2. earlier index
    void updateIndex(int storedIdx,int newIdx,String[] wordsContainer,int node) {
        if(storedIdx == -1) {
            trie.get(node).idx = newIdx;
            return;
        }

        int oldLen =wordsContainer[storedIdx].length();
        int newLen =wordsContainer[newIdx].length();

        if(newLen < oldLen) {
            trie.get(node).idx = newIdx;
        }
        else if(newLen == oldLen && newIdx < storedIdx) {
            trie.get(node).idx = newIdx;
        }
    }

    public int[] stringIndices(String[] wordsContainer,String[] wordsQuery) {
        trie.add(new Node()); // root node

        // build reverse trie
        for(int i = 0;i < wordsContainer.length;i++) {

            String word =new StringBuilder(wordsContainer[i]).reverse().toString();

            int node = 0;

            // update root answer
            updateIndex(trie.get(node).idx,i,wordsContainer,node);

            for(char ch : word.toCharArray()) {
                int c = ch - 'a';

                if(trie.get(node).child[c] == -1) {
                    trie.get(node).child[c] =trie.size();
                    trie.add(new Node());
                }

                node = trie.get(node).child[c];

                updateIndex(trie.get(node).idx,i,wordsContainer,node);
            }
        }

        int[] ans =new int[wordsQuery.length];

        // process queries
        for(int i = 0;i < wordsQuery.length;i++) {

            String query =new StringBuilder(wordsQuery[i]).reverse().toString();

            int node = 0;

            for(char ch : query.toCharArray()) {
                int c = ch - 'a';

                if(trie.get(node).child[c] == -1) {
                    break;
                }
                node = trie.get(node).child[c];
            }

            ans[i] = trie.get(node).idx;
        }

        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3093_LongestCommonSuffixQueries_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_3093_longest_common_suffix_queries/java/Solution3093_LongestCommonSuffixQueries_Approach1Test.java)
- [`Solution3093_LongestCommonSuffixQueries_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_3093_longest_common_suffix_queries/java/Solution3093_LongestCommonSuffixQueries_Approach2Test.java)
- [`Solution3093_LongestCommonSuffixQueries_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_3093_longest_common_suffix_queries/java/Solution3093_LongestCommonSuffixQueries_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
