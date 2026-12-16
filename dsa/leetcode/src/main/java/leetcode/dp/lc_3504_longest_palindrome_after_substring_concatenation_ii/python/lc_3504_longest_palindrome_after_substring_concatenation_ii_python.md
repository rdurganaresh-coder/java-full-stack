[← Back to Dynamic Programming](../../README.md)

# 🧩 #3504 — Longest Palindrome After Substring Concatenation II (Python)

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

  * `1 <= s.length, t.length <= 1000`
  * `s` and `t` consist of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3504_LongestPalindromeAfterSubstringConcatenationIi_Approach1_test.py`](../../../../../../test/python/dp/lc_3504_longest_palindrome_after_substring_concatenation_ii/Solution3504_LongestPalindromeAfterSubstringConcatenationIi_Approach1_test.py) · [`Solution3504_LongestPalindromeAfterSubstringConcatenationIi_Approach2_test.py`](../../../../../../test/python/dp/lc_3504_longest_palindrome_after_substring_concatenation_ii/Solution3504_LongestPalindromeAfterSubstringConcatenationIi_Approach2_test.py) · [`Solution3504_LongestPalindromeAfterSubstringConcatenationIi_Approach3_test.py`](../../../../../../test/python/dp/lc_3504_longest_palindrome_after_substring_concatenation_ii/Solution3504_LongestPalindromeAfterSubstringConcatenationIi_Approach3_test.py)

### 🐍 Python 1: ✅Easiest Python Solution||🔥 beats 99% solutions || Beginner Friendly✅ — [`Solution3504_LongestPalindromeAfterSubstringConcatenationIi_Approach1.py`](./Solution3504_LongestPalindromeAfterSubstringConcatenationIi_Approach1.py)

#### 📝 Explanation

**Intuition**

The problem requires us to find the longest palindromic substring after merging s and t at some split point. Instead of checking all possible splits naively `(O(n³.m))`, we optimize by precomputing palindromic lengths and efficiently merging both strings.

**Approach**

1. **Edge Case Handling:**

- If both s and t consist of only one unique character and are the same, the entire concatenated string is a palindrome.

2. **Precomputing Longest Palindromes in s and t:**

- Use max_palindrome(arr, pos, even_odd) to find the longest palindromic substring centered at each position.

- Store results in s_pal and t_pal to enable quick lookups.

3. **Merging and Checking for the Longest Palindrome:**

- Iterate over possible split points and check:

    - Longest palindrome within s

    - Longest palindrome within t

    - Longest palindromic sequence using both s and t by expanding around matching characters.

4. **Greedy Expansion While Merging:**

- Try to form a palindrome by merging s (right side) and t (left side) when characters match.

- If a common substring exists, update the maximum possible palindrome length.
**Complexity**

- Time complexity:
    - Finding the longest palindrome at each index: `O(n + m)`

    - Merging and expanding palindrome: `O(n * m)`

    - Total Complexity: O(n * m) (much better than brute force `O(n³ * m))`
- Space complexity:
    - s_pal and t_pal store precomputed palindrome lengths: `O(n + m)`

    - Other auxiliary variables: `O(1)`

    - Total Complexity: `O(n + m)`

_Explanation source: [original post](https://leetcode.com/problems/longest-palindrome-after-substring-concatenation-ii/solutions/6594702/)_

```python
class Solution3504_LongestPalindromeAfterSubstringConcatenationIi_Approach1:
    def longestPalindrome(self, s: str, t: str) -> int:
        s_set = set(s)
        t_set = set(t)
        if len(s_set) == 1 and len(t_set) == 1:
            if list(s_set)[0] == list(t_set)[0]:
                return len(s) + len(t)

        def max_palindrome(arr, pos, even_odd):
            if even_odd == 0: # Even case
                l, r = pos, pos+1
            else:
                l, r = pos, pos

            min_l = max_r = pos
            while l >= 0 and r < len(arr):
                if arr[l] == arr[r]:
                    min_l = l
                    max_r = r
                else:
                    break
                l -= 1
                r += 1
            return min_l, max_r

        n, m = len(s), len(t)
        # Find longest palindrome starting from each pos
        s_pal = [1] * n
        for i in range(n):
            even_l, even_r = max_palindrome(s, i, 0)
            even_len = even_r - even_l + 1
            s_pal[even_l] = max(s_pal[even_l], even_len)

            odd_l, odd_r = max_palindrome(s, i, 1)
            odd_len = odd_r - odd_l + 1
            s_pal[odd_l] = max(s_pal[odd_l], odd_len)

        t_pal = [1] * m
        for j in range(m):
            even_l, even_r = max_palindrome(t, j, 0)
            even_len = even_r - even_l + 1
            t_pal[even_r] = max(t_pal[even_r], even_len)

            odd_l, odd_r = max_palindrome(t, j, 1)
            odd_len = odd_r - odd_l + 1
            t_pal[odd_r] = max(t_pal[odd_r], odd_len)

        ans = 1
        for s_pos in range(n):
            for t_pos in range(m-1, -1, -1):
                # Update ans with palindrome from s or t only
                ans = max(ans, s_pal[s_pos], t_pal[t_pos])

                s_l, t_r = s_pos, t_pos
                while s_l < n and t_r >= 0:
                    if s[s_l] == t[t_r]:
                        s_l += 1
                        t_r -= 1
                        common_len = s_l - s_pos
                        ans = max(ans, 2 * common_len)
                        if s_l < n:
                            ans = max(ans, 2 * common_len + s_pal[s_l])
                        if t_r >= 0:
                            ans = max(ans, 2 * common_len + t_pal[t_r])
                    else:
                        break
        return ans
