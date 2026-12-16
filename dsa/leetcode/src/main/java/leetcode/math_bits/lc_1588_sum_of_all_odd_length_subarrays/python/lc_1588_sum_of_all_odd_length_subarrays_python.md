[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #1588 — Sum of All Odd Length Subarrays (Python)

## 📖 Problem Statement

Given an array of positive integers `arr`, return _the sum of all possible**odd-length subarrays** of _`arr`.

A **subarray** is a contiguous subsequence of the array.

**Example 1:**
    
    
    **Input:** arr = [1,4,2,5,3]
    **Output:** 58
    **Explanation:** The odd-length subarrays of arr and their sums are:
    [1] = 1
    [4] = 4
    [2] = 2
    [5] = 5
    [3] = 3
    [1,4,2] = 7
    [4,2,5] = 11
    [2,5,3] = 10
    [1,4,2,5,3] = 15
    If we add all these together we get 1 + 4 + 2 + 5 + 3 + 7 + 11 + 10 + 15 = 58

**Example 2:**
    
    
    **Input:** arr = [1,2]
    **Output:** 3
    **Explanation:** There are only 2 subarrays of odd length, [1] and [2]. Their sum is 3.

**Example 3:**
    
    
    **Input:** arr = [10,11,12]
    **Output:** 66
    

**Constraints:**

  * `1 <= arr.length <= 100`
  * `1 <= arr[i] <= 1000`



**Follow up:**

Could you solve this problem in O(n) time complexity?

---

## 🐍 Python Solutions

**Python tests:** [`Solution1588_SumOfAllOddLengthSubarrays_Approach1_test.py`](../../../../../../test/python/math_bits/lc_1588_sum_of_all_odd_length_subarrays/Solution1588_SumOfAllOddLengthSubarrays_Approach1_test.py) · [`Solution1588_SumOfAllOddLengthSubarrays_Approach2_test.py`](../../../../../../test/python/math_bits/lc_1588_sum_of_all_odd_length_subarrays/Solution1588_SumOfAllOddLengthSubarrays_Approach2_test.py) · [`Solution1588_SumOfAllOddLengthSubarrays_Approach3_test.py`](../../../../../../test/python/math_bits/lc_1588_sum_of_all_odd_length_subarrays/Solution1588_SumOfAllOddLengthSubarrays_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1588_SumOfAllOddLengthSubarrays_Approach1.py`](./Solution1588_SumOfAllOddLengthSubarrays_Approach1.py)

```python
class Solution1588_SumOfAllOddLengthSubarrays_Approach1:
    def sumOddLengthSubarrays(self, arr: List[int]) -> int:
        n = len(arr)
        answer = 0

        for left in range(n):
            for right in range(left, n):
                if (right - left + 1) % 2 == 1:
                    current_sum = 0
                    for index in range(left, right + 1):
                        current_sum += arr[index]
                    answer += current_sum

        return answer
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1588_SumOfAllOddLengthSubarrays_Approach2.py`](./Solution1588_SumOfAllOddLengthSubarrays_Approach2.py)

```python
class Solution1588_SumOfAllOddLengthSubarrays_Approach2:
    def sumOddLengthSubarrays(self, arr: List[int]) -> int:
        n = len(arr)
        answer = 0

        for left in range(n):
            current_sum = 0
            for right in range(left, n):
                current_sum += arr[right]
                answer += current_sum if (right - left + 1) % 2 == 1 else 0
        return answer
```

### 🐍 Python 3: Official Editorial #3 — [`Solution1588_SumOfAllOddLengthSubarrays_Approach3.py`](./Solution1588_SumOfAllOddLengthSubarrays_Approach3.py)

```python
class Solution1588_SumOfAllOddLengthSubarrays_Approach3:
    def sumOddLengthSubarrays(self, arr: List[int]) -> int:
        n = len(arr)
        answer = 0

        for i, a in enumerate(arr):
            left, right = i, n - i - 1
            answer += a * (left // 2 + 1) * (right // 2 + 1)
            answer += a * ((left + 1) // 2) * ((right + 1) // 2)
        return answer
```
