<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #127 — Word Ladder

### *Strings · Hash Table, String, Breadth-First Search, Bidirectional Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#127** | 🔴 Hard | Hash Table, String, Breadth-First Search, Bidirectional Search | [`Solution0127_WordLadder_Approach1.java`](./Solution0127_WordLadder_Approach1.java) · [`Solution0127_WordLadder_Approach2.java`](./Solution0127_WordLadder_Approach2.java) | [Open Problem](https://leetcode.com/problems/word-ladder/) |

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



Given two words, `beginWord` and `endWord`, and a dictionary `wordList`, return _the**number of words** in the **shortest transformation sequence** from_ `beginWord` _to_ `endWord` _, or_`0` _if no such sequence exists._

**Example 1:**
    
    
    **Input:** beginWord = "hit", endWord = "cog", wordList = ["hot","dot","dog","lot","log","cog"]
    **Output:** 5
    **Explanation:** One shortest transformation sequence is "hit" -> "hot" -> "dot" -> "dog" -> cog", which is 5 words long.
    

**Example 2:**
    
    
    **Input:** beginWord = "hit", endWord = "cog", wordList = ["hot","dot","dog","lot","log"]
    **Output:** 0
    **Explanation:** The endWord "cog" is not in wordList, therefore there is no valid transformation sequence.
    

**Constraints:**

  * `1 <= beginWord.length <= 10`
  * `endWord.length == beginWord.length`
  * `1 <= wordList.length <= 5000`
  * `wordList[i].length == beginWord.length`
  * `beginWord`, `endWord`, and `wordList[i]` consist of lowercase English letters.
  * `beginWord != endWord`
  * All the words in `wordList` are **unique**.

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】bidirectional BFS solution — [`Solution0127_WordLadder_Approach1.java`](./Solution0127_WordLadder_Approach1.java)

#### 📝 Explanation

**Solution Video**

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Approach**

Let’s consider a simple example where the beginWord is "hit" and the endWord is "hot".

At first glance, it may seem like you can just directly change the letter "i" to "o" to form the word "hot". But in reality, unless you’re doing this intuitively, you're probably going through a mental process where you try replacing each character in the word with other letters to see if it results in a valid word.

This replacement process — trying to change each letter one at a time — is actually the core idea behind the algorithm.

For example, you would first try changing the first letter "h" to every other letter from "a" to "z" (so, "ait", "bit", "cit", etc.), and check if any of those words are valid or match the endWord. If nothing matches, you move on to the next letter, "i", and do the same. When you reach "hot" by changing "i" to "o", you've found a valid transformation.

In this specific case, since you go from "hit" to "hot" in one transformation, the shortest transformation sequence has a length of 2. According to Example 1, the beginWord is also counted as part of the sequence, so it's:
"hit" → "hot" = 2 steps.

This step-by-step letter replacement is the foundation of the algorithm used to solve the Word Ladder problem.

**How it works**

**Data Structure Setup**

**Initialization Rationale:**
- `wordSet`: Converts list lookup O(n) to set lookup O(1)
- `begin_set` and `end_set`: Manage the "search frontier" for each direction
- `steps = 1`: Include beginWord in the step count
- `visited`: Prevent revisiting same words and infinite loops

---

**Round 1 Execution (steps = 1)**

**Phase 1: Direction Selection**

**Direction Selection Strategy:** When sets have equal size, default to begin_set. Always search from the smaller (or equal) set to maximize efficiency.

**Phase 2: Candidate Generation from begin_set {"hit"}**

**Position 0: Replace 'h' with other characters**

**Position 1: Replace 'i' with other characters**

**Position 2: Replace 't' with other characters**

**Phase 3: Candidate Validation and Processing**

**Detailed Check for "hot"**

**Phase 4: Round 1 Completion**

**Round 1 Summary:**
- Search origin: {"hit"}
- Generated candidates: 1 ("hot")
- Intersections found: None
- Next level: {"hot"}

---

**Round 2 Execution (steps = 2)**

**Phase 1: Direction Selection**

**Phase 2: Candidate Generation from begin_set {"hot"}**

**Position 0: Replace 'h' with other characters**

**Position 1: Replace 'o' with other characters**

**Position 2: Replace 't' with other characters**

**Phase 3: Multiple Candidate Processing**

**Validation of "dot"**

**Validation of "lot"**

**Phase 4: Round 2 Completion**

---

**Round 3 Execution (steps = 3)**

**Phase 1: Direction Selection**

**Strategic Direction Change:** When one side grows larger, switch to search from the smaller side for optimal efficiency. This dynamic direction selection is a core principle of bidirectional BFS.