```

### 🐍 Python 2: [Python] DP — [`Solution3504_LongestPalindromeAfterSubstringConcatenationIi_Approach2.py`](./Solution3504_LongestPalindromeAfterSubstringConcatenationIi_Approach2.py)

#### 📝 Explanation

Consider `ST = S + T`.  We want the largest palindrome, possibly with a deleted middle.  Consider a DP `dp(i, j)` on `ST[i..j]`.  You either continue to `dp(i+1, j-1)`, or you terminate the substring at `S`, or you terminate the substring at `T`.

If you terminate the substring at `S`, then you want the largest palindrome ending at `j-1` that is in `T`.  Similarly, if you terminate the substring at `T`, you might want the largest palindrome starting at `i+1` that is in `S`.

_Explanation source: [original post](https://leetcode.com/problems/longest-palindrome-after-substring-concatenation-ii/solutions/6594887/)_

```python
class Solution3504_LongestPalindromeAfterSubstringConcatenationIi_Approach2:
    def longestPalindrome(self, S, T):
        ST = S + T

        @cache
        def pali_length(A, i, j):
            # length of A[i..j] if its a palindrome, else 0
            if i >= j:
                return +(i == j)
            if A[i] != A[j]:
                return -inf
            return 2 + pali_length(A, i + 1, j - 1)

        @cache
        def S_suffix(i, j):
            # max length palindrome starting with S[i] in S
            if i >= j:
                return +(i == j)
            return max(pali_length(S, i, j), S_suffix(i, j - 1))

        @cache
        def T_prefix(i, j):
            # max length palindrome ending with T[j] in T
            if i >= j:
                return +(i == j)
            return max(pali_length(T, i, j), T_prefix(i + 1, j))

        @cache
        def dp(i, j):
            # answer when considering ST[i..j] possibly with deleted middle
            if i >= j:
                return +(i == j)
            ans = max(S_suffix(i, len(S) - 1), T_prefix(0, j - len(S)))
            if i < len(S) and j >= len(S) and ST[i] == ST[j]:
                ans = max(ans, 2 + dp(i + 1, j - 1))
            return ans

        ans = max(S_suffix(i, len(S) - 1) for i in range(len(S)))
        ans = max(ans, *(T_prefix(0, j) for j in range(len(T))))
        for i in range(len(S)):
            for j in range(len(S), len(S) + len(T)):
                ans = max(ans, dp(i, j))

        pali_length.cache_clear()
        S_suffix.cache_clear()
        T_prefix.cache_clear()
        dp.cache_clear()

        return ans
