[← Back to Dynamic Programming](../../README.md)

# 🧩 #1524 — Number of Sub-arrays With Odd Sum (Python)

## 📖 Problem Statement

Given an array of integers `arr`, return _the number of subarrays with an**odd** sum_.

Since the answer can be very large, return it modulo `10^9 + 7`.

**Example 1:**
    
    
    **Input:** arr = [1,3,5]
    **Output:** 4
    **Explanation:** All subarrays are [[1],[1,3],[1,3,5],[3],[3,5],[5]]
    All sub-arrays sum are [1,4,9,3,8,5].
    Odd sums are [1,9,3,5] so the answer is 4.
    

**Example 2:**
    
    
    **Input:** arr = [2,4,6]
    **Output:** 0
    **Explanation:** All subarrays are [[2],[2,4],[2,4,6],[4],[4,6],[6]]
    All sub-arrays sum are [2,6,12,4,10,6].
    All sub-arrays have even sum and the answer is 0.
    

**Example 3:**
    
    
    **Input:** arr = [1,2,3,4,5,6,7]
    **Output:** 16
    

**Constraints:**

  * `1 <= arr.length <= 10^5`
  * `1 <= arr[i] <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1524_NumberOfSubArraysWithOddSum_Approach1_test.py`](../../../../../../test/python/dp/lc_1524_number_of_sub_arrays_with_odd_sum/Solution1524_NumberOfSubArraysWithOddSum_Approach1_test.py) · [`Solution1524_NumberOfSubArraysWithOddSum_Approach2_test.py`](../../../../../../test/python/dp/lc_1524_number_of_sub_arrays_with_odd_sum/Solution1524_NumberOfSubArraysWithOddSum_Approach2_test.py) · [`Solution1524_NumberOfSubArraysWithOddSum_Approach3_test.py`](../../../../../../test/python/dp/lc_1524_number_of_sub_arrays_with_odd_sum/Solution1524_NumberOfSubArraysWithOddSum_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1524_NumberOfSubArraysWithOddSum_Approach1.py`](./Solution1524_NumberOfSubArraysWithOddSum_Approach1.py)

```python
class Solution1524_NumberOfSubArraysWithOddSum_Approach1:
    def numOfSubarrays(self, arr: List[int]) -> int:
        MOD = 1e9 + 7
        n = len(arr)
        count = 0

        # Generate all possible subarrays
        for start_index in range(n):
            current_sum = 0
            # Iterate through each subarray starting at start_index
            for end_index in range(start_index, n):
                current_sum += arr[end_index]
                # Check if the sum is odd
                if current_sum % 2 != 0:
                    count += 1

        return int(count % MOD)
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1524_NumberOfSubArraysWithOddSum_Approach2.py`](./Solution1524_NumberOfSubArraysWithOddSum_Approach2.py)

```python
class Solution1524_NumberOfSubArraysWithOddSum_Approach2:
    def numOfSubarrays(self, arr: List[int]) -> int:
        MOD = 10**9 + 7
        n = len(arr)

        # dp to track counts for even and odd sum subarrays
        dp = [[0, 0], [0, 0]]

        # Stores the final count of subarrays with an odd sum
        count = dp[1][0]

        for i in range(n):
            # Alternates between 0 and 1 for even/odd index tracking
            idx = i & 1
            # Determines if the current element is odd (1) or even (0)
            parity = arr[i] & 1

            # If the current element is odd, it contributes to odd subarrays
            # If the current element is even, it contributes to even subarrays
            dp[parity][idx] = (1 + dp[0][1 - idx]) % MOD
            dp[1 - parity][idx] = dp[1][1 - idx] % MOD

            # Accumulate the count of odd subarrays
            count = (count + dp[1][idx]) % MOD

        return count
```

### 🐍 Python 3: Official Editorial #3 — [`Solution1524_NumberOfSubArraysWithOddSum_Approach3.py`](./Solution1524_NumberOfSubArraysWithOddSum_Approach3.py)

```python
class Solution1524_NumberOfSubArraysWithOddSum_Approach3:
    def numOfSubarrays(self, arr: List[int]) -> int:
        MOD = 10**9 + 7
        count = prefix_sum = 0
        # even_count starts as 1 since the initial sum (0) is even
        odd_count = 0
        even_count = 1

        for num in arr:
            prefix_sum += num
            # If current prefix sum is even, add the number of odd subarrays
            if prefix_sum % 2 == 0:
                count += odd_count
                even_count += 1
            else:
                # If current prefix sum is odd, add the number of even
                # subarrays
                count += even_count
                odd_count += 1

            count %= MOD  # To handle large results

        return count
```
