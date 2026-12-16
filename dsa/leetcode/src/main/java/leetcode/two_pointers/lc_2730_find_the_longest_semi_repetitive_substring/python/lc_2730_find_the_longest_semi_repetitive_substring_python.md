[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #2730 — Find the Longest Semi-Repetitive Substring (Python)

## 📖 Problem Statement

You are given a digit string `s` that consists of digits from 0 to 9.

A string is called **semi-repetitive** if there is **at most** one adjacent pair of the same digit. For example, `"0010"`, `"002020"`, `"0123"`, `"2002"`, and `"54944"` are semi-repetitive while the following are not: `"00101022"` (adjacent same digit pairs are 00 and 22), and `"1101234883"` (adjacent same digit pairs are 11 and 88).

Return the length of the **longest semi-repetitive substring** of `s`.

**Example 1:**

**Input:** s = "52233"

**Output:** 4

**Explanation:**

The longest semi-repetitive substring is "5223". Picking the whole string "52233" has two adjacent same digit pairs 22 and 33, but at most one is allowed.

**Example 2:**

**Input:** s = "5494"

**Output:** 4

**Explanation:**

`s` is a semi-repetitive string.

**Example 3:**

**Input:** s = "1111111"

**Output:** 2

**Explanation:**

The longest semi-repetitive substring is "11". Picking the substring "111" has two adjacent same digit pairs, but at most one is allowed.

**Constraints:**

  * `1 <= s.length <= 50`
  * `'0' <= s[i] <= '9'`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2730_FindTheLongestSemiRepetitiveSubstring_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_2730_find_the_longest_semi_repetitive_substring/Solution2730_FindTheLongestSemiRepetitiveSubstring_Approach1_test.py) · [`Solution2730_FindTheLongestSemiRepetitiveSubstring_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_2730_find_the_longest_semi_repetitive_substring/Solution2730_FindTheLongestSemiRepetitiveSubstring_Approach2_test.py)

### 🐍 Python 1: Simple Sliding window approach. C++ | Python — [`Solution2730_FindTheLongestSemiRepetitiveSubstring_Approach1.py`](./Solution2730_FindTheLongestSemiRepetitiveSubstring_Approach1.py)

#### 📝 Explanation

**Intuition**

The problem asks for the longest substring with at most one pair of adjacent equal characters. My first thought was to use a sliding window approach - expand the window as long as we have at most one adjacent pair, and shrink it when we exceed that limit.
<!--
> **Rant Alert**: LeetCode's ranking system apparently thinks O(n log n) binary search solutions are "better" than my O(n) sliding window approach. I'm honestly not sure what the LeetCode compiler is smoking these days 🤷‍♂️. -->

**Approach**

I use the classic two-pointer sliding window technique:

1. **Initialize**: Start with left pointer at 0, right pointer at 1, and a counter to track adjacent equal pairs
2. **Expand**: Move the right pointer and count any new adjacent equal pairs we encounter
3. **Contract**: If we have more than 1 adjacent equal pair, shrink the window from the left until we're back to at most 1 pair
4. **Track Maximum**: Keep updating our answer with the current window size
5. **Repeat**: Continue until we've processed the entire string

The key insight is that each character gets visited at most twice - once when expanding the window and once when contracting it. This gives us the efficient O(n) time complexity.

**Complexity**

- Time complexity: $$O(n)$$
  - Each character is processed at most twice (once by right pointer, once by left pointer)
  - The inner while loop doesn't make it O(n²) because the left pointer only moves forward across the entire algorithm

- Space complexity: $$O(1)$$
  - Only using a few integer variables regardless of input size

_Explanation source: [original post](https://leetcode.com/problems/find-the-longest-semi-repetitive-substring/solutions/6859283/)_

```python
class Solution2730_FindTheLongestSemiRepetitiveSubstring_Approach1:
    def longestSemiRepetitiveSubstring(self, s: str) -> int:
        if len(s) == 1:
            return 1

        l, r, ans, cnt = 0, 1, 0, 0

        while r < len(s):
            cnt += (s[r] == s[r-1])

            while l <= r and cnt > 1:
                cnt -= (s[l] == s[l+1])
                l += 1

            ans = max(ans, r - l + 1)
            r += 1

        return ans
```

### 🐍 Python 2: Sliding Window Template - Python — [`Solution2730_FindTheLongestSemiRepetitiveSubstring_Approach2.py`](./Solution2730_FindTheLongestSemiRepetitiveSubstring_Approach2.py)

#### 📝 Explanation

**Intuition**

Sliding Window Template with boolean flag

_Explanation source: [original post](https://leetcode.com/problems/find-the-longest-semi-repetitive-substring/solutions/8560667/)_

```python
class Solution2730_FindTheLongestSemiRepetitiveSubstring_Approach2:
    def longestSemiRepetitiveSubstring(self, s: str) -> int:
        adjacentsSeen = False
        left = 0
        best = 0
        for right in range(len(s)):
            while adjacentsSeen and right > 0 and s[right] == s[right - 1]:
                left += 1
                if s[left] == s[left - 1]:
                    break

            if not adjacentsSeen: 
                adjacentsSeen = right > 0 and s[right] == s[right - 1]

            best = max(best, right - left + 1)

        return best
```
