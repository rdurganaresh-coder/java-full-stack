[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #557 — Reverse Words in a String III (Python)

## 📖 Problem Statement

Given a string `s`, reverse the order of characters in each word within a sentence while still preserving whitespace and initial word order.

**Example 1:**
    
    
    **Input:** s = "Let's take LeetCode contest"
    **Output:** "s'teL ekat edoCteeL tsetnoc"
    

**Example 2:**
    
    
    **Input:** s = "Mr Ding"
    **Output:** "rM gniD"
    

**Constraints:**

  * `1 <= s.length <= 5 * 10^4`
  * `s` contains printable **ASCII** characters.
  * `s` does not contain any leading or trailing spaces.
  * There is **at least one** word in `s`.
  * All the words in `s` are separated by a single space.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0557_ReverseWordsInAStringIii_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_0557_reverse_words_in_a_string_iii/Solution0557_ReverseWordsInAStringIii_Approach1_test.py) · [`Solution0557_ReverseWordsInAStringIii_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_0557_reverse_words_in_a_string_iii/Solution0557_ReverseWordsInAStringIii_Approach2_test.py) · [`Solution0557_ReverseWordsInAStringIii_Approach3_test.py`](../../../../../../test/python/two_pointers/lc_0557_reverse_words_in_a_string_iii/Solution0557_ReverseWordsInAStringIii_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0557_ReverseWordsInAStringIii_Approach1.py`](./Solution0557_ReverseWordsInAStringIii_Approach1.py)

```python
class Solution0557_ReverseWordsInAStringIii_Approach1:
    def reverseWords(self, s: str) -> str:
        result = []
        last_space_index = -1

        for str_index in range(len(s)):
            if str_index == len(s) - 1 or s[str_index] == ' ':
                reverse_str_index = str_index if str_index == len(s) - 1 else str_index - 1
                while reverse_str_index > last_space_index:
                    result.append(s[reverse_str_index])
                    reverse_str_index -= 1
                if str_index != len(s) - 1:
                    result.append(' ')
                last_space_index = str_index

        return ''.join(result)
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0557_ReverseWordsInAStringIii_Approach2.py`](./Solution0557_ReverseWordsInAStringIii_Approach2.py)

```python
class Solution0557_ReverseWordsInAStringIii_Approach2:
    def reverseWords(self, s: str) -> str:
        words = s.split()
        reversed_str = ''
        for word in words:
            reversed_str += word[::-1] + ' '
        return reversed_str.strip()
```

### 🐍 Python 3: 【Video】How we think about a solution - Python, JavaScript, Java, C++ — [`Solution0557_ReverseWordsInAStringIii_Approach3.py`](./Solution0557_ReverseWordsInAStringIii_Approach3.py)

#### 📝 Explanation

Welcome to my post! This post starts with "How we think about a solution". In other words, that is my thought process to solve the question. This post explains how I get to my solution instead of just posting solution codes or out of blue algorithms. I hope it is helpful for someone.

**Intuition**

Split input string and then reverse each word.

---

**Solution Video**

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

My initial goal is 10,000
Thank you for your support!

---

**Approach**

**How we think about a solution**

To be honest, Intuition is almost answer.

First of all,

---
⭐️ Points

As far as I know, in many language such as Python, Java, strings have the property of immutability which means they cannot be mutated or changed. You can assign strings to variables, and reassign new strings to the same variable, but individual characters within a string cannot be reassigned.

---

So, we need to convert input string to something then manipulate it.

My idea is to convert the string to array of each word then reserve each word and concatenate all words.

At first, We use `split` to create array of each word.

Then reserve each word

At last, concatenate all the reserved words with `space`.

This is easy! Let's see a real algorithm!

Algorithm Overview:
1. Split the input string into words.
2. Reverse each word.
3. Join the reversed words to form the final result.

Detailed Explanation:
1. Splitting the input string into words:
   - The input string `s` is split into words using the `split()` method, which separates the string based on whitespace, creating a list of words.
   - `words = s.split()`

2. Reversing each word:
   - For each word in the list of words, a list comprehension is used to reverse the characters of each word using slicing (`word[::-1]`).
   - `reversed_words = [word[::-1] for word in words]`

3. Joining the reversed words to form the final result:
   - The reversed words are joined using the `join()` method, with a space as the separator, to create a single string with reversed words separated by spaces.
   - The resulting string is returned as the output.
   - `return ' '.join(reversed_words)`

---

**Complexity**

- Time complexity: O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(n)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

---

Thank you for reading my post.

_Explanation source: [original post](https://leetcode.com/problems/reverse-words-in-a-string-iii/solutions/6280088/)_

```python
class Solution0557_ReverseWordsInAStringIii_Approach3:
    def reverseWords(self, s: str) -> str:
        # Split the input string into words and reverse each word
        words = s.split()
        reversed_words = [word[::-1] for word in words]

        # Join the reversed words to form the final result
        return ' '.join(reversed_words)
```
