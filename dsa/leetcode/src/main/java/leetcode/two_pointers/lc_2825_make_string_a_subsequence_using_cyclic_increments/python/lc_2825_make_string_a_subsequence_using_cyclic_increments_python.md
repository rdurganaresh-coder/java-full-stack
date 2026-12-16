[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #2825 — Make String a Subsequence Using Cyclic Increments (Python)

## 📖 Problem Statement

You are given two **0-indexed** strings `str1` and `str2`.

In an operation, you select a **set** of indices in `str1`, and for each index `i` in the set, increment `str1[i]` to the next character **cyclically**. That is `'a'` becomes `'b'`, `'b'` becomes `'c'`, and so on, and `'z'` becomes `'a'`.

Return `true` _if it is possible to make_`str2` _a subsequence of_`str1` _by performing the operation**at most once**_ , _and_ `false` _otherwise_.

**Note:** A subsequence of a string is a new string that is formed from the original string by deleting some (possibly none) of the characters without disturbing the relative positions of the remaining characters.

**Example 1:**
    
    
    **Input:** str1 = "abc", str2 = "ad"
    **Output:** true
    **Explanation:** Select index 2 in str1.
    Increment str1[2] to become 'd'. 
    Hence, str1 becomes "abd" and str2 is now a subsequence. Therefore, true is returned.

**Example 2:**
    
    
    **Input:** str1 = "zc", str2 = "ad"
    **Output:** true
    **Explanation:** Select indices 0 and 1 in str1. 
    Increment str1[0] to become 'a'. 
    Increment str1[1] to become 'd'. 
    Hence, str1 becomes "ad" and str2 is now a subsequence. Therefore, true is returned.

**Example 3:**
    
    
    **Input:** str1 = "ab", str2 = "d"
    **Output:** false
    **Explanation:** In this example, it can be shown that it is impossible to make str2 a subsequence of str1 using the operation at most once. 
    Therefore, false is returned.

**Constraints:**

  * `1 <= str1.length <= 10^5`
  * `1 <= str2.length <= 10^5`
  * `str1` and `str2` consist of only lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2825_MakeStringASubsequenceUsingCyclicIncrements_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_2825_make_string_a_subsequence_using_cyclic_increments/Solution2825_MakeStringASubsequenceUsingCyclicIncrements_Approach1_test.py) · [`Solution2825_MakeStringASubsequenceUsingCyclicIncrements_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_2825_make_string_a_subsequence_using_cyclic_increments/Solution2825_MakeStringASubsequenceUsingCyclicIncrements_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2825_MakeStringASubsequenceUsingCyclicIncrements_Approach1.py`](./Solution2825_MakeStringASubsequenceUsingCyclicIncrements_Approach1.py)

```python
class Solution2825_MakeStringASubsequenceUsingCyclicIncrements_Approach1:

    def canMakeSubsequence(self, str1: str, str2: str) -> bool:
        length_str1 = len(str1)

        # Try all possible combinations of character increments
        for mask in range(1 << length_str1):
            temp = list(str1)
            # Apply increments based on current mask
            for str1_index in range(length_str1):
                if (mask & (1 << str1_index)) != 0:
                    temp[str1_index] = self._get_next_char(temp[str1_index])
            # Check if str2 is a subsequence of the modified string
            if self._is_subsequence("".join(temp), str2):
                return True

        return False

    # Helper function to get the next character cyclically
    def _get_next_char(self, str1Char: str) -> str:
        return "a" if str1Char == "z" else chr(ord(str1Char) + 1)

    # Helper function to check if str2 is a subsequence of str1
    def _is_subsequence(self, str1: str, str2: str) -> bool:
        str1_index, str2_index = 0, 0
        length_str1, length_str2 = len(str1), len(str2)

        # Traverse through both strings using a while loop
        while str1_index < length_str1 and str2_index < length_str2:
            if str1[str1_index] == str2[str2_index]:
                str2_index += 1
            str1_index += 1

        # Check if all characters in str2 were matched
        return str2_index == length_str2
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2825_MakeStringASubsequenceUsingCyclicIncrements_Approach2.py`](./Solution2825_MakeStringASubsequenceUsingCyclicIncrements_Approach2.py)

```python
class Solution2825_MakeStringASubsequenceUsingCyclicIncrements_Approach2:
    def canMakeSubsequence(self, str1: str, str2: str) -> bool:
        str2_index = 0
        length_str1, length_str2 = len(str1), len(str2)

        # Traverse through both strings using a for loop
        for str1_index in range(length_str1):
            if str2_index < length_str2 and (
                str1[str1_index] == str2[str2_index]
                or ord(str1[str1_index]) + 1 == ord(str2[str2_index])
                or ord(str1[str1_index]) - 25 == ord(str2[str2_index])
            ):
                # If match found, move to next character in str2
                str2_index += 1

        # Check if all characters in str2 were matched
        return str2_index == length_str2
```
