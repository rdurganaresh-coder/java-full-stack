[← Back to Dynamic Programming](../../README.md)

# 🧩 #2060 — Check if an Original String Exists Given Two Encoded Strings (Python)

## 📖 Problem Statement

An original string, consisting of lowercase English letters, can be encoded by the following steps:

  * Arbitrarily **split** it into a **sequence** of some number of **non-empty** substrings.
  * Arbitrarily choose some elements (possibly none) of the sequence, and **replace** each with **its length** (as a numeric string).
  * **Concatenate** the sequence as the encoded string.



For example, **one way** to encode an original string `"abcdefghijklmnop"` might be:

  * Split it as a sequence: `["ab", "cdefghijklmn", "o", "p"]`.
  * Choose the second and third elements to be replaced by their lengths, respectively. The sequence becomes `["ab", "12", "1", "p"]`.
  * Concatenate the elements of the sequence to get the encoded string: `"ab121p"`.



Given two encoded strings `s1` and `s2`, consisting of lowercase English letters and digits `1-9` (inclusive), return `true` _if there exists an original string that could be encoded as**both** _`s1` _and_`s2` _. Otherwise, return_`false`.

**Note** : The test cases are generated such that the number of consecutive digits in `s1` and `s2` does not exceed `3`.

**Example 1:**
    
    
    **Input:** s1 = "internationalization", s2 = "i18n"
    **Output:** true
    **Explanation:** It is possible that "internationalization" was the original string.
    - "internationalization" 
      -> Split:       ["internationalization"]
      -> Do not replace any element
      -> Concatenate:  "internationalization", which is s1.
    - "internationalization"
      -> Split:       ["i", "nternationalizatio", "n"]
      -> Replace:     ["i", "18",                 "n"]
      -> Concatenate:  "i18n", which is s2
    

**Example 2:**
    
    
    **Input:** s1 = "l123e", s2 = "44"
    **Output:** true
    **Explanation:** It is possible that "leetcode" was the original string.
    - "leetcode" 
      -> Split:      ["l", "e", "et", "cod", "e"]
      -> Replace:    ["l", "1", "2",  "3",   "e"]
      -> Concatenate: "l123e", which is s1.
    - "leetcode" 
      -> Split:      ["leet", "code"]
      -> Replace:    ["4",    "4"]
      -> Concatenate: "44", which is s2.
    

**Example 3:**
    
    
    **Input:** s1 = "a5b", s2 = "c5b"
    **Output:** false
    **Explanation:** It is impossible.
    - The original string encoded as s1 must start with the letter 'a'.
    - The original string encoded as s2 must start with the letter 'c'.
    

**Constraints:**

  * `1 <= s1.length, s2.length <= 40`
  * `s1` and `s2` consist of digits `1-9` (inclusive), and lowercase English letters only.
  * The number of consecutive digits in `s1` and `s2` does not exceed `3`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2060_CheckIfAnOriginalStringExistsGivenTwoEncodedStrings_Approach1_test.py`](../../../../../../test/python/dp/lc_2060_check_if_an_original_string_exists_given_two_encoded_strings/Solution2060_CheckIfAnOriginalStringExistsGivenTwoEncodedStrings_Approach1_test.py) · [`Solution2060_CheckIfAnOriginalStringExistsGivenTwoEncodedStrings_Approach2_test.py`](../../../../../../test/python/dp/lc_2060_check_if_an_original_string_exists_given_two_encoded_strings/Solution2060_CheckIfAnOriginalStringExistsGivenTwoEncodedStrings_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2060_CheckIfAnOriginalStringExistsGivenTwoEncodedStrings_Approach1.py`](./Solution2060_CheckIfAnOriginalStringExistsGivenTwoEncodedStrings_Approach1.py)

