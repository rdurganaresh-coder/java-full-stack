[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2506 — Count Pairs Of Similar Strings (Python)

## 📖 Problem Statement

You are given a **0-indexed** string array `words`.

Two strings are **similar** if they consist of the same characters.

  * For example, `"abca"` and `"cba"` are similar since both consist of characters `'a'`, `'b'`, and `'c'`.
  * However, `"abacba"` and `"bcfd"` are not similar since they do not consist of the same characters.



Return _the number of pairs_`(i, j)`_such that_`0 <= i < j <= word.length - 1` _and the two strings_`words[i]`_and_`words[j]`_are similar_.

**Example 1:**
    
    
    **Input:** words = ["aba","aabb","abcd","bac","aabc"]
    **Output:** 2
    **Explanation:** There are 2 pairs that satisfy the conditions:
    - i = 0 and j = 1 : both words[0] and words[1] only consist of characters 'a' and 'b'. 
    - i = 3 and j = 4 : both words[3] and words[4] only consist of characters 'a', 'b', and 'c'. 
    

**Example 2:**
    
    
    **Input:** words = ["aabb","ab","ba"]
    **Output:** 3
    **Explanation:** There are 3 pairs that satisfy the conditions:
    - i = 0 and j = 1 : both words[0] and words[1] only consist of characters 'a' and 'b'. 
    - i = 0 and j = 2 : both words[0] and words[2] only consist of characters 'a' and 'b'.
    - i = 1 and j = 2 : both words[1] and words[2] only consist of characters 'a' and 'b'.
    

**Example 3:**
    
    
    **Input:** words = ["nba","cba","dba"]
    **Output:** 0
    **Explanation:** Since there does not exist any pair that satisfies the conditions, we return 0.

**Constraints:**

  * `1 <= words.length <= 100`
  * `1 <= words[i].length <= 100`
  * `words[i]` consist of only lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2506_CountPairsOfSimilarStrings_test.py`](../../../../../../test/python/math_bits/lc_2506_count_pairs_of_similar_strings/Solution2506_CountPairsOfSimilarStrings_test.py)

### 🐍 Python 1: Python3 || set, sort, tuple, Counter   ||   T/S: 92% / 99% — [`Solution2506_CountPairsOfSimilarStrings.py`](./Solution2506_CountPairsOfSimilarStrings.py)

#### 📝 Explanation

Here's the plan:

1. We map each string to its set of characters.

2. We map the set to a sorted list. Any two of theses lists are equal if and only if the original strings are *similar*.
3. W map the sorted lists to tuples so they are *hashable*.
4. We determine `c`,  a Counter of the tuples.
4. We use `c` to count the similar pairs.

A one-liner in Python3:

[https://leetcode.com/problems/count-pairs-of-similar-strings/submissions/918995318/](https://leetcode.com/problems/count-pairs-of-similar-strings/submissions/918995318/)

I could be wrong, but I think that time complexity is *O*(*NK* log *K*) and space complexity is *O*(*NK*), in which *N* ~ `len(words)` and *N* ~ *maxLength(words)*.

_Explanation source: [original post](https://leetcode.com/problems/count-pairs-of-similar-strings/solutions/3162221/)_

```python
class Solution2506_CountPairsOfSimilarStrings:
    def similarPairs(self, words: List[str]) -> int:

        words = [set   (w) for w in words]          # <–– 1)
        words = [sorted(w) for w in words]          # <–– 2)
        words = [tuple (w) for w in words]          # <–– 3)

        c = Counter(words)                          # <–– 4)

        return  sum(n*(n-1) for n in c.values())//2 # <–– 5)
```
