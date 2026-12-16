[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #28 — Find the Index of the First Occurrence in a String (Python)

## 📖 Problem Statement

Given two strings `needle` and `haystack`, return the index of the first occurrence of `needle` in `haystack`, or `-1` if `needle` is not part of `haystack`.

**Example 1:**
    
    
    **Input:** haystack = "sadbutsad", needle = "sad"
    **Output:** 0
    **Explanation:** "sad" occurs at index 0 and 6.
    The first occurrence is at index 0, so we return 0.
    

**Example 2:**
    
    
    **Input:** haystack = "leetcode", needle = "leeto"
    **Output:** -1
    **Explanation:** "leeto" did not occur in "leetcode", so we return -1.
    

**Constraints:**

  * `1 <= haystack.length, needle.length <= 10^4`
  * `haystack` and `needle` consist of only lowercase English characters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0028_FindTheIndexOfTheFirstOccurrenceInAString_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_0028_find_the_index_of_the_first_occurrence_in_a_string/Solution0028_FindTheIndexOfTheFirstOccurrenceInAString_Approach1_test.py) · [`Solution0028_FindTheIndexOfTheFirstOccurrenceInAString_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_0028_find_the_index_of_the_first_occurrence_in_a_string/Solution0028_FindTheIndexOfTheFirstOccurrenceInAString_Approach2_test.py)

### 🐍 Python 1: 【Video】Slicing approach — [`Solution0028_FindTheIndexOfTheFirstOccurrenceInAString_Approach1.py`](./Solution0028_FindTheIndexOfTheFirstOccurrenceInAString_Approach1.py)

#### 📝 Explanation

**Intuition**

Slice a string of haystack.

---

**Solution Video**

**[⭐️ 28. Find the Index of the First Occurrence in a String video is available from here](https://youtu.be/lnTAVa8A7XI)**

Thank you for your support!

---

**Approach**

Problem here is that we don't know where to start. That's why we iterate through all characters one by one.

We start from index `0`.

My strategy is to check a part of string. Formula for the part is

---

⭐️ Points

Why?

That's because we need to find a part of string which is length `3`, since length of needle is `3`.

One more important thing is that in Python ending number is not included. If current index is `0`, slicing range should be from index `0` to index  `2` in this case.

---

Let's see how it works!

Easy!😄
Let's see solution codes and step by step algorithm!

---

**Complexity**

Based on Python. Other might be different.

- Time complexity: $$O(n * m)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Step by Step Algorithm**

1. **Check Lengths**:
    - Before proceeding with the search, the function checks if the length of `haystack` is less than the length of `needle`.
    - If `haystack` is shorter, it's impossible for `needle` to be found within `haystack`, so the function returns `-1` immediately.

2. **Loop Through `haystack`**:
    - The function uses a `for` loop to iterate through `haystack`.
    - The loop runs from the beginning of `haystack` to the point where the remaining substring is at least as long as `needle`.
    - This is achieved by setting the loop condition to `range(len(haystack) - len(needle) + 1)`, ensuring that we do not run out of characters to compare.

3. **Compare Substrings**:
    - Inside the loop, a substring of `haystack` starting at the current index `i` and of length equal to `needle` is extracted and compared to `needle`.
    - If they match, the function returns the current index `i`, which is the starting position of the first occurrence of `needle` in `haystack`.

4. **Return -1 if Not Found**:
    - If the loop completes without finding a match, the function returns `-1`.
    - This indicates that `needle` was not found in `haystack`.

---

Thank you for reading my post.

**⭐️ Subscribe URL**

---

**⭐️ My Recent Video**

**[54. Spiral Matrix is available from here](https://youtu.be/RSjo4A8WfQ8)**

_Explanation source: [original post](https://leetcode.com/problems/find-the-index-of-the-first-occurrence-in-a-string/solutions/6750826/)_

```python
class Solution0028_FindTheIndexOfTheFirstOccurrenceInAString_Approach1:
    def strStr(self, haystack: str, needle: str) -> int:

        if len(haystack) < len(needle):
            return -1

        for i in range(len(haystack)):
            if haystack[i:i+len(needle)] == needle:
                return i

        return -1
```

### 🐍 Python 2: NeetCode Python — [`Solution0028_FindTheIndexOfTheFirstOccurrenceInAString_Approach2.py`](./Solution0028_FindTheIndexOfTheFirstOccurrenceInAString_Approach2.py)

```python
class Solution0028_FindTheIndexOfTheFirstOccurrenceInAString_Approach2:
    def strStr(self, haystack: str, needle: str) -> int:
        if needle == "":
            return 0
        lps = [0] * len(needle)

        prevLPS, i = 0, 1
        while i < len(needle):
            if needle[i] == needle[prevLPS]:
                lps[i] = prevLPS + 1
                prevLPS += 1
                i += 1
            elif prevLPS == 0:
                lps[i] = 0
                i += 1
            else:
                prevLPS = lps[prevLPS - 1]

        i = 0  # ptr for haystack
        j = 0  # ptr for needle
        while i < len(haystack):
            if haystack[i] == needle[j]:
                i, j = i + 1, j + 1
            else:
                if j == 0:
                    i += 1
                else:
                    j = lps[j - 1]
            if j == len(needle):
                return i - len(needle)
        return -1
```
