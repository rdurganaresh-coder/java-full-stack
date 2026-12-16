[← Back to Strings](../../README.md)

# 🧩 #2168 — Unique Substrings With Equal Digit Frequency (Python)

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/unique-substrings-with-equal-digit-frequency/)._

---

## 🐍 Python Solutions

**Python tests:** [`Solution2168_UniqueSubstringsWithEqualDigitFrequency_Approach1_test.py`](../../../../../../test/python/strings/lc_2168_unique_substrings_with_equal_digit_frequency/Solution2168_UniqueSubstringsWithEqualDigitFrequency_Approach1_test.py) · [`Solution2168_UniqueSubstringsWithEqualDigitFrequency_Approach2_test.py`](../../../../../../test/python/strings/lc_2168_unique_substrings_with_equal_digit_frequency/Solution2168_UniqueSubstringsWithEqualDigitFrequency_Approach2_test.py) · [`Solution2168_UniqueSubstringsWithEqualDigitFrequency_Approach3_test.py`](../../../../../../test/python/strings/lc_2168_unique_substrings_with_equal_digit_frequency/Solution2168_UniqueSubstringsWithEqualDigitFrequency_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2168_UniqueSubstringsWithEqualDigitFrequency_Approach1.py`](./Solution2168_UniqueSubstringsWithEqualDigitFrequency_Approach1.py)

```python
class Solution2168_UniqueSubstringsWithEqualDigitFrequency_Approach1:
    def equalDigitFrequency(self, s: str) -> int:
        n = len(s)
        # Set to store unique substrings with equal digit frequency
        valid_substrings = set()

        # Iterate over each possible starting position of a substring
        for start in range(n):
            digit_frequency = [0] * 10  # Frequency array for digits 0-9

            # Extend the substring from 'start' to different end positions
            for end in range(start, n):
                digit_frequency[ord(s[end]) - ord("0")] += 1

                # Variable to store the frequency all digits must match
                common_frequency = 0
                is_valid = True

                for count in digit_frequency:
                    if count == 0:
                        continue  # Skip digits not in the substring
                    if common_frequency == 0:
                        # First digit found, set common_frequency
                        common_frequency = count
                    if common_frequency != count:
                        # Mismatch in frequency, mark as invalid
                        is_valid = False
                        break

                # If the substring is valid, add it to the set
                if is_valid:
                    substring = s[start : end + 1]
                    valid_substrings.add(substring)

        # Return the number of unique valid substrings
        return len(valid_substrings)
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2168_UniqueSubstringsWithEqualDigitFrequency_Approach2.py`](./Solution2168_UniqueSubstringsWithEqualDigitFrequency_Approach2.py)

```python
class Solution2168_UniqueSubstringsWithEqualDigitFrequency_Approach2:
    def equalDigitFrequency(self, s: str) -> int:
        n = len(s)  # Size of the string
        prime = 31  # Prime base for the rolling hash
        mod = 10**9  # Large prime modulus to avoid overflow
        valid_substring_hashes = set()

        for start in range(n):
            digit_frequency = [0] * 10  # Frequency array for digits 0-9
            # Track number of unique digits in the substring
            unique_digits_count = 0
            substring_hash = 0  # Rolling hash for the current substring
            # Maximum frequency of any digit in the substring
            max_digit_frequency = 0

            for end in range(start, n):
                current_digit = int(s[end]) - 0  # Convert char to digit (0-9)

                # If this digit appears for the first time, increment unique_digits
                if digit_frequency[current_digit] == 0:
                    unique_digits_count += 1

                digit_frequency[current_digit] += 1
                max_digit_frequency = max(
                    max_digit_frequency, digit_frequency[current_digit]
                )

                # Update rolling hash
                substring_hash = (
                    prime * substring_hash + current_digit + 1
                ) % mod

                # Check if all digits in the substring have the same frequency
                if max_digit_frequency * unique_digits_count == end - start + 1:
                    # Insert unique hash
                    valid_substring_hashes.add(substring_hash)

        return len(valid_substring_hashes)
```

### 🐍 Python 3: Official Editorial #3 — [`Solution2168_UniqueSubstringsWithEqualDigitFrequency_Approach3.py`](./Solution2168_UniqueSubstringsWithEqualDigitFrequency_Approach3.py)

```python
class Solution2168_UniqueSubstringsWithEqualDigitFrequency_Approach3:
    def equalDigitFrequency(self, s: str) -> int:
        root = self.TrieNode()  # Initialize the Trie root
        total_valid_substrings = 0

        # Iterate through all starting indices of substrings
        for start in range(len(s)):
            current_node = root
            digit_frequency = [0] * 10  # Frequency table for digits 0-9
            unique_digits_count = 0
            max_digit_frequency = 0

            # Extend the substring from 'start' to different end positions
            for end in range(start, len(s)):
                current_digit = int(s[end])  # Current digit

                # Update digit frequency and unique digits count
                if digit_frequency[current_digit] == 0:
                    unique_digits_count += 1
                digit_frequency[current_digit] += 1
                max_digit_frequency = max(
                    max_digit_frequency, digit_frequency[current_digit]
                )

                # Traverse or create a new node in the Trie
                if not current_node.children[current_digit]:
                    # Add new node for the digit
                    current_node.children[current_digit] = self.TrieNode()
                # Move to the child node
                current_node = current_node.children[current_digit]

                # Check if the substring is valid
                if (
                    unique_digits_count * max_digit_frequency == end - start + 1
                    and not current_node.is_visited
                ):
                    # Increment count of valid substrings
                    total_valid_substrings += 1
                    # Mark this substring as seen
                    current_node.is_visited = True

        return total_valid_substrings

    class TrieNode:
        def __init__(self):
            self.children = [None] * 10  # List of children nodes (0-9)
            self.is_visited = False  # Mark if the substring has been seen
```
