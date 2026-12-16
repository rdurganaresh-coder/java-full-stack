[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #1813 — Sentence Similarity III (Python)

## 📖 Problem Statement

You are given two strings `sentence1` and `sentence2`, each representing a **sentence** composed of words. A sentence is a list of **words** that are separated by a **single** space with no leading or trailing spaces. Each word consists of only uppercase and lowercase English characters.

Two sentences `s1` and `s2` are considered **similar** if it is possible to insert an arbitrary sentence (_possibly empty_) inside one of these sentences such that the two sentences become equal. **Note** that the inserted sentence must be separated from existing words by spaces.

For example,

  * `s1 = "Hello Jane"` and `s2 = "Hello my name is Jane"` can be made equal by inserting `"my name is"` between `"Hello"` and `"Jane"` in s1.
  * `s1 = "Frog cool"` and `s2 = "Frogs are cool"` are **not** similar, since although there is a sentence `"s are"` inserted into `s1`, it is not separated from `"Frog"` by a space.



Given two sentences `sentence1` and `sentence2`, return **true** if `sentence1` and `sentence2` are **similar**. Otherwise, return **false**.

**Example 1:**

**Input:** sentence1 = "My name is Haley", sentence2 = "My Haley"

**Output:** true

**Explanation:**

`sentence2` can be turned to `sentence1` by inserting "name is" between "My" and "Haley".

**Example 2:**

**Input:** sentence1 = "of", sentence2 = "A lot of words"

**Output:** false

**Explanation:**

No single sentence can be inserted inside one of the sentences to make it equal to the other.

**Example 3:**

**Input:** sentence1 = "Eating right now", sentence2 = "Eating"

**Output:** true

**Explanation:**

`sentence2` can be turned to `sentence1` by inserting "right now" at the end of the sentence.

**Constraints:**

  * `1 <= sentence1.length, sentence2.length <= 100`
  * `sentence1` and `sentence2` consist of lowercase and uppercase English letters and spaces.
  * The words in `sentence1` and `sentence2` are separated by a single space.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1813_SentenceSimilarityIii_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_1813_sentence_similarity_iii/Solution1813_SentenceSimilarityIii_Approach1_test.py) · [`Solution1813_SentenceSimilarityIii_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_1813_sentence_similarity_iii/Solution1813_SentenceSimilarityIii_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1813_SentenceSimilarityIii_Approach1.py`](./Solution1813_SentenceSimilarityIii_Approach1.py)

```python
class Solution1813_SentenceSimilarityIii_Approach1:
    def areSentencesSimilar(self, s1: str, s2: str) -> bool:
        deque1 = deque(s1.split())
        deque2 = deque(s2.split())
        # Compare the prefixes or beginning of the strings.
        while deque1 and deque2 and deque1[0] == deque2[0]:
            deque1.popleft()
            deque2.popleft()
        # Compare the suffixes or ending of the strings.
        while deque1 and deque2 and deque1[-1] == deque2[-1]:
            deque1.pop()
            deque2.pop()
        return not deque1 or not deque2
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1813_SentenceSimilarityIii_Approach2.py`](./Solution1813_SentenceSimilarityIii_Approach2.py)

```python
class Solution1813_SentenceSimilarityIii_Approach2:
    def areSentencesSimilar(self, s1: str, s2: str) -> bool:
        # Split the words in sentences and store it in a string array.
        s1_words = s1.split(" ")
        s2_words = s2.split(" ")
        start, ends1, ends2 = 0, len(s1_words) - 1, len(s2_words) - 1

        # If words in s1 are more than s2, swap them and return the answer.
        if len(s1_words) > len(s2_words):
            return self.areSentencesSimilar(s2, s1)

        # Find the maximum words matching from the beginning.
        while start < len(s1_words) and s1_words[start] == s2_words[start]:
            start += 1

        # Find the maximum words matching in the end.
        while ends1 >= 0 and s1_words[ends1] == s2_words[ends2]:
            ends1 -= 1
            ends2 -= 1

        # If i reaches the end of the array, then we return true.
        return ends1 < start
```
