[← Back to Trees & Tries](../../README.md)

# 🧩 #139 — Word Break (Python)

## 📖 Problem Statement

Given a string `s` and a dictionary of strings `wordDict`, return `true` if `s` can be segmented into a space-separated sequence of one or more dictionary words.

**Note** that the same word in the dictionary may be reused multiple times in the segmentation.

**Example 1:**
    
    
    **Input:** s = "leetcode", wordDict = ["leet","code"]
    **Output:** true
    **Explanation:** Return true because "leetcode" can be segmented as "leet code".
    

**Example 2:**
    
    
    **Input:** s = "applepenapple", wordDict = ["apple","pen"]
    **Output:** true
    **Explanation:** Return true because "applepenapple" can be segmented as "apple pen apple".
    Note that you are allowed to reuse a dictionary word.
    

**Example 3:**
    
    
    **Input:** s = "catsandog", wordDict = ["cats","dog","sand","and","cat"]
    **Output:** false
    

**Constraints:**

  * `1 <= s.length <= 300`
  * `1 <= wordDict.length <= 1000`
  * `1 <= wordDict[i].length <= 20`
  * `s` and `wordDict[i]` consist of only lowercase English letters.
  * All the strings of `wordDict` are **unique**.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0139_WordBreak_Approach1_test.py`](../../../../../../test/python/trees/lc_0139_word_break/Solution0139_WordBreak_Approach1_test.py) · [`Solution0139_WordBreak_Approach2_test.py`](../../../../../../test/python/trees/lc_0139_word_break/Solution0139_WordBreak_Approach2_test.py) · [`Solution0139_WordBreak_Approach3_test.py`](../../../../../../test/python/trees/lc_0139_word_break/Solution0139_WordBreak_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0139_WordBreak_Approach1.py`](./Solution0139_WordBreak_Approach1.py)

```python
class Solution0139_WordBreak_Approach1:
    def wordBreak(self, s: str, wordDict: List[str]) -> bool:
        words = set(wordDict)
        queue = deque([0])
        seen = set()

        while queue:
            start = queue.popleft()
            if start == len(s):
                return True

            for end in range(start + 1, len(s) + 1):
                if end in seen:
                    continue

                if s[start:end] in words:
                    queue.append(end)
                    seen.add(end)

        return False
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0139_WordBreak_Approach2.py`](./Solution0139_WordBreak_Approach2.py)

```python
class Solution0139_WordBreak_Approach2:
    def wordBreak(self, s: str, wordDict: List[str]) -> bool:
        @cache
        def dp(i):
            if i < 0:
                return True

            for word in wordDict:
                if s[i - len(word) + 1 : i + 1] == word and dp(i - len(word)):
                    return True

            return False

        return dp(len(s) - 1)
```

### 🐍 Python 3: Official Editorial #3 — [`Solution0139_WordBreak_Approach3.py`](./Solution0139_WordBreak_Approach3.py)

```python
class Solution0139_WordBreak_Approach3:
    def wordBreak(self, s: str, wordDict: List[str]) -> bool:
        dp = [False] * len(s)
        for i in range(len(s)):
            for word in wordDict:
                # Handle out of bounds case
                if i < len(word) - 1:
                    continue

                if i == len(word) - 1 or dp[i - len(word)]:
                    if s[i - len(word) + 1 : i + 1] == word:
                        dp[i] = True
                        break

        return dp[-1]
```
