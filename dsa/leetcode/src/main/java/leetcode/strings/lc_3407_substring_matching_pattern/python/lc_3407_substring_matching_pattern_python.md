[← Back to Strings](../../README.md)

# 🧩 #3407 — Substring Matching Pattern (Python)

## 📖 Problem Statement

You are given a string `s` and a pattern string `p`, where `p` contains **exactly one** `'*'` character.

The `'*'` in `p` can be replaced with any sequence of zero or more characters.

Return `true` if `p` can be made a substring of `s`, and `false` otherwise.

**Example 1:**

**Input:** s = "leetcode", p = "ee*e"

**Output:** true

**Explanation:**

By replacing the `'*'` with `"tcod"`, the substring `"eetcode"` matches the pattern.

**Example 2:**

**Input:** s = "car", p = "c*v"

**Output:** false

**Explanation:**

There is no substring matching the pattern.

**Example 3:**

**Input:** s = "luck", p = "u*"

**Output:** true

**Explanation:**

The substrings `"u"`, `"uc"`, and `"uck"` match the pattern.

**Constraints:**

  * `1 <= s.length <= 50`
  * `1 <= p.length <= 50 `
  * `s` contains only lowercase English letters.
  * `p` contains only lowercase English letters and exactly one `'*'`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3407_SubstringMatchingPattern_Approach1_test.py`](../../../../../../test/python/strings/lc_3407_substring_matching_pattern/Solution3407_SubstringMatchingPattern_Approach1_test.py) · [`Solution3407_SubstringMatchingPattern_Approach2_test.py`](../../../../../../test/python/strings/lc_3407_substring_matching_pattern/Solution3407_SubstringMatchingPattern_Approach2_test.py) · [`Solution3407_SubstringMatchingPattern_Approach3_test.py`](../../../../../../test/python/strings/lc_3407_substring_matching_pattern/Solution3407_SubstringMatchingPattern_Approach3_test.py)

### 🐍 Python 1: Python3 || 4 lines, find, rfind  || T/S: 99% / 88% — [`Solution3407_SubstringMatchingPattern_Approach1.py`](./Solution3407_SubstringMatchingPattern_Approach1.py)

#### 📝 Explanation

Here's the plan:
1. We split `p` at `*` into `head` and `tail`.
1. We find `left`, the leftmost index of `head` and `rght`, the rightmost index of `tail` in `s`, if `head` and `rght` exist. (If not, we return `False`.)

1. If `head` is to the left of tail, we return `True`; if not we return `False`.

[https://leetcode.com/problems/substring-matching-pattern/submissions/1497670076/](https://leetcode.com/problems/substring-matching-pattern/submissions/1497670076/)

I could be wrong, but I think that time complexity is *O*(*MN*) and space complexity is *O*(*N*), in which *M* ~ `len(s)` and *N* ~ `len(p)`.

_Explanation source: [original post](https://leetcode.com/problems/substring-matching-pattern/solutions/6230891/)_

```python
class Solution3407_SubstringMatchingPattern_Approach1:
    def hasMatch(self, s: str, p: str) -> bool:

        head, tail = p.split('*')                   # <-- 1)

        left, rght = s.find(head), s.rfind(tail)    # <-- 2)
        if left == -1 or rght == -1: return False

        return left + len(head) <= rght             # <-- 3)
```

### 🐍 Python 2: Python Elegant & Short | Find vs Regex — [`Solution3407_SubstringMatchingPattern_Approach2.py`](./Solution3407_SubstringMatchingPattern_Approach2.py)

#### 📝 Explanation

**Complexity**

- Time complexity: $$O(n)$$
- Space complexity: $$O(1)$$

**Find version**

**Regex version**

_Explanation source: [original post](https://leetcode.com/problems/substring-matching-pattern/solutions/6230763/)_

```python
class Solution3407_SubstringMatchingPattern_Approach2:
    def hasMatch(self, string: str, pattern: str) -> bool:
        left_part, right_part = pattern.split('*')

        left_idx = string.find(left_part)
        right_idx = string.find(right_part, left_idx + len(left_part))

        return left_idx != -1 and right_idx != -1
```

### 🐍 Python 3: Simple and Easy Python 3 Approach with Detailed Line-by-Line Explanation — [`Solution3407_SubstringMatchingPattern_Approach3.py`](./Solution3407_SubstringMatchingPattern_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The pattern contains exactly one *, which splits it into a prefix and a suffix. The task is to check if s contains the prefix followed by the suffix, with any sequence of characters (including none) in between.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Split the Pattern:
    - Use split("*") to separate the pattern p into prefix and suffix.
2. Initialize Flags:
    - If the prefix or suffix is empty, set its corresponding flag (prefix_found or suffix_found) to True since it is trivially satisfied. Otherwise, set both flags to False.
3. Iterate Through the String:
    - Traverse the string s to locate the prefix. Once the prefix is found, skip its length for optimization.
    - After finding the prefix, check for the suffix starting from the current position.
4. Return the Result:
    - Return True if both prefix and suffix are found; otherwise, return False.

**Complexity**

- Time complexity: O(n), where n is the length of s. The string is traversed once, and substring checks are efficient.
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1), as no extra space is used apart from a few variables.
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/substring-matching-pattern/solutions/6230997/)_

```python
class Solution3407_SubstringMatchingPattern_Approach3:
    def hasMatch(self, s: str, p: str) -> bool:

        # Length of the input string
        n = len(s)

        # Split the pattern into prefix and suffix based on the '*' wildcard
        parts = p.split("*")
        prefix, suffix = parts[0], parts[1]

        # Calculate the lengths of the prefix and suffix
        p_len, s_len = len(prefix), len(suffix)

        # Initialize flags to track whether prefix and suffix are found
        # If the prefix is empty, it's considered already matched
        prefix_found = True if len(prefix) == 0 else False
        # If the suffix is empty, it's considered already matched
        suffix_found = True if len(suffix) == 0 else False

        # Use a pointer `i` to iterate through the string `s`
        i = 0
        while i < n - s_len + 1:  # Ensure we leave enough room for the suffix to match
            # Check if the prefix matches at the current position
            if not prefix_found and s[i:i + p_len] == prefix:
                prefix_found = True  # Mark prefix as found
                i += p_len  # Skip the prefix length to avoid redundant checks
                continue  # Continue to the next iteration

            # Check if the suffix matches after the prefix is found
            elif prefix_found and s[i:i + s_len] == suffix:
                suffix_found = True  # Mark suffix as found
                break  # Exit the loop early as we have a match

            # Increment the pointer to check the next position
            i += 1

        # Return True only if both prefix and suffix are found
        return prefix_found and suffix_found
```
