[← Back to Trees & Tries](../../README.md)

# 🧩 #3076 — Shortest Uncommon Substring in an Array (Python)

## 📖 Problem Statement

You are given an array `arr` of size `n` consisting of **non-empty** strings.

Find a string array `answer` of size `n` such that:

  * `answer[i]` is the **shortest** substring of `arr[i]` that does **not** occur as a substring in any other string in `arr`. If multiple such substrings exist, `answer[i]` should be the lexicographically smallest. And if no such substring exists, `answer[i]` should be an empty string.



Return _the array_`answer`.

**Example 1:**
    
    
    **Input:** arr = ["cab","ad","bad","c"]
    **Output:** ["ab","","ba",""]
    **Explanation:** We have the following:
    - For the string "cab", the shortest substring that does not occur in any other string is either "ca" or "ab", we choose the lexicographically smaller substring, which is "ab".
    - For the string "ad", there is no substring that does not occur in any other string.
    - For the string "bad", the shortest substring that does not occur in any other string is "ba".
    - For the string "c", there is no substring that does not occur in any other string.
    

**Example 2:**
    
    
    **Input:** arr = ["abc","bcd","abcd"]
    **Output:** ["","","abcd"]
    **Explanation:** We have the following:
    - For the string "abc", there is no substring that does not occur in any other string.
    - For the string "bcd", there is no substring that does not occur in any other string.
    - For the string "abcd", the shortest substring that does not occur in any other string is "abcd".
    

**Constraints:**

  * `n == arr.length`
  * `2 <= n <= 100`
  * `1 <= arr[i].length <= 20`
  * `arr[i]` consists only of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3076_ShortestUncommonSubstringInAnArray_test.py`](../../../../../../test/python/trees/lc_3076_shortest_uncommon_substring_in_an_array/Solution3076_ShortestUncommonSubstringInAnArray_test.py)

### 🐍 Python 1: Python 3   ||  Find the substrings and sort   ||   T/S: 56% / 68% — [`Solution3076_ShortestUncommonSubstringInAnArray.py`](./Solution3076_ShortestUncommonSubstringInAnArray.py)

#### 📝 Explanation

[https://leetcode.com/problems/shortest-uncommon-substring-in-an-array/submissions/1199325410/](https://leetcode.com/problems/shortest-uncommon-substring-in-an-array/submissions/1199325410/)

I could be wrong, but I think that time complexity is *O*(*M*^2 *N*^3) and space complexity is *O*(*MN*), in which *M* ~ maximum length of the strings in `arr` and *N* ~ `len(arr)`.

_Explanation source: [original post](https://leetcode.com/problems/shortest-uncommon-substring-in-an-array/solutions/4852537/)_

```python
class Solution3076_ShortestUncommonSubstringInAnArray:
    def shortestSubstrings(self, arr: List[str]) -> List[str]:

        ans = [''] * len(arr)

        for i, s in enumerate(arr):

            subs = list(set(s[j:k] for j, k in 
                           combinations(range(len(s) + 1), 2)))

            subs.sort(key = lambda x: (len(x), x))

            for sub in subs:
                if all(i == j or sub not in ss for j, ss in enumerate(arr)):
                    ans[i] = sub
                    break

        return ans
```
