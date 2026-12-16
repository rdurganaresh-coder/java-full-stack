[← Back to Strings](../../README.md)

# 🧩 #2062 — Count Vowel Substrings of a String (Python)

## 📖 Problem Statement

A **substring** is a contiguous (non-empty) sequence of characters within a string.

A **vowel substring** is a substring that **only** consists of vowels (`'a'`, `'e'`, `'i'`, `'o'`, and `'u'`) and has **all five** vowels present in it.

Given a string `word`, return _the number of**vowel substrings** in_ `word`.

**Example 1:**
    
    
    **Input:** word = "aeiouu"
    **Output:** 2
    **Explanation:** The vowel substrings of word are as follows (underlined):
    - "**_aeiou_** u"
    - "**_aeiouu_** "
    

**Example 2:**
    
    
    **Input:** word = "unicornarihan"
    **Output:** 0
    **Explanation:** Not all 5 vowels are present, so there are no vowel substrings.
    

**Example 3:**
    
    
    **Input:** word = "cuaieuouac"
    **Output:** 7
    **Explanation:** The vowel substrings of word are as follows (underlined):
    - "c** _uaieuo_** uac"
    - "c** _uaieuou_** ac"
    - "c** _uaieuoua_** c"
    - "cu** _aieuo_** uac"
    - "cu** _aieuou_** ac"
    - "cu** _aieuoua_** c"
    - "cua** _ieuoua_** c"
    

**Constraints:**

  * `1 <= word.length <= 100`
  * `word` consists of lowercase English letters only.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2062_CountVowelSubstringsOfAString_test.py`](../../../../../../test/python/strings/lc_2062_count_vowel_substrings_of_a_string/Solution2062_CountVowelSubstringsOfAString_test.py)

### 🐍 Python 1: 2062. Count Vowel Substrings of a String, Time complexity: O(N), Space complexity: O(N) — [`Solution2062_CountVowelSubstringsOfAString.py`](./Solution2062_CountVowelSubstringsOfAString.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: O(N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(N)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/count-vowel-substrings-of-a-string/solutions/6180568/)_

```python
from collections import defaultdict

class Solution2062_CountVowelSubstringsOfAString:
    def countVowelSubstrings(self, word):
        vowels_map = {'a': True, 'e': True, 'i': True, 'o': True, 'u': True}

        len_word = len(word)

        left_index = 0
        right_index = 0
        ret_val = 0
        char_to_freq_map = defaultdict(int)

        i = 0
        while (i < len_word):
            c = word[i]
            if c in vowels_map.keys():
                char_to_freq_map[c] += 1

                while set(char_to_freq_map.keys()) == set(vowels_map.keys()):
                    c = word[right_index]
                    char_to_freq_map[c] -= 1
                    if (char_to_freq_map[c] <= 0):
                        char_to_freq_map.pop(c)
                    right_index += 1
                ret_val += (right_index - left_index)
            else:
                char_to_freq_map.clear()
                left_index = i + 1
                right_index = i + 1
            i += 1

        return ret_val
```
