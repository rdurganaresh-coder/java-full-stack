[← Back to Dynamic Programming](../../README.md)

# 🧩 #828 — Count Unique Characters of All Substrings of a Given String (Python)

## 📖 Problem Statement

Let's define a function `countUniqueChars(s)` that returns the number of unique characters in `s`.

  * For example, calling `countUniqueChars(s)` if `s = "LEETCODE"` then `"L"`, `"T"`, `"C"`, `"O"`, `"D"` are the unique characters since they appear only once in `s`, therefore `countUniqueChars(s) = 5`.



Given a string `s`, return the sum of `countUniqueChars(t)` where `t` is a substring of `s`. The test cases are generated such that the answer fits in a 32-bit integer.

Notice that some substrings can be repeated so in this case you have to count the repeated ones too.

**Example 1:**
    
    
    **Input:** s = "ABC"
    **Output:** 10
    **Explanation:** All possible substrings are: "A","B","C","AB","BC" and "ABC".
    Every substring is composed with only unique letters.
    Sum of lengths of all substrings is 1 + 1 + 1 + 2 + 2 + 3 = 10.
    

**Example 2:**
    
    
    **Input:** s = "ABA"
    **Output:** 8
    **Explanation:** The same as example 1, except countUniqueChars("ABA") = 1.
    

**Example 3:**
    
    
    **Input:** s = "LEETCODE"
    **Output:** 92
    

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s` consists of uppercase English letters only.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0828_CountUniqueCharactersOfAllSubstringsOfAGivenString_test.py`](../../../../../../test/python/dp/lc_0828_count_unique_characters_of_all_substrings_of_a_given_string/Solution0828_CountUniqueCharactersOfAllSubstringsOfAGivenString_test.py)

### 🐍 Python 1: 🟢Probably the Easiest Solution Here | Try Once | C++ Java Python — [`Solution0828_CountUniqueCharactersOfAllSubstringsOfAGivenString.py`](./Solution0828_CountUniqueCharactersOfAllSubstringsOfAGivenString.py)

#### 📝 Explanation

**🌙 Intuition**

Instead of enumerating all substrings (which is O(n²)), we focus on each character independently.

For a character at index `i`, we count how many substrings exist where it appears **exactly once**.
If we know the previous and next occurrence of the same character, we can determine how many valid substrings include this index.

---

**🟢 Approach**

- Maintain two arrays:
  - `left[i]`: previous occurrence index of `s[i]`
  - `right[i]`: next occurrence index of `s[i]`

- Traverse from left to right:
  - Use an array `prev[26]` initialized with `-1`
  - Fill `left[i]` with the last seen index of the character

- Reset `prev` with value `n`

- Traverse from right to left:
  - Fill `right[i]` with the next occurrence index

- For each index `i`, compute contribution:

  `(i - left[i]) * (right[i] - i)`

- Sum all contributions to get the final answer

---

**⚡ Complexity**

- **Time complexity:** O(n)
- **Space complexity:** O(n)

---

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/count-unique-characters-of-all-substrings-of-a-given-string/solutions/7854221/)_

```python
class Solution0828_CountUniqueCharactersOfAllSubstringsOfAGivenString:
    def uniqueLetterString(self, s: str) -> int:
        n = len(s)

        left = [0] * n
        right = [0] * n
        prev = [-1] * 26

        for i in range(n):
            idx = ord(s[i]) - ord('A')
            left[i] = prev[idx]
            prev[idx] = i

        prev = [n] * 26

        for i in range(n - 1, -1, -1):
            idx = ord(s[i]) - ord('A')
            right[i] = prev[idx]
            prev[idx] = i

        ans = 0

        for i in range(n):
            ans += (i - left[i]) * (right[i] - i)

        return ans
```
