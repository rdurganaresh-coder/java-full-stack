[← Back to Trees & Tries](../../README.md)

# 🧩 #140 — Word Break II (Python)

## 📖 Problem Statement

Given a string `s` and a dictionary of strings `wordDict`, add spaces in `s` to construct a sentence where each word is a valid dictionary word. Return all such possible sentences in **any order**.

**Note** that the same word in the dictionary may be reused multiple times in the segmentation.

**Example 1:**
    
    
    **Input:** s = "catsanddog", wordDict = ["cat","cats","and","sand","dog"]
    **Output:** ["cats and dog","cat sand dog"]
    

**Example 2:**
    
    
    **Input:** s = "pineapplepenapple", wordDict = ["apple","pen","applepen","pine","pineapple"]
    **Output:** ["pine apple pen apple","pineapple pen apple","pine applepen apple"]
    **Explanation:** Note that you are allowed to reuse a dictionary word.
    

**Example 3:**
    
    
    **Input:** s = "catsandog", wordDict = ["cats","dog","sand","and","cat"]
    **Output:** []
    

**Constraints:**

  * `1 <= s.length <= 20`
  * `1 <= wordDict.length <= 1000`
  * `1 <= wordDict[i].length <= 10`
  * `s` and `wordDict[i]` consist of only lowercase English letters.
  * All the strings of `wordDict` are **unique**.
  * Input is generated in a way that the length of the answer doesn't exceed 10^5.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0140_WordBreakIi_Approach1_test.py`](../../../../../../test/python/trees/lc_0140_word_break_ii/Solution0140_WordBreakIi_Approach1_test.py) · [`Solution0140_WordBreakIi_Approach2_test.py`](../../../../../../test/python/trees/lc_0140_word_break_ii/Solution0140_WordBreakIi_Approach2_test.py) · [`Solution0140_WordBreakIi_Approach3_test.py`](../../../../../../test/python/trees/lc_0140_word_break_ii/Solution0140_WordBreakIi_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0140_WordBreakIi_Approach1.py`](./Solution0140_WordBreakIi_Approach1.py)

```python
class Solution0140_WordBreakIi_Approach1:
    def wordBreak(self, s: str, wordDict: List[str]) -> List[str]:
        # Convert wordDict to a set for O(1) lookups
        word_set = set(wordDict)
        results = []
        # Start the backtracking process
        self._backtrack(s, word_set, [], results, 0)
        return results

    def _backtrack(
        self,
        s: str,
        word_set: set,
        current_sentence: List[str],
        results: List[str],
        start_index: int,
    ):
        # If we've reached the end of the string, add the current sentence to results
        if start_index == len(s):
            results.append(" ".join(current_sentence))
            return

        # Iterate over possible end indices
        for end_index in range(start_index + 1, len(s) + 1):
            word = s[start_index:end_index]
            # If the word is in the set, proceed with backtracking
            if word in word_set:
                current_sentence.append(word)
                # Recursively call backtrack with the new end index
                self._backtrack(
                    s, word_set, current_sentence, results, end_index
                )
                # Remove the last word to backtrack
                current_sentence.pop()
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0140_WordBreakIi_Approach2.py`](./Solution0140_WordBreakIi_Approach2.py)

```python
class Solution0140_WordBreakIi_Approach2:
    def wordBreak(self, s: str, wordDict: List[str]) -> List[str]:
        word_set = set(wordDict)
        memoization = {}
        return self._dfs(s, word_set, memoization)

    # Depth-first search function to find all possible word break combinations
    def _dfs(
        self, remaining_str: str, word_set: set, memoization: dict
    ) -> List[str]:
        # Check if result for this substring is already memoized
        if remaining_str in memoization:
            return memoization[remaining_str]
        # Base case: when the string is empty, return a list containing an empty string
        if not remaining_str:
            return [""]
        results = []
        for i in range(1, len(remaining_str) + 1):
            current_word = remaining_str[:i]
            # If the current substring is a valid word
            if current_word in word_set:
                for next_word in self._dfs(
                    remaining_str[i:], word_set, memoization
                ):
                    # Append current word and next word with space in between if next word exists
                    results.append(
                        current_word + (" " if next_word else "") + next_word
                    )
        # Memoize the results for the current substring
        memoization[remaining_str] = results
        return results
```

### 🐍 Python 3: Official Editorial #3 — [`Solution0140_WordBreakIi_Approach3.py`](./Solution0140_WordBreakIi_Approach3.py)

```python
class Solution0140_WordBreakIi_Approach3:
    def wordBreak(self, s: str, wordDict: List[str]) -> List[str]:
        # Map to store results of subproblems
        dp = {}

        # Iterate from the end of the string to the beginning
        for start_idx in range(len(s), -1, -1):
            # List to store valid sentences starting from start_idx
            valid_sentences = []

            # Iterate from start_idx to the end of the string
            for end_idx in range(start_idx, len(s)):
                # Extract substring from start_idx to end_idx
                current_word = s[start_idx : end_idx + 1]

                # Check if the current substring is a valid word
                if self.is_word_in_dict(current_word, wordDict):
                    # If it's the last word, add it as a valid sentence
                    if end_idx == len(s) - 1:
                        valid_sentences.append(current_word)
                    else:
                        # If it's not the last word, append it to each sentence formed by the remaining substring
                        sentences_from_next_index = dp.get(end_idx + 1, [])
                        for sentence in sentences_from_next_index:
                            valid_sentences.append(
                                current_word + " " + sentence
                            )

            # Store the valid sentences in dp
            dp[start_idx] = valid_sentences

        # Return the sentences formed from the entire string
        return dp.get(0, [])

    # Helper function to check if a word is in the word dictionary
    def is_word_in_dict(self, word: str, word_dict: List[str]) -> bool:
        return word in word_dict
```
