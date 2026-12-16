[← Back to Trees & Tries](../../README.md)

# 🧩 #792 — Number of Matching Subsequences (Python)

## 📖 Problem Statement

Given a string `s` and an array of strings `words`, return _the number of_ `words[i]` _that is a subsequence of_ `s`.

A **subsequence** of a string is a new string generated from the original string with some characters (can be none) deleted without changing the relative order of the remaining characters.

  * For example, `"ace"` is a subsequence of `"abcde"`.



**Example 1:**
    
    
    **Input:** s = "abcde", words = ["a","bb","acd","ace"]
    **Output:** 3
    **Explanation:** There are three strings in words that are a subsequence of s: "a", "acd", "ace".
    

**Example 2:**
    
    
    **Input:** s = "dsahjpjauf", words = ["ahjpjau","ja","ahbwzgqnuk","tnmlanowax"]
    **Output:** 2
    

**Constraints:**

  * `1 <= s.length <= 5 * 10^4`
  * `1 <= words.length <= 5000`
  * `1 <= words[i].length <= 50`
  * `s` and `words[i]` consist of only lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0792_NumberOfMatchingSubsequences_test.py`](../../../../../../test/python/trees/lc_0792_number_of_matching_subsequences/Solution0792_NumberOfMatchingSubsequences_test.py)

### 🐍 Python 1: 🚀 Fast Match Tracker: Count Matching Subsequences in One Pass! — [`Solution0792_NumberOfMatchingSubsequences.py`](./Solution0792_NumberOfMatchingSubsequences.py)

#### 📝 Explanation

**🧠 Intuition**

Checking every word one-by-one in `s` leads to repetitive scans. Instead, we can flip the problem:
**Let each character in `s` process all the words that are "waiting" for it.**

This is inspired by a **bucket-based approach**, where each character points to a queue of words waiting for it as the next letter.

---

**🔍 Approach**

1. Create a hashmap `buckets` where each key is a character `'a'`–`'z'` and value is a queue of `(word, position)` pairs.
2. Each word starts in the queue of its first character, pointing to index 0.
3. As we process characters in `s`, we:

   * Pop all words waiting for that character.
   * Advance their index and reassign them to the queue of their next required character.
   * If the index reaches the end of the word, it’s a matching subsequence.

This way, every word progresses linearly through `s`, making it highly efficient.

---

**⏱️ Complexity**

* **Time complexity:** $O(s + \sum{\text{len(word)}})$
  We process each character in `s` once and move each word's pointer at most its length.

* **Space complexity:** $O(\sum{\text{len(word)}})$
  We store pointers to each word's current matching state in queues.

---

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/number-of-matching-subsequences/solutions/6982860/)_

```python
from collections import defaultdict, deque

class Solution0792_NumberOfMatchingSubsequences:
    def numMatchingSubseq(self, s: str, words: List[str]) -> int:
        buckets = defaultdict(deque)
        for word in words:
            buckets[word[0]].append((word, 0))

        count = 0
        for c in s:
            queue = buckets[c]
            for _ in range(len(queue)):
                word, i = queue.popleft()
                i += 1
                if i == len(word):
                    count += 1
                else:
                    buckets[word[i]].append((word, i))
        return count
```
