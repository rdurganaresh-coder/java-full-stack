[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #1839 — Longest Substring Of All Vowels in Order (Python)

## 📖 Problem Statement

A string is considered **beautiful** if it satisfies the following conditions:

  * Each of the 5 English vowels (`'a'`, `'e'`, `'i'`, `'o'`, `'u'`) must appear **at least once** in it.
  * The letters must be sorted in **alphabetical order** (i.e. all `'a'`s before `'e'`s, all `'e'`s before `'i'`s, etc.).



For example, strings `"aeiou"` and `"aaaaaaeiiiioou"` are considered **beautiful** , but `"uaeio"`, `"aeoiu"`, and `"aaaeeeooo"` are **not beautiful**.

Given a string `word` consisting of English vowels, return _the**length of the longest beautiful substring** of _`word` _. If no such substring exists, return_`0`.

A **substring** is a contiguous sequence of characters in a string.

**Example 1:**
    
    
    **Input:** word = "aeiaaio _aaaaeiiiiouuu_ ooaauuaeiu"
    **Output:** 13
    **Explanation:** The longest beautiful substring in word is "aaaaeiiiiouuu" of length 13.

**Example 2:**
    
    
    **Input:** word = "aeeeiiiioooauuu _aeiou_ "
    **Output:** 5
    **Explanation:** The longest beautiful substring in word is "aeiou" of length 5.
    

**Example 3:**
    
    
    **Input:** word = "a"
    **Output:** 0
    **Explanation:** There is no beautiful substring, so return 0.
    

**Constraints:**

  * `1 <= word.length <= 5 * 10^5`
  * `word` consists of characters `'a'`, `'e'`, `'i'`, `'o'`, and `'u'`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1839_LongestSubstringOfAllVowelsInOrder_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_1839_longest_substring_of_all_vowels_in_order/Solution1839_LongestSubstringOfAllVowelsInOrder_Approach1_test.py) · [`Solution1839_LongestSubstringOfAllVowelsInOrder_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_1839_longest_substring_of_all_vowels_in_order/Solution1839_LongestSubstringOfAllVowelsInOrder_Approach2_test.py)

### 🐍 Python 1: Regex oneliner, beats 99.19% — [`Solution1839_LongestSubstringOfAllVowelsInOrder_Approach1.py`](./Solution1839_LongestSubstringOfAllVowelsInOrder_Approach1.py)

#### 📝 Explanation

Or in two steps:

The [negative lookbehind](https://docs.python.org/3/library/re.html#re-syntax-negative-lookbehind) avoids quadratic time for long sequences of "a", by only trying from the start of that sequence.

The above got "41 ms, "beats 99.19%". It does have a little backtracking, which we can avoid with [possessive quantifiers](https://docs.python.org/3/library/re.html#re-syntax-possessive-quantifiers) as below, which got "30 ms, beats 99.19%":

_Explanation source: [original post](https://leetcode.com/problems/longest-substring-of-all-vowels-in-order/solutions/8610500/)_

```python
class Solution1839_LongestSubstringOfAllVowelsInOrder_Approach1:
    def longestBeautifulSubstring(self, word: str) -> int:
        return max(map(len, re.findall('(?<!a)a+e+i+o+u+', word)), default=0)
```

### 🐍 Python 2: Python 🔥 || Sliding Window & Smart Jump 🧠 || Stretch and Skip 😊 || Beginner Friendly ⛳️ — [`Solution1839_LongestSubstringOfAllVowelsInOrder_Approach2.py`](./Solution1839_LongestSubstringOfAllVowelsInOrder_Approach2.py)

#### 📝 Explanation

**Intuition**

A "beautiful" substring has a very strict rule: it must contain all 5 vowels, and they must appear in perfect alphabetical order ('a' -> 'e' -> 'i' -> 'o' -> 'u'). Because the order is strictly alphabetical, we can use a greedy approach! If we find an 'a', we can just keep collecting letters as long as the next letter is equal to or alphabetically greater than the current one. If the sequence breaks, we don't need to backtrack and re-check letters we've already scanned; we can just jump straight to the break point and start searching for the next 'a'!

**Approach**

1. **Find the Anchor:** We loop through the string with our pointer `i`. If the current character is not `"a"`, we simply move `i` forward and `continue`. Every beautiful string *must* start with "a".
2. **Stretch the Window:** Once we lock onto an `"a"`, we use a second pointer `j` to look ahead. We also start a `unique` counter at `1` to track how many distinct vowels we collect.
3. **Alphabetical Check:** We use an inner `while` loop to peek at the next character. As long as the next character is greater than or equal to the current one (`word[j + 1] >= word[j]`), the alphabetical rule is unbroken, so we move `j` forward!
4. **Count Unique Vowels:** Inside that inner loop, if the next character is strictly *greater* than the current one (`word[j + 1] != word[j]`), it means we transitioned to a new vowel. We increment our `unique` count.
5. **Validate and Record:** Once the alphabetical sequence finally breaks, we stop expanding. If our `unique` count hit exactly `5`, we collected all five vowels in order! We calculate the length of this valid chunk (`j - i + 1`) and update our maximum `length`.
6. **Smart Skip:** To avoid wasting time, we instantly jump our starting pointer `i` all the way to `j + 1` to begin searching for the next sequence.

**Complexity**

* Time complexity:

$$O(n)$$

*Even though there is a nested `while` loop, our left pointer `i` jumps directly to `j + 1` after every sequence. This guarantees that every single character in the string is visited at most once.*
* Space complexity:

$$O(1)$$

*We are only using a few integer variables (`n`, `i`, `length`, `j`, `unique`) to keep track of our indices and counts, which requires a tiny, constant amount of extra memory regardless of the input size.*

_Explanation source: [original post](https://leetcode.com/problems/longest-substring-of-all-vowels-in-order/solutions/8298726/)_

```python
class Solution1839_LongestSubstringOfAllVowelsInOrder_Approach2:
    def longestBeautifulSubstring(self, word: str) -> int:
        n = len(word)
        i = 0
        length = 0

        while i < n:
            if word[i] != "a":
                i += 1
                continue

            j = i
            unique = 1
            while j + 1 < n and word[j + 1] >= word[j]:
                if word[j + 1] != word[j]:
                    unique += 1
                j += 1

            if unique == 5:
                length = max(length, j - i + 1)

            i = j + 1

        return length
```