**Phase 2: Reverse Direction Search from begin_set {"cog"}**

**Position 0: Replace 'c' with other characters**

**Position 1: Replace 'o' with other characters**

**Position 2: Replace 'g' with other characters**

**Phase 3: Critical Intersection Detection**

**Validation of "dog"**

**Important Note on Step Counting:**
The actual implementation needs careful handling of step counting in bidirectional search:

---

**Key Insights from Execution Trace**

**Insight 1: Dynamic Strategy Selection Power**

**Insight 2: Early Termination Benefit**

**Insight 3: Visited Set Importance**

**Insight 4: Data Structure Selection Impact**

---

**Complexity**

Based on Python. Other languages might be different.

- Time complexity: $$O(m^2 * n)$$
    - M = length of each word, N = number of words in wordList
    - In the worst case, we might visit all words in the wordList
    - For each word, we try changing each of the M positions
    - For each position, we try all 26 letters
    - Creating each new word takes O(M) time due to string slicing: word[:i] + c + word[i+1:]
    - Set operations (lookup, add) are O(1) on average

    **O(N) words × O(M) positions × O(26) letters × O(M) string creation = O(M² × N)**

- Space complexity: $$O(m * n)$$
    - word_set: O(M × N) to store all words from wordList
    - visited: O(M × N) in worst case (all words visited)
    - begin_set, end_set, next_set: O(M × N) combined in worst case

_Explanation source: [original post](https://leetcode.com/problems/word-ladder/solutions/6987617/)_

```java
import java.util.*;

public class Solution0127_WordLadder_Approach1 {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        Set<String> wordSet = new HashSet<>(wordList);
        if (!wordSet.contains(endWord)) return 0;

        Set<String> beginSet = new HashSet<>();
        Set<String> endSet = new HashSet<>();
        Set<String> visited = new HashSet<>();

        beginSet.add(beginWord);
        endSet.add(endWord);
        int steps = 1;

        while (!beginSet.isEmpty() && !endSet.isEmpty()) {
            if (beginSet.size() > endSet.size()) {
                Set<String> temp = beginSet;
                beginSet = endSet;
                endSet = temp;
            }

            Set<String> nextSet = new HashSet<>();

            for (String word : beginSet) {
                for (int i = 0; i < word.length(); i++) {
                    for (char c = 'a'; c <= 'z'; c++) {
                        if (c == word.charAt(i)) continue;

                        String newWord = word.substring(0, i) + c + word.substring(i + 1);
                        if (endSet.contains(newWord)) return steps + 1;

                        if (wordSet.contains(newWord) && !visited.contains(newWord)) {
                            visited.add(newWord);
                            nextSet.add(newWord);
                        }
                    }
                }
            }

            beginSet = nextSet;
            steps++;
        }

        return 0;        
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0127_WordLadder_Approach2.java`](./Solution0127_WordLadder_Approach2.java)

```java
import java.util.*;

package java;

public class Solution0127_WordLadder_Approach2 {

    public int ladderLength(
        String beginWord,
        String endWord,
        List<String> wordList
    ) {
        Map<String, List<String>> adjlist = new HashMap<>();
        wordList.add(beginWord);
        for (String word : wordList) {
            StringBuilder string = null;
            for (int i = 0; i < word.length(); i++) {
                string = new StringBuilder(word);
                string.setCharAt(i, '*');
                List<String> wordlist = adjlist.getOrDefault(
                    string.toString(),
                    new ArrayList<String>()
                );
                wordlist.add(word);
                adjlist.put(string.toString(), wordlist);
            }
        }

        Queue<String> queue = new LinkedList<>();
        queue.offer(beginWord);
        Set<String> visited = new HashSet<>();
        visited.add(beginWord);
        int step = 1;
        StringBuilder string = null;
        while (!queue.isEmpty()) {
            step++;
            int size = queue.size();
            for (int j = 0; j < size; j++) {
                String str = queue.poll();

                for (int i = 0; i < str.length(); i++) {
                    string = new StringBuilder(str);
                    string.setCharAt(i, '*');
                    for (String pat : adjlist.get(string.toString())) {
                        if (pat.equals(endWord)) {
                            return step;
                        }
                        if (visited.contains(pat)) {
                            continue;
                        }
                        queue.offer(pat);
                        visited.add(pat);
                    }
                }
            }
            // step++;
        }
        return 0;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0127_WordLadder_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_0127_word_ladder/java/Solution0127_WordLadder_Approach1Test.java)
- [`Solution0127_WordLadder_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_0127_word_ladder/java/Solution0127_WordLadder_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
