[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #3403 — Find the Lexicographically Largest String From the Box I (Python)

## 📖 Problem Statement

You are given a string `word`, and an integer `numFriends`.

Alice is organizing a game for her `numFriends` friends. There are multiple rounds in the game, where in each round:

  * `word` is split into `numFriends` **non-empty** strings, such that no previous round has had the **exact** same split.
  * All the split words are put into a box.



Find the lexicographically largest string from the box after all the rounds are finished.

**Example 1:**

**Input:** word = "dbca", numFriends = 2

**Output:** "dbc"

**Explanation:**

All possible splits are:

  * `"d"` and `"bca"`.
  * `"db"` and `"ca"`.
  * `"dbc"` and `"a"`.



**Example 2:**

**Input:** word = "gggg", numFriends = 4

**Output:** "g"

**Explanation:**

The only possible split is: `"g"`, `"g"`, `"g"`, and `"g"`.

**Constraints:**

  * `1 <= word.length <= 5 * 10^3`
  * `word` consists only of lowercase English letters.
  * `1 <= numFriends <= word.length`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3403_FindTheLexicographicallyLargestStringFromTheBoxI_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_3403_find_the_lexicographically_largest_string_from_the_box_i/Solution3403_FindTheLexicographicallyLargestStringFromTheBoxI_Approach1_test.py) · [`Solution3403_FindTheLexicographicallyLargestStringFromTheBoxI_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_3403_find_the_lexicographically_largest_string_from_the_box_i/Solution3403_FindTheLexicographicallyLargestStringFromTheBoxI_Approach2_test.py) · [`Solution3403_FindTheLexicographicallyLargestStringFromTheBoxI_Approach3_test.py`](../../../../../../test/python/two_pointers/lc_3403_find_the_lexicographically_largest_string_from_the_box_i/Solution3403_FindTheLexicographicallyLargestStringFromTheBoxI_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3403_FindTheLexicographicallyLargestStringFromTheBoxI_Approach1.py`](./Solution3403_FindTheLexicographicallyLargestStringFromTheBoxI_Approach1.py)

```python
class Solution3403_FindTheLexicographicallyLargestStringFromTheBoxI_Approach1:
    def answerString(self, word: str, numFriends: int) -> str:
        if numFriends == 1:
            return word
        n = len(word)
        res = ""
        for i in range(n):
            res = max(res, word[i : min(i + n - numFriends + 1, n)])
        return res
```

### 🐍 Python 2: Official Editorial #2 — [`Solution3403_FindTheLexicographicallyLargestStringFromTheBoxI_Approach2.py`](./Solution3403_FindTheLexicographicallyLargestStringFromTheBoxI_Approach2.py)

```python
class Solution3403_FindTheLexicographicallyLargestStringFromTheBoxI_Approach2:
    def lastSubstring(self, s: str) -> str:
        i, j, n = 0, 1, len(s)
        while j < n:
            k = 0
            while j + k < n and s[i + k] == s[j + k]:
                k += 1
            if j + k < n and s[i + k] < s[j + k]:
                i, j = j, max(j + 1, i + k + 1)
            else:
                j = j + k + 1
        return s[i:]

    def answerString(self, word: str, numFriends: int) -> str:
        if numFriends == 1:
            return word
        last = self.lastSubstring(word)
        n, m = len(word), len(last)
        return last[: min(m, n - numFriends + 1)]
```

### 🐍 Python 3: CPP / JAVA / PYTHON ||🫅Enumeration ||👍100% beats ||😊easy to understand — [`Solution3403_FindTheLexicographicallyLargestStringFromTheBoxI_Approach3.py`](./Solution3403_FindTheLexicographicallyLargestStringFromTheBoxI_Approach3.py)

#### 📝 Explanation

**🫅FOR CPP🫅**

**💡 Intuition**

We are given a string `word` and an integer `numFriends`. The task is to find the **lexicographically largest substring of length** `n - numFriends + 1`, where `n` is the length of the string.

When `numFriends = 1`, it means only one substring is considered — the whole string. Otherwise, we must select the substring that would be distributed among friends and is lexicographically the greatest.

---

**🛠️ Approach**

1. **Edge Case:**
   - If `numFriends == 1`, the entire string is returned.

2. **Observation:**
   - The length of the substring we must return is `ele = n - numFriends + 1`.

3. **Optimization:**
   - Since we're interested in the **lexicographically largest** substring of length `ele`, we can limit our search to substrings that start with the **maximum character** in the string.

4. **Steps:**
   - Find the maximum character in the string (e.g., `'z'`, `'y'`, etc.).
   - Store all indices where this character appears.
   - From each of these indices, extract a substring of length `ele` (or till the end if fewer characters remain).
   - Compare and keep track of the lexicographically largest substring among them.

---

**⏱️ Complexity**

- **Time Complexity:**
  $$O(n \cdot (n - k + 1))$$
  where `n` is the size of the string and `k = numFriends`. However, due to filtering by max character, this is much faster in practice.

- **Space Complexity:**
  $$O(n)$$
  For storing indices and intermediate strings.

---

**✅ Code (C++)**

---
**🫅FOR JAVA🫅**

**💡 Intuition**

Given a string `word` and an integer `numFriends`, we need to find the **lexicographically largest** substring of length `n - numFriends + 1` where `n` is the length of the string.

If `numFriends == 1`, then the whole string is returned.

Otherwise, we only consider substrings of the required length starting from the positions where the **maximum character** appears — this reduces unnecessary comparisons.

---

**🛠️ Approach**

1. If only one friend (`numFriends == 1`), return the entire string.
2. Calculate `length = word.length() - numFriends + 1`.
3. Find the **maximum character** in the string.
4. Iterate through all positions where the maximum character appears:
   - Extract the substring of the desired length.
   - Keep track of the **maximum (lexicographically largest)** substring.
5. Return the final maximum substring.

---

**⏱️ Complexity**

- **Time Complexity:** $$O(n \cdot (n - k + 1))$$ worst case, but optimized using max character filter.
- **Space Complexity:** $$O(1)$$ extra space (excluding result string).

---

**✅ Java Code**

---
**🫅FOR PYTHON🫅**

**🔤 Lexicographically Largest Substring for Friends**

**💡 Intuition**

We want to distribute a substring of the original word to `numFriends`. The length of that substring is `n - numFriends + 1`. Our goal is to find the **lexicographically largest** such substring.

If `numFriends == 1`, return the entire string.

---

**🛠️ Approach**

1. If `numFriends == 1`, return the whole word.
2. Determine the length of the substring: `length = len(word) - numFriends + 1`.
3. Find the **maximum character** in the word (this helps limit where to start substrings).
4. Iterate through the string:
   - When you see the max character, extract a substring of the given length.
   - Track the lexicographically largest one using `max()`.

---

**⏱️ Complexity**

- **Time Complexity:** $$O(n \cdot k)$$ where `k` is the substring length.
- **Space Complexity:** $$O(1)$$ (ignoring output string).

---

**✅ CODE**

_Explanation source: [original post](https://leetcode.com/problems/find-the-lexicographically-largest-string-from-the-box-i/solutions/6809040/)_

```python
class Solution3403_FindTheLexicographicallyLargestStringFromTheBoxI_Approach3(object):
    def answerString(self, word, numFriends):
        """
        :type word: str
        :type numFriends: int
        :rtype: str
        """
        if numFriends == 1:
            return word

        n = len(word)
        length = n - numFriends + 1
        max_char = max(word)
        result = ""

        for i in range(n):
            if word[i] == max_char:
                substr = word[i:i + length]
                result = max(result, substr)

        return result
```
