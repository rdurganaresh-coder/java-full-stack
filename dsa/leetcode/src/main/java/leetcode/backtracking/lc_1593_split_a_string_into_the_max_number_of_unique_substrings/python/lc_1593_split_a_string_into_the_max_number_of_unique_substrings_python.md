[← Back to Backtracking](../../README.md)

# 🧩 #1593 — Split a String Into the Max Number of Unique Substrings (Python)

## 📖 Problem Statement

Given a string `s`, return _the maximum number of unique substrings that the given string can be split into_.

You can split string `s` into any list of **non-empty substrings** , where the concatenation of the substrings forms the original string. However, you must split the substrings such that all of them are **unique**.

A **substring** is a contiguous sequence of characters within a string.

**Example 1:**
    
    
    **Input:** s = "ababccc"
    **Output:** 5
    **Explanation** : One way to split maximally is ['a', 'b', 'ab', 'c', 'cc']. Splitting like ['a', 'b', 'a', 'b', 'c', 'cc'] is not valid as you have 'a' and 'b' multiple times.
    

**Example 2:**
    
    
    **Input:** s = "aba"
    **Output:** 2
    **Explanation** : One way to split maximally is ['a', 'ba'].
    

**Example 3:**
    
    
    **Input:** s = "aa"
    **Output:** 1
    **Explanation** : It is impossible to split the string any further.
    

**Constraints:**

  * `1 <= s.length <= 16`

  * `s` contains only lower case English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1593_SplitAStringIntoTheMaxNumberOfUniqueSubstrings_Approach1_test.py`](../../../../../../test/python/backtracking/lc_1593_split_a_string_into_the_max_number_of_unique_substrings/Solution1593_SplitAStringIntoTheMaxNumberOfUniqueSubstrings_Approach1_test.py) · [`Solution1593_SplitAStringIntoTheMaxNumberOfUniqueSubstrings_Approach2_test.py`](../../../../../../test/python/backtracking/lc_1593_split_a_string_into_the_max_number_of_unique_substrings/Solution1593_SplitAStringIntoTheMaxNumberOfUniqueSubstrings_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1593_SplitAStringIntoTheMaxNumberOfUniqueSubstrings_Approach1.py`](./Solution1593_SplitAStringIntoTheMaxNumberOfUniqueSubstrings_Approach1.py)

```python
class Solution1593_SplitAStringIntoTheMaxNumberOfUniqueSubstrings_Approach1:
    def maxUniqueSplit(self, s: str) -> int:
        seen = set()
        return self.backtrack(s, 0, seen)

    def backtrack(self, s, start, seen):
        if start == len(s):
            return 0

        max_count = 0

        for end in range(start + 1, len(s) + 1):
            sub_string = s[start:end]
            if sub_string not in seen:
                seen.add(sub_string)
                max_count = max(max_count, 1 + self.backtrack(s, end, seen))
                seen.remove(sub_string)

        return max_count
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1593_SplitAStringIntoTheMaxNumberOfUniqueSubstrings_Approach2.py`](./Solution1593_SplitAStringIntoTheMaxNumberOfUniqueSubstrings_Approach2.py)

```python
class Solution1593_SplitAStringIntoTheMaxNumberOfUniqueSubstrings_Approach2:
    def maxUniqueSplit(self, s: str) -> int:
        seen = set()
        max_count = [0]
        self.backtrack(s, 0, seen, 0, max_count)
        return max_count[0]

    def backtrack(
        self, s: str, start: int, seen: set, count: int, max_count: list
    ) -> None:
        if count + (len(s) - start) <= max_count[0]:
            return
        if start == len(s):
            max_count[0] = max(max_count[0], count)
            return
        for end in range(start + 1, len(s) + 1):
            sub_string = s[start:end]
            if sub_string not in seen:
                seen.add(sub_string)
                self.backtrack(s, end, seen, count + 1, max_count)
                seen.remove(sub_string)
        return
```
