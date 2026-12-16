[← Back to Dynamic Programming](../../README.md)

# 🧩 #3503 — Longest Palindrome After Substring Concatenation I (Python)

## 📖 Problem Statement

You are given two strings, `s` and `t`.

You can create a new string by selecting a substring from `s` (possibly empty) and a substring from `t` (possibly empty), then concatenating them **in order**.

Return the length of the **longest** palindrome that can be formed this way.

**Example 1:**

**Input:** s = "a", t = "a"

**Output:** 2

**Explanation:**

Concatenating `"a"` from `s` and `"a"` from `t` results in `"aa"`, which is a palindrome of length 2.

**Example 2:**

**Input:** s = "abc", t = "def"

**Output:** 1

**Explanation:**

Since all characters are different, the longest palindrome is any single character, so the answer is 1.

**Example 3:**

**Input:** s = "b", t = "aaaa"

**Output:** 4

**Explanation:**

Selecting "`aaaa`" from `t` is the longest palindrome, so the answer is 4.

**Example 4:**

**Input:** s = "abcde", t = "ecdba"

**Output:** 5

**Explanation:**

Concatenating `"abc"` from `s` and `"ba"` from `t` results in `"abcba"`, which is a palindrome of length 5.

**Constraints:**

  * `1 <= s.length, t.length <= 30`
  * `s` and `t` consist of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3503_LongestPalindromeAfterSubstringConcatenationI_Approach1_test.py`](../../../../../../test/python/dp/lc_3503_longest_palindrome_after_substring_concatenation_i/Solution3503_LongestPalindromeAfterSubstringConcatenationI_Approach1_test.py) · [`Solution3503_LongestPalindromeAfterSubstringConcatenationI_Approach2_test.py`](../../../../../../test/python/dp/lc_3503_longest_palindrome_after_substring_concatenation_i/Solution3503_LongestPalindromeAfterSubstringConcatenationI_Approach2_test.py) · [`Solution3503_LongestPalindromeAfterSubstringConcatenationI_Approach3_test.py`](../../../../../../test/python/dp/lc_3503_longest_palindrome_after_substring_concatenation_i/Solution3503_LongestPalindromeAfterSubstringConcatenationI_Approach3_test.py)

### 🐍 Python 1: ✅Easiest Python Solution||🔥 beats 95% solutions || Beginner Friendly✅ — [`Solution3503_LongestPalindromeAfterSubstringConcatenationI_Approach1.py`](./Solution3503_LongestPalindromeAfterSubstringConcatenationI_Approach1.py)

#### 📝 Explanation

**Intuition**

The problem requires us to find the longest palindromic substring after merging parts of two strings, `s` and `t`. The core idea is:

1. We can cut `s` at any index and append `t` from any index onwards to create a new combined string.

2. The longest palindromic substring in the resulting string is our answer.

3. We use the expand around center technique to check for palindromes efficiently.

**Approach**

1. Generate all possible combined strings

Iterate over all possible split points `i` in `s`.

Iterate over all possible starting points `j` in `t`.

Construct `combined = s[:i] + t[j:]`.

2. Find the longest palindrome in each `combined` string

- Use the expand around center method for every possible center in `combined`.

- Maintain a `max_length` to track the longest palindrome found.

3. **Return the maximum length found** across all possible combinations.

**Complexity**

- Time complexity:
    - `O(n*3)`

- Space complexity:
    - `O(n)`

_Explanation source: [original post](https://leetcode.com/problems/longest-palindrome-after-substring-concatenation-i/solutions/6594619/)_

```python
class Solution3503_LongestPalindromeAfterSubstringConcatenationI_Approach1:
    def longestPalindrome(self, s: str, t: str) -> int:
        def expand_around_center(s: str, left: int, right: int) -> int:
            while left >= 0 and right < len(s) and s[left] == s[right]:
                left -= 1
                right += 1
            return right - left - 1  

        max_length = 0
        n, m = len(s), len(t)


        for i in range(n + 1):  
            for j in range(m + 1): 
                combined = s[:i] + t[j:] 

                for center in range(len(combined)):
                    len1 = expand_around_center(combined, center, center)  
                    len2 = expand_around_center(combined, center, center + 1)
                    max_length = max(max_length, len1, len2)

        return max_length
```

### 🐍 Python 2: Python3 ||  iterate over all substrings      || T/S: 94% / 83% — [`Solution3503_LongestPalindromeAfterSubstringConcatenationI_Approach2.py`](./Solution3503_LongestPalindromeAfterSubstringConcatenationI_Approach2.py)

#### 📝 Explanation

https://leetcode.com/problems/longest-palindrome-after-substring-concatenation-i/submissions/1591449153/

I could be wrong, but I think that time complexity is *O*(*M* ^3 * *N* + *N* ^3 * *M*) and space complexity is  *O*(*M* + *N*), in which *M,N* ~ `m,n`.

_Explanation source: [original post](https://leetcode.com/problems/longest-palindrome-after-substring-concatenation-i/solutions/6597844/)_

```python
class Solution3503_LongestPalindromeAfterSubstringConcatenationI_Approach2:
    def longestPalindrome(self, s: str, t: str) -> int:

        def palinSize(word):
            w, res = len(word), 1

            for wordLen in range(w+w-1):
                idxLeft = wordLen // 2
                idxRght = idxLeft + wordLen%2

                if word[idxLeft] == word[idxRght]:

                    while 0 < idxLeft and idxRght < w-1:
                        if word[idxLeft - 1] != word[idxRght + 1]: break
                        idxLeft+= -1
                        idxRght+=  1
                    res = max(res, idxRght - idxLeft + 1)

            return res        


        m, n, ans = len(s), len(t), 1

        for sRght in range(m + 1):
            for tLeft in range(n + 1):

                if sRght + n - tLeft <= ans: continue
                word = s[:sRght] + t[tLeft:]
                ans = max(ans, palinSize(word))

        if m > ans: ans = max(ans, palinSize(s))
        if n > ans: ans = max(ans, palinSize(t))

        return ans
```

### 🐍 Python 3: Very easy approach with basic idea  — [`Solution3503_LongestPalindromeAfterSubstringConcatenationI_Approach3.py`](./Solution3503_LongestPalindromeAfterSubstringConcatenationI_Approach3.py)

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

_Explanation source: [original post](https://leetcode.com/problems/longest-palindrome-after-substring-concatenation-i/solutions/6596397/)_

```python
class Solution3503_LongestPalindromeAfterSubstringConcatenationI_Approach3:
    def longestPalindrome(self, s: str, t: str) -> int:
        max_len=0
        for i in range(len(s)):
            for j in range(i,len(s)+1):
                st1=s[i:j]
                for k in range(len(t)):
                    for l in range(k,len(t)+1):
                        st2=t[k:l]
                        combined=st1+st2
                        if(combined==combined[::-1]):
                            max_len=max(max_len,len(combined))
        return max_len
```
