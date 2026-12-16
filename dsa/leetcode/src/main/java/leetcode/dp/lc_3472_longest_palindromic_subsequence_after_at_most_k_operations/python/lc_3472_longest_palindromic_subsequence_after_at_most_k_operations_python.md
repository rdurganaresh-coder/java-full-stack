[← Back to Dynamic Programming](../../README.md)

# 🧩 #3472 — Longest Palindromic Subsequence After at Most K Operations (Python)

## 📖 Problem Statement

You are given a string `s` and an integer `k`.

In one operation, you can replace the character at any position with the next or previous letter in the alphabet (wrapping around so that `'a'` is after `'z'`). For example, replacing `'a'` with the next letter results in `'b'`, and replacing `'a'` with the previous letter results in `'z'`. Similarly, replacing `'z'` with the next letter results in `'a'`, and replacing `'z'` with the previous letter results in `'y'`.

Return the length of the **longest palindromic subsequence** of `s` that can be obtained after performing **at most** `k` operations.

**Example 1:**

**Input:** s = "abced", k = 2

**Output:** 3

**Explanation:**

  * Replace `s[1]` with the next letter, and `s` becomes `"acced"`.
  * Replace `s[4]` with the previous letter, and `s` becomes `"accec"`.



The subsequence `"ccc"` forms a palindrome of length 3, which is the maximum.

**Example 2:**

**Input:** s = "aaazzz", k = 4

**Output:** 6

**Explanation:**

  * Replace `s[0]` with the previous letter, and `s` becomes `"zaazzz"`.
  * Replace `s[4]` with the next letter, and `s` becomes `"zaazaz"`.
  * Replace `s[3]` with the next letter, and `s` becomes `"zaaaaz"`.



The entire string forms a palindrome of length 6.

