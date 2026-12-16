[← Back to Strings](../../README.md)

# 🧩 #1859 — Sorting the Sentence (Python)

## 📖 Problem Statement

A **sentence** is a list of words that are separated by a single space with no leading or trailing spaces. Each word consists of lowercase and uppercase English letters.

A sentence can be **shuffled** by appending the **1-indexed word position** to each word then rearranging the words in the sentence.

  * For example, the sentence `"This is a sentence"` can be shuffled as `"sentence4 a3 is2 This1"` or `"is2 sentence4 This1 a3"`.



Given a **shuffled sentence** `s` containing no more than `9` words, reconstruct and return _the original sentence_.

**Example 1:**
    
    
    **Input:** s = "is2 sentence4 This1 a3"
    **Output:** "This is a sentence"
    **Explanation:** Sort the words in s to their original positions "This1 is2 a3 sentence4", then remove the numbers.
    

**Example 2:**
    
    
    **Input:** s = "Myself2 Me1 I4 and3"
    **Output:** "Me Myself and I"
    **Explanation:** Sort the words in s to their original positions "Me1 Myself2 and3 I4", then remove the numbers.
    

**Constraints:**

  * `2 <= s.length <= 200`
  * `s` consists of lowercase and uppercase English letters, spaces, and digits from `1` to `9`.
  * The number of words in `s` is between `1` and `9`.
  * The words in `s` are separated by a single space.
  * `s` contains no leading or trailing spaces.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1859_SortingTheSentence_test.py`](../../../../../../test/python/strings/lc_1859_sorting_the_sentence/Solution1859_SortingTheSentence_test.py)

### 🐍 Python 1: Python3 || no sort   || T/S: 94% / 93% — [`Solution1859_SortingTheSentence.py`](./Solution1859_SortingTheSentence.py)

#### 📝 Explanation

Here's the plan:
1. We parse the string *s* into words, each terminated by a numeric character.

2. We convert the numeric character to an integer *idx*, which we use to place the alpha portion of the word in the list *words*.
3. We join *words* and use *rstrip*() to remove any trailing spaces when there are less than nine words.

[https://leetcode.com/problems/sorting-the-sentence/submissions/1736316938/](https://leetcode.com/problems/sorting-the-sentence/submissions/1736316938/)

I could be wrong, but I think that time complexity is *O*(*N*) and space complexity is *O*(1), in which *N* ~ `len(s)`.

_Explanation source: [original post](https://leetcode.com/problems/sorting-the-sentence/solutions/7084898/)_

```python
class Solution1859_SortingTheSentence:
    def sortSentence(self, s: str) -> str:

        words = [''] * 9
        sParsed = s.split()                 # <-- 1)

        for word in sParsed:                # <-- 2)
            j = ord(word[-1]) - 49
            words[j] = word[:-1]

        return " ".join(words).rstrip()     # <-- 3)
```
