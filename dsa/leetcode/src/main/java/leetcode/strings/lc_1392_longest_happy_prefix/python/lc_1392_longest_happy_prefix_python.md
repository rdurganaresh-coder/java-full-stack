[← Back to Strings](../../README.md)

# 🧩 #1392 — Longest Happy Prefix (Python)

## 📖 Problem Statement

A string is called a **happy prefix** if it is a **non-empty** prefix which is also a suffix (excluding itself).

Given a string `s`, return _the**longest happy prefix** of_ `s`. Return an empty string `""` if no such prefix exists.

**Example 1:**
    
    
    **Input:** s = "level"
    **Output:** "l"
    **Explanation:** s contains 4 prefix excluding itself ("l", "le", "lev", "leve"), and suffix ("l", "el", "vel", "evel"). The largest prefix which is also suffix is given by "l".
    

**Example 2:**
    
    
    **Input:** s = "ababab"
    **Output:** "abab"
    **Explanation:** "abab" is the largest prefix which is also suffix. They can overlap in the original string.
    

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s` contains only lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1392_LongestHappyPrefix_Approach1_test.py`](../../../../../../test/python/strings/lc_1392_longest_happy_prefix/Solution1392_LongestHappyPrefix_Approach1_test.py) · [`Solution1392_LongestHappyPrefix_Approach2_test.py`](../../../../../../test/python/strings/lc_1392_longest_happy_prefix/Solution1392_LongestHappyPrefix_Approach2_test.py)

### 🐍 Python 1: LONGEST HAPPY STRING SOLUTION WITH A COMPLETE LOGICAL AND UNDERSTANDABLE APPROACH — [`Solution1392_LongestHappyPrefix_Approach1.py`](./Solution1392_LongestHappyPrefix_Approach1.py)

#### 📝 Explanation

******Bold******# Intuition
<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/longest-happy-prefix/solutions/8344598/)_

```python
class Solution1392_LongestHappyPrefix_Approach1:
    def longestPrefix(self, s: str) -> str:
        b=int((len(s)+1)*-1)
        maxi=""
        for i in range(len(s)-1):
            for j in range(((i+1)*-1),b,-1):
                if((s[:i+1])==(s[j:])):
                    maxi=s[:i+1]
                break
        if(maxi==""):
            return ""
        return maxi
```

### 🐍 Python 2: 🚀 O(n) KMP Algorithm | Beats 95% | LPS Array with Visual Trace — [`Solution1392_LongestHappyPrefix_Approach2.py`](./Solution1392_LongestHappyPrefix_Approach2.py)

#### 📝 Explanation

**Intuition**

The problem asks us to find the longest prefix of a string that is also a suffix (but not the entire string itself).

**The Key Insight**

- This is a classic application of the **KMP (Knuth-Morris-Pratt) algorithm's LPS (Longest Prefix Suffix) array**
- The LPS array tells us, for each position, the length of the longest proper prefix that is also a suffix
- The last value in the LPS array gives us the length of the longest prefix-suffix match for the entire string
- This is exactly what we need!

**Understanding the Pattern**

Consider the string: `s = "ababab"`

**Building LPS array**:
- Position 0: `"a"` → LPS[0] = 0 (no proper prefix)
- Position 1: `"ab"` → LPS[1] = 0 (no match)
- Position 2: `"aba"` → LPS[2] = 1 (`"a"` matches)
- Position 3: `"abab"` → LPS[3] = 2 (`"ab"` matches)
- Position 4: `"ababa"` → LPS[4] = 3 (`"aba"` matches)
- Position 5: `"ababab"` → LPS[5] = 4 (`"abab"` matches)

**Result**: LPS[5] = 4, so the longest prefix-suffix is `"abab"` (length 4)

**Why LPS Array Works?**

- **LPS[i]** = length of longest proper prefix of `s[0...i]` that is also a suffix
- **LPS[n-1]** = length of longest prefix of entire string that is also a suffix
- This directly answers our question!

**Approach**

**Algorithm Steps**

**1. Build LPS Array using KMP Algorithm**

- Initialize `lps[]` array of size n
- Use two pointers: `i` (tracks prefix) and `j` (scans the string)
- Start with `i = 0, j = 1`

