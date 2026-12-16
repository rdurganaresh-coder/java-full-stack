[← Back to Stacks & Queues](../../README.md)

# 🧩 #1910 — Remove All Occurrences of a Substring (Python)

## 📖 Problem Statement

Given two strings `s` and `part`, perform the following operation on `s` until **all** occurrences of the substring `part` are removed:

  * Find the **leftmost** occurrence of the substring `part` and **remove** it from `s`.



Return `s` _after removing all occurrences of_`part`.

A **substring** is a contiguous sequence of characters in a string.

**Example 1:**
    
    
    **Input:** s = "daabcbaabcbc", part = "abc"
    **Output:** "dab"
    **Explanation** : The following operations are done:
    - s = "da** _abc_** baabcbc", remove "abc" starting at index 2, so s = "dabaabcbc".
    - s = "daba** _abc_** bc", remove "abc" starting at index 4, so s = "dababc".
    - s = "dab** _abc_** ", remove "abc" starting at index 3, so s = "dab".
    Now s has no occurrences of "abc".
    

**Example 2:**
    
    
    **Input:** s = "axxxxyyyyb", part = "xy"
    **Output:** "ab"
    **Explanation** : The following operations are done:
    - s = "axxx** _xy_** yyyb", remove "xy" starting at index 4 so s = "axxxyyyb".
    - s = "axx** _xy_** yyb", remove "xy" starting at index 3 so s = "axxyyb".
    - s = "ax** _xy_** yb", remove "xy" starting at index 2 so s = "axyb".
    - s = "a** _xy_** b", remove "xy" starting at index 1 so s = "ab".
    Now s has no occurrences of "xy".
    

**Constraints:**

  * `1 <= s.length <= 1000`
  * `1 <= part.length <= 1000`
  * `s`​​​​​​ and `part` consists of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1910_RemoveAllOccurrencesOfASubstring_Approach1_test.py`](../../../../../../test/python/stacks_queues/lc_1910_remove_all_occurrences_of_a_substring/Solution1910_RemoveAllOccurrencesOfASubstring_Approach1_test.py) · [`Solution1910_RemoveAllOccurrencesOfASubstring_Approach2_test.py`](../../../../../../test/python/stacks_queues/lc_1910_remove_all_occurrences_of_a_substring/Solution1910_RemoveAllOccurrencesOfASubstring_Approach2_test.py) · [`Solution1910_RemoveAllOccurrencesOfASubstring_Approach3_test.py`](../../../../../../test/python/stacks_queues/lc_1910_remove_all_occurrences_of_a_substring/Solution1910_RemoveAllOccurrencesOfASubstring_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1910_RemoveAllOccurrencesOfASubstring_Approach1.py`](./Solution1910_RemoveAllOccurrencesOfASubstring_Approach1.py)

```python
class Solution1910_RemoveAllOccurrencesOfASubstring_Approach1:
    def removeOccurrences(self, s: str, part: str) -> str:
        # Continue removing occurrences of 'part' as long as it exists in 's'
        while part in s:
            # Find the index of the leftmost occurrence of 'part'
            part_start_index = s.find(part)

            # Remove the substring 'part' by concatenating segments before and after 'part'
            s = s[:part_start_index] + s[part_start_index + len(part) :]

        # Return the updated string after all occurrences are removed
        return s
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1910_RemoveAllOccurrencesOfASubstring_Approach2.py`](./Solution1910_RemoveAllOccurrencesOfASubstring_Approach2.py)

```python
class Solution1910_RemoveAllOccurrencesOfASubstring_Approach2:
    def removeOccurrences(self, s: str, part: str) -> str:
        stack = []
        part_length = len(part)

        # Iterate through each character in the string
        for char in s:
            # Push current character to stack
            stack.append(char)

            # If stack size is greater than or equal to the part length, check for match
            if len(stack) >= part_length and self._check_match(
                stack, part, part_length
            ):
                # Pop the characters matching 'part' from the stack
                for _ in range(part_length):
                    stack.pop()

        # Convert stack to string with correct order
        return "".join(stack)

    # Helper function to check if the top of the stack matches the 'part'
    def _check_match(self, stack: list, part: str, part_length: int) -> bool:
        # Compare the top 'part_length' elements of the stack with 'part'
        return "".join(stack[-part_length:]) == part
```

### 🐍 Python 3: Official Editorial #3 — [`Solution1910_RemoveAllOccurrencesOfASubstring_Approach3.py`](./Solution1910_RemoveAllOccurrencesOfASubstring_Approach3.py)

```python
class Solution1910_RemoveAllOccurrencesOfASubstring_Approach3:
    def removeOccurrences(self, s: str, part: str) -> str:
        # Precompute KMP longest prefix-suffix array for the pattern
        kmp_lps = self._compute_longest_prefix_suffix(part)

        # Using list as a stack to track characters and support pattern matching
        char_stack = []

        # Array to store pattern matching indices during traversal
        pattern_indexes = [0] * (len(s) + 1)

        str_index = 0
        pattern_index = 0
        while str_index < len(s):
            current_char = s[str_index]
            char_stack.append(current_char)

            if current_char == part[pattern_index]:
                # Track the next pattern index when characters match
                pattern_indexes[len(char_stack)] = pattern_index + 1
                pattern_index += 1

                if pattern_index == len(part):
                    # Remove entire matched pattern from stack
                    for _ in range(len(part)):
                        char_stack.pop()

                    # Restore pattern index for next potential match
                    pattern_index = (
                        0
                        if not char_stack
                        else pattern_indexes[len(char_stack)]
                    )
            else:
                if pattern_index != 0:
                    # Backtrack pattern matching using KMP LPS
                    str_index -= 1
                    pattern_index = kmp_lps[pattern_index - 1]
                    char_stack.pop()
                else:
                    # Reset pattern index tracking when no match is possible
                    pattern_indexes[len(char_stack)] = 0

            str_index += 1

        # Convert remaining stack characters to result string
        return "".join(char_stack)

    def _compute_longest_prefix_suffix(self, pattern: str) -> list:
        # Array to store the longest proper prefix which is also a suffix
        lps = [0] * len(pattern)

        # Initialize tracking variables for prefix and current position
        current = 1
        prefix_length = 0
        while current < len(pattern):
            # If characters match, extend the prefix length
            if pattern[current] == pattern[prefix_length]:
                # Store the length of matching prefix
                prefix_length += 1
                lps[current] = prefix_length
                current += 1

            # If characters don't match and we're not at the start of the pattern
            elif prefix_length != 0:
                # Backtrack to the previous longest prefix-suffix
                prefix_length = lps[prefix_length - 1]

            # If no match and no prefix to backtrack
            else:
                # No prefix-suffix match found
                lps[current] = 0
                current += 1

        # Return the computed longest prefix-suffix array
        return lps
```
