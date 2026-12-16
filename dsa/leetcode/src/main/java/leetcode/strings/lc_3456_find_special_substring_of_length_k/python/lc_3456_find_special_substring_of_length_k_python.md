[← Back to Strings](../../README.md)

# 🧩 #3456 — Find Special Substring of Length K (Python)

## 📖 Problem Statement

You are given a string `s` and an integer `k`.

Determine if there exists a substring of length **exactly** `k` in `s` that satisfies the following conditions:

  1. The substring consists of **only one distinct character** (e.g., `"aaa"` or `"bbb"`).
  2. If there is a character **immediately before** the substring, it must be different from the character in the substring.
  3. If there is a character **immediately after** the substring, it must also be different from the character in the substring.



Return `true` if such a substring exists. Otherwise, return `false`.

**Example 1:**

**Input:** s = "aaabaaa", k = 3

**Output:** true

**Explanation:**

The substring `s[4..6] == "aaa"` satisfies the conditions.

  * It has a length of 3.
  * All characters are the same.
  * The character before `"aaa"` is `'b'`, which is different from `'a'`.
  * There is no character after `"aaa"`.



**Example 2:**

**Input:** s = "abc", k = 2

**Output:** false

**Explanation:**

There is no substring of length 2 that consists of one distinct character and satisfies the conditions.

**Constraints:**

  * `1 <= k <= s.length <= 100`
  * `s` consists of lowercase English letters only.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3456_FindSpecialSubstringOfLengthK_Approach1_test.py`](../../../../../../test/python/strings/lc_3456_find_special_substring_of_length_k/Solution3456_FindSpecialSubstringOfLengthK_Approach1_test.py) · [`Solution3456_FindSpecialSubstringOfLengthK_Approach2_test.py`](../../../../../../test/python/strings/lc_3456_find_special_substring_of_length_k/Solution3456_FindSpecialSubstringOfLengthK_Approach2_test.py) · [`Solution3456_FindSpecialSubstringOfLengthK_Approach3_test.py`](../../../../../../test/python/strings/lc_3456_find_special_substring_of_length_k/Solution3456_FindSpecialSubstringOfLengthK_Approach3_test.py)

### 🐍 Python 1: [Python3] 1-line — [`Solution3456_FindSpecialSubstringOfLengthK_Approach1.py`](./Solution3456_FindSpecialSubstringOfLengthK_Approach1.py)

#### 📝 Explanation

**Intuition**

Check if there is a group of `k` same consecutive characters.

**Approach**

Here I use `groupby` function to group characters and check if there is a group which happens to be of length `k`.

**Complexity**

- Time complexity: `O(N)`
- Space complexity: `O(N)`

_Explanation source: [original post](https://leetcode.com/problems/find-special-substring-of-length-k/solutions/6427698/)_

```python
class Solution3456_FindSpecialSubstringOfLengthK_Approach1:
    def hasSpecialSubstring(self, s: str, k: int) -> bool:
        return any(len(list(grp)) == k for _, grp in groupby(s))
```

### 🐍 Python 2: 🌟 Beats 100% and Simplest Solution Python3 💯🔥 — [`Solution3456_FindSpecialSubstringOfLengthK_Approach2.py`](./Solution3456_FindSpecialSubstringOfLengthK_Approach2.py)

```python
class Solution3456_FindSpecialSubstringOfLengthK_Approach2:
    def hasSpecialSubstring(self, s: str, k: int) -> bool:
        my_s = s[0]
        for i in range(1, len(s)):
            if my_s[-1] == s[i]:
                my_s += s[i] 
            else:
                my_s += " "
                my_s += s[i]
        my_l = my_s.split(" ")
        for i in my_l:
            if len(i) == k:
                return True
        return False
```

### 🐍 Python 3: Super Simple Approch ✅ 🚀 | 100% Beats 🔥 | C++ | Java | Python | JS — [`Solution3456_FindSpecialSubstringOfLengthK_Approach3.py`](./Solution3456_FindSpecialSubstringOfLengthK_Approach3.py)

#### 📝 Explanation

**🧠 Intuition**

We need to determine if there exists a substring of length `k` where all characters are the same, and this substring is not part of a larger group of identical characters.

**🔍 Approach**

1. Traverse the string and check all possible substrings of length `k`.
2. For each substring, ensure that all characters are the same.
3. Additionally, check that it is not part of a larger sequence by verifying its left and right neighbors.
4. If a valid substring is found, return `true`; otherwise, return `false`.

**⏱️ Complexity**

- **Time Complexity:** 🕒 \(O(n)\) - We iterate through the string once and perform constant-time checks for each substring.
- **Space Complexity:** 💾 \(O(1)\) - We use only a few extra variables, so space usage is constant.

_Explanation source: [original post](https://leetcode.com/problems/find-special-substring-of-length-k/solutions/6427687/)_

```python
class Solution3456_FindSpecialSubstringOfLengthK_Approach3:
    def hasSpecialSubstring(self, s: str, k: int) -> bool:
        if len(s) < k: 
            return False  # 🚫 If string is smaller than k, no valid substring exists

        for i in range(len(s) - k + 1):  # 🔍 Iterate through all possible substrings of length k
            count = 1  # 🧮 Count consecutive identical characters

            # ✅ Check if all k characters in the substring are the same
            for j in range(i, i + k - 1):
                if s[j] == s[j + 1]:
                    count += 1  # ➕ Increase count if consecutive characters are the same
                else:
                    break  # ❌ Break if mismatch occurs

            # 🔎 Ensure the substring is not part of a larger group
            if count == k and (i == 0 or s[i - 1] != s[i]) and (i + k == len(s) or s[i + k] != s[i]):
                return True  # 🎯 Found a valid special substring

        return False  # ❌ No valid substring found
```
