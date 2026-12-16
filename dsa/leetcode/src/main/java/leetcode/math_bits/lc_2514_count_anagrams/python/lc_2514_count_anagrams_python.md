[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2514 — Count Anagrams (Python)

## 📖 Problem Statement

You are given a string `s` containing one or more words. Every consecutive pair of words is separated by a single space `' '`.

A string `t` is an **anagram** of string `s` if the `i^th` word of `t` is a **permutation** of the `i^th` word of `s`.

  * For example, `"acb dfe"` is an anagram of `"abc def"`, but `"def cab"` and `"adc bef"` are not.



Return _the number of**distinct anagrams** of _`s`. Since the answer may be very large, return it **modulo** `10^9 + 7`.

**Example 1:**
    
    
    **Input:** s = "too hot"
    **Output:** 18
    **Explanation:** Some of the anagrams of the given string are "too hot", "oot hot", "oto toh", "too toh", and "too oht".
    

**Example 2:**
    
    
    **Input:** s = "aa"
    **Output:** 1
    **Explanation:** There is only one anagram possible for the given string.

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s` consists of lowercase English letters and spaces `' '`.
  * There is single space between consecutive words.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2514_CountAnagrams_test.py`](../../../../../../test/python/math_bits/lc_2514_count_anagrams/Solution2514_CountAnagrams_test.py)

### 🐍 Python 1: Best Solution for Arrays, DP, String 🚀 in C++, Python and Java || 100% working — [`Solution2514_CountAnagrams.py`](./Solution2514_CountAnagrams.py)

#### 📝 Explanation

**💡 Intuition**

For each word, count the permutations by dividing the factorial of its length by the factorials of the frequencies of its characters. Use modular arithmetic to handle large numbers. 🚀

**🔮 Approach**

1. Put all numbers in a HashSet (removes duplicates automatically)
2. Loop from 1 to n
3. If number isn't in set, it's missing! ✨

**⏳ Complexity**

- Time: $$O(n)$$ for creating set and checking numbers
- Space: $$O(n)$$ for storing set

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/count-anagrams/solutions/6258712/)_

```python
Code
class Solution2514_CountAnagrams(object):
    def countAnagrams(self, s):
        MOD = 10**9 + 7

        def mod_inv(x, mod=MOD):
            return pow(x, mod - 2, mod)

        arr = s.split()
        max_len = max(len(word) for word in arr)
        fact = [1] * (max_len + 1)
        for i in range(2, max_len + 1):
            fact[i] = fact[i - 1] * i % MOD

        ans = 1
        for word in arr:
            count = fact[len(word)]
            freq = {}
            for char in word:
                freq[char] = freq.get(char, 0) + 1
            for v in freq.values():
                count = count * mod_inv(fact[v]) % MOD
            ans = ans * count % MOD

        return ans
```
