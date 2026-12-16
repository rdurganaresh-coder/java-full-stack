[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #30 — Substring with Concatenation of All Words (Python)

## 📖 Problem Statement

You are given a string `s` and an array of strings `words`. All the strings of `words` are of **the same length**.

A **concatenated string** is a string that exactly contains all the strings of any permutation of `words` concatenated.

  * For example, if `words = ["ab","cd","ef"]`, then `"abcdef"`, `"abefcd"`, `"cdabef"`, `"cdefab"`, `"efabcd"`, and `"efcdab"` are all concatenated strings. `"acdbef"` is not a concatenated string because it is not the concatenation of any permutation of `words`.



Return an array of _the starting indices_ of all the concatenated substrings in `s`. You can return the answer in **any order**.

**Example 1:**

**Input:** s = "barfoothefoobarman", words = ["foo","bar"]

**Output:** [0,9]

**Explanation:**

The substring starting at 0 is `"barfoo"`. It is the concatenation of `["bar","foo"]` which is a permutation of `words`.  
The substring starting at 9 is `"foobar"`. It is the concatenation of `["foo","bar"]` which is a permutation of `words`.

**Example 2:**

**Input:** s = "wordgoodgoodgoodbestword", words = ["word","good","best","word"]

**Output:** []

**Explanation:**

There is no concatenated substring.

**Example 3:**

**Input:** s = "barfoofoobarthefoobarman", words = ["bar","foo","the"]

**Output:** [6,9,12]

**Explanation:**

The substring starting at 6 is `"foobarthe"`. It is the concatenation of `["foo","bar","the"]`.  
The substring starting at 9 is `"barthefoo"`. It is the concatenation of `["bar","the","foo"]`.  
The substring starting at 12 is `"thefoobar"`. It is the concatenation of `["the","foo","bar"]`.

**Constraints:**

  * `1 <= s.length <= 10^4`
  * `1 <= words.length <= 5000`
  * `1 <= words[i].length <= 30`
  * `s` and `words[i]` consist of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0030_SubstringWithConcatenationOfAllWords_test.py`](../../../../../../test/python/two_pointers/lc_0030_substring_with_concatenation_of_all_words/Solution0030_SubstringWithConcatenationOfAllWords_test.py)

### 🐍 Python 1: Python3 | Sliding window🔥  — [`Solution0030_SubstringWithConcatenationOfAllWords.py`](./Solution0030_SubstringWithConcatenationOfAllWords.py)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->
This question is pretty tricky, and the main diffculty is dealing with all of its permutations.
So for each possible offset in range of the length of a single word, we reset `left`, `curr`, and `window`. Then we go into the sliding window loop. It is very important here that we move in single word size chunks instead of 1. Typically, we don't use slices, but for this question we will be using slices. We check if the current slice is in the `count` dictionary, we only proceed if it is, otherwise, we just reset. Then we add the new slice in the `curr` dictionary and we increase `window` which counts how many words in the current window.

We shrink the window when the amount of slices in `curr` is not equal to `count`. The shrinking logic is just like every other sliding window, but we create a new slice. We decrease from `curr` and if `curr[left_word]` is 0, we remove it. Then we move left pointer, and decrease `window`.

In the end if everything match out, we add the correct index to `res`
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(n*m)$$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(m)$$

_Explanation source: [original post](https://leetcode.com/problems/substring-with-concatenation-of-all-words/solutions/7237082/)_

```python
class Solution0030_SubstringWithConcatenationOfAllWords:
    def findSubstring(self, s: str, words: list[str]) -> list[int]:
        count = {}
        for i in words:
            count[i] = count.get(i, 0) + 1
        length = len(words[0]) * len(words)
        single = len(words[0])
        res = []
        for offsets in range(single):
            left = offsets
            curr = {}
            window = 0
            for right in range(offsets, len(s), single):
                slices = s[right:right+single]
                if slices in count:
                    curr[slices] = curr.get(slices, 0) + 1
                    window += 1
                    while curr[slices] > count[slices]:
                        left_word = s[left:left + single]
                        curr[left_word] -= 1
                        if curr[left_word] == 0:
                            del curr[left_word]
                        left += single
                        window -= 1
                    if window * single == length:
                        if count == curr:
                            res.append(left)
                else:
                    left = right + single
                    curr.clear()
                    window = 0

        return res
```
