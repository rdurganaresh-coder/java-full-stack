[← Back to Backtracking](../../README.md)

# 🧩 #320 — Generalized Abbreviation (Python)

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/generalized-abbreviation/)._

---

## 🐍 Python Solutions

**Python tests:** [`Solution0320_GeneralizedAbbreviation_Approach1_test.py`](../../../../../../test/python/backtracking/lc_0320_generalized_abbreviation/Solution0320_GeneralizedAbbreviation_Approach1_test.py) · [`Solution0320_GeneralizedAbbreviation_Approach2_test.py`](../../../../../../test/python/backtracking/lc_0320_generalized_abbreviation/Solution0320_GeneralizedAbbreviation_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0320_GeneralizedAbbreviation_Approach1.py`](./Solution0320_GeneralizedAbbreviation_Approach1.py)

```python
class Solution0320_GeneralizedAbbreviation_Approach1:
    def store_abbreviations(
        self, abbreviations, word, curr_word, index, abbreviated_count
    ):
        if index == len(word):
            # If the length of the last abbreviated substring is 0, add an empty string.
            if abbreviated_count > 0:
                curr_word += str(abbreviated_count)
            abbreviations.append(curr_word)
            return

        # Option 1: Keep the current character.
        self.store_abbreviations(
            abbreviations,
            word,
            curr_word
            + (str(abbreviated_count) if abbreviated_count > 0 else "")
            + word[index],
            index + 1,
            0,
        )

        # Option 2: Abbreviate the current character.
        self.store_abbreviations(
            abbreviations, word, curr_word, index + 1, abbreviated_count + 1
        )

    def generateAbbreviations(self, word):
        abbreviations = []
        self.store_abbreviations(abbreviations, word, "", 0, 0)
        return abbreviations
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0320_GeneralizedAbbreviation_Approach2.py`](./Solution0320_GeneralizedAbbreviation_Approach2.py)

```python
class Solution0320_GeneralizedAbbreviation_Approach2:
    def generateAbbreviations(self, word):
        N = len(word)
        abbreviations = []

        for mask in range(1 << N):
            curr_word = []
            abbreviated_count = 0

            for index in range(N):
                # If the bit at the position index is 1, increment the abbreviated substring.
                if mask & (1 << index):
                    abbreviated_count += 1
                else:
                    # Append the last substring and then the current character.
                    if abbreviated_count > 0:
                        curr_word.append(str(abbreviated_count))
                        abbreviated_count = 0
                    curr_word.append(word[index])

            if abbreviated_count > 0:
                curr_word.append(str(abbreviated_count))

            abbreviations.append("".join(curr_word))

        return abbreviations
```
