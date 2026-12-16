[← Back to Backtracking](../../README.md)

# 🧩 #2375 — Construct Smallest Number From DI String (Python)

## 📖 Problem Statement

You are given a **0-indexed** string `pattern` of length `n` consisting of the characters `'I'` meaning **increasing** and `'D'` meaning **decreasing**.

A **0-indexed** string `num` of length `n + 1` is created using the following conditions:

  * `num` consists of the digits `'1'` to `'9'`, where each digit is used **at most** once.
  * If `pattern[i] == 'I'`, then `num[i] < num[i + 1]`.
  * If `pattern[i] == 'D'`, then `num[i] > num[i + 1]`.



Return _the lexicographically**smallest** possible string _`num` _that meets the conditions._

**Example 1:**
    
    
    **Input:** pattern = "IIIDIDDD"
    **Output:** "123549876"
    **Explanation:** At indices 0, 1, 2, and 4 we must have that num[i] < num[i+1].
    At indices 3, 5, 6, and 7 we must have that num[i] > num[i+1].
    Some possible values of num are "245639871", "135749862", and "123849765".
    It can be proven that "123549876" is the smallest possible num that meets the conditions.
    Note that "123414321" is not possible because the digit '1' is used more than once.

**Example 2:**
    
    
    **Input:** pattern = "DDD"
    **Output:** "4321"
    **Explanation:**
    Some possible values of num are "9876", "7321", and "8742".
    It can be proven that "4321" is the smallest possible num that meets the conditions.
    

**Constraints:**

  * `1 <= pattern.length <= 8`
  * `pattern` consists of only the letters `'I'` and `'D'`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2375_ConstructSmallestNumberFromDiString_Approach1_test.py`](../../../../../../test/python/backtracking/lc_2375_construct_smallest_number_from_di_string/Solution2375_ConstructSmallestNumberFromDiString_Approach1_test.py) · [`Solution2375_ConstructSmallestNumberFromDiString_Approach2_test.py`](../../../../../../test/python/backtracking/lc_2375_construct_smallest_number_from_di_string/Solution2375_ConstructSmallestNumberFromDiString_Approach2_test.py) · [`Solution2375_ConstructSmallestNumberFromDiString_Approach3_test.py`](../../../../../../test/python/backtracking/lc_2375_construct_smallest_number_from_di_string/Solution2375_ConstructSmallestNumberFromDiString_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2375_ConstructSmallestNumberFromDiString_Approach1.py`](./Solution2375_ConstructSmallestNumberFromDiString_Approach1.py)

```python
class Solution2375_ConstructSmallestNumberFromDiString_Approach1:
    # Check if the current sequence matches the pattern of 'I' and 'D'
    def check(self, number_sequence: str, pattern: str) -> bool:
        for index in range(len(pattern)):
            # Ensure the sequence is in increasing order at 'I' positions
            if (
                pattern[index] == "I"
                and number_sequence[index] > number_sequence[index + 1]
            ):
                return False
            # Ensure the sequence is in decreasing order at 'D' positions
            elif (
                pattern[index] == "D"
                and number_sequence[index] < number_sequence[index + 1]
            ):
                return False
        return True

    def smallestNumber(self, pattern: str) -> str:
        pattern_length = len(pattern)

        # Generate sequence "123...n+1"
        number_sequence = "".join(
            str(num) for num in range(1, pattern_length + 2)
        )

        # Use permutations generator
        for permutation in permutations(number_sequence):
            permutation_str = "".join(permutation)
            if self.check(permutation_str, pattern):
                return permutation_str
        return ""
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2375_ConstructSmallestNumberFromDiString_Approach2.py`](./Solution2375_ConstructSmallestNumberFromDiString_Approach2.py)

```python
class Solution2375_ConstructSmallestNumberFromDiString_Approach2:
    def smallestNumber(self, pattern: str) -> str:
        return str(self.find_smallest_number(pattern, 0, 0, 0))

    # Recursively find the smallest number that satisfies the pattern
    def find_smallest_number(
        self,
        pattern: str,
        current_position: int,
        used_digits_mask: int,
        current_num: int,
    ) -> int:
        # Base case: return the current number when the whole pattern is processed
        if current_position > len(pattern):
            return current_num

        result = float("inf")
        last_digit = current_num % 10
        should_increment = (
            current_position == 0 or pattern[current_position - 1] == "I"
        )

        # Try all possible digits (1 to 9) that are not yet used and follow the pattern
        for current_digit in range(1, 10):
            if (used_digits_mask & (1 << current_digit)) == 0 and (
                current_digit > last_digit
            ) == should_increment:
                result = min(
                    result,
                    self.find_smallest_number(
                        pattern,
                        current_position + 1,
                        used_digits_mask | (1 << current_digit),
                        current_num * 10 + current_digit,
                    ),
                )

        return result
```

### 🐍 Python 3: Official Editorial #3 — [`Solution2375_ConstructSmallestNumberFromDiString_Approach3.py`](./Solution2375_ConstructSmallestNumberFromDiString_Approach3.py)

```python
class Solution2375_ConstructSmallestNumberFromDiString_Approach3:
    def smallestNumber(self, pattern: str) -> str:
        self.result = []

        # Start building the sequence by calling the helper function
        self.build_sequence(0, 0, pattern)
        # Reverse the final result
        return "".join(self.result[::-1])

    # Recursively build the sequence
    def build_sequence(
        self, current_index: int, current_count: int, pattern: str
    ) -> int:
        if current_index != len(pattern):
            if pattern[current_index] == "I":
                # If 'I', increment the count and move to the next index
                self.build_sequence(
                    current_index + 1, current_index + 1, pattern
                )
            else:
                # If 'D', keep the count and move to the next index
                current_count = self.build_sequence(
                    current_index + 1, current_count, pattern
                )

        self.result.append(str(current_count + 1))

        # Return the next count for the sequence
        return current_count + 1
```
