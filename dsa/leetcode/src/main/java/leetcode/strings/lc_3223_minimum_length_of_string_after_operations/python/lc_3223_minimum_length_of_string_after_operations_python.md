[← Back to Strings](../../README.md)

# 🧩 #3223 — Minimum Length of String After Operations (Python)

## 📖 Problem Statement

You are given a string `s`.

You can perform the following process on `s` **any** number of times:

  * Choose an index `i` in the string such that there is **at least** one character to the left of index `i` that is equal to `s[i]`, and **at least** one character to the right that is also equal to `s[i]`.
  * Delete the **closest** occurrence of `s[i]` located to the **left** of `i`.
  * Delete the **closest** occurrence of `s[i]` located to the **right** of `i`.



Return the **minimum** length of the final string `s` that you can achieve.

**Example 1:**

**Input:** s = "abaacbcbb"

**Output:** 5

**Explanation:**  
We do the following operations:

  * Choose index 2, then remove the characters at indices 0 and 3. The resulting string is `s = "bacbcbb"`.
  * Choose index 3, then remove the characters at indices 0 and 5. The resulting string is `s = "acbcb"`.



**Example 2:**

**Input:** s = "aa"

**Output:** 2

**Explanation:**  
We cannot perform any operations, so we return the length of the original string.

**Constraints:**

  * `1 <= s.length <= 2 * 10^5`
  * `s` consists only of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3223_MinimumLengthOfStringAfterOperations_Approach1_test.py`](../../../../../../test/python/strings/lc_3223_minimum_length_of_string_after_operations/Solution3223_MinimumLengthOfStringAfterOperations_Approach1_test.py) · [`Solution3223_MinimumLengthOfStringAfterOperations_Approach2_test.py`](../../../../../../test/python/strings/lc_3223_minimum_length_of_string_after_operations/Solution3223_MinimumLengthOfStringAfterOperations_Approach2_test.py) · [`Solution3223_MinimumLengthOfStringAfterOperations_Approach3_test.py`](../../../../../../test/python/strings/lc_3223_minimum_length_of_string_after_operations/Solution3223_MinimumLengthOfStringAfterOperations_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3223_MinimumLengthOfStringAfterOperations_Approach1.py`](./Solution3223_MinimumLengthOfStringAfterOperations_Approach1.py)

```python
class Solution3223_MinimumLengthOfStringAfterOperations_Approach1:
    def minimumLength(self, s: str) -> int:
        # Step 1: Count the frequency of each character in the string
        char_frequency_map = Counter(s)

        # Step 2: Calculate the number of characters to delete
        delete_count = 0
        for frequency in char_frequency_map.values():
            if frequency % 2 == 1:
                # If frequency is odd, delete all except one
                delete_count += frequency - 1
            else:
                # If frequency is even, delete all except two
                delete_count += frequency - 2

        # Step 3: Return the minimum length after deletions
        return len(s) - delete_count
```

### 🐍 Python 2: Official Editorial #2 — [`Solution3223_MinimumLengthOfStringAfterOperations_Approach2.py`](./Solution3223_MinimumLengthOfStringAfterOperations_Approach2.py)

```python
class Solution3223_MinimumLengthOfStringAfterOperations_Approach2:
    def minimumLength(self, s: str) -> int:
        # Step 1: Initialize a frequency array to count occurrences of each character
        char_frequency = [0] * 26
        total_length = 0

        # Step 2: Count the frequency of each character in the string
        for current_char in s:
            char_frequency[ord(current_char) - ord("a")] += 1

        # Step 3: Calculate the total length after deletions count
        for frequency in char_frequency:
            if frequency == 0:
                continue  # Skip characters that don't appear
            if frequency % 2 == 0:
                total_length += 2  # If frequency is even, add 2 characters
            else:
                total_length += 1  # If frequency is odd, add 1 character

        # Step 4: Return the minimum length after deletions count
        return total_length
```

### 🐍 Python 3: Official Editorial #3 — [`Solution3223_MinimumLengthOfStringAfterOperations_Approach3.py`](./Solution3223_MinimumLengthOfStringAfterOperations_Approach3.py)

```python
class Solution3223_MinimumLengthOfStringAfterOperations_Approach3:
    def minimumLength(self, s: str) -> int:
        present = 0
        parity = 0
        place_value = 0

        # Iterate through the string and update the present and parity bitmasks
        for char in s:
            # Calculate the bit position for the character
            place_value = 1 << (ord(char) - ord("a"))

            # Set the corresponding bit in the present bitmask
            present |= place_value

            # Toggle the corresponding bit in the parity bitmask
            parity ^= place_value

        total_length = 0

        # Process the present bitmask and check the parity bitmask to calculate
        # the minimum length
        while present > 0:
            # Clear the least significant bit in present
            place_value = present & (present - 1)
            # If the corresponding parity bit is set, it indicates an odd
            # occurrence, so add 1
            total_length += 2 - ((parity & (present - place_value)) != 0)
            present = place_value

        return total_length
```
