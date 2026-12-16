[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #1442 — Count Triplets That Can Form Two Arrays of Equal XOR (Python)

## 📖 Problem Statement

Given an array of integers `arr`.

We want to select three indices `i`, `j` and `k` where `(0 <= i < j <= k < arr.length)`.

Let's define `a` and `b` as follows:

  * `a = arr[i] ^ arr[i + 1] ^ ... ^ arr[j - 1]`
  * `b = arr[j] ^ arr[j + 1] ^ ... ^ arr[k]`



Note that **^** denotes the **bitwise-xor** operation.

Return _the number of triplets_ (`i`, `j` and `k`) Where `a == b`.

**Example 1:**
    
    
    **Input:** arr = [2,3,1,6,7]
    **Output:** 4
    **Explanation:** The triplets are (0,1,2), (0,2,2), (2,3,4) and (2,4,4)
    

**Example 2:**
    
    
    **Input:** arr = [1,1,1,1,1]
    **Output:** 10
    

**Constraints:**

  * `1 <= arr.length <= 300`
  * `1 <= arr[i] <= 10^8`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1442_CountTripletsThatCanFormTwoArraysOfEqualXor_Approach1_test.py`](../../../../../../test/python/math_bits/lc_1442_count_triplets_that_can_form_two_arrays_of_equal_xor/Solution1442_CountTripletsThatCanFormTwoArraysOfEqualXor_Approach1_test.py) · [`Solution1442_CountTripletsThatCanFormTwoArraysOfEqualXor_Approach2_test.py`](../../../../../../test/python/math_bits/lc_1442_count_triplets_that_can_form_two_arrays_of_equal_xor/Solution1442_CountTripletsThatCanFormTwoArraysOfEqualXor_Approach2_test.py) · [`Solution1442_CountTripletsThatCanFormTwoArraysOfEqualXor_Approach3_test.py`](../../../../../../test/python/math_bits/lc_1442_count_triplets_that_can_form_two_arrays_of_equal_xor/Solution1442_CountTripletsThatCanFormTwoArraysOfEqualXor_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1442_CountTripletsThatCanFormTwoArraysOfEqualXor_Approach1.py`](./Solution1442_CountTripletsThatCanFormTwoArraysOfEqualXor_Approach1.py)

```python
class Solution1442_CountTripletsThatCanFormTwoArraysOfEqualXor_Approach1:
    def countTriplets(self, arr: List[int]) -> int:
        count = 0

        # Iterate over each possible starting index i
        for start in range(len(arr) - 1):
            # Initialize XOR value for the subarray from start to mid-1
            xor_A = 0

            # Iterate over each possible middle index j
            for mid in range(start + 1, len(arr)):
                # Update xor_A to include arr[mid - 1]
                xor_A ^= arr[mid - 1]

                # Initialize XOR value for the subarray from mid to end
                xor_B = 0

                # Iterate over each possible ending index k (starting from mid)
                for end in range(mid, len(arr)):
                    # Update xor_B to include arr[end]
                    xor_B ^= arr[end]

                    # found a valid triplet (start, mid, end)
                    if xor_A == xor_B:
                        count += 1

        return count
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1442_CountTripletsThatCanFormTwoArraysOfEqualXor_Approach2.py`](./Solution1442_CountTripletsThatCanFormTwoArraysOfEqualXor_Approach2.py)

```python
class Solution1442_CountTripletsThatCanFormTwoArraysOfEqualXor_Approach2:
    def countTriplets(self, arr: List[int]) -> int:
        prefix_XOR = [0] + arr[:]
        size = len(prefix_XOR)

        # Perform XOR on consecutive elements in the modified array
        for i in range(1, size):
            prefix_XOR[i] ^= prefix_XOR[i - 1]

        count = 0

        # Iterate through the modified array to count triplets
        for start in range(size):
            for end in range(start + 1, size):
                if prefix_XOR[start] == prefix_XOR[end]:
                    # Increment the result by the count of valid triplets
                    count += end - start - 1

        return count
```

### 🐍 Python 3: Official Editorial #3 — [`Solution1442_CountTripletsThatCanFormTwoArraysOfEqualXor_Approach3.py`](./Solution1442_CountTripletsThatCanFormTwoArraysOfEqualXor_Approach3.py)

```python
class Solution1442_CountTripletsThatCanFormTwoArraysOfEqualXor_Approach3:
    def countTriplets(self, arr: List[int]) -> int:
        prefix_XOR = [0] + arr
        size = len(prefix_XOR)
        count = 0

        # Performing XOR operation on the array elements
        for i in range(1, size):
            prefix_XOR[i] ^= prefix_XOR[i - 1]

        # Dictionaries to store counts and totals of XOR values encountered
        count_map = defaultdict(int)
        total_map = defaultdict(int)

        # Iterating through the array
        for i in range(size):
            # Calculating contribution of current element to the result
            count += (
                count_map[prefix_XOR[i]] * (i - 1) - total_map[prefix_XOR[i]]
            )

            # Updating total count of current XOR value
            total_map[prefix_XOR[i]] += i
            count_map[prefix_XOR[i]] += 1

        return count
```
