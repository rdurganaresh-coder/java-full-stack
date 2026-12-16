[← Back to Strings](../../README.md)

# 🧩 #2414 — Length of the Longest Alphabetical Continuous Substring (Python)

## 📖 Problem Statement

An **alphabetical continuous string** is a string consisting of consecutive letters in the alphabet. In other words, it is any substring of the string `"abcdefghijklmnopqrstuvwxyz"`.

  * For example, `"abc"` is an alphabetical continuous string, while `"acb"` and `"za"` are not.



Given a string `s` consisting of lowercase letters only, return the _length of the**longest** alphabetical continuous substring._

**Example 1:**
    
    
    **Input:** s = "abacaba"
    **Output:** 2
    **Explanation:** There are 4 distinct continuous substrings: "a", "b", "c" and "ab".
    "ab" is the longest continuous substring.
    

**Example 2:**
    
    
    **Input:** s = "abcde"
    **Output:** 5
    **Explanation:** "abcde" is the longest continuous substring.
    

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s` consists of only English lowercase letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2414_LengthOfTheLongestAlphabeticalContinuousSubstring_Approach1_test.py`](../../../../../../test/python/strings/lc_2414_length_of_the_longest_alphabetical_continuous_substring/Solution2414_LengthOfTheLongestAlphabeticalContinuousSubstring_Approach1_test.py) · [`Solution2414_LengthOfTheLongestAlphabeticalContinuousSubstring_Approach2_test.py`](../../../../../../test/python/strings/lc_2414_length_of_the_longest_alphabetical_continuous_substring/Solution2414_LengthOfTheLongestAlphabeticalContinuousSubstring_Approach2_test.py)

### 🐍 Python 1: O(n) time O(1) space complexity max function — [`Solution2414_LengthOfTheLongestAlphabeticalContinuousSubstring_Approach1.py`](./Solution2414_LengthOfTheLongestAlphabeticalContinuousSubstring_Approach1.py)

#### 📝 Explanation

**Complexity**

- Time complexity: $$O(n)$$

- Space complexity: $$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/length-of-the-longest-alphabetical-continuous-substring/solutions/6331445/)_

```python
class Solution2414_LengthOfTheLongestAlphabeticalContinuousSubstring_Approach1:
    def longestContinuousSubstring(self, s: str) -> int:
        length, max_length = 1, 1

        for i in range(len(s) - 1):
            if ord(s[i]) + 1 == ord(s[i + 1]):
                length += 1
            else:
                max_length = max(max_length, length)
                length = 1

        return max(length, max_length)
```

### 🐍 Python 2: O(N) solution _Very Easy Solution _ Beginner Friendly Code!!! — [`Solution2414_LengthOfTheLongestAlphabeticalContinuousSubstring_Approach2.py`](./Solution2414_LengthOfTheLongestAlphabeticalContinuousSubstring_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
**The problem requires finding the longest contiguous substring where characters appear in an increasing consecutive alphabetical order (e.g., "abcde").
Since consecutive characters in such a substring must follow ord(s[i]) = ord(s[i-1]) + 1, we can iterate through s and track the longest valid sequence.**

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Initialize count = 1 (to track the length of the current contiguous substring).
2. Initialize long_alpha = 1 (to store the longest contiguous alphabetical substring found so far).
3. Maintain an index variable to track the start of the current valid substring.
4. Iterate through the string starting from index 1:
    - If s[i] is the next consecutive letter of s[index], increment count.
    - Otherwise, update long_alpha if count is larger, reset count = 1, and update index = i.
5. Finally, return max(long_alpha, count) in case the longest substring appears at the end.
**Complexity**

- Time complexity: O(**N**)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(**1**)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/length-of-the-longest-alphabetical-continuous-substring/solutions/6331234/)_

```python
class Solution2414_LengthOfTheLongestAlphabeticalContinuousSubstring_Approach2:
    def longestContinuousSubstring(self, s: str) -> int:
        count = 1
        long_alpha = 1  
        index = 0

        for i in range(1, len(s)):
            if ord(s[index]) + count == ord(s[i]):
                count += 1
            else:
                long_alpha = max(long_alpha, count)
                index = i
                count = 1

        # if the string was continous so last check for max
        return max(long_alpha, count)
```
