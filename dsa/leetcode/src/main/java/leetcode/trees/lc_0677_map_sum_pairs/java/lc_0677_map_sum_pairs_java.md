<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #677 — Map Sum Pairs

### *Trees & Tries · Hash Table, String, Design, Trie*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#677** | 🟡 Medium | Hash Table, String, Design, Trie | [`Solution0677_MapSumPairs_Approach1.java`](./Solution0677_MapSumPairs_Approach1.java) · [`Solution0677_MapSumPairs_Approach2.java`](./Solution0677_MapSumPairs_Approach2.java) · [`Solution0677_MapSumPairs_Approach3.java`](./Solution0677_MapSumPairs_Approach3.java) | [Open Problem](https://leetcode.com/problems/map-sum-pairs/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Design a map that allows you to do the following:

  * Maps a string key to a given value.
  * Returns the sum of the values that have a key with a prefix equal to a given string.



Implement the `MapSum` class:

  * `MapSum()` Initializes the `MapSum` object.
  * `void insert(String key, int val)` Inserts the `key-val` pair into the map. If the `key` already existed, the original `key-value` pair will be overridden to the new one.
  * `int sum(string prefix)` Returns the sum of all the pairs' value whose `key` starts with the `prefix`.



**Example 1:**
    
    
    **Input**
    ["MapSum", "insert", "sum", "insert", "sum"]
    [[], ["apple", 3], ["ap"], ["app", 2], ["ap"]]
    **Output**
    [null, null, 3, null, 5]
    
    **Explanation**
    MapSum mapSum = new MapSum();
    mapSum.insert("apple", 3);  
    mapSum.sum("ap");           // return 3 (_ap_ ple = 3)
    mapSum.insert("app", 2);    
    mapSum.sum("ap");           // return 5 (_ap_ ple + _ap_ p = 3 + 2 = 5)
    

**Constraints:**

  * `1 <= key.length, prefix.length <= 50`
  * `key` and `prefix` consist of only lowercase English letters.
  * `1 <= val <= 1000`
  * At most `50` calls will be made to `insert` and `sum`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0677_MapSumPairs_Approach1.java`](./Solution0677_MapSumPairs_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

**Each character in a key becomes a node along a path and the value associated with the full key will be stored in the node where that key ends. So we just have to find the prefix node, then add up everything stored in all the nodes beneath it**

---

**Approach**

- Each node of the trie will have:
    - A set of child links (one per character)
    - A slot to hold the value of any key that terminates at that node
- `insert(key, val)` — We traverse the trie one character at a time, creating new nodes where a path doesn't yet exist. At the node corresponding to the last character of `key` we store the `val` in the value slot. This way if the `key` had been inserted before we also overwrite over the old value
- `sum(prefix)` — We traverse the trie following the characters of `prefix`, if at any point the next character has no corresponding child node we return 0. Otherwise, once we reach the end of the prefix we run a DFS over the subtree rooted at that node, accumulating every stored value. That total is our answer

---

**Complexity**

**Let l be the length of the key/prefix and let n be the number of nodes in the subtree rooted at the prefix node (i.e., the total characters across all stored keys that share the prefix)**

- Time complexity:
    - `insert(key, val)`: $$O(l)$$
    - `sum(prefix)`: $$O(l + n)$$ — $$O(l)$$ to descend to the prefix node, $$O(n)$$ to sum its subtree
- Space complexity: $$O(N)$$ overall, where N is the total number of characters across all inserted keys (one trie node per unique character along each path)

---

**If this helped, please Upvote! 🙂**

---

_Explanation source: [original post](https://leetcode.com/problems/map-sum-pairs/solutions/8098355/)_

```java
import java.util.*;

public class Solution0677_MapSumPairs_Approach1 {
    class MapSum {
        HashMap<String, Integer> map;
        public MapSum() {
            map = new HashMap<>();
        }
        public void insert(String key, int val) {
            map.put(key, val);
        }
        public int sum(String prefix) {
            int ans = 0;
            for (String key: map.keySet()) {
                if (key.startsWith(prefix)) {
                    ans += map.get(key);
                }
            }
            return ans;
        }
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0677_MapSumPairs_Approach2.java`](./Solution0677_MapSumPairs_Approach2.java)

```java
import java.util.*;

public class Solution0677_MapSumPairs_Approach2 {
    class MapSum {
        Map<String, Integer> map;
        Map<String, Integer> score;
        public MapSum() {
            map = new HashMap();
            score = new HashMap();
        }
        public void insert(String key, int val) {
            int delta = val - map.getOrDefault(key, 0);
            map.put(key, val);
            String prefix = "";
            for (char c: key.toCharArray()) {
                prefix += c;
                score.put(prefix, score.getOrDefault(prefix, 0) + delta);
            }
        }
        public int sum(String prefix) {
            return score.getOrDefault(prefix, 0);
        }
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution0677_MapSumPairs_Approach3.java`](./Solution0677_MapSumPairs_Approach3.java)

```java
import java.util.*;

public class Solution0677_MapSumPairs_Approach3 {
    class MapSum {
        HashMap<String, Integer> map;
        TrieNode root;
        public MapSum() {
            map = new HashMap();
            root = new TrieNode();
        }
        public void insert(String key, int val) {
            int delta = val - map.getOrDefault(key, 0);
            map.put(key, val);
            TrieNode cur = root;
            cur.score += delta;
            for (char c: key.toCharArray()) {
                cur.children.putIfAbsent(c, new TrieNode());
                cur = cur.children.get(c);
                cur.score += delta;
            }
        }
        public int sum(String prefix) {
            TrieNode cur = root;
            for (char c: prefix.toCharArray()) {
                cur = cur.children.get(c);
                if (cur == null) return 0;
            }
            return cur.score;
        }
    }
    class TrieNode {
        Map<Character, TrieNode> children = new HashMap();
        int score;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0677_MapSumPairs_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_0677_map_sum_pairs/java/Solution0677_MapSumPairs_Approach1Test.java)
- [`Solution0677_MapSumPairs_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_0677_map_sum_pairs/java/Solution0677_MapSumPairs_Approach2Test.java)
- [`Solution0677_MapSumPairs_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_0677_map_sum_pairs/java/Solution0677_MapSumPairs_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
