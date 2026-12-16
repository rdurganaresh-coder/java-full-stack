[← Back to Strings](../../README.md)

# 🧩 #884 — Uncommon Words from Two Sentences (Python)

## 📖 Problem Statement

A **sentence** is a string of single-space separated words where each word consists only of lowercase letters.

A word is **uncommon** if it appears exactly once in one of the sentences, and **does not appear** in the other sentence.

Given two **sentences** `s1` and `s2`, return _a list of all the**uncommon words**_. You may return the answer in **any order**.

**Example 1:**

**Input:** s1 = "this apple is sweet", s2 = "this apple is sour"

**Output:** ["sweet","sour"]

**Explanation:**

The word `"sweet"` appears only in `s1`, while the word `"sour"` appears only in `s2`.

**Example 2:**

**Input:** s1 = "apple apple", s2 = "banana"

**Output:** ["banana"]

**Constraints:**

  * `1 <= s1.length, s2.length <= 200`
  * `s1` and `s2` consist of lowercase English letters and spaces.
  * `s1` and `s2` do not have leading or trailing spaces.
  * All the words in `s1` and `s2` are separated by a single space.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0884_UncommonWordsFromTwoSentences_test.py`](../../../../../../test/python/strings/lc_0884_uncommon_words_from_two_sentences/Solution0884_UncommonWordsFromTwoSentences_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0884_UncommonWordsFromTwoSentences.py`](./Solution0884_UncommonWordsFromTwoSentences.py)

```python
class Solution0884_UncommonWordsFromTwoSentences:
    def uncommonFromSentences(self, A: str, B: str) -> List[str]:
        from collections import defaultdict

        count = defaultdict(int)

        # Count occurrences of words in sentence A
        for word in A.split():
            count[word] += 1

        # Count occurrences of words in sentence B
        for word in B.split():
            count[word] += 1

        # Collect words that appear exactly once
        return [word for word in count if count[word] == 1]
```
