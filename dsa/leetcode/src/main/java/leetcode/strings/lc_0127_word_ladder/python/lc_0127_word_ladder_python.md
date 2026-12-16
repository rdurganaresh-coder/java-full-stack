[← Back to Strings](../../README.md)

# 🧩 #127 — Word Ladder (Python)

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

## 🐍 Python Solutions

**Python tests:** [`Solution0127_WordLadder_Approach1_test.py`](../../../../../../test/python/strings/lc_0127_word_ladder/Solution0127_WordLadder_Approach1_test.py) · [`Solution0127_WordLadder_Approach2_test.py`](../../../../../../test/python/strings/lc_0127_word_ladder/Solution0127_WordLadder_Approach2_test.py) · [`Solution0127_WordLadder_Approach3_test.py`](../../../../../../test/python/strings/lc_0127_word_ladder/Solution0127_WordLadder_Approach3_test.py)

### 🐍 Python 1: 【Video】bidirectional BFS solution — [`Solution0127_WordLadder_Approach1.py`](./Solution0127_WordLadder_Approach1.py)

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

```python
class Solution0127_WordLadder_Approach1:
    def ladderLength(self, beginWord: str, endWord: str, wordList: List[str]) -> int:
        wordSet = set(wordList)
        if endWord not in wordSet:
            return 0

        begin_set = {beginWord}
        end_set = {endWord}
        visited = set()
        steps = 1

        while begin_set and end_set:
            if len(begin_set) > len(end_set):
                begin_set, end_set = end_set, begin_set

            next_set = set()

            for word in begin_set:
                for i in range(len(word)):
                    for c in string.ascii_lowercase:
                        if c == word[i]:
                            continue

                        new_word = word[:i] + c + word[i+1:]

                        if new_word in end_set:
                            return steps + 1

                        if new_word in wordSet and new_word not in visited:
                            visited.add(new_word)
                            next_set.add(new_word)

            begin_set = next_set
            steps += 1

        return 0
```

### 🐍 Python 2: 🚁Beat 100%🪜BFS to the Rescue!🎯Stop Struggling with Word Ladder💡 — [`Solution0127_WordLadder_Approach2.py`](./Solution0127_WordLadder_Approach2.py)

#### 📝 Explanation

**🔥Beat 100%🔥 Shortest Path to Transform Words! 💬➡️🎯 Stop Struggling with Word Ladder – 🪜BFS to the Rescue!🚁💡**

---

**🧠 Intuition 🧠**

Imagine each word as a **city 🏙️**, and you can fly ✈️ from one city to another if the word changes by **one letter only 🔡**.

So what are we really doing?

> We are trying to reach the `endWord 🎯` from the `beginWord 🚀` with the **fewest transformations 🔁** using only the words in the dictionary 📖.

Sounds like a **shortest path problem**, right? 🤯
✅ Yup, that means – **BFS is the weapon of choice! 🗡️**

---

**🪜 Approach (KISS – Keep It Short & Simple) 🧊**

1. 📦 Convert `wordList` into a **set** for O(1) lookups.
2. 🪜 Use a **queue** to perform BFS starting from `beginWord` at step 1.
3. 🔄 For each word, change each character to all 26 letters and check if that word is in the set.
4. ✅ If found, remove it (mark visited), add to queue with steps +1.
5. 🎯 If `endWord` is found, return steps.
6. ❌ If you exhaust the queue, return 0.

---

**🔍 Visualization 🔍**

Input:

Path:

🎯 **Steps = 5**

---

**📊 Complexity 📊**

- **Time Complexity:** $$O(N \times M \times 26)$$
  (N = number of words, M = length of each word, 26 letters tried per character)

- **Space Complexity:** $$O(N)$$
  For the queue and visited set

---

**Code 🐍**

---

**If you're not solving Word Ladder like this, you're wasting time! ⏰🔥**

---
**🧡Jay Shree Ram!! Happy Learnings!!**

_Explanation source: [original post](https://leetcode.com/problems/word-ladder/solutions/6880301/)_

```python
from collections import deque
from typing import List

class Solution0127_WordLadder_Approach2:
    def ladderLength(self, beginWord: str, endWord: str, wordList: List[str]) -> int:
        wordset = set(wordList)
        if endWord not in wordset:
            return 0

        q = deque([(beginWord, 1)])

        while q:
            word, steps = q.popleft()

            if word == endWord:
                return steps

            for i in range(len(word)):
                for ch in range(26):
                    transformed = word[:i] + chr(ord('a') + ch) + word[i+1:]
                    if transformed in wordset:
                        wordset.remove(transformed)
                        q.append((transformed, steps + 1))
        return 0
```

### 🐍 Python 3: Very easy to understand || Solved using BFS || Beats 100.00% — [`Solution0127_WordLadder_Approach3.py`](./Solution0127_WordLadder_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The problem requires finding the shortest transformation sequence from a beginWord to an endWord such that:

1. Each transformed word exists in the wordList.
2. Each transformation only changes one character.

This can be solved using Breadth-First Search (BFS) because BFS naturally explores all transformations level by level, ensuring we find the shortest path first.

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(N⋅L^2)$$ Where N is the number of words in the word list, and L is the length of each word. For each word, we test all its transformations (L⋅26).

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(N+M)$$ Where N is for the queue and M for the set storing the word list.

_Explanation source: [original post](https://leetcode.com/problems/word-ladder/solutions/6288962/)_

```python
from collections import deque

class Solution0127_WordLadder_Approach3:
    def ladderLength(self, beginWord: str, endWord: str, wordList: list) -> int:
        wordSet = set(wordList)  # Convert list to set for fast lookup
        if endWord not in wordSet:
            return 0

        queue = deque([(beginWord, 1)])  # BFS queue storing (word, steps)

        while queue:
            word, steps = queue.popleft()

            if word == endWord:
                return steps

            for i in range(len(word)):
                original = word[i]
                for ch in range(26):  # Check all possible single character changes
                    transformed = word[:i] + chr(ord('a') + ch) + word[i + 1:]
                    if transformed in wordSet:
                        wordSet.remove(transformed)  # Avoid revisiting
                        queue.append((transformed, steps + 1))

        return 0  # If no valid transformation is found
```
