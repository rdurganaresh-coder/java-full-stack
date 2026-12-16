[← Back to Trees & Tries](../../README.md)

# 🧩 #3291 — Minimum Number of Valid Strings to Form Target I (Python)

## 📖 Problem Statement

You are given an array of strings `words` and a string `target`.

A string `x` is called **valid** if `x` is a prefix of **any** string in `words`.

Return the **minimum** number of **valid** strings that can be _concatenated_ to form `target`. If it is **not** possible to form `target`, return `-1`.

**Example 1:**

**Input:** words = ["abc","aaaaa","bcdef"], target = "aabcdabc"

**Output:** 3

**Explanation:**

The target string can be formed by concatenating:

  * Prefix of length 2 of `words[1]`, i.e. `"aa"`.
  * Prefix of length 3 of `words[2]`, i.e. `"bcd"`.
  * Prefix of length 3 of `words[0]`, i.e. `"abc"`.



**Example 2:**

**Input:** words = ["abababab","ab"], target = "ababaababa"

**Output:** 2

**Explanation:**

The target string can be formed by concatenating:

  * Prefix of length 5 of `words[0]`, i.e. `"ababa"`.
  * Prefix of length 5 of `words[0]`, i.e. `"ababa"`.



**Example 3:**

**Input:** words = ["abcdef"], target = "xyz"

**Output:** -1

**Constraints:**

  * `1 <= words.length <= 100`
  * `1 <= words[i].length <= 5 * 10^3`
  * The input is generated such that `sum(words[i].length) <= 10^5`.
  * `words[i]` consists only of lowercase English letters.
  * `1 <= target.length <= 5 * 10^3`
  * `target` consists only of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3291_MinimumNumberOfValidStringsToFormTargetI_Approach1_test.py`](../../../../../../test/python/trees/lc_3291_minimum_number_of_valid_strings_to_form_target_i/Solution3291_MinimumNumberOfValidStringsToFormTargetI_Approach1_test.py) · [`Solution3291_MinimumNumberOfValidStringsToFormTargetI_Approach2_test.py`](../../../../../../test/python/trees/lc_3291_minimum_number_of_valid_strings_to_form_target_i/Solution3291_MinimumNumberOfValidStringsToFormTargetI_Approach2_test.py)

### 🐍 Python 1: 🚀 [C++/Python] Trie + DP | Dynamic Trie | Clean Breakdown 🔥 — [`Solution3291_MinimumNumberOfValidStringsToFormTargetI_Approach1.py`](./Solution3291_MinimumNumberOfValidStringsToFormTargetI_Approach1.py)

#### 📝 Explanation

**Intuition 💡**

each valid string must be a PREFIX of some word in our list. so we build a trie from all words, then for each position in target, walk the trie as far as possible to find all valid prefix matches 🎯

DP: dp[i] = minimum number of valid strings to form target[0..i-1]. for each position, walk the trie from target[i] forward and update dp[j+1] 🧠

**Approach 🛠️**

1. build a trie from all words (dynamic vector, not stack array!)
2. dp[0] = 0, dp[i] = INF for i > 0
3. for each position i where dp[i] is reachable, walk the trie matching target[i..j]
4. for each valid prefix ending at j, dp[j+1] = min(dp[j+1], dp[i] + 1)
5. return dp[n] or -1

**Complexity**

- Time complexity: $$O(N \cdot L + \Sigma|W|)$$
- Space complexity: $$O(\Sigma|W| + N)$$

_Explanation source: [original post](https://leetcode.com/problems/minimum-number-of-valid-strings-to-form-target-i/solutions/8612689/)_

```python
class Solution3291_MinimumNumberOfValidStringsToFormTargetI_Approach1:
    def minValidStrings(self, words: list[str], target: str) -> int:
        n = len(target)

        trie = {}
        for w in words:
            node = trie
            for c in w:
                if c not in node:
                    node[c] = {}
                node = node[c]

        dp = [float('inf')] * (n + 1)
        dp[0] = 0

        for i in range(n):
            if dp[i] == float('inf'):
                continue
            node = trie
            for j in range(i, n):
                if target[j] not in node:
                    break
                node = node[target[j]]
                dp[j + 1] = min(dp[j + 1], dp[i] + 1)

        return dp[n] if dp[n] != float('inf') else -1
```

### 🐍 Python 2: Simple python3 solution — [`Solution3291_MinimumNumberOfValidStringsToFormTargetI_Approach2.py`](./Solution3291_MinimumNumberOfValidStringsToFormTargetI_Approach2.py)

#### 📝 Explanation

**Complexity**

- Time complexity: $$O(n^2 + m)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(m + n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

where
`n <= target.length <= 5 * 10^3`
`m = sum(words[i].length) <= 10^5`

_Explanation source: [original post](https://leetcode.com/problems/minimum-number-of-valid-strings-to-form-target-i/solutions/6699825/)_

```python
class Trie:
    def __init__(self, words):
        self._d = {}
        for word in words:
            self._add_word(word)

    def _add_word(self, word):
        d = self._d
        for char in word:
            if char not in d:
                d[char] = {}
            d = d[char]

    def get_max_length(self, target, i):
        d = self._d
        result = 0
        for j in range(i, len(target)):
            next_d = d.get(target[j])
            if next_d is None:
                break
            d = next_d
            result += 1
        return result

class Solution3291_MinimumNumberOfValidStringsToFormTargetI_Approach2:
    def minValidStrings(self, words: List[str], target: str) -> int:
        n = len(target)
        trie = Trie(words)

        @cache
        def dp(i):
            if i == n:
                return 0

            max_length = trie.get_max_length(target, i)
            if i + max_length == n:  # heuristic 1
                return 1

            result = float('inf')
            for length in range(max_length, 0, -1):
                current = 1 + dp(i + length)
                if current == 2:  # heuristic 2
                    return 2
                result = min(result, current)
            return result

        result = dp(0)
        return -1 if result == float('inf') else result
```
