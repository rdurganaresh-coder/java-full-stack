[← Back to Stacks & Queues](../../README.md)

# 🧩 #2696 — Minimum String Length After Removing Substrings (Python)

## 📖 Problem Statement

You are given a string `s` consisting only of **uppercase** English letters.

You can apply some operations to this string where, in one operation, you can remove **any** occurrence of one of the substrings `"AB"` or `"CD"` from `s`.

Return _the**minimum** possible length of the resulting string that you can obtain_.

**Note** that the string concatenates after removing the substring and could produce new `"AB"` or `"CD"` substrings.

**Example 1:**
    
    
    **Input:** s = "ABFCACDB"
    **Output:** 2
    **Explanation:** We can do the following operations:
    - Remove the substring "_AB_ FCACDB", so s = "FCACDB".
    - Remove the substring "FCA _CD_ B", so s = "FCAB".
    - Remove the substring "FC _AB_ ", so s = "FC".
    So the resulting length of the string is 2.
    It can be shown that it is the minimum length that we can obtain.

**Example 2:**
    
    
    **Input:** s = "ACBBD"
    **Output:** 5
    **Explanation:** We cannot do any operations on the string so the length remains the same.
    

**Constraints:**

  * `1 <= s.length <= 100`
  * `s` consists only of uppercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2696_MinimumStringLengthAfterRemovingSubstrings_Approach1_test.py`](../../../../../../test/python/stacks_queues/lc_2696_minimum_string_length_after_removing_substrings/Solution2696_MinimumStringLengthAfterRemovingSubstrings_Approach1_test.py) · [`Solution2696_MinimumStringLengthAfterRemovingSubstrings_Approach2_test.py`](../../../../../../test/python/stacks_queues/lc_2696_minimum_string_length_after_removing_substrings/Solution2696_MinimumStringLengthAfterRemovingSubstrings_Approach2_test.py) · [`Solution2696_MinimumStringLengthAfterRemovingSubstrings_Approach3_test.py`](../../../../../../test/python/stacks_queues/lc_2696_minimum_string_length_after_removing_substrings/Solution2696_MinimumStringLengthAfterRemovingSubstrings_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2696_MinimumStringLengthAfterRemovingSubstrings_Approach1.py`](./Solution2696_MinimumStringLengthAfterRemovingSubstrings_Approach1.py)

```python
class Solution2696_MinimumStringLengthAfterRemovingSubstrings_Approach1:
    def minLength(self, s: str) -> int:
        # Continue processing while "AB" or "CD" substrings exist
        while "AB" in s or "CD" in s:
            if "AB" in s:
                # Remove all occurrences of "AB"
                s = s.replace("AB", "")
            elif "CD" in s:
                # Remove all occurrences of "CD"
                s = s.replace("CD", "")

        return len(s)
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2696_MinimumStringLengthAfterRemovingSubstrings_Approach2.py`](./Solution2696_MinimumStringLengthAfterRemovingSubstrings_Approach2.py)

```python
class Solution2696_MinimumStringLengthAfterRemovingSubstrings_Approach2:
    def minLength(self, s: str) -> int:
        stack = []

        # Iterate over each character in the input string
        for current_char in s:
            # If the stack is empty, simply push the current character
            if not stack:
                stack.append(current_char)
                continue

            # Check for "AB" pattern, remove the pair by popping from the stack
            if current_char == "B" and stack[-1] == "A":
                stack.pop()
            # Check for "CD" pattern, remove the pair by popping from the stack
            elif current_char == "D" and stack[-1] == "C":
                stack.pop()
            # Otherwise, push the current character onto the stack
            else:
                stack.append(current_char)

        return len(stack)
```

### 🐍 Python 3: Official Editorial #3 — [`Solution2696_MinimumStringLengthAfterRemovingSubstrings_Approach3.py`](./Solution2696_MinimumStringLengthAfterRemovingSubstrings_Approach3.py)

```python
class Solution2696_MinimumStringLengthAfterRemovingSubstrings_Approach3:
    def minLength(self, s: str) -> int:
        char_list = list(s)
        write_ptr = 0

        # Iterate over each character in the string
        for read_ptr in range(len(s)):
            # Write the current character to the current write position
            char_list[write_ptr] = char_list[read_ptr]

            # Check if we have a valid pattern to remove
            if (
                write_ptr > 0
                and char_list[write_ptr - 1] in "AC"
                and ord(char_list[write_ptr])
                == ord(char_list[write_ptr - 1]) + 1
            ):
                write_ptr -= 1
            else:
                write_ptr += 1  # No match, so move the write pointer forward

        # The write_ptr now represents the length of the remaining string
        return write_ptr
```
