[← Back to Strings](../../README.md)

# 🧩 #1576 — Replace All ?'s to Avoid Consecutive Repeating Characters (Python)

## 📖 Problem Statement

Given a string `s` containing only lowercase English letters and the `'?'` character, convert **all** the `'?'` characters into lowercase letters such that the final string does not contain any **consecutive repeating** characters. You **cannot** modify the non `'?'` characters.

It is **guaranteed** that there are no consecutive repeating characters in the given string **except** for `'?'`.

Return _the final string after all the conversions (possibly zero) have been made_. If there is more than one solution, return **any of them**. It can be shown that an answer is always possible with the given constraints.

**Example 1:**
    
    
    **Input:** s = "?zs"
    **Output:** "azs"
    **Explanation:** There are 25 solutions for this problem. From "azs" to "yzs", all are valid. Only "z" is an invalid modification as the string will consist of consecutive repeating characters in "zzs".
    

**Example 2:**
    
    
    **Input:** s = "ubv?w"
    **Output:** "ubvaw"
    **Explanation:** There are 24 solutions for this problem. Only "v" and "w" are invalid modifications as the strings will consist of consecutive repeating characters in "ubvvw" and "ubvww".
    

**Constraints:**

  * `1 <= s.length <= 100`
  * `s` consist of lowercase English letters and `'?'`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1576_ReplaceAllSToAvoidConsecutiveRepeatingCharacters_Approach1_test.py`](../../../../../../test/python/strings/lc_1576_replace_all_s_to_avoid_consecutive_repeating_characters/Solution1576_ReplaceAllSToAvoidConsecutiveRepeatingCharacters_Approach1_test.py) · [`Solution1576_ReplaceAllSToAvoidConsecutiveRepeatingCharacters_Approach2_test.py`](../../../../../../test/python/strings/lc_1576_replace_all_s_to_avoid_consecutive_repeating_characters/Solution1576_ReplaceAllSToAvoidConsecutiveRepeatingCharacters_Approach2_test.py)

### 🐍 Python 1: 💻✅BEATS 100%⌛⚡[C++/Java/Py3/JS]🍨| EASY n CLEAN EXPLANATION⭕💌 — [`Solution1576_ReplaceAllSToAvoidConsecutiveRepeatingCharacters_Approach1.py`](./Solution1576_ReplaceAllSToAvoidConsecutiveRepeatingCharacters_Approach1.py)

#### 📝 Explanation

**Intuition**

The problem requires replacing each `'?'` in the given string with a lowercase English letter such that no two adjacent characters are the same. Since there are only 26 possible letters, we can greedily replace `'?'` with the smallest possible letter that does not match its adjacent characters.

**Approach**

1. Traverse the string character by character.
2. If a character is `'?'`, determine the possible letters that do not match its left and right adjacent characters.
3. Select the smallest valid letter (`'a'`, `'b'`, or `'c'` should be enough).
4. Replace `'?'` with this letter and continue.
5. Return the modified string.

**Steps**

- Iterate through the string.
- If `s[i]` is `'?'`:
  - Find `s[i-1]` (left character) if it exists.
  - Find `s[i+1]` (right character) if it exists.
  - Choose a replacement character (`'a'`, `'b'`, or `'c'`) that is not the same as `left` or `right`.
  - Assign this character to `s[i]`.
- Continue until all `'?'` are replaced.

**Complexity**

- **Time Complexity**: `O(n)`, as we traverse the string once.
- **Space Complexity**: `O(1)`, as we modify the string in place.

_Explanation source: [original post](https://leetcode.com/problems/replace-all-s-to-avoid-consecutive-repeating-characters/solutions/6557994/)_

```python
class Solution1576_ReplaceAllSToAvoidConsecutiveRepeatingCharacters_Approach1:
    def modifyString(self, s: str) -> str:
        s = list(s)
        n = len(s)

        for i in range(n):
            if s[i] == '?':
                left = s[i - 1] if i > 0 else ' '
                right = s[i + 1] if i + 1 < n else ' '

                if left != 'a' and right != 'a':
                    s[i] = 'a'
                elif left != 'b' and right != 'b':
                    s[i] = 'b'
                else:
                    s[i] = 'c'

        return "".join(s)
```

### 🐍 Python 2: 1576. Replace All ?'s to Avoid Consecutive Re..., Time Complexity: O(N), Space Complexity: O(1) — [`Solution1576_ReplaceAllSToAvoidConsecutiveRepeatingCharacters_Approach2.py`](./Solution1576_ReplaceAllSToAvoidConsecutiveRepeatingCharacters_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: O(N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/replace-all-s-to-avoid-consecutive-repeating-characters/solutions/6163601/)_

```python
class Solution1576_ReplaceAllSToAvoidConsecutiveRepeatingCharacters_Approach2:
    def modifyString(self, s):
        all_chars_ords = range(97, 122 + 1)
        all_chars = [chr(o) for o in all_chars_ords]

        len_s = len(s)

        ret_val = ''

        i = 0
        while (i < len_s):
            if (s[i] == '?'):
                replaced_chars = all_chars.copy()
                prev_c = None
                if (i > 0):
                    prev_c = ret_val[i-1] # prev_c = s[i-1]
                    replaced_chars.remove(prev_c)
                next_c = None
                if (i < len(s) - 1):
                    next_c = s[i+1]
                    try:
                        replaced_chars.remove(next_c)
                    except ValueError:
                        pass

                ret_val += replaced_chars[0]
            else:
                ret_val += s[i]

            i += 1

        return ret_val
```
