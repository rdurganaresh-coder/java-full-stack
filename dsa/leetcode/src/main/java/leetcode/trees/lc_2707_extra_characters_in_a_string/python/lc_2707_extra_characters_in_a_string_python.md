[← Back to Trees & Tries](../../README.md)

# 🧩 #2707 — Extra Characters in a String (Python)

## 📖 Problem Statement

You are given a **0-indexed** string `s` and a dictionary of words `dictionary`. You have to break `s` into one or more **non-overlapping** substrings such that each substring is present in `dictionary`. There may be some **extra characters** in `s` which are not present in any of the substrings.

Return _the**minimum** number of extra characters left over if you break up _`s` _optimally._

**Example 1:**
    
    
    **Input:** s = "leetscode", dictionary = ["leet","code","leetcode"]
    **Output:** 1
    **Explanation:** We can break s in two substrings: "leet" from index 0 to 3 and "code" from index 5 to 8. There is only 1 unused character (at index 4), so we return 1.
    
    

**Example 2:**
    
    
    **Input:** s = "sayhelloworld", dictionary = ["hello","world"]
    **Output:** 3
    **Explanation:** We can break s in two substrings: "hello" from index 3 to 7 and "world" from index 8 to 12. The characters at indices 0, 1, 2 are not used in any substring and thus are considered as extra characters. Hence, we return 3.
    

**Constraints:**

  * `1 <= s.length <= 50`
  * `1 <= dictionary.length <= 50`
  * `1 <= dictionary[i].length <= 50`
  * `dictionary[i]` and `s` consists of only lowercase English letters
  * `dictionary` contains distinct words

---

## 🐍 Python Solutions

**Python tests:** [`Solution2707_ExtraCharactersInAString_Approach1_test.py`](../../../../../../test/python/trees/lc_2707_extra_characters_in_a_string/Solution2707_ExtraCharactersInAString_Approach1_test.py) · [`Solution2707_ExtraCharactersInAString_Approach2_test.py`](../../../../../../test/python/trees/lc_2707_extra_characters_in_a_string/Solution2707_ExtraCharactersInAString_Approach2_test.py) · [`Solution2707_ExtraCharactersInAString_Approach3_test.py`](../../../../../../test/python/trees/lc_2707_extra_characters_in_a_string/Solution2707_ExtraCharactersInAString_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2707_ExtraCharactersInAString_Approach1.py`](./Solution2707_ExtraCharactersInAString_Approach1.py)

```python
class Solution2707_ExtraCharactersInAString_Approach1:
    def minExtraChar(self, s: str, dictionary: List[str]) -> int:
        n, dictionary_set = len(s), set(dictionary)
        @cache
        def dp(start):
            if start == n:
                return 0
            # To count this character as a left over character 
            # move to index 'start + 1'
            ans = dp(start + 1) + 1
            for end in range(start, n):
                curr = s[start: end + 1]
                if curr in dictionary_set:
                    ans = min(ans, dp(end + 1))
            return ans

        return dp(0)
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2707_ExtraCharactersInAString_Approach2.py`](./Solution2707_ExtraCharactersInAString_Approach2.py)

```python
class Solution2707_ExtraCharactersInAString_Approach2:
    def minExtraChar(self, s: str, dictionary: List[str]) -> int:
        n = len(s)
        dictionary_set = set(dictionary)
        dp = [0] * (len(s) + 1)

        for start in range(n - 1, -1, -1):
            dp[start] = 1 + dp[start + 1]
            for end in range(start, n):
                curr = s[start: end + 1]
                if curr in dictionary_set:
                    dp[start] = min(dp[start], dp[end + 1])

        return dp[0]
```

### 🐍 Python 3: Official Editorial #3 — [`Solution2707_ExtraCharactersInAString_Approach3.py`](./Solution2707_ExtraCharactersInAString_Approach3.py)

```python
class TrieNode:
    def __init__(self):
        self.children = {}
        self.is_word = False

class Solution2707_ExtraCharactersInAString_Approach3:
    def minExtraChar(self, s: str, dictionary: List[str]) -> int:
        n = len(s)
        root = self.buildTrie(dictionary)

        @cache
        def dp(start):
            if start == n:
                return 0
            # To count this character as a left over character 
            # move to index 'start + 1'
            ans = dp(start + 1) + 1
            node = root
            for end in range(start, n):
                if s[end] not in node.children:
                    break
                node = node.children[s[end]]
                if node.is_word:
                    ans = min(ans, dp(end + 1))
            return ans

        return dp(0)

    def buildTrie(self, dictionary):
        root = TrieNode()
        for word in dictionary:
            node = root
            for char in word:
                if char not in node.children:
                    node.children[char] = TrieNode()
                node = node.children[char]
            node.is_word = True
        return root
```
