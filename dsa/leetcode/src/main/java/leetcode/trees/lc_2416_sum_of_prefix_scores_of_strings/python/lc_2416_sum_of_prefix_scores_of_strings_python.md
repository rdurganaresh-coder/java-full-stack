[← Back to Trees & Tries](../../README.md)

# 🧩 #2416 — Sum of Prefix Scores of Strings (Python)

## 📖 Problem Statement

You are given an array `words` of size `n` consisting of **non-empty** strings.

We define the **score** of a string `term` as the **number** of strings `words[i]` such that `term` is a **prefix** of `words[i]`.

  * For example, if `words = ["a", "ab", "abc", "cab"]`, then the score of `"ab"` is `2`, since `"ab"` is a prefix of both `"ab"` and `"abc"`.



Return _an array_`answer` _of size_`n` _where_`answer[i]`_is the**sum** of scores of every **non-empty** prefix of _`words[i]`.

**Note** that a string is considered as a prefix of itself.

**Example 1:**
    
    
    **Input:** words = ["abc","ab","bc","b"]
    **Output:** [5,4,3,2]
    **Explanation:** The answer for each string is the following:
    - "abc" has 3 prefixes: "a", "ab", and "abc".
    - There are 2 strings with the prefix "a", 2 strings with the prefix "ab", and 1 string with the prefix "abc".
    The total is answer[0] = 2 + 2 + 1 = 5.
    - "ab" has 2 prefixes: "a" and "ab".
    - There are 2 strings with the prefix "a", and 2 strings with the prefix "ab".
    The total is answer[1] = 2 + 2 = 4.
    - "bc" has 2 prefixes: "b" and "bc".
    - There are 2 strings with the prefix "b", and 1 string with the prefix "bc".
    The total is answer[2] = 2 + 1 = 3.
    - "b" has 1 prefix: "b".
    - There are 2 strings with the prefix "b".
    The total is answer[3] = 2.
    

**Example 2:**
    
    
    **Input:** words = ["abcd"]
    **Output:** [4]
    **Explanation:**
    "abcd" has 4 prefixes: "a", "ab", "abc", and "abcd".
    Each prefix has a score of one, so the total is answer[0] = 1 + 1 + 1 + 1 = 4.
    

**Constraints:**

  * `1 <= words.length <= 1000`
  * `1 <= words[i].length <= 1000`
  * `words[i]` consists of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2416_SumOfPrefixScoresOfStrings_test.py`](../../../../../../test/python/trees/lc_2416_sum_of_prefix_scores_of_strings/Solution2416_SumOfPrefixScoresOfStrings_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2416_SumOfPrefixScoresOfStrings.py`](./Solution2416_SumOfPrefixScoresOfStrings.py)

```python
class trie_node:
    def __init__(self):
        self.next = [None] * 26
        self.cnt = 0


class Solution2416_SumOfPrefixScoresOfStrings:
    def __init__(self):
        # Initialize the root node of the trie.
        self.root = trie_node()

    # Insert function for the word.
    def insert(self, word):
        node = self.root
        for c in word:
            # If new prefix, create a new trie node.
            if node.next[ord(c) - ord("a")] is None:
                node.next[ord(c) - ord("a")] = trie_node()
            # Increment the count of the current prefix.
            node.next[ord(c) - ord("a")].cnt += 1
            node = node.next[ord(c) - ord("a")]

    # Calculate the prefix count using this function.
    def count(self, s):
        node = self.root
        ans = 0
        # The ans would store the total sum of counts.
        for c in s:
            ans += node.next[ord(c) - ord("a")].cnt
            node = node.next[ord(c) - ord("a")]
        return ans

    def sumPrefixScores(self, words):
        N = len(words)
        # Insert words in trie.
        for i in range(N):
            self.insert(words[i])
        scores = [0] * N
        for i in range(N):
            # Get the count of all prefixes of given string.
            scores[i] = self.count(words[i])
        return scores
```
