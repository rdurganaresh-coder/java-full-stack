[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #1961 — Check If String Is a Prefix of Array (Python)

## 📖 Problem Statement

Given a string `s` and an array of strings `words`, determine whether `s` is a **prefix string** of `words`.

A string `s` is a **prefix string** of `words` if `s` can be made by concatenating the first `k` strings in `words` for some **positive** `k` no larger than `words.length`.

Return `true` _if_`s` _is a**prefix string** of _`words` _, or_`false` _otherwise_.

**Example 1:**
    
    
    **Input:** s = "iloveleetcode", words = ["i","love","leetcode","apples"]
    **Output:** true
    **Explanation:**
    s can be made by concatenating "i", "love", and "leetcode" together.
    

**Example 2:**
    
    
    **Input:** s = "iloveleetcode", words = ["apples","i","love","leetcode"]
    **Output:** false
    **Explanation:**
    It is impossible to make s using a prefix of arr.

**Constraints:**

  * `1 <= words.length <= 100`
  * `1 <= words[i].length <= 20`
  * `1 <= s.length <= 1000`
  * `words[i]` and `s` consist of only lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1961_CheckIfStringIsAPrefixOfArray_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_1961_check_if_string_is_a_prefix_of_array/Solution1961_CheckIfStringIsAPrefixOfArray_Approach1_test.py) · [`Solution1961_CheckIfStringIsAPrefixOfArray_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_1961_check_if_string_is_a_prefix_of_array/Solution1961_CheckIfStringIsAPrefixOfArray_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1961_CheckIfStringIsAPrefixOfArray_Approach1.py`](./Solution1961_CheckIfStringIsAPrefixOfArray_Approach1.py)

```python
class Solution1961_CheckIfStringIsAPrefixOfArray_Approach1:
    def isPrefixString(self, s: str, words: List[str]) -> bool:
        i = 0
        n = len(s)
        for word in words:
            for ch in word:
                if i < n and ch == s[i]:
                    i += 1
                else:
                    # s ended early or the current character does not match
                    return False
            if i == n:
                # The prefix condition is satisfied
                return True
        # s still has characters left after all words have been traversed
        return False
```

### 🐍 Python 2: ⚡ Beats 100% | 🧩 Prefix String | 💡 Simple String + Array Approach 🚀 — [`Solution1961_CheckIfStringIsAPrefixOfArray_Approach2.py`](./Solution1961_CheckIfStringIsAPrefixOfArray_Approach2.py)

#### 📝 Explanation

**Intuition**

At first glance, this looks like a string-building problem. Since we're asked to check if the string `s` can be formed by concatenating a prefix of `words`, my first thought was to simulate that process: start combining words from the array until either we match `s` or it becomes impossible.

**Approach**

We initialize an empty string `result` and iterate through the `words` array. For each word, we append it to `result`. After every append, we check if `result` equals `s`:

- If it matches `s` exactly, we return `true` immediately.
- If `result` exceeds the length of `s` without matching, we stop appending and return `false` after the loop.
This works because once `result` is longer than `s`, it's impossible for it to ever match.

**Complexity**

- Time complexity: `O(n * k)`
Where `n` is the number of words in the `words` array, and `k` is the average length of a word (since we are appending strings which takes `O(k)` time for each word due to JavaScript's immutable strings).

- Space complexity: `O(m)`
Where `m` is the length of `s` or the length of `result` (which can grow up to `m`)

_Explanation source: [original post](https://leetcode.com/problems/check-if-string-is-a-prefix-of-array/solutions/6562606/)_

```python
class Solution1961_CheckIfStringIsAPrefixOfArray_Approach2:
    def isPrefixString(self, s: str, words: List[str]) -> bool:
        result = ""

        for word in words:
            result += word
            if result == s:
                return True

        return False
```
