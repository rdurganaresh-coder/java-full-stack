[← Back to Backtracking](../../README.md)

# 🧩 #1239 — Maximum Length of a Concatenated String with Unique Characters (Python)

## 📖 Problem Statement

You are given an array of strings `arr`. A string `s` is formed by the **concatenation** of a **subsequence** of `arr` that has **unique characters**.

Return _the**maximum** possible length_ of `s`.

A **subsequence** is an array that can be derived from another array by deleting some or no elements without changing the order of the remaining elements.

**Example 1:**
    
    
    **Input:** arr = ["un","iq","ue"]
    **Output:** 4
    **Explanation:** All the valid concatenations are:
    - ""
    - "un"
    - "iq"
    - "ue"
    - "uniq" ("un" + "iq")
    - "ique" ("iq" + "ue")
    Maximum length is 4.
    

**Example 2:**
    
    
    **Input:** arr = ["cha","r","act","ers"]
    **Output:** 6
    **Explanation:** Possible longest valid concatenations are "chaers" ("cha" + "ers") and "acters" ("act" + "ers").
    

**Example 3:**
    
    
    **Input:** arr = ["abcdefghijklmnopqrstuvwxyz"]
    **Output:** 26
    **Explanation:** The only string in arr has all 26 characters.
    

**Constraints:**

  * `1 <= arr.length <= 16`
  * `1 <= arr[i].length <= 26`
  * `arr[i]` contains only lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1239_MaximumLengthOfAConcatenatedStringWithUniqueCharacters_test.py`](../../../../../../test/python/backtracking/lc_1239_maximum_length_of_a_concatenated_string_with_unique_characters/Solution1239_MaximumLengthOfAConcatenatedStringWithUniqueCharacters_test.py)

### 🐍 Python 1: NeetCode Python — [`Solution1239_MaximumLengthOfAConcatenatedStringWithUniqueCharacters.py`](./Solution1239_MaximumLengthOfAConcatenatedStringWithUniqueCharacters.py)

```python
class Solution1239_MaximumLengthOfAConcatenatedStringWithUniqueCharacters:
    def maxLength(self, arr: List[str]) -> int:
        charSet = set()

        def overlap(charSet, s):
            c = Counter(charSet) + Counter(s)
            return max(c.values()) > 1
            # prev = set()
            # for c in s:
            #     if c in charSet or c in prev:
            #         return True
            #     prev.add(c)
            # return False

        def backtrack(i):
            if i == len(arr):
                return len(charSet)
            res = 0
            if not overlap(charSet, arr[i]):
                for c in arr[i]:
                    charSet.add(c)
                res = backtrack(i + 1)
                for c in arr[i]:
                    charSet.remove(c)
            return max(res, backtrack(i + 1))  # dont concatenate arr[i]

        return backtrack(0)
```
