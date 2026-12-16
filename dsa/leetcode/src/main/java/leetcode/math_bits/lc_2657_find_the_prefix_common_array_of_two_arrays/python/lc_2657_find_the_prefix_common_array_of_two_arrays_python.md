[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2657 — Find the Prefix Common Array of Two Arrays (Python)

## 📖 Problem Statement

You are given two **0-indexed** integer**** permutations `A` and `B` of length `n`.

A **prefix common array** of `A` and `B` is an array `C` such that `C[i]` is equal to the count of numbers that are present at or before the index `i` in both `A` and `B`.

Return _the**prefix common array** of _`A` _and_`B`.

A sequence of `n` integers is called a **permutation** if it contains all integers from `1` to `n` exactly once.

**Example 1:**
    
    
    **Input:** A = [1,3,2,4], B = [3,1,2,4]
    **Output:** [0,2,3,4]
    **Explanation:** At i = 0: no number is common, so C[0] = 0.
    At i = 1: 1 and 3 are common in A and B, so C[1] = 2.
    At i = 2: 1, 2, and 3 are common in A and B, so C[2] = 3.
    At i = 3: 1, 2, 3, and 4 are common in A and B, so C[3] = 4.
    

**Example 2:**
    
    
    **Input:** A = [2,3,1], B = [3,1,2]
    **Output:** [0,1,3]
    **Explanation:** At i = 0: no number is common, so C[0] = 0.
    At i = 1: only 3 is common in A and B, so C[1] = 1.
    At i = 2: 1, 2, and 3 are common in A and B, so C[2] = 3.
    

**Constraints:**

  * `1 <= A.length == B.length == n <= 50`
  * `1 <= A[i], B[i] <= n`
  * `It is guaranteed that A and B are both a permutation of n integers.`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2657_FindThePrefixCommonArrayOfTwoArrays_Approach1_test.py`](../../../../../../test/python/math_bits/lc_2657_find_the_prefix_common_array_of_two_arrays/Solution2657_FindThePrefixCommonArrayOfTwoArrays_Approach1_test.py) · [`Solution2657_FindThePrefixCommonArrayOfTwoArrays_Approach2_test.py`](../../../../../../test/python/math_bits/lc_2657_find_the_prefix_common_array_of_two_arrays/Solution2657_FindThePrefixCommonArrayOfTwoArrays_Approach2_test.py) · [`Solution2657_FindThePrefixCommonArrayOfTwoArrays_Approach3_test.py`](../../../../../../test/python/math_bits/lc_2657_find_the_prefix_common_array_of_two_arrays/Solution2657_FindThePrefixCommonArrayOfTwoArrays_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2657_FindThePrefixCommonArrayOfTwoArrays_Approach1.py`](./Solution2657_FindThePrefixCommonArrayOfTwoArrays_Approach1.py)

```python
class Solution2657_FindThePrefixCommonArrayOfTwoArrays_Approach1:
    def findThePrefixCommonArray(self, A: list, B: list) -> list:
        n = len(A)
        prefix_common_array = [0] * n

        # Loop through each index to calculate common elements for each prefix
        for current_index in range(n):
            common_count = 0

            # Compare elements in A and B within the range of current prefix
            for a_index in range(current_index + 1):
                for b_index in range(current_index + 1):

                    # Check if elements match, and count if they do
                    if A[a_index] == B[b_index]:
                        common_count += 1
                        break  # Prevent counting duplicates

            # Store the count of common elements for the current prefix
            prefix_common_array[current_index] = common_count

        # Return the final list with counts of common elements in each prefix
        return prefix_common_array
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2657_FindThePrefixCommonArrayOfTwoArrays_Approach2.py`](./Solution2657_FindThePrefixCommonArrayOfTwoArrays_Approach2.py)

```python
class Solution2657_FindThePrefixCommonArrayOfTwoArrays_Approach2:
    def findThePrefixCommonArray(self, A: List[int], B: List[int]) -> List[int]:
        n = len(A)
        prefix_common_array = [0] * n

        # Initialize sets to store elements from A and B
        elements_in_A, elements_in_B = set(), set()

        # Iterate through the elements of both arrays
        for current_index in range(n):

            # Add current elements from A and B to respective sets
            elements_in_A.add(A[current_index])
            elements_in_B.add(B[current_index])

            common_count = 0

            # Count common elements between the sets
            for element in elements_in_A:
                if element in elements_in_B:
                    common_count += 1

            # Store the count of common elements for the current prefix
            prefix_common_array[current_index] = common_count

        # Return the final array with counts of common elements in each prefix
        return prefix_common_array
```

### 🐍 Python 3: Official Editorial #3 — [`Solution2657_FindThePrefixCommonArrayOfTwoArrays_Approach3.py`](./Solution2657_FindThePrefixCommonArrayOfTwoArrays_Approach3.py)

```python
class Solution2657_FindThePrefixCommonArrayOfTwoArrays_Approach3:
    def findThePrefixCommonArray(self, A: List[int], B: List[int]) -> List[int]:
        n = len(A)
        prefix_common_array = [0 for _ in range(n)]
        frequency = [0 for _ in range(n + 1)]
        common_count = 0

        # Iterate through the elements of both arrays
        for current_index in range(n):

            # Increment frequency of current elements in A and B
            # Check if the element in A has appeared before (common in prefix)
            frequency[A[current_index]] += 1
            if frequency[A[current_index]] == 2:
                common_count += 1

            # Check if the element in B has appeared before (common in prefix)
            frequency[B[current_index]] += 1
            if frequency[B[current_index]] == 2:
                common_count += 1

            # Store the count of common elements for the current prefix
            prefix_common_array[current_index] = common_count

        # Return the final array with counts of common elements in each prefix
        return prefix_common_array
```