```python
class Solution2060_CheckIfAnOriginalStringExistsGivenTwoEncodedStrings_Approach1:
    def possiblyEquals(self, s1: str, s2: str) -> bool:
        m, n = len(s1), len(s2)

        @cache
        def dfs(i: int, j: int, which: int, rest: int) -> bool:
            if which == 0:
                if j == n:
                    return i == m and rest == 0
                elif s2[j].isalpha():
                    if rest == 0 and i != m and s1[i].isalpha():
                        return (
                            dfs(i + 1, j + 1, 0, 0) if s1[i] == s2[j] else False
                        )
                    else:
                        return (
                            dfs(i, j + 1, 0, rest - 1)
                            if rest >= 1
                            else dfs(i, j + 1, 1, 1)
                        )
                else:
                    x, k = 0, j
                    while k < n and s2[k].isdigit():
                        x = x * 10 + int(s2[k])
                        if (rest >= x and dfs(i, k + 1, 0, rest - x)) or (
                            rest < x and dfs(i, k + 1, 1, x - rest)
                        ):
                            return True
                        k += 1
                    return False
            else:
                if i == m:
                    return j == n and rest == 0
                elif s1[i].isalpha():
                    if rest == 0 and j != n and s2[j].isalpha():
                        return (
                            dfs(i + 1, j + 1, 0, 0) if s1[i] == s2[j] else False
                        )
                    else:
                        return (
                            dfs(i + 1, j, 1, rest - 1)
                            if rest >= 1
                            else dfs(i + 1, j, 0, 1)
                        )
                else:
                    x, k = 0, i
                    while k < m and s1[k].isdigit():
                        x = x * 10 + int(s1[k])
                        if (rest >= x and dfs(k + 1, j, 1, rest - x)) or (
                            rest < x and dfs(k + 1, j, 0, x - rest)
                        ):
                            return True
                        k += 1
                    return False

        ans = dfs(0, 0, 0, 0)
        dfs.cache_clear()
        return ans
```

### 🐍 Python 2: Optimized DP with Memoization with Explanation  — [`Solution2060_CheckIfAnOriginalStringExistsGivenTwoEncodedStrings_Approach2.py`](./Solution2060_CheckIfAnOriginalStringExistsGivenTwoEncodedStrings_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/check-if-an-original-string-exists-given-two-encoded-strings/solutions/6671681/)_

```python
class Solution2060_CheckIfAnOriginalStringExistsGivenTwoEncodedStrings_Approach2:
    def possiblyEquals(self, s1: str, s2: str) -> bool:
        def try_digits_s1(i, j, diff):
            nonlocal m
            step = 0
            # slide over s1 till you have a digit 
            while i + step < m and s1[i + step].isdigit():
                # get the digit
                digit = int(s1[i: i + step + 1])

                # return True if dfs starting at i + step + 1 for s1 is valid
                if dfs(i + step + 1, j, diff + digit):
                    return True

                # move step pointer
                step += 1

            return False

        def try_digits_s2(i, j, diff):
            nonlocal n
            step = 0

            # slide over s1 till you have a digit 
            while j + step < n and s2[j + step].isdigit():
                # get the digit
                digit = int(s2[j: j + step + 1])

                # return True if dfs starting at j + step + 1 for s2 is valid
                if dfs(i, j + step + 1, diff - digit):
                    return True

                # move step pointer
                step += 1

            return False

        def dfs(i, j, diff):
            nonlocal m, n

            # base1
            if i == m and j == n:
                return True if diff == 0 else False

            # base2; not feasible
            if i > m or j > n:
                return False

            # seen before
            if (i, j, diff) in memo:
                return memo[(i, j, diff)]

            # otherwise; compute memo[(i, j, diff)]

            res = False

            # try with s1
            if i < m and s1[i].isdigit():
                temp = try_digits_s1(i, j, diff)
                res = res or temp

            # try with s2
            elif j < n and s2[j].isdigit():
                temp = try_digits_s2(i, j, diff)
                res = res or temp

            # move s1 pointer one step
            elif diff < 0:
                temp = dfs(i + 1, j, diff + 1)
                res = res or temp

            # move s2 pointer one step
            elif diff > 0:
                temp = dfs(i, j + 1, diff - 1)
                res = res or temp

            # found a match move s1 and s2 pointers 
            elif i < m and j < n and s1[i] == s2[j]:
                temp =  dfs(i + 1, j + 1, diff)
                res = res or temp

            # update
            memo[(i, j, diff)] = res

            return memo[(i, j, diff)]

        m, n = len(s1), len(s2)

        # memo[(i, j, j)] := True/False if we can match s1[i:] and s2[j:] with total diff s.t. diff := count the total mismatch s1 - s2
        memo = dict()

        return dfs(0, 0, 0)
```
