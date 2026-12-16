[← Back to Strings](../../README.md)

# 🧩 #2586 — Count the Number of Vowel Strings in Range (Python)

## 📖 Problem Statement

You are given a **0-indexed** array of string `words` and two integers `left` and `right`.

A string is called a **vowel string** if it starts with a vowel character and ends with a vowel character where vowel characters are `'a'`, `'e'`, `'i'`, `'o'`, and `'u'`.

Return _the number of vowel strings_`words[i]`_where_`i` _belongs to the inclusive range_`[left, right]`.

**Example 1:**
    
    
    **Input:** words = ["are","amy","u"], left = 0, right = 2
    **Output:** 2
    **Explanation:** 
    - "are" is a vowel string because it starts with 'a' and ends with 'e'.
    - "amy" is not a vowel string because it does not end with a vowel.
    - "u" is a vowel string because it starts with 'u' and ends with 'u'.
    The number of vowel strings in the mentioned range is 2.
    

**Example 2:**
    
    
    **Input:** words = ["hey","aeo","mu","ooo","artro"], left = 1, right = 4
    **Output:** 3
    **Explanation:** 
    - "aeo" is a vowel string because it starts with 'a' and ends with 'o'.
    - "mu" is not a vowel string because it does not start with a vowel.
    - "ooo" is a vowel string because it starts with 'o' and ends with 'o'.
    - "artro" is a vowel string because it starts with 'a' and ends with 'o'.
    The number of vowel strings in the mentioned range is 3.
    

**Constraints:**

  * `1 <= words.length <= 1000`
  * `1 <= words[i].length <= 10`
  * `words[i]` consists of only lowercase English letters.
  * `0 <= left <= right < words.length`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2586_CountTheNumberOfVowelStringsInRange_Approach1_test.py`](../../../../../../test/python/strings/lc_2586_count_the_number_of_vowel_strings_in_range/Solution2586_CountTheNumberOfVowelStringsInRange_Approach1_test.py) · [`Solution2586_CountTheNumberOfVowelStringsInRange_Approach2_test.py`](../../../../../../test/python/strings/lc_2586_count_the_number_of_vowel_strings_in_range/Solution2586_CountTheNumberOfVowelStringsInRange_Approach2_test.py)

### 🐍 Python 1: Simple python code || Beginner friendly || Beats 100% — [`Solution2586_CountTheNumberOfVowelStringsInRange_Approach1.py`](./Solution2586_CountTheNumberOfVowelStringsInRange_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
A word is a vowel string if:

Its first character is a vowel.
Its last character is also a vowel.

So, we only need to check the words from index left to right and count how many satisfy both conditions.

For example, "apple" starts with a and ends with e, so it is counted.
**Approach**

<!-- Describe your approach to solving the problem. -->
Create a variable count = 0.
Store all vowels in "aeiou".
Traverse the words from left to right.
For each word:
Check words[i][0] → first character.
Check words[i][-1] → last character.
If both are vowels, increment count.
Return count.
**Complexity**

- Time complexity: O(right - left + 1)
We visit each word in the given range exactly once.
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
Only a few variables are used; the vowel string has constant size.
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/count-the-number-of-vowel-strings-in-range/solutions/8509818/)_

```python
class Solution2586_CountTheNumberOfVowelStringsInRange_Approach1:
    def vowelStrings(self, words: List[str], left: int, right: int) -> int:
        count = 0
        vowels = "aeiou"
        for i in range(left, right+1):
            if words[i][0] in vowels and words[i][-1] in vowels:
                count += 1

        return count
```

### 🐍 Python 2: 🔥🔥🔥EASY 100ms SOLUTION 🔥🔥🔥 — [`Solution2586_CountTheNumberOfVowelStringsInRange_Approach2.py`](./Solution2586_CountTheNumberOfVowelStringsInRange_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

1. Creating a stack which will include all of existing vowels
2. setting range from left to right + 1since we have to include the last element too
3. Checking if the words first[0] and last[-1] elements are vowels
4. if yes do count += 1

**Complexity**

- Time complexity:
 $$O(n)$$

- Space complexity:
$$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/count-the-number-of-vowel-strings-in-range/solutions/7148191/)_

```python
class Solution2586_CountTheNumberOfVowelStringsInRange_Approach2:
    def vowelStrings(self, words: List[str], left: int, right: int) -> int:
        stack = ['a', 'e', 'i', 'o', 'u']
        count = 0
        for i in range(left, right + 1):
            if words[i][0] in stack and words[i][-1] in stack:
                count += 1
        return count
```
