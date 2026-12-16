[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #1456 — Maximum Number of Vowels in a Substring of Given Length (Python)

## 📖 Problem Statement

Given a string `s` and an integer `k`, return _the maximum number of vowel letters in any substring of_`s` _with length_`k`.

**Vowel letters** in English are `'a'`, `'e'`, `'i'`, `'o'`, and `'u'`.

**Example 1:**
    
    
    **Input:** s = "abciiidef", k = 3
    **Output:** 3
    **Explanation:** The substring "iii" contains 3 vowel letters.
    

**Example 2:**
    
    
    **Input:** s = "aeiou", k = 2
    **Output:** 2
    **Explanation:** Any substring of length 2 contains 2 vowels.
    

**Example 3:**
    
    
    **Input:** s = "leetcode", k = 3
    **Output:** 2
    **Explanation:** "lee", "eet" and "ode" contain 2 vowels.
    

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s` consists of lowercase English letters.
  * `1 <= k <= s.length`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1456_MaximumNumberOfVowelsInASubstringOfGivenLength_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_1456_maximum_number_of_vowels_in_a_substring_of_given_length/Solution1456_MaximumNumberOfVowelsInASubstringOfGivenLength_Approach1_test.py) · [`Solution1456_MaximumNumberOfVowelsInASubstringOfGivenLength_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_1456_maximum_number_of_vowels_in_a_substring_of_given_length/Solution1456_MaximumNumberOfVowelsInASubstringOfGivenLength_Approach2_test.py)

### 🐍 Python 1: ✔️ Easiest Solution ✔️ | 🔥 Sliding Window 🔥| — [`Solution1456_MaximumNumberOfVowelsInASubstringOfGivenLength_Approach1.py`](./Solution1456_MaximumNumberOfVowelsInASubstringOfGivenLength_Approach1.py)

#### 📝 Explanation

**Intuition**

We want to find the maximum number of vowels in any continuous substring of length k. Instead of checking every possible substring (which would be slow), we use a sliding window to efficiently track vowels as we move through the string.

**Approach**

1. Initialize maxVowels, left, vowel as 0 first.
2. Iterate through the string:
 * If current character is a vowel, increment vowel.
 * If size of the window becomes k, update the maxVowel as maximum of the vowel and maxVowel.
 * If first character is vowel, decrement vowel and increment left.
3. return maxVowel.
**Complexity**

- Time complexity:
O(n)

- Space complexity:
O(1)

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-of-vowels-in-a-substring-of-given-length/solutions/6512218/)_

```python
class Solution1456_MaximumNumberOfVowelsInASubstringOfGivenLength_Approach1:
    def is_vowel(self, c: str) -> bool:
        return c in {'a', 'e', 'i', 'o', 'u'}

    def maxVowels(self, s: str, k: int) -> int:
        max_vowel = 0
        left = 0
        vowel = 0

        for right in range(len(s)):
            if self.is_vowel(s[right]):
                vowel += 1

            if (right - left + 1) == k:
                max_vowel = max(max_vowel, vowel)
                if self.is_vowel(s[left]):
                    vowel -= 1
                left += 1

        return max_vowel
```

### 🐍 Python 2: NeetCode Python — [`Solution1456_MaximumNumberOfVowelsInASubstringOfGivenLength_Approach2.py`](./Solution1456_MaximumNumberOfVowelsInASubstringOfGivenLength_Approach2.py)

```python
class Solution1456_MaximumNumberOfVowelsInASubstringOfGivenLength_Approach2:
    def maxVowels(self, s: str, k: int) -> int:
        l, res, total = 0, 0, 0
        vowels = "aeiou"

        for r in range(len(s)):
            if s[r] in vowels:
                total += 1
            if (r - l + 1) > k:
                if s[l] in vowels:
                    total -= 1
                l += 1
            res = max(res, total)
        return res
```