```

### 🐍 Python 3: Tries - O (s+t) ^ 2 — [`Solution3504_LongestPalindromeAfterSubstringConcatenationIi_Approach3.py`](./Solution3504_LongestPalindromeAfterSubstringConcatenationIi_Approach3.py)

#### 📝 Explanation

**Intuition**

Regular palindrome search, as far as I know, is usually just picking different starting points to be the middle of your palindrome, and then extending outwards. We can do this here too.

**Approach**

<!-- Describe your approach to solving the problem. -->
Try all midpoints in s and t, and then try to extend out as far as you can. Once you're done extending as far as possible, see if you can extend a little further using the other string.
For example,
say s = "abccbd", t = "za", the answer here is "abccb" + "a" = "abccba". To get here, we:
-  tried a midpoint of "c","c" in s
- extended to "bc","cb" in s and kept going
- checked "abc","cbd" in s, realized it didn't work
- now, try to see if we can keep going "right" using t instead of s
- check for "a" in t by keeping track of the sequences in t with a trie - it exists, so continue
- we've reached the beginning of s, so we can no longer continue, this is the end for a midpoint of "c","c" in s

Now code this out for all the directions/cases :)

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
O (s+t) ^ 2

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
O (s^2 + t^2)

_Explanation source: [original post](https://leetcode.com/problems/longest-palindrome-after-substring-concatenation-ii/solutions/6594577/)_

```python
#unnecessary tbh
class TrieNode:
    def __init__(self):
        self.map = {}

#n^2 prob okay? (n = s + t)
#basically - try midpoints, extending as far as possible on my "base string", and then extend extra if possible with the extra string
#like if s = abccbd, t = abc, i can have "bccb" from s, and then use the extra "a" on string t to match the extra "a" on string s
#granting "abccb" + "a". Use a trie to figure out how much we can extend (t to the right, s to the left)
#O((t + s)*(t + s)) - t + s midpoints, can extend up to t + s length palindromes
class Solution3504_LongestPalindromeAfterSubstringConcatenationIi_Approach3:
    def longestPalindrome(self, s: str, t: str) -> int:
        tTrie = TrieNode()
        #n^2 trie?
        for index in range(len(t)):
            curr = tTrie
            for i in range(index, len(t)):
                char = t[i]
                if char not in curr.map:
                    curr.map[char] = TrieNode()
                curr = curr.map[char]

        sTrie = TrieNode()
        for index in range(len(s) - 1, -1, -1):
            curr = sTrie
            for i in range(index, -1, -1):
                char = s[i]
                if char not in curr.map:
                    curr.map[char] = TrieNode()
                curr = curr.map[char]
        #edge case if the mid points are split between the two strings
        def extendSplit(l, node):
            r = l + 1
            while l >= 0 and s[l] in node.map:
                node = node.map[s[l]]
                l -= 1
                r += 1
            return r - l - 1

        def extend(string, node, extraDir, l, r):

            # print(string, l, r)
            # print(node.map)
            while l >= 0 and r < len(string) and string[l] == string[r]:
                l -= 1
                r += 1
            while (extraDir == 1 and r < len(string) and string[r] in node.map) or \
            (extraDir == -1 and l >= 0 and string[l] in node.map):
                char = ' '
                if extraDir == 1:
                    char = string[r]
                else:
                    char = string[l]
                r += 1
                l -= 1
                node = node.map[char]
            #     print(string, char, l, r)            
            #     print(node.map)
            # print(string, l, r)
            return r - l - 1

        ans = 0
        #try every midpoint
        for mid in range(len(s)):
            ans = max(ans, extend(s, tTrie, -1, mid, mid))
            if mid + 1 < len(s) and s[mid] == s[mid + 1]:
                ans = max(ans, extend(s, tTrie, -1, mid, mid + 1))

            elif s[mid] in tTrie.map:
                ans = max(ans, extendSplit(mid, tTrie))

        for mid in range(len(t)):
            ans = max(ans, extend(t, sTrie, 1, mid, mid))
            if mid + 1 < len(t) and t[mid] == t[mid + 1]:
                ans = max(ans, extend(t, sTrie, 1, mid, mid + 1))

        return ans
```
