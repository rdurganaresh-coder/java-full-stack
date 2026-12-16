<a id="top"></a>

[← Back to Backtracking](../../README.md)

<div align="center">

# 🧩 #126 — Word Ladder II

### *Backtracking · Hash Table, String, Backtracking, Breadth-First Search, Bidirectional Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#126** | 🔴 Hard | Hash Table, String, Backtracking, Breadth-First Search, Bidirectional Search | [`Solution0126_WordLadderIi.java`](./Solution0126_WordLadderIi.java) | [Open Problem](https://leetcode.com/problems/word-ladder-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A **transformation sequence** from word `beginWord` to word `endWord` using a dictionary `wordList` is a sequence of words `beginWord -> s_1 -> s_2 -> ... -> s_k` such that:

  * Every adjacent pair of words differs by a single letter.
  * Every `s_i` for `1 <= i <= k` is in `wordList`. Note that `beginWord` does not need to be in `wordList`.
  * `s_k == endWord`



Given two words, `beginWord` and `endWord`, and a dictionary `wordList`, return _all the**shortest transformation sequences** from_ `beginWord` _to_ `endWord` _, or an empty list if no such sequence exists. Each sequence should be returned as a list of the words_`[beginWord, s_1, s_2, ..., s_k]`.

**Example 1:**
    
    
    **Input:** beginWord = "hit", endWord = "cog", wordList = ["hot","dot","dog","lot","log","cog"]
    **Output:** [["hit","hot","dot","dog","cog"],["hit","hot","lot","log","cog"]]
    **Explanation:** There are 2 shortest transformation sequences:
    "hit" -> "hot" -> "dot" -> "dog" -> "cog"
    "hit" -> "hot" -> "lot" -> "log" -> "cog"
    

**Example 2:**
    
    
    **Input:** beginWord = "hit", endWord = "cog", wordList = ["hot","dot","dog","lot","log"]
    **Output:** []
    **Explanation:** The endWord "cog" is not in wordList, therefore there is no valid transformation sequence.
    

**Constraints:**

  * `1 <= beginWord.length <= 5`
  * `endWord.length == beginWord.length`
  * `1 <= wordList.length <= 500`
  * `wordList[i].length == beginWord.length`
  * `beginWord`, `endWord`, and `wordList[i]` consist of lowercase English letters.
  * `beginWord != endWord`
  * All the words in `wordList` are **unique**.
  * The **sum** of all shortest transformation sequences does not exceed `10^5`.

---

## ☕ Java Solutions

### 💡 Approach 1: 💯✅I spent 3 hours developing this fastest approach. Check it out and don't forget to drop a like💯✅ — [`Solution0126_WordLadderIi.java`](./Solution0126_WordLadderIi.java)

#### 📝 Explanation

**Must Read**

**Ever tried finding a ladder in a word transformation problem? It's like playing hide and seek with your vocabulary—except the words are sneaky, and the only thing getting transformed is your sanity. It took me a solid 3 hours of coding to come up this solution, during which I conjured up 5 different approaches. I faced TLE three times and MLE twice After some serious optimization, I finally tamed the beast. Who knew word ladders could be such a workout for the brain?**
**Intuition**

The problem at hand is to find all the shortest transformation sequences from a beginWord to an endWord using a given list of words (wordList). Each transformation can only change one letter at a time, and each transformed word must exist in the wordList. The solution employs a breadth-first search (BFS) to explore all possible transformations and a depth-first search (DFS) to backtrack and construct the valid paths.

**Approach**

1. BFS for Shortest Path:

    - Use BFS to explore all possible transformations from the beginWord.
    - Maintain a depthMap to record the minimum number of transformations required to reach each word.
    - If the endWord is reached during BFS, the search stops, and the depth of the endWord is noted.
2. DFS for Path Construction:

    - Once the BFS is complete, use DFS to backtrack from the endWord to the beginWord, constructing all valid paths that match the minimum transformation depth recorded in depthMap.
    - Each valid path is stored in the result list.
3. Word Transformation:

    - For each word, generate all possible transformations by changing one letter at a time and check if the transformed word exists in the wordList.

**Complexity**

- Time complexity:
O(N * M * 26)

- Space complexity:
O(N + M)

_Explanation source: [original post](https://leetcode.com/problems/word-ladder-ii/solutions/6319954/)_

```java
import java.util.*;

public class Solution0126_WordLadderIi {
    public List<List<String>> findLadders(String beginWord, String endWord, List<String> wordList) {
        List<List<String>> ans = new ArrayList<>(); 
        Map<String, Set<String>> reverse = new HashMap<>(); // reverse graph start from endWord
        Set<String> wordSet = new HashSet<>(wordList); // remove the duplicate words
        wordSet.remove(beginWord); // remove the first word to avoid cycle path
        Queue<String> queue = new LinkedList<>(); // store current layer nodes
        queue.add(beginWord); // first layer has only beginWord
        Set<String> nextLevel = new HashSet<>(); // store nextLayer nodes
        boolean findEnd = false; // find endWord flag
        while (!queue.isEmpty()) { // traverse current layer nodes
            String word = queue.remove();
            for (String next : wordSet) {
                if (isLadder(word, next)) { // is ladder words
					// construct the reverse graph from endWord
                    Set<String> reverseLadders = reverse.computeIfAbsent(next, k -> new HashSet<>());
                    reverseLadders.add(word); 
                    if (endWord.equals(next)) {
                        findEnd = true;
                    }
                    nextLevel.add(next); // store next layer nodes
                }
            }
            if (queue.isEmpty()) { // when current layer is all visited
                if (findEnd) break; // if find the endWord, then break the while loop
                queue.addAll(nextLevel); // add next layer nodes to queue
                wordSet.removeAll(nextLevel); // remove all next layer nodes in wordSet
                nextLevel.clear();
            }
        }
        if (!findEnd) return ans; // if can't reach endWord from startWord, then return ans.
        Set<String> path = new LinkedHashSet<>();
        path.add(endWord);
		// traverse reverse graph from endWord to beginWord
        findPath(endWord, beginWord, reverse, ans, path); 
        return ans;
    }


    private void findPath(String endWord, String beginWord, Map<String, Set<String>> graph,
                                 List<List<String>> ans, Set<String> path) {
        Set<String> next = graph.get(endWord);
        if (next == null) return;
        for (String word : next) {
            path.add(word);
            if (beginWord.equals(word)) {
                List<String> shortestPath = new ArrayList<>(path);
                Collections.reverse(shortestPath); // reverse words in shortest path
                ans.add(shortestPath); // add the shortest path to ans.
            } else {
                findPath(word, beginWord, graph, ans, path);
            }
            path.remove(word);
        }
    }

    private boolean isLadder(String s, String t) {
        if (s.length() != t.length()) return false;
        int diffCount = 0;
        int n = s.length();
        for (int i = 0; i < n; i++) {
            if (s.charAt(i) != t.charAt(i)) diffCount++;
            if (diffCount > 1) return false;
        }
        return diffCount == 1;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0126_WordLadderIiTest.java`](../../../../../../test/java/leetcode/backtracking/lc_0126_word_ladder_ii/java/Solution0126_WordLadderIiTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
