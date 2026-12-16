[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #1248 — Count Number of Nice Subarrays (Python)

## 📖 Problem Statement

Given an array of integers `nums` and an integer `k`. A continuous subarray is called **nice** if there are `k` odd numbers on it.

Return _the number of**nice** sub-arrays_.

**Example 1:**
    
    
    **Input:** nums = [1,1,2,1,1], k = 3
    **Output:** 2
    **Explanation:** The only sub-arrays with 3 odd numbers are [1,1,2,1] and [1,2,1,1].
    

**Example 2:**
    
    
    **Input:** nums = [2,4,6], k = 1
    **Output:** 0
    **Explanation:** There are no odd numbers in the array.
    

**Example 3:**
    
    
    **Input:** nums = [2,2,2,1,2,2,1,2,2,2], k = 2
    **Output:** 16
    

**Constraints:**

  * `1 <= nums.length <= 50000`
  * `1 <= nums[i] <= 10^5`
  * `1 <= k <= nums.length`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1248_CountNumberOfNiceSubarrays_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_1248_count_number_of_nice_subarrays/Solution1248_CountNumberOfNiceSubarrays_Approach1_test.py) · [`Solution1248_CountNumberOfNiceSubarrays_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_1248_count_number_of_nice_subarrays/Solution1248_CountNumberOfNiceSubarrays_Approach2_test.py) · [`Solution1248_CountNumberOfNiceSubarrays_Approach3_test.py`](../../../../../../test/python/two_pointers/lc_1248_count_number_of_nice_subarrays/Solution1248_CountNumberOfNiceSubarrays_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1248_CountNumberOfNiceSubarrays_Approach1.py`](./Solution1248_CountNumberOfNiceSubarrays_Approach1.py)

```python
class Solution1248_CountNumberOfNiceSubarrays_Approach1:
    def numberOfSubarrays(self, nums: List[int], k: int) -> int:
        curr_sum = 0
        subarrays = 0
        prefix_sum = {curr_sum: 1}

        for i in range(len(nums)):
            curr_sum += nums[i] % 2
            # Find subarrays with sum k ending at i
            if curr_sum - k in prefix_sum:
                subarrays = subarrays + prefix_sum[curr_sum - k]
            # Increment the current prefix sum in hashmap
            prefix_sum[curr_sum] = prefix_sum.get(curr_sum, 0) + 1

        return subarrays
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1248_CountNumberOfNiceSubarrays_Approach2.py`](./Solution1248_CountNumberOfNiceSubarrays_Approach2.py)

```python
class Solution1248_CountNumberOfNiceSubarrays_Approach2:
    def numberOfSubarrays(self, nums: List[int], k: int) -> int:
        odd_indices = deque()
        subarrays = 0
        last_popped = -1
        initial_gap = 0

        for i in range(len(nums)):
            # If element is odd, append its index to the deque.
            if nums[i] % 2 == 1:
                odd_indices.append(i)
            # If the number of odd numbers exceeds k, remove the first odd index.
            if len(odd_indices) > k:
                last_popped = odd_indices.popleft()
            # If there are exactly k odd numbers, add the number of even numbers
            # in the beginning of the subarray to the result.
            if len(odd_indices) == k:
                initial_gap = odd_indices[0] - last_popped
                subarrays += initial_gap

        return subarrays
```

### 🐍 Python 3: Official Editorial #3 — [`Solution1248_CountNumberOfNiceSubarrays_Approach3.py`](./Solution1248_CountNumberOfNiceSubarrays_Approach3.py)

```python
class Solution1248_CountNumberOfNiceSubarrays_Approach3:
    def numberOfSubarrays(self, nums: List[int], k: int) -> int:
        subarrays = 0
        initial_gap = 0
        qsize = 0
        start = 0
        for end in range(len(nums)):
            # If current element is odd, increment qsize by 1.
            if nums[end] % 2 == 1:
                qsize += 1
            if qsize == k:
                initial_gap = 0
                # Calculate the number of even elements in the beginning of
                # subarray.
                while qsize == k:
                    qsize -= nums[start] % 2
                    initial_gap += 1
                    start += 1
            subarrays += initial_gap
        return subarrays
```
