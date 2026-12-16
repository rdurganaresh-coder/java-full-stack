[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #1750 — Minimum Length of String After Deleting Similar Ends (Python)

## 📖 Problem Statement

Given a string `s` consisting only of characters `'a'`, `'b'`, and `'c'`. You are asked to apply the following algorithm on the string any number of times:

  1. Pick a **non-empty** prefix from the string `s` where all the characters in the prefix are equal.
  2. Pick a **non-empty** suffix from the string `s` where all the characters in this suffix are equal.
  3. The prefix and the suffix should not intersect at any index.
  4. The characters from the prefix and suffix must be the same.
  5. Delete both the prefix and the suffix.



Return _the**minimum length** of _`s` _after performing the above operation any number of times (possibly zero times)_.

**Example 1:**
    
    
    **Input:** s = "ca"
    **Output:** 2
    **Explanation:** You can't remove any characters, so the string stays as is.
    

**Example 2:**
    
    
    **Input:** s = "cabaabac"
    **Output:** 0
    **Explanation:** An optimal sequence of operations is:
    - Take prefix = "c" and suffix = "c" and remove them, s = "abaaba".
    - Take prefix = "a" and suffix = "a" and remove them, s = "baab".
    - Take prefix = "b" and suffix = "b" and remove them, s = "aa".
    - Take prefix = "a" and suffix = "a" and remove them, s = "".

**Example 3:**
    
    
    **Input:** s = "aabccabba"
    **Output:** 3
    **Explanation:** An optimal sequence of operations is:
    - Take prefix = "aa" and suffix = "a" and remove them, s = "bccabb".
    - Take prefix = "b" and suffix = "bb" and remove them, s = "cca".
    

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s` only consists of characters `'a'`, `'b'`, and `'c'`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1750_MinimumLengthOfStringAfterDeletingSimilarEnds_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_1750_minimum_length_of_string_after_deleting_similar_ends/Solution1750_MinimumLengthOfStringAfterDeletingSimilarEnds_Approach1_test.py) · [`Solution1750_MinimumLengthOfStringAfterDeletingSimilarEnds_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_1750_minimum_length_of_string_after_deleting_similar_ends/Solution1750_MinimumLengthOfStringAfterDeletingSimilarEnds_Approach2_test.py) · [`Solution1750_MinimumLengthOfStringAfterDeletingSimilarEnds_Approach3_test.py`](../../../../../../test/python/two_pointers/lc_1750_minimum_length_of_string_after_deleting_similar_ends/Solution1750_MinimumLengthOfStringAfterDeletingSimilarEnds_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1750_MinimumLengthOfStringAfterDeletingSimilarEnds_Approach1.py`](./Solution1750_MinimumLengthOfStringAfterDeletingSimilarEnds_Approach1.py)

```python
class Solution1750_MinimumLengthOfStringAfterDeletingSimilarEnds_Approach1:
    def minimumLength(self, s: str) -> int:
        begin = 0
        end = len(s) - 1

        # Delete similar ends until the ends differ or they meet in the middle
        while begin < end and s[begin] == s[end]:
            c = s[begin]

            # Delete consecutive occurrences of c from prefix
            while begin <= end and s[begin] == c:
                begin += 1

            # Delete consecutive occurrences of c from suffix
            while end > begin and s[end] == c:
                end -= 1

        # Return the number of remaining characters
        return end - begin + 1
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1750_MinimumLengthOfStringAfterDeletingSimilarEnds_Approach2.py`](./Solution1750_MinimumLengthOfStringAfterDeletingSimilarEnds_Approach2.py)

```python
class Solution1750_MinimumLengthOfStringAfterDeletingSimilarEnds_Approach2:
    def minimumLength(self, s: str) -> int:
        return self.delete_similar_ends(s, 0, len(s) - 1)

    # Deletes similar ends and returns remaining length
    def delete_similar_ends(self, s: str, begin: int, end: int) -> int:
        # The ends differ or meet in the middle
        if begin >= end or s[begin] != s[end]:
            return end - begin + 1
        else:
            c = s[begin]

            # Delete consecutive occurrences of c from prefix
            while begin <= end and s[begin] == c:
                begin += 1

            # Delete consecutive occurrences of c from suffix
            while end > begin and s[end] == c:
                end -= 1

            return self.delete_similar_ends(s, begin, end)
```

### 🐍 Python 3: NeetCode Python — [`Solution1750_MinimumLengthOfStringAfterDeletingSimilarEnds_Approach3.py`](./Solution1750_MinimumLengthOfStringAfterDeletingSimilarEnds_Approach3.py)

```python
class Solution1750_MinimumLengthOfStringAfterDeletingSimilarEnds_Approach3:
    def minimumLength(self, s: str) -> int:
        l, r = 0, len(s) - 1

        while l < r and s[l] == s[r]:
            tmp = s[l]
            while l <= r and s[l] == tmp:
                l += 1
            while l <= r and s[r] == tmp:
                r -= 1
        return (r - l + 1)
```