**Constraints:**

  * `1 <= s.length <= 200`
  * `1 <= k <= 200`
  * `s` consists of only lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3472_LongestPalindromicSubsequenceAfterAtMostKOperations_Approach1_test.py`](../../../../../../test/python/dp/lc_3472_longest_palindromic_subsequence_after_at_most_k_operations/Solution3472_LongestPalindromicSubsequenceAfterAtMostKOperations_Approach1_test.py) · [`Solution3472_LongestPalindromicSubsequenceAfterAtMostKOperations_Approach2_test.py`](../../../../../../test/python/dp/lc_3472_longest_palindromic_subsequence_after_at_most_k_operations/Solution3472_LongestPalindromicSubsequenceAfterAtMostKOperations_Approach2_test.py) · [`Solution3472_LongestPalindromicSubsequenceAfterAtMostKOperations_Approach3_test.py`](../../../../../../test/python/dp/lc_3472_longest_palindromic_subsequence_after_at_most_k_operations/Solution3472_LongestPalindromicSubsequenceAfterAtMostKOperations_Approach3_test.py)

### 🐍 Python 1: [Python] More intuitive bottom-up implementation than other solution + top-down solution — [`Solution3472_LongestPalindromicSubsequenceAfterAtMostKOperations_Approach1.py`](./Solution3472_LongestPalindromicSubsequenceAfterAtMostKOperations_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Recognise that this is a DP problem with an additional state or dimension `k` you need to care about. The solution is very similar to [LCS](https://leetcode.com/problems/longest-common-subsequence/description/) and [LPS](https://leetcode.com/problems/longest-palindromic-subsequence/description/). Understand the solutions to the problems that I have linked and you can easily understand this solution. Neetcode has a couple of videos on this. To solve, you just need to add one more additional logical structure to deal with `k`.

**Approach**

<!-- Describe your approach to solving the problem. -->
if `s[i] == s[j]`:
- we can move `i` and `j`
- `dp[i][j][kk] = dp[i+1][j-1][kk]`

else: # they are different
- we move either `i` or `j` because with a subsequence, we can skip characters
- `dp[i][j][kk] = max(dp[i+1][j][k], dp[i][j-1][kk])`
- But we are not done yet because we still need to deal with `k`.
    - Find the forward and backward alphabetical distance `d` (because we can go a-z or z-a) between `s[i]` and `s[j]` and find the shortest one.
    - If `d <= kk`, it means the number of operations we need is less than or equal to the maximum number of operations we can take.
    - If we perform these operations (though we are not actually converting it), we are making `s[i] == s[j]`, therefore we can then simply move `i` and `j`, just like our first case above.

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n * n * k)$ because we are iterating through each starting index `i` and then iterating through each ending index `j`, and lastly, iterate through each possible `k`

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(n*n*k)$ to store the dp array

**Note**

I claimed my solution is more intuitive because it conforms to the solution that is seen in [LCS](https://leetcode.com/problems/longest-common-subsequence/description/) and [LPS](https://leetcode.com/problems/longest-palindromic-subsequence/description/). It simply adds an additional logical structure to deal with `k`. Other solutions I have seen use the substring size is to manipulate `i` and `j`, which I did not find very intuitive grasp. It is easier for someone to learn the solution if they can extrapolate it from another problem they have seen.

**Intuitive Bottom-up Code**

**top-down code**

_Explanation source: [original post](https://leetcode.com/problems/longest-palindromic-subsequence-after-at-most-k-operations/solutions/6486278/)_

```python
class Solution3472_LongestPalindromicSubsequenceAfterAtMostKOperations_Approach1:
    def longestPalindromicSubsequence(self, s: str, k: int) -> int:
        def cost(c1, c2):
            dist = abs(ord(c1) - ord(c2))
            return min(dist, 26-dist)

        # k + 1 because we store 0 to k
        n = len(s)
        dp = [[[0 for _ in range(k+1)] for _ in range(n)] for _ in range(n)]

        for i in range(n):
            for kk in range(k+1):
                # single character is palindrome
                dp[i][i][kk] = 1

        for i in range(n-1, -1, -1):
            for j in range(i+1, n):
                for kk in range(k+1):
                    if s[i] == s[j]:
                        dp[i][j][kk] = dp[i+1][j-1][kk] + 2
                    else:
                        dp[i][j][kk] = max(dp[i+1][j][kk], dp[i][j-1][kk])
                        d = cost(s[i], s[j])
                        if d <= kk:
                            dp[i][j][kk] = max(dp[i][j][kk], dp[i+1][j-1][kk-d] + 2)

        return dp[0][n-1][k]
```

### 🐍 Python 2: Python DP — [`Solution3472_LongestPalindromicSubsequenceAfterAtMostKOperations_Approach2.py`](./Solution3472_LongestPalindromicSubsequenceAfterAtMostKOperations_Approach2.py)

#### 📝 Explanation

**Intuition**

DP -

DP at (i,j,k) gives us the optimal solution for substring s[i:j+1] with k to spend.

If k = 0, it's just a palindrome DP:
- If characters at i and j are equal, 2 + dp(i+1,j-1,0)
- check dp (i+1,j), (i,j+1), (i+i,j-1)

If k > 0, the logic is similar, but we consider making the characters at i and j equal (if the cost of doing so is <=> k).

_Explanation source: [original post](https://leetcode.com/problems/longest-palindromic-subsequence-after-at-most-k-operations/solutions/6484092/)_

```python
class Solution3472_LongestPalindromicSubsequenceAfterAtMostKOperations_Approach2:
    def longestPalindromicSubsequence(self, s: str, k: int) -> int:

        def cost(c1, c2):
            ord1, ord2 = ord(c1), ord(c2)
            d = abs(ord1 - ord2)
            w = 26 - d  
            return min(d,w)

        @cache
        def dp(i,j,k):
            if j < i:
                return 0
            if j == i:
                return 1
            if k == 0:
                res = float('-inf')
                if s[i] == s[j]:
                    res = max(res, 2 + dp(i+1, j-1, 0))
                res = max(res, dp(i+1,j,0))
                res = max(res, dp(i,j-1,0))
                res = max(res, dp(i+1,j-1,0))
                return res
            else:
                res = float('-inf')
                if s[i] == s[j]:
                    res = max(res, 2+dp(i+1,j-1,k))
                c = cost(s[i],s[j])
                if c <= k:
                    res = max(res, 2+dp(i+1,j-1,k-c))
                res = max(res, dp(i+1,j,k))
                res = max(res, dp(i,j-1,k))
                res = max(res, dp(i+1,j-1,k))
                return res
        return dp(0, len(s)-1,k)
