[← Back to Strings](../../README.md)

# 🧩 #2068 — Check Whether Two Strings are Almost Equivalent (Python)

## 📖 Problem Statement

Two strings `word1` and `word2` are considered **almost equivalent** if the differences between the frequencies of each letter from `'a'` to `'z'` between `word1` and `word2` is **at most** `3`.

Given two strings `word1` and `word2`, each of length `n`, return `true` _if_`word1` _and_ `word2` _are**almost equivalent** , or_ `false` _otherwise_.

The **frequency** of a letter `x` is the number of times it occurs in the string.

**Example 1:**
    
    
    **Input:** word1 = "aaaa", word2 = "bccb"
    **Output:** false
    **Explanation:** There are 4 'a's in "aaaa" but 0 'a's in "bccb".
    The difference is 4, which is more than the allowed 3.
    

**Example 2:**
    
    
    **Input:** word1 = "abcdeef", word2 = "abaaacc"
    **Output:** true
    **Explanation:** The differences between the frequencies of each letter in word1 and word2 are at most 3:
    - 'a' appears 1 time in word1 and 4 times in word2. The difference is 3.
    - 'b' appears 1 time in word1 and 1 time in word2. The difference is 0.
    - 'c' appears 1 time in word1 and 2 times in word2. The difference is 1.
    - 'd' appears 1 time in word1 and 0 times in word2. The difference is 1.
    - 'e' appears 2 times in word1 and 0 times in word2. The difference is 2.
    - 'f' appears 1 time in word1 and 0 times in word2. The difference is 1.
    

**Example 3:**
    
    
    **Input:** word1 = "cccddabba", word2 = "babababab"
    **Output:** true
    **Explanation:** The differences between the frequencies of each letter in word1 and word2 are at most 3:
    - 'a' appears 2 times in word1 and 4 times in word2. The difference is 2.
    - 'b' appears 2 times in word1 and 5 times in word2. The difference is 3.
    - 'c' appears 3 times in word1 and 0 times in word2. The difference is 3.
    - 'd' appears 2 times in word1 and 0 times in word2. The difference is 2.
    

**Constraints:**

  * `n == word1.length == word2.length`
  * `1 <= n <= 100`
  * `word1` and `word2` consist only of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2068_CheckWhetherTwoStringsAreAlmostEquivalent_Approach1_test.py`](../../../../../../test/python/strings/lc_2068_check_whether_two_strings_are_almost_equivalent/Solution2068_CheckWhetherTwoStringsAreAlmostEquivalent_Approach1_test.py) · [`Solution2068_CheckWhetherTwoStringsAreAlmostEquivalent_Approach2_test.py`](../../../../../../test/python/strings/lc_2068_check_whether_two_strings_are_almost_equivalent/Solution2068_CheckWhetherTwoStringsAreAlmostEquivalent_Approach2_test.py)

### 🐍 Python 1: Easy to understand Python solution — [`Solution2068_CheckWhetherTwoStringsAreAlmostEquivalent_Approach1.py`](./Solution2068_CheckWhetherTwoStringsAreAlmostEquivalent_Approach1.py)

#### 📝 Explanation

**Problem Description**

We have two equal length words, and we're supposed to determine if they're *"almost equivalent"*.

That is defined by one property, which is the **difference** in frequency of each character in both words is no more than 3.

**Intuition**

First, we need to count the occurances of each characters and then compare them. That will take two iterations, one to store character counts and other to check for every character.

**Approach**

Steps to solve:
1. Initialize an empty dictionary.
2. Iterate over both words, and add 1 to the frequency of characters in `word1` and subtract 1 for characters in `word2`. That way, we only store the difference between the frequencies.
3. Check if all the values in the frequency dictionary are atmost 3, if yes, we return `True`.
4. Otherwise, return `False`.

**Complexity**

- Time complexity: $$O(N)$$

   That is because it takes N computations to count frequency of each character in the input words. But the comparison of frequencies itself takes O(26) in the worst case, since that's the maximum number of alphabets.
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$

  The dictionary stores 26 keys maximum.
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/check-whether-two-strings-are-almost-equivalent/solutions/6568136/)_

```python
class Solution2068_CheckWhetherTwoStringsAreAlmostEquivalent_Approach1:
    def checkAlmostEquivalent(self, word1: str, word2: str) -> bool:
        freq = {}
        for c1, c2 in zip(word1, word2):
            freq[c1] = freq.get(c1, 0) + 1
            freq[c2] = freq.get(c2, 0) - 1

        return all(abs(x) <= 3 for x in freq.values())
```

### 🐍 Python 2: 🚀Two Pass HashMap Comparison | Easy | Beginner Guide🔥 — [`Solution2068_CheckWhetherTwoStringsAreAlmostEquivalent_Approach2.py`](./Solution2068_CheckWhetherTwoStringsAreAlmostEquivalent_Approach2.py)

#### 📝 Explanation

**🧠Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
We fire up two hashmaps to track character frequencies in both words. Then, using a brainy double-check approach:
1. If a character exists in one word but not the other with frequency > 3, it's game over!
1. If a character exists in both but their frequency difference is > 3, we shut it down!
1. Otherwise, the words are almost equivalent!

**🚀Approach**

<!-- Describe your approach to solving the problem. -->
 1. Build Frequency Maps

    - Use two dictionaries (hashmap1 & hashmap2) to store character counts for word1 and word2.
    - Iterate through both words and update the count of each character.
1. Compare Frequencies

    - Loop through hashmap1:
        - If a character does not exist in hashmap2 and its count is greater than 3, return False.
        - If a character exists in both, check the absolute difference. If it's greater than 3, return False.
    - Loop through hashmap2 to handle extra characters in word2:
        - If a character does not exist in hashmap1 and its count is greater than 3, return False.
        - If a character exists in both, we have already checked it.
1. Return True if all conditions pass.

**🔥Complexity**

- Time complexity: O(n+m)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/check-whether-two-strings-are-almost-equivalent/solutions/6482653/)_

```python
class Solution2068_CheckWhetherTwoStringsAreAlmostEquivalent_Approach2:
    def checkAlmostEquivalent(self, word1: str, word2: str) -> bool:
        hashmap1 = {}
        hashmap2 = {}
        for i in word1: 
            if i in hashmap1:
                hashmap1[i] += 1
            else:
                hashmap1[i] = 1
        for i in word2:
            if i in hashmap2:
                hashmap2[i] += 1
            else:
                hashmap2[i] = 1
        for key,val in hashmap1.items():
            if key not in hashmap2 and val > 3: 
                return False
            elif key in hashmap2:
                if abs(val - hashmap2[key]) > 3:
                    return False
        for key,val in hashmap2.items():
            if key not in hashmap1 and val > 3:
                return False
            elif key in hashmap1:
                if abs(val - hashmap1[key]) > 3:
                    return False
        return True
```
