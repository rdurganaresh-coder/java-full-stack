[← Back to Binary Search](../../README.md)

# 🧩 #2565 — Subsequence With the Minimum Score (Python)

## 📖 Problem Statement

You are given two strings `s` and `t`.

You are allowed to remove any number of characters from the string `t`.

The score of the string is `0` if no characters are removed from the string `t`, otherwise:

  * Let `left` be the minimum index among all removed characters.
  * Let `right` be the maximum index among all removed characters.



Then the score of the string is `right - left + 1`.

Return _the minimum possible score to make_`t` _a subsequence of_`s` _._

A **subsequence** of a string is a new string that is formed from the original string by deleting some (can be none) of the characters without disturbing the relative positions of the remaining characters. (i.e., `"ace"` is a subsequence of `"_a_ b _c_ d _e_ "` while `"aec"` is not).

**Example 1:**
    
    
    **Input:** s = "abacaba", t = "bzaa"
    **Output:** 1
    **Explanation:** In this example, we remove the character "z" at index 1 (0-indexed).
    The string t becomes "baa" which is a subsequence of the string "abacaba" and the score is 1 - 1 + 1 = 1.
    It can be proven that 1 is the minimum score that we can achieve.
    

**Example 2:**
    
    
    **Input:** s = "cde", t = "xyz"
    **Output:** 3
    **Explanation:** In this example, we remove characters "x", "y" and "z" at indices 0, 1, and 2 (0-indexed).
    The string t becomes "" which is a subsequence of the string "cde" and the score is 2 - 0 + 1 = 3.
    It can be proven that 3 is the minimum score that we can achieve.
    

**Constraints:**

  * `1 <= s.length, t.length <= 10^5`
  * `s` and `t` consist of only lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2565_SubsequenceWithTheMinimumScore_test.py`](../../../../../../test/python/binary_search/lc_2565_subsequence_with_the_minimum_score/Solution2565_SubsequenceWithTheMinimumScore_test.py)

### 🐍 Python 1: Turning Hard Into Easy - The Art of Silent Optimization. — [`Solution2565_SubsequenceWithTheMinimumScore.py`](./Solution2565_SubsequenceWithTheMinimumScore.py)

#### 📝 Explanation

**Intuition**

Suppose we remove the segment `t[left...right]`, leaving the rest of `'t'` as a subsequence of `'s'`. Does that imply the substrings `t[0...left)` and `t(right...n-1]` individually form subsequences of s?

> m = s.size()
> n = t.size()

That means, if we can locate the **left substring** and then the **right substring** relative to it, both of which being subsequence of string `'s'`, we can directly determine the minimum length of the segment to be removed from string `'t'`.

> Why am I saying `right substring` should be *relative* to `left substring`?

Let’s take an example:
s = `"abecdebe"`, and t = `"eaebceae"`.

The left substring `"e"` and the right substring `"ae"` from `'t'` are both subsequences of `'s'`. However, they overlap, the left substring appears in the range [2..2], while the right one appears in [0..7] in `'s'`, and these ranges intersect.

That’s why we need to consider the right substring relative to the position of the left substring.

---

**Approach (Binary Search)**

* Initialize variables `sIdx` & `tIdx` to 0, and `ans` to n. The variable `ans` stores the final result.
* Enter into a while loop until `sIdx < m` and `tIdx < n`.
	* If `s[sIdx] == t[tIdx]`, it means `t[0...tIdx]` is subsequence of `'s'`.
	  * In that case, the left index of the segment to remove is `tIdx + 1`.
	  * Next, find the *relative* right index of segment to remove for substrings `s[sIdx + 1...m)` and `t[tIdx + 1...n)`. To do that we can perform a binary search over string `'t'`, considering the new boundaries of both strings.
	  * Update your answer with the minimum length found so far.
	  * Increment `'tIdx'`
	* Increment `'sIdx'`
* Return ans.

> How to perform the binary search :)

* Initialize variables `start` with `tIdx + 1`, `end` with `n - 1`.
* Enter into a while loop until `start <= end`
	* Find the mid index.
	* Check whether the substring `t[mid...n)` exists as a subsequence within `s[sIdx + 1...m)`.
	* If it's, do `end = mid - 1`, to look for a better result.
	* else, do `start = mid + 1`.

**Opt!mi$ati0n**

If you’ve made it this far, great job! With a small tweak, we can make the whole approach more efficient.
The main bottleneck lies in our binary search, we’re checking the substring of string `'t'` as a subsequence of string `'s'` every single time. To make it efficient, we will perform some precomputation.

Iterate backward through the original string `'t'` to find the maximum index (say, `'maxIdx'`) in `'s'` such that `t[idx...n)` is a subsequence of `s[maxIdx...m)`.
Now, instead of checking each time whether `t[mid...n)` exists as a subsequence within `s[sIdx + 1...m)`, we can simply check if `precompute[mid] > sIdx`. Easy peasy!

That’s all, my friend. Happy coding! 🚀

---

**Complexity**

- Time complexity:
$O(m * log(n))$

- Space complexity:
$O(n)$

---

_Explanation source: [original post](https://leetcode.com/problems/subsequence-with-the-minimum-score/solutions/7317689/)_

```python
class Solution2565_SubsequenceWithTheMinimumScore:
    def __init__(self):
        self.preCompute: List[int] = []

    def findRight(self, s: str, t: str, sStart: int, sEnd: int, tStart: int, tEnd: int) -> int:
        start, end = tStart, tEnd
        ansIdx = tEnd + 1

        while start <= end:
            mid = start + (end - start) // 2
            if self.preCompute[mid] >= sStart:
                ansIdx = mid
                end = mid - 1
            else:
                start = mid + 1

        return ansIdx

    def minimumScore(self, s: str, t: str) -> int:
        m, n = len(s), len(t)
        ans = n

        self.preCompute = [-1] * n
        sIdx, tIdx = m - 1, n - 1
        while sIdx >= 0 and tIdx >= 0:
            if s[sIdx] == t[tIdx]:
                self.preCompute[tIdx] = sIdx
                tIdx -= 1
            sIdx -= 1

        ans = self.findRight(s, t, 0, m - 1, 0, n - 1)

        sIdx, tIdx = 0, 0
        while sIdx < m and tIdx < n:
            if s[sIdx] == t[tIdx]:
                tIdx += 1

                left = tIdx
                right = self.findRight(s, t, sIdx + 1, m - 1, tIdx, n - 1)
                right -= 1

                ans = min(ans, right - left + 1)

            sIdx += 1

        return ans
```
