[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #1852 — Distinct Numbers in Each Subarray (Python)

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/distinct-numbers-in-each-subarray/)._

---

## 🐍 Python Solutions

**Python tests:** [`Solution1852_DistinctNumbersInEachSubarray_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_1852_distinct_numbers_in_each_subarray/Solution1852_DistinctNumbersInEachSubarray_Approach1_test.py) · [`Solution1852_DistinctNumbersInEachSubarray_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_1852_distinct_numbers_in_each_subarray/Solution1852_DistinctNumbersInEachSubarray_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1852_DistinctNumbersInEachSubarray_Approach1.py`](./Solution1852_DistinctNumbersInEachSubarray_Approach1.py)

```python
class Solution1852_DistinctNumbersInEachSubarray_Approach1:
    def distinctNumbers(self, nums: List[int], k: int) -> List[int]:
        len_nums = len(nums)
        answer = [0] * (len_nums - k + 1)

        # Track frequency of numbers in current window
        freq = {}

        # Process first window
        for num in nums[:k]:
            freq[num] = freq.get(num, 0) + 1
        answer[0] = len(freq)

        # Slide window and update counts
        for pos in range(k, len_nums):
            # Remove leftmost element
            left = nums[pos - k]
            freq[left] -= 1
            if freq[left] == 0:
                del freq[left]

            # Add rightmost element
            right = nums[pos]
            freq[right] = freq.get(right, 0) + 1

            answer[pos - k + 1] = len(freq)

        return answer
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1852_DistinctNumbersInEachSubarray_Approach2.py`](./Solution1852_DistinctNumbersInEachSubarray_Approach2.py)

```python
class Solution1852_DistinctNumbersInEachSubarray_Approach2:
    def distinctNumbers(self, nums: List[int], k: int) -> List[int]:
        # Find the maximum value in nums
        max_value = max(nums)

        # Create a frequency array based on the maximum value
        freq = [0] * (max_value + 1)
        distinct = 0
        answer = []

        for pos in range(len(nums)):
            # Add new number
            freq[nums[pos]] += 1
            if freq[nums[pos]] == 1:
                distinct += 1

            # Remove old number
            if pos >= k:
                freq[nums[pos - k]] -= 1
                if freq[nums[pos - k]] == 0:
                    distinct -= 1

            # Store result for complete window
            if pos + 1 >= k:
                answer.append(distinct)

        return answer
```
