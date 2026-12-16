[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #1234 — Replace the Substring for Balanced String (Python)

## 📖 Problem Statement

You are given a string s of length `n` containing only four kinds of characters: `'Q'`, `'W'`, `'E'`, and `'R'`.

A string is said to be **balanced** __ if each of its characters appears `n / 4` times where `n` is the length of the string.

Return _the minimum length of the substring that can be replaced with**any** other string of the same length to make _`s` _**balanced**_. If s is already **balanced** , return `0`.

**Example 1:**
    
    
    **Input:** s = "QWER"
    **Output:** 0
    **Explanation:** s is already balanced.
    

**Example 2:**
    
    
    **Input:** s = "QQWE"
    **Output:** 1
    **Explanation:** We need to replace a 'Q' to 'R', so that "RQWE" (or "QRWE") is balanced.
    

**Example 3:**
    
    
    **Input:** s = "QQQW"
    **Output:** 2
    **Explanation:** We can replace the first "QQ" to "ER". 
    

**Constraints:**

  * `n == s.length`
  * `4 <= n <= 10^5`
  * `n` is a multiple of `4`.
  * `s` contains only `'Q'`, `'W'`, `'E'`, and `'R'`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1234_ReplaceTheSubstringForBalancedString_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_1234_replace_the_substring_for_balanced_string/Solution1234_ReplaceTheSubstringForBalancedString_Approach1_test.py) · [`Solution1234_ReplaceTheSubstringForBalancedString_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_1234_replace_the_substring_for_balanced_string/Solution1234_ReplaceTheSubstringForBalancedString_Approach2_test.py)

### 🐍 Python 1: Python3  ||  9 lines, pointers , w/ some explanation   ||  T/S: 75% / 56% — [`Solution1234_ReplaceTheSubstringForBalancedString_Approach1.py`](./Solution1234_ReplaceTheSubstringForBalancedString_Approach1.py)

#### 📝 Explanation

[https://leetcode.com/problems/replace-the-substring-for-balanced-string/submissions/1276494281/](https://leetcode.com/problems/replace-the-substring-for-balanced-string/submissions/1276494281/)

_Explanation source: [original post](https://leetcode.com/problems/replace-the-substring-for-balanced-string/solutions/2678168/)_

```python
class Solution1234_ReplaceTheSubstringForBalancedString_Approach1:
    def balancedString(self, s: str) -> int:

        n = len(s)
        left, ans, ctr = 0, n, Counter(s) 

        for right in range(n):                               # step the right pointer left while at least 
            ctr[s[right]] -= 1                              # one letter count is greater than the target

            while left < n and 4*max(ctr.values()) <= n:    # When letter counts are all less than n//4, step
                ans = min(ans, right-left+1)                # the left pointer to the right and update the answer.
                ctr[s[left]] += 1 
                left += 1

        return ans
```

### 🐍 Python 2: Python3 | Sliding window🔥 — [`Solution1234_ReplaceTheSubstringForBalancedString_Approach2.py`](./Solution1234_ReplaceTheSubstringForBalancedString_Approach2.py)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->
This question uses the sliding window technique as it's core solution logic. We need a first loop to get everything into our count dictionary, then another loop to check for excess characters.

Then we get into our main sliding window logic. We only add new elements into the `curr` dictionary if that element is also in `extra`. We shrink if all the elements in `curr` are greater or equal to the amount in `extra`. We update `res`, and reduce `s[left]` accordingly. In the end, we return res.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(n)$$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/replace-the-substring-for-balanced-string/solutions/7246559/)_

```python
class Solution1234_ReplaceTheSubstringForBalancedString_Approach2:
    def balancedString(self, s: str) -> int:
        n = len(s)
        each = n // 4
        count = {}
        for i in s:
            count[i] = count.get(i, 0) + 1
        extra = {}
        for i in count:
            if count[i] > each:
                extra[i] = count[i] - each
        if not extra:
            return 0
        left = 0
        res = float('inf')
        curr = {}
        for right in range(n):
            if s[right] in extra:
                curr[s[right]] = curr.get(s[right], 0) + 1
            while all(curr.get(i, 0) >= extra[i] for i in extra) and left <= right:
                res = min(res, right-left+1)
                if s[left] in curr:
                    curr[s[left]] -= 1
                    if curr[s[left]] == 0:
                        del curr[s[left]]
                left += 1
        return res
```
