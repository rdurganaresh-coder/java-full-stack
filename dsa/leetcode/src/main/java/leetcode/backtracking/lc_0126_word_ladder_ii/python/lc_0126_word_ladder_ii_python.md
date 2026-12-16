[← Back to Backtracking](../../README.md)

# 🧩 #126 — Word Ladder II (Python)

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

## 🐍 Python Solutions

**Python tests:** [`Solution0126_WordLadderIi_test.py`](../../../../../../test/python/backtracking/lc_0126_word_ladder_ii/Solution0126_WordLadderIi_test.py)

### 🐍 Python 1: 💯✅I spent 3 hours developing this fastest approach. Check it out and don't forget to drop a like💯✅ — [`Solution0126_WordLadderIi.py`](./Solution0126_WordLadderIi.py)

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

```python
class Solution0126_WordLadderIi:
    def findLadders(self, beginWord: str, endWord: str, wordList: List[str]) -> List[List[str]]:
        depthMap = {}
        ans = []

        def dfs(word, seq):
            if word == beginWord:
                ans.append(seq[::-1])
                return

            steps = depthMap[word]
            for i in range(len(word)):
                original = word[i]
                for ch in 'abcdefghijklmnopqrstuvwxyz':
                    word = word[:i] + ch + word[i+1:]
                    if word in depthMap and depthMap[word] + 1 == steps:
                        seq.append(word)
                        dfs(word, seq)
                        seq.pop()
                word = word[:i] + original + word[i+1:]

        wordSet = set(wordList)
        q = deque([beginWord])
        depthMap[beginWord] = 1
        wordSet.discard(beginWord) 

        while q:
            word = q.popleft()
            steps = depthMap[word]
            if word == endWord:
                break
            for i in range(len(word)):
                original = word[i]
                for ch in 'abcdefghijklmnopqrstuvwxyz':
                    word = word[:i] + ch + word[i+1:]
                    if word in wordSet:
                        q.append(word)
                        wordSet.discard(word)
                        depthMap[word] = steps + 1  
                word = word[:i] + original + word[i+1:] 


        if endWord in depthMap:
            seq = [endWord]
            dfs(endWord, seq)

        return ans













        # queue = deque([[beginWord]])
        # wordSet = set(wordList)
        # visited = set()
        # res = []
        # patterns = defaultdict(list)
        # for word in wordList:
        #     for i in range(len(word)):
        #         curPattern = word[:i] + "*" + word[i + 1:]
        #         patterns[curPattern].append(word)
        # while queue:
        #     currLayer = set()
        #     for _ in range(len(queue)):
        #         curList = queue.popleft()
        #         lastWord = curList[-1]
        #         if lastWord == endWord:
        #             res.append(curList)
        #         for i in range(len(lastWord)):    
        #             newWord = lastWord[:i] + "*" + lastWord[i + 1:]
        #             for pattern in patterns[newWord]:
        #                 if pattern in wordSet and pattern not in visited:
        #                     queue.append(curList + [pattern])
        #                     currLayer.add(pattern)
        #     visited.update(currLayer)

        # return res














        # if endWord not in wordList:
        #     return []



        # def bfs(beginWord, endWord, patterns):
        #     graph = defaultdict(set)
        #     queue = deque([beginWord])
        #     visited = set([beginWord])
        #     found = False
        #     localVisited = set()

        #     while queue and not found:
        #         for _ in range(len(queue)):
        #             word = queue.popleft()
        #             for i in range(len(word)):
        #                 curPattern = word[:i] + "A*" + word[i + 1:]
        #                 for neighbor in patterns[curPattern]:
        #                     if neighbor == endWord:
        #                         found = True
        #                     if neighbor not in visited:
        #                         localVisited.add(neighbor)
        #                         queue.append(neighbor)
        #                         graph[word].add(neighbor)
        #         visited.update(localVisited)
        #     return graph if found else None

        # def dfs(word, endWord, graph, path, res):
        #     path.append(word)
        #     if word == endWord:
        #         res.append(list(path))
        #     else:
        #         for neighbor in graph[word]:
        #             dfs(neighbor, endWord, graph, path, res)
        #     path.pop()

        # graph = bfs(beginWord, endWord, patterns)
        # if not graph:
        #     return []

        # res = []
        # dfs(beginWord, endWord, graph, [], res)
        # return res
```
