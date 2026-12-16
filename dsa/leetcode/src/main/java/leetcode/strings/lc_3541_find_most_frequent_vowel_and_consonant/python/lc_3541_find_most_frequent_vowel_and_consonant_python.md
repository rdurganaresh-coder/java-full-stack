[← Back to Strings](../../README.md)

# 🧩 #3541 — Find Most Frequent Vowel and Consonant (Python)

## 📖 Problem Statement

You are given a string `s` consisting of lowercase English letters (`'a'` to `'z'`). 

Your task is to:

  * Find the vowel (one of `'a'`, `'e'`, `'i'`, `'o'`, or `'u'`) with the **maximum** frequency.
  * Find the consonant (all other letters excluding vowels) with the **maximum** frequency.



Return the sum of the two frequencies.

**Note** : If multiple vowels or consonants have the same maximum frequency, you may choose any one of them. If there are no vowels or no consonants in the string, consider their frequency as 0.

The **frequency** of a letter `x` is the number of times it occurs in the string. 

**Example 1:**

**Input:** s = "successes"

**Output:** 6

**Explanation:**

  * The vowels are: `'u'` (frequency 1), `'e'` (frequency 2). The maximum frequency is 2.
  * The consonants are: `'s'` (frequency 4), `'c'` (frequency 2). The maximum frequency is 4.
  * The output is `2 + 4 = 6`.



**Example 2:**

**Input:** s = "aeiaeia"

**Output:** 3

**Explanation:**

  * The vowels are: `'a'` (frequency 3), `'e'` ( frequency 2), `'i'` (frequency 2). The maximum frequency is 3.
  * There are no consonants in `s`. Hence, maximum consonant frequency = 0.
  * The output is `3 + 0 = 3`.



**Constraints:**

  * `1 <= s.length <= 100`
  * `s` consists of lowercase English letters only.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3541_FindMostFrequentVowelAndConsonant_Approach1_test.py`](../../../../../../test/python/strings/lc_3541_find_most_frequent_vowel_and_consonant/Solution3541_FindMostFrequentVowelAndConsonant_Approach1_test.py) · [`Solution3541_FindMostFrequentVowelAndConsonant_Approach2_test.py`](../../../../../../test/python/strings/lc_3541_find_most_frequent_vowel_and_consonant/Solution3541_FindMostFrequentVowelAndConsonant_Approach2_test.py) · [`Solution3541_FindMostFrequentVowelAndConsonant_Approach3_test.py`](../../../../../../test/python/strings/lc_3541_find_most_frequent_vowel_and_consonant/Solution3541_FindMostFrequentVowelAndConsonant_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3541_FindMostFrequentVowelAndConsonant_Approach1.py`](./Solution3541_FindMostFrequentVowelAndConsonant_Approach1.py)

```python
from collections import Counter


class Solution3541_FindMostFrequentVowelAndConsonant_Approach1:
    def maxFreqSum(self, s: str) -> int:
        mp = Counter(s)
        vowel = max((mp[ch] for ch in mp if ch in "aeiou"), default=0)
        consonant = max((mp[ch] for ch in mp if ch not in "aeiou"), default=0)
        return vowel + consonant
```

### 🐍 Python 2: Simple & Clean ✨ | 100% Beats 🎵 | Easy Explanation 📘 | Beginner-Friendly 👶 | Efficient  — [`Solution3541_FindMostFrequentVowelAndConsonant_Approach2.py`](./Solution3541_FindMostFrequentVowelAndConsonant_Approach2.py)

#### 📝 Explanation

**Intuition**

This problem asks us to find the sum of the maximum frequency among vowels and the maximum frequency among consonants in a string. We need to separate characters into vowels and consonants, find the highest frequency in each category, then sum these maximum values.

**Approach**

We'll use character categorization with frequency analysis:
1. **Character deduplication**: Use a set to get unique characters and avoid redundant counting
2. **Category separation**: For each unique character, determine if it's a vowel or consonant
3. **Frequency tracking**: Count occurrences of each character in the original string
4. **Maximum detection**: Track the highest frequency within each category separately
5. **Sum calculation**: Add the maximum vowel frequency to the maximum consonant frequency

This approach efficiently processes each unique character once while maintaining separate maximums for the two categories.

**Complexity**

- Time complexity: $$O(n \times k)$$
  Where n is string length and k is the number of unique characters, due to the `count()` operation for each unique character.

- Space complexity: $$O(k)$$
  Where k is the number of unique characters, for storing the character set.

_Explanation source: [original post](https://leetcode.com/problems/find-most-frequent-vowel-and-consonant/solutions/7183835/)_

```python
class Solution3541_FindMostFrequentVowelAndConsonant_Approach2:
    def maxFreqSum(self, s: str) -> int:
        con = 0
        vow = 0
        d_set = set(s)
        for i in d_set:
            if i in "aeiou":
                vow = max(vow, s.count(i))
            else:
                con = max(con, s.count(i))
        return con+vow
```

### 🐍 Python 3: vowel mask+freq  no if|beats 100% — [`Solution3541_FindMostFrequentVowelAndConsonant_Approach3.py`](./Solution3541_FindMostFrequentVowelAndConsonant_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Revise the old code without using if.
Use vowel mask again. Count freq
**Approach**

<!-- Describe your approach to solving the problem. -->
1. let the array `freq[26]={0}` be given initially
2. count `freq` by a loop
3. let ` mask=1+(1<<('e'-'a'))+(1<<('i'-'a'))+(1<<('o'-'a'))+(1<<('u'-'a'))` be given which runs in the compiling time.
4. declare `maxCV[2]={0}` where maxCV[0] for consonant maxCV[1] for vowel to avoid the if-branch in the following loop
5. for i=0 to 25 do the following:

6. The answer is `maxCV[0]+maxCV[1]`
7.  2nd variant reorganizes the code in 1 single loop.
8.  Add a Python code
9. To ensure the code without branches, replace `max` by custom `imax`

Vowel mask method can solve also other LC's questions, in fact many [LC 3136. Valid Word](https://leetcode.com/problems/valid-word/solutions/6959558/bitmask-for-vowel-bitset-beats-100/)
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n+26)\to O(n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(26)$
**Code |C++ 0ms|Py3 using Counter for freq + bitmask 0ms**

**2nd variant 1 single loop|0ms**

**C++ without branch||0ms**

_Explanation source: [original post](https://leetcode.com/problems/find-most-frequent-vowel-and-consonant/solutions/7183861/)_

```python
class Solution3541_FindMostFrequentVowelAndConsonant_Approach3:
    def maxFreqSum(self, s: str) -> int:
        freq=Counter(s)
        maxCV=[0]*2
        for i, f in freq.items():
            idx=((1<<(ord(i)-97)) & 0x104111)!=0
            maxCV[idx]=max(maxCV[idx], f)
        return maxCV[0]+maxCV[1]
```
