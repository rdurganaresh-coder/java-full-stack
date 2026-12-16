[← Back to Strings](../../README.md)

# 🧩 #1408 — String Matching in an Array (Python)

## 📖 Problem Statement

Given an array of string `words`, return all strings in __`words` __ that are a substring of another word. You can return the answer in **any order**.

**Example 1:**
    
    
    **Input:** words = ["mass","as","hero","superhero"]
    **Output:** ["as","hero"]
    **Explanation:** "as" is substring of "mass" and "hero" is substring of "superhero".
    ["hero","as"] is also a valid answer.
    

**Example 2:**
    
    
    **Input:** words = ["leetcode","et","code"]
    **Output:** ["et","code"]
    **Explanation:** "et", "code" are substring of "leetcode".
    

**Example 3:**
    
    
    **Input:** words = ["blue","green","bu"]
    **Output:** []
    **Explanation:** No string of words is substring of another string.
    

**Constraints:**

  * `1 <= words.length <= 100`
  * `1 <= words[i].length <= 30`
  * `words[i]` contains only lowercase English letters.
  * All the strings of `words` are **unique**.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1408_StringMatchingInAnArray_Approach1_test.py`](../../../../../../test/python/strings/lc_1408_string_matching_in_an_array/Solution1408_StringMatchingInAnArray_Approach1_test.py) · [`Solution1408_StringMatchingInAnArray_Approach2_test.py`](../../../../../../test/python/strings/lc_1408_string_matching_in_an_array/Solution1408_StringMatchingInAnArray_Approach2_test.py) · [`Solution1408_StringMatchingInAnArray_Approach3_test.py`](../../../../../../test/python/strings/lc_1408_string_matching_in_an_array/Solution1408_StringMatchingInAnArray_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1408_StringMatchingInAnArray_Approach1.py`](./Solution1408_StringMatchingInAnArray_Approach1.py)

```python
class Solution1408_StringMatchingInAnArray_Approach1:
    def stringMatching(self, words):
        matching_words = []

        # Iterate through each word in the input list.
        for current_word_index in range(len(words)):
            # Compare the current word with all other words.
            for other_word_index in range(len(words)):
                # Skip comparing the word with itself.
                if current_word_index == other_word_index:
                    continue
                if words[current_word_index] in words[other_word_index]:
                    # Add it to the result list if true.
                    matching_words.append(words[current_word_index])
                    break  # No need to check further for this word.
        return matching_words
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1408_StringMatchingInAnArray_Approach2.py`](./Solution1408_StringMatchingInAnArray_Approach2.py)

```python
class Solution1408_StringMatchingInAnArray_Approach2:
    def stringMatching(self, words: List[str]) -> List[str]:
        matching_words = []

        for current_word_index in range(len(words)):
            lps = self._compute_lps_array(words[current_word_index])
            # Compare the current word with all other words.
            for other_word_index in range(len(words)):
                if current_word_index == other_word_index:
                    continue  # Skip comparing the word with itself.

                # Check if the current word is a substring of another word.
                if self._is_substring_of(
                    words[current_word_index], words[other_word_index], lps
                ):
                    matching_words.append(words[current_word_index])
                    break  # No need to check further for this word.

        return matching_words

    # Function to compute the LPS (Longest Prefix Suffix) array for the substring 'sub'.
    def _compute_lps_array(self, sub: str) -> List[int]:
        lps = [0] * len(sub)
        current_index = 1
        length = 0

        while current_index < len(sub):
            if sub[current_index] == sub[length]:
                length += 1
                lps[current_index] = length
                current_index += 1
            else:
                if length > 0:
                    length = lps[
                        length - 1
                    ]  # Backtrack using LPS array to find a shorter match.
                else:
                    current_index += 1
        return lps

    # Function to check if 'sub' is a substring of 'main' using the KMP algorithm.
    def _is_substring_of(self, sub: str, main: str, lps) -> bool:
        main_index = 0
        sub_index = 0

        while main_index < len(main):
            if main[main_index] == sub[sub_index]:
                main_index += 1
                sub_index += 1
                if sub_index == len(sub):
                    return True  # Found a match.
            else:
                if sub_index > 0:
                    # Use the LPS to skip unnecessary comparisons.
                    sub_index = lps[sub_index - 1]
                else:
                    main_index += 1
        return False  # No match found.
```

### 🐍 Python 3: Official Editorial #3 — [`Solution1408_StringMatchingInAnArray_Approach3.py`](./Solution1408_StringMatchingInAnArray_Approach3.py)

```python
class Solution1408_StringMatchingInAnArray_Approach3:

    class TrieNode:
        def __init__(self):
            # Tracks how many times this substring appears in the Trie.
            self.frequency = 0
            # Maps characters to their respective child nodes.
            self.child_nodes = {}

    def stringMatching(self, words: List[str]) -> List[str]:
        matching_words = []
        root = self.TrieNode()  # Initialize the root of the Trie.

        # Insert all suffixes of each word into the Trie.
        for word in words:
            for start_index in range(len(word)):
                # Insert each suffix starting from index start_index.
                self._insert_word(root, word[start_index:])

        # Check each word to see if it exists as a substring in the Trie.
        for word in words:
            if self._is_substring(root, word):
                matching_words.append(word)

        return matching_words

    def _insert_word(self, root: "TrieNode", word: str) -> None:
        current_node = root
        for char in word:
            if char not in current_node.child_nodes:
                # Create a new node if the character does not exist.
                current_node.child_nodes[char] = self.TrieNode()
            current_node = current_node.child_nodes[char]
            current_node.frequency += 1  # Increment the frequency of the node.

    def _is_substring(self, root: "TrieNode", word: str) -> bool:
        current_node = root
        for char in word:
            # Traverse the Trie following the characters of the word.
            current_node = current_node.child_nodes[char]
        # A word is a substring if its frequency in the Trie is greater than 1.
        return current_node.frequency > 1
```
