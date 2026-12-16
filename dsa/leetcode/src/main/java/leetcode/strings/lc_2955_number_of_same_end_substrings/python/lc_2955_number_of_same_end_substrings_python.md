[← Back to Strings](../../README.md)

# 🧩 #2955 — Number of Same-End Substrings (Python)

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/number-of-same-end-substrings/)._

---

## 🐍 Python Solutions

**Python tests:** [`Solution2955_NumberOfSameEndSubstrings_Approach1_test.py`](../../../../../../test/python/strings/lc_2955_number_of_same_end_substrings/Solution2955_NumberOfSameEndSubstrings_Approach1_test.py) · [`Solution2955_NumberOfSameEndSubstrings_Approach2_test.py`](../../../../../../test/python/strings/lc_2955_number_of_same_end_substrings/Solution2955_NumberOfSameEndSubstrings_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2955_NumberOfSameEndSubstrings_Approach1.py`](./Solution2955_NumberOfSameEndSubstrings_Approach1.py)

```python
class Solution2955_NumberOfSameEndSubstrings_Approach1:
    def sameEndSubstringCount(
        self, s: str, queries: list[list[int]]
    ) -> list[int]:
        # Dictionary to store each character and its positions in the string 's'
        char_positions_map = {}

        # Traverse the string and store the index of each character in the dictionary
        for i, c in enumerate(s):
            if c not in char_positions_map:
                char_positions_map[c] = []
            char_positions_map[c].append(i)

        result = []

        # Process each query
        for left_index, right_index in queries:
            count_same_end_substrings = 0

            # For each unique character in the string, calculate the number of same-end substrings
            for positions in char_positions_map.values():
                # Get the number of occurrences of the character within the range [left_index, right_index]
                left_bound = bisect_left(positions, left_index)
                right_bound = bisect_right(positions, right_index)
                num_occurrences = right_bound - left_bound

                # Calculate the number of same-end substrings for this character
                count_same_end_substrings += (
                    num_occurrences * (num_occurrences + 1) // 2
                )

            # Store the result for this query
            result.append(count_same_end_substrings)

        return result
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2955_NumberOfSameEndSubstrings_Approach2.py`](./Solution2955_NumberOfSameEndSubstrings_Approach2.py)

```python
class Solution2955_NumberOfSameEndSubstrings_Approach2:
    def sameEndSubstringCount(
        self, s: str, queries: List[List[int]]
    ) -> List[int]:
        n = len(s)
        # 2D list to store prefix sum of character frequencies for each character 'a' to 'z'
        char_freq_prefix_sum = [[0] * n for _ in range(26)]

        # Fill the frequency array
        for i, char in enumerate(s):
            char_freq_prefix_sum[ord(char) - ord("a")][i] += 1

        # Convert the frequency array into a prefix sum array
        for freq in char_freq_prefix_sum:
            for j in range(1, n):
                freq[j] += freq[j - 1]

        results = []

        # Process each query
        for left_index, right_index in queries:
            count_same_end_substrings = 0

            # For each character, calculate the frequency of occurrences within the query range
            for freq in char_freq_prefix_sum:
                left_freq = 0 if left_index == 0 else freq[left_index - 1]
                right_freq = freq[right_index]
                frequency_in_range = right_freq - left_freq

                # Calculate the number of same-end substrings for this character
                count_same_end_substrings += (
                    frequency_in_range * (frequency_in_range + 1) // 2
                )

            results.append(count_same_end_substrings)

        return results
```
