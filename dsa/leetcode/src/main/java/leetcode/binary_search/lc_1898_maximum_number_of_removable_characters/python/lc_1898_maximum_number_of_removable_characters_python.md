[← Back to Binary Search](../../README.md)

# 🧩 #1898 — Maximum Number of Removable Characters (Python)

## 📖 Problem Statement

You are given two strings `s` and `p` where `p` is a **subsequence** of `s`. You are also given a **distinct 0-indexed** integer array `removable` containing a subset of indices of `s` (`s` is also **0-indexed**).

You want to choose an integer `k` (`0 <= k <= removable.length`) such that, after removing `k` characters from `s` using the **first** `k` indices in `removable`, `p` is still a **subsequence** of `s`. More formally, you will mark the character at `s[removable[i]]` for each `0 <= i < k`, then remove all marked characters and check if `p` is still a subsequence.

Return _the**maximum** _`k` _you can choose such that_`p` _is still a**subsequence** of _`s` _after the removals_.

A **subsequence** of a string is a new string generated from the original string with some characters (can be none) deleted without changing the relative order of the remaining characters.

**Example 1:**
    
    
    **Input:** s = "abcacb", p = "ab", removable = [3,1,0]
    **Output:** 2
    **Explanation** : After removing the characters at indices 3 and 1, "a~~**b**~~ c~~**a**~~ cb" becomes "accb".
    "ab" is a subsequence of "**_a_** cc** _b_** ".
    If we remove the characters at indices 3, 1, and 0, "~~**ab**~~ c~~**a**~~ cb" becomes "ccb", and "ab" is no longer a subsequence.
    Hence, the maximum k is 2.
    

**Example 2:**
    
    
    **Input:** s = "abcbddddd", p = "abcd", removable = [3,2,1,4,5,6]
    **Output:** 1
    **Explanation** : After removing the character at index 3, "abc~~**b**~~ ddddd" becomes "abcddddd".
    "abcd" is a subsequence of "_**abcd**_ dddd".
    

**Example 3:**
    
    
    **Input:** s = "abcab", p = "abc", removable = [0,1,2,3,4]
    **Output:** 0
    **Explanation** : If you remove the first index in the array removable, "abc" is no longer a subsequence.
    

**Constraints:**

  * `1 <= p.length <= s.length <= 10^5`
  * `0 <= removable.length < s.length`
  * `0 <= removable[i] < s.length`
  * `p` is a **subsequence** of `s`.
  * `s` and `p` both consist of lowercase English letters.
  * The elements in `removable` are **distinct**.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1898_MaximumNumberOfRemovableCharacters_test.py`](../../../../../../test/python/binary_search/lc_1898_maximum_number_of_removable_characters/Solution1898_MaximumNumberOfRemovableCharacters_test.py)

### 🐍 Python 1: O(mlogn) time | O(n) space | solution explained — [`Solution1898_MaximumNumberOfRemovableCharacters.py`](./Solution1898_MaximumNumberOfRemovableCharacters.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The range to remove characters is from 0 to the size of the removable array. Consider this range a sorted array and use binary search to find k (i.e number of removable characters). If we can remove k characters i.e s remains a subsequence of p after removing the characters, search on the right half to find a max number, else search on the left half.

**Approach**

<!-- Describe your approach to solving the problem. -->
- set res = 0 to track the max k
- set left pointer l = lower boundary in the range and right pointer r = upper boundary
- loop until l <= r
    - find midpoint m
    - if it is possible to remove m characters
        - *use the code for subsequence check here or add it in a separate function can_remove()*
        - set res to m
        - move the left pointer to search in the right half
    - else it is not possible
        - move the right pointer to search in the left half
- return res

**can_remove(k)**
- get k elements (indices) from the removable array and add them to a hashset
    - *(indices are added to a hashset to search in O(1) time)*
- set i = 0 to track index in string s
- set j = 0 to track index in string p
- while indices are in bounds
    - if i is not in the hashset, we don't have to remove the char at index i
        - if current characters in strings s and p are the same, s is currently a subsequence
            - increment j to check further
    - else we have to remove the ith char or move forward in s, so increment i
- check if j = size of string p and return the result
    - *if it is equal, it is possible to remove k characters, so return true else false*

**Complexity**

<!-- Add your time complexity here, e.g. $$O(n)$$ -->
- Time complexity: O(binary search × subsequence check) → O(log(removable array size) × min(string s size, string p size)) → O(logn × string p size) → O(logn × m) → O(mlogn)
    - *string s size > string p size*

<!-- Add your space complexity here, e.g. $$O(n)$$ -->
- Space complexity: O(hashset) → O(max number of removable character) → O(size of removable array) → O(n)

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-of-removable-characters/solutions/3855719/)_

```python
class Solution1898_MaximumNumberOfRemovableCharacters:

    def maximumRemovals(self, s: str, p: str, removable: List[int]) -> int:
        res = 0
        l, r = 0, len(removable)

        def can_remove(k: int) -> bool:
            remove = {removable[i] for i in range(k)}
            i, j = 0, 0
            while i < len(s) and j < len(p):
                if i not in remove:
                    if s[i] == p[j]:
                        j += 1
                i += 1
            return j == len(p)

        while l <= r:
            m = (l + r) // 2
            if can_remove(m):
                res = m 
                l = m + 1
            else:
                r = m - 1
        return res
```