```

### 🐍 Python 3: Python | DP | Top Down with Memoization | Straightforward commented, Easy to understand — [`Solution3472_LongestPalindromicSubsequenceAfterAtMostKOperations_Approach3.py`](./Solution3472_LongestPalindromicSubsequenceAfterAtMostKOperations_Approach3.py)

#### 📝 Explanation

**Approach**

Same with Longest Palindromic Subsequence approach but with 1 more dimension

**Complexity**

- Time complexity: O(n^2 * k)

- Space complexity: O(n^2 * k)

_Explanation source: [original post](https://leetcode.com/problems/longest-palindromic-subsequence-after-at-most-k-operations/solutions/6484028/)_

```python
class Solution3472_LongestPalindromicSubsequenceAfterAtMostKOperations_Approach3:
    def longestPalindromicSubsequence(self, s: str, k: int) -> int:
        # states: i, j, k represent for longest palindromic subsequence of nums[i..j] and at most k operations
        # transition states: consider 3 cases: if s[i] == s[j] => come to string insde
        #                                      if s[i] != s[j] => 2 cases: Exclude either s[i] or s[j]
        #                                      If we have remaining modifications, consider modifying one character
        dp = [[[ -1 for _ in range(k + 1)] for _ in range(len(s))] for _ in range(len(s))]

        # Recursive function to solve for the longest palindromic subsequence in the substring s[i..j] with k modifications
        def solve(i, j, k):
            # Base case: Single character is always a palindrome of length 1
            # If i == j, then the substring is a single character, and it’s trivially a palindrome of length 1.
            if i == j:
                return 1

            # Base case: If indices cross (i > j), no valid palindrome subsequence exists in this range.
            if i > j:
                return 0

            # If we've already computed the result for this substring (i..j) with k modifications, return it.
            # This is where memoization comes in to avoid redundant calculations.
            if dp[i][j][k] != -1:
                return dp[i][j][k]

            # Case 1: If the characters at both ends (s[i] and s[j]) are the same
            # This means we can safely include these characters in the palindromic subsequence.
            if s[i] == s[j]:
                # The result for s[i..j] with k modifications is the result for s[i+1..j-1] (inner substring) with the same k,
                # plus 2 since we can include both s[i] and s[j] in the subsequence.
                dp[i][j][k] = solve(i + 1, j - 1, k) + 2
            else:
                # Case 2: If the characters at both ends (s[i] and s[j]) are different
                # We have two options: either exclude s[i] or exclude s[j].
                # We take the maximum result of excluding either side.
                dp[i][j][k] = max(solve(i + 1, j, k), solve(i, j - 1, k))

                # Case 3: If we have remaining modifications (k > 0), we can modify one of the characters
                # to make s[i] and s[j] the same, and potentially extend the palindrome.
                if k > 0:
                    # Calculate the direct distance between s[i] and s[j] in terms of their character values.
                    diff = abs(ord(s[i]) - ord(s[j]))  # The direct distance between s[i] and s[j] in the alphabet.

                    # The wrap-around distance takes into account the circular nature of the alphabet (e.g., from 'z' to 'a').
                    totalDiff = min(diff, 26 - diff)  # Wrap-around distance to make the characters equal.

                    # If the required modifications (totalDiff) are less than or equal to the remaining modifications (k),
                    # we can modify one character to match the other and extend the palindrome by 2 characters.
                    if totalDiff <= k:
                        dp[i][j][k] = max(dp[i][j][k], solve(i + 1, j - 1, k - totalDiff) + 2)

            # Return the computed result for the substring s[i..j] with k modifications
            return dp[i][j][k]

        # Start solving for the entire string s[0..n-1] with at most k modifications.
        return solve(0, len(s) - 1, k)
```