**2. Fill LPS Array**

While `j < length`:

**Case 1: Characters match (`arr[i] == arr[j]`)**
- Extend the current match
- Set `lps[j] = ++i` (increment i, then assign)
- Move to next position: `j++`

**Case 2: Characters don't match (`arr[i] != arr[j]`)**
- **If `i == 0`**: No prefix to fall back to
  - Set `lps[j] = 0`
  - Move forward: `j++`
- **If `i > 0`**: Fall back to previous match
  - Set `i = lps[i-1]` (use previous LPS value)
  - Don't increment j (try matching again)

**3. Extract Result**

- If `lps[n-1] == 0`: No prefix-suffix match, return empty string
- Otherwise: Extract substring from position `(n - lps[n-1])` to end
- This gives us the suffix, which is also the prefix

**Visual Example: s = "ababab"**

**Building LPS array step-by-step**:

| j | i | arr[i] | arr[j] | Match? | Action | lps[j] | LPS Array |
|---|---|--------|--------|--------|--------|--------|-----------|
| 1 | 0 | a | b | ✗ | i==0, set 0, j++ | 0 | [0,0] |
| 2 | 0 | a | a | ✓ | ++i, j++ | 1 | [0,0,1] |
| 3 | 1 | b | b | ✓ | ++i, j++ | 2 | [0,0,1,2] |
| 4 | 2 | a | a | ✓ | ++i, j++ | 3 | [0,0,1,2,3] |
| 5 | 3 | b | b | ✓ | ++i, j++ | 4 | [0,0,1,2,3,4] |

**Final LPS**: `[0, 0, 1, 2, 3, 4]`

**Extract result**:
- `lps[5] = 4` (length of longest prefix-suffix)
- Start position = `6 - 4 = 2`
- Result = `s.substring(2, 6)` = `"abab"`

**Another Example: s = "level"**

**Building LPS array**:

| j | i | s[i] | s[j] | Match? | Action | lps[j] | LPS Array |
|---|---|------|------|--------|--------|--------|-----------|
| 1 | 0 | l | e | ✗ | i==0, set 0, j++ | 0 | [0,0] |
| 2 | 0 | l | v | ✗ | i==0, set 0, j++ | 0 | [0,0,0] |
| 3 | 0 | l | e | ✗ | i==0, set 0, j++ | 0 | [0,0,0,0] |
| 4 | 0 | l | l | ✓ | ++i, j++ | 1 | [0,0,0,0,1] |

**Final LPS**: `[0, 0, 0, 0, 1]`

**Extract result**:
- `lps[4] = 1` (length of longest prefix-suffix)
- Start position = `5 - 1 = 4`
- Result = `s.substring(4, 5)` = `"l"` ✓

**Why This Works**

- **KMP preprocessing**: Efficiently finds pattern matches
- **LPS array**: Captures the exact information we need
- **O(n) time**: Single pass through the string
- **Optimal**: Can't be solved faster than O(n)

**Edge Cases Handled**

- **No match**: `lps[n-1] == 0` → return empty string
- **Entire string**: Problem states prefix ≠ entire string, so we return proper prefix only
- **Single character**: `lps[0] = 0` → correct
- **Palindrome**: Works correctly (e.g., "level" → "l")

**Complexity**

- Time complexity: $$O(n)$$
  - Building LPS array: O(n) - each position visited at most twice
  - Extracting substring: O(k) where k = length of result ≤ n
  - Overall: O(n) where n = length of string

- Space complexity: $$O(n)$$
  - LPS array: O(n)
  - Character array: O(n)
  - Overall: O(n)

_Explanation source: [original post](https://leetcode.com/problems/longest-happy-prefix/solutions/7444616/)_

```python
class Solution1392_LongestHappyPrefix_Approach2:
    def longestPrefix(self, s: str) -> str:
        n = len(s)
        lps = [0] * n

        i = 0
        j = 1

        while j < n:
            if s[i] == s[j]:
                i += 1
                lps[j] = i
                j += 1
            else:
                if i == 0:
                    lps[j] = 0
                    j += 1
                else:
                    i = lps[i - 1]

        if lps[n - 1] == 0:
            return ""

        start = n - lps[n - 1]
        return s[start:]
```
