[← Back to Strings](../../README.md)

# 🧩 #1002 — Find Common Characters (Python)

## 📖 Problem Statement

Given a string array `words`, return _an array of all characters that show up in all strings within the_`words` _(including duplicates)_. You may return the answer in **any order**.

**Example 1:**
    
    
    **Input:** words = ["bella","label","roller"]
    **Output:** ["e","l","l"]
    

**Example 2:**
    
    
    **Input:** words = ["cool","lock","cook"]
    **Output:** ["c","o"]
    

**Constraints:**

  * `1 <= words.length <= 100`
  * `1 <= words[i].length <= 100`
  * `words[i]` consists of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1002_FindCommonCharacters_test.py`](../../../../../../test/python/strings/lc_1002_find_common_characters/Solution1002_FindCommonCharacters_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1002_FindCommonCharacters.py`](./Solution1002_FindCommonCharacters.py)

```python
class Solution1002_FindCommonCharacters:

    def commonChars(self, words: List[str]) -> List[str]:
        words_size = len(words)
        result = []

        # Initialize common_character_counts with the characters from the first word
        common_character_counts = collections.Counter(words[0])

        for i in range(1, words_size):
            # Count characters in the current word
            current_character_counts = collections.Counter(words[i])

            # Update the common character counts to keep the minimum counts
            for letter in common_character_counts.keys():
                common_character_counts[letter] = min(
                    common_character_counts[letter],
                    current_character_counts[letter],
                )

        # Collect the common characters based on the final counts
        for letter, count in common_character_counts.items():
            for _ in range(count):
                result.append(letter)

        return result
```
