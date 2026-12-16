[← Back to Strings](../../README.md)

# 🧩 #3365 — Rearrange K Substrings to Form Target String (Python)

## 📖 Problem Statement

You are given two strings `s` and `t`, both of which are anagrams of each other, and an integer `k`.

Your task is to determine whether it is possible to split the string `s` into `k` equal-sized substrings, rearrange the substrings, and concatenate them in _any order_ to create a new string that matches the given string `t`.

Return `true` if this is possible, otherwise, return `false`.

An **anagram** is a word or phrase formed by rearranging the letters of a different word or phrase, using all the original letters exactly once.

A **substring** is a contiguous **non-empty** sequence of characters within a string.

**Example 1:**

**Input:** s = "abcd", t = "cdab", k = 2

**Output:** true

**Explanation:**

  * Split `s` into 2 substrings of length 2: `["ab", "cd"]`.
  * Rearranging these substrings as `["cd", "ab"]`, and then concatenating them results in `"cdab"`, which matches `t`.



**Example 2:**

**Input:** s = "aabbcc", t = "bbaacc", k = 3

**Output:** true

**Explanation:**

  * Split `s` into 3 substrings of length 2: `["aa", "bb", "cc"]`.
  * Rearranging these substrings as `["bb", "aa", "cc"]`, and then concatenating them results in `"bbaacc"`, which matches `t`.



**Example 3:**

**Input:** s = "aabbcc", t = "bbaacc", k = 2

**Output:** false

**Explanation:**

  * Split `s` into 2 substrings of length 3: `["aab", "bcc"]`.
  * These substrings cannot be rearranged to form `t = "bbaacc"`, so the output is `false`.



**Constraints:**

  * `1 <= s.length == t.length <= 2 * 10^5`
  * `1 <= k <= s.length`
  * `s.length` is divisible by `k`.
  * `s` and `t` consist only of lowercase English letters.
  * The input is generated such that `s` and `t` are anagrams of each other.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3365_RearrangeKSubstringsToFormTargetString_Approach1_test.py`](../../../../../../test/python/strings/lc_3365_rearrange_k_substrings_to_form_target_string/Solution3365_RearrangeKSubstringsToFormTargetString_Approach1_test.py) · [`Solution3365_RearrangeKSubstringsToFormTargetString_Approach2_test.py`](../../../../../../test/python/strings/lc_3365_rearrange_k_substrings_to_form_target_string/Solution3365_RearrangeKSubstringsToFormTargetString_Approach2_test.py)

### 🐍 Python 1: Solution using set — [`Solution3365_RearrangeKSubstringsToFormTargetString_Approach1.py`](./Solution3365_RearrangeKSubstringsToFormTargetString_Approach1.py)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->
It may be faster to use a trie instead of a set.
**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:$$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/rearrange-k-substrings-to-form-target-string/solutions/7079760/)_

```python
class Solution3365_RearrangeKSubstringsToFormTargetString_Approach1:
    def isPossibleToRearrange(self, s: str, t: str, k: int) -> bool:
        assert(len(s) == len(t))

        substrings = dict()

        k = len(s) // k

        curr = ''
        for c in s:
            curr += c
            if len(curr) == k:
                substrings[curr] = substrings.get(curr, 0) + 1
                curr = ''


        curr = ''

        for c in t:
            curr += c
            if len(curr) == k:
                if curr not in substrings:
                    return False
                else:
                    substrings[curr] -= 1
                    if substrings[curr] == 0:
                        del substrings[curr]
                    curr = ''

        return len(substrings) == 0
```

### 🐍 Python 2: Hash Counting |Runtime: 166ms-Beats 86.67%|24.81 MB - Beats 73.33% — [`Solution3365_RearrangeKSubstringsToFormTargetString_Approach2.py`](./Solution3365_RearrangeKSubstringsToFormTargetString_Approach2.py)

#### 📝 Explanation

**Approach**

1. Let n = len(s) = len(t). Each substring will have length m = n / k.
2. Divide s and t into consecutive substrings of length m.
3. Compare multisets of these substrings; if they match exactly, return true, else false.

Because s and t are anagrams, this check is sufficient .

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:$$O(n)$$
    We traverse each string once to build counters on substrings
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:$$O(n)$$
    Storing counters may require $$O(k)$$ substrings, each size n/k → total ~$$O(n)$$.
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/rearrange-k-substrings-to-form-target-string/solutions/6931438/)_

```python
class Solution3365_RearrangeKSubstringsToFormTargetString_Approach2:
    def isPossibleToRearrange(self, s: str, t: str, k: int) -> bool:
        n = len(s)
        m = n // k
        cnt_s = Counter(s[i:i+m]for i in range(0,n,m))
        cnt_t = Counter(t[i:i+m]for i in range(0,n,m))
        return cnt_t == cnt_s
```
