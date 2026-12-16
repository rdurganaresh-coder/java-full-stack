[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #1343 — Number of Sub-arrays of Size K and Average Greater than or Equal to Threshold (Python)

## 📖 Problem Statement

Given an array of integers `arr` and two integers `k` and `threshold`, return _the number of sub-arrays of size_`k` _and average greater than or equal to_`threshold`.

**Example 1:**
    
    
    **Input:** arr = [2,2,2,2,5,5,5,8], k = 3, threshold = 4
    **Output:** 3
    **Explanation:** Sub-arrays [2,5,5],[5,5,5] and [5,5,8] have averages 4, 5 and 6 respectively. All other sub-arrays of size 3 have averages less than 4 (the threshold).
    

**Example 2:**
    
    
    **Input:** arr = [11,13,17,23,29,31,7,5,2,3], k = 3, threshold = 5
    **Output:** 6
    **Explanation:** The first 6 sub-arrays of size 3 have averages greater than 5. Note that averages are not integers.
    

**Constraints:**

  * `1 <= arr.length <= 10^5`
  * `1 <= arr[i] <= 10^4`
  * `1 <= k <= arr.length`
  * `0 <= threshold <= 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1343_NumberOfSubArraysOfSizeKAndAverageGreaterThanOrEqualToThresh_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_1343_number_of_sub_arrays_of_size_k_and_average_greater_than_or_equ/Solution1343_NumberOfSubArraysOfSizeKAndAverageGreaterThanOrEqualToThresh_Approach1_test.py) · [`Solution1343_NumberOfSubArraysOfSizeKAndAverageGreaterThanOrEqualToThresh_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_1343_number_of_sub_arrays_of_size_k_and_average_greater_than_or_equ/Solution1343_NumberOfSubArraysOfSizeKAndAverageGreaterThanOrEqualToThresh_Approach2_test.py) · [`Solution1343_NumberOfSubArraysOfSizeKAndAverageGreaterThanOrEqualToThresh_Approach3_test.py`](../../../../../../test/python/two_pointers/lc_1343_number_of_sub_arrays_of_size_k_and_average_greater_than_or_equ/Solution1343_NumberOfSubArraysOfSizeKAndAverageGreaterThanOrEqualToThresh_Approach3_test.py)

### 🐍 Python 1: Python3 | Sliding window🔥 — [`Solution1343_NumberOfSubArraysOfSizeKAndAverageGreaterThanOrEqualToThresh_Approach1.py`](./Solution1343_NumberOfSubArraysOfSizeKAndAverageGreaterThanOrEqualToThresh_Approach1.py)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->
I solved this with a sliding window solution. We initialize `res` to the number of sub-arrays, `total` to the current sum of the 3 numbers. In our iterations, we always add the current value to `total`, we shirnk our window when our current window size is greater than `k`. If the `total / k` is greater or equal to threshold, we update `res` by one. Ohterwise, we just remove the value at the `left` pointer, and increase `left`.

I find this to be fairly easy to do after tons of practice with sliding window. I used to find sliding window difficult, but recently I've been practicing alot and got alot better.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(n)$$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/number-of-sub-arrays-of-size-k-and-average-greater-than-or-equal-to-threshold/solutions/7218791/)_

```python
class Solution1343_NumberOfSubArraysOfSizeKAndAverageGreaterThanOrEqualToThresh_Approach1:
    def numOfSubarrays(self, arr: List[int], k: int, threshold: int) -> int:
        res = 0
        left = 0
        total = 0
        for right in range(len(arr)):
            total += arr[right]
            if right-left+1 == k:
                if total / k >= threshold:
                    res += 1
                total -= arr[left]
                left += 1
        return res
```

### 🐍 Python 2: [Python] Fixed-Size Sliding Window | Time: O(n), Space: O(1) — [`Solution1343_NumberOfSubArraysOfSizeKAndAverageGreaterThanOrEqualToThresh_Approach2.py`](./Solution1343_NumberOfSubArraysOfSizeKAndAverageGreaterThanOrEqualToThresh_Approach2.py)

#### 📝 Explanation

**Intuition**

- Fixed-size sliding window algorithm

**Approach**

- add number to currSum until fixed size window achieved
- Once window is of size k then calculate average.
  - If average is greater than threshold then add count to res.
- Return result

**Complexity**

- Time complexity: O(n)

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/number-of-sub-arrays-of-size-k-and-average-greater-than-or-equal-to-threshold/solutions/6561245/)_

```python
class Solution1343_NumberOfSubArraysOfSizeKAndAverageGreaterThanOrEqualToThresh_Approach2:
    def numOfSubarrays(self, arr: List[int], k: int, threshold: int) -> int:
        l = 0
        res = 0
        currSum = 0

        for r in range(len(arr)):
            currSum += arr[r]

            # expand Window until received size of k 
            if r - l + 1 < k:
                continue

            if currSum / k >= threshold:
                res += 1

            # Shrink Window
            currSum -= arr[l]
            l += 1

        return res
```

### 🐍 Python 3: NeetCode Python — [`Solution1343_NumberOfSubArraysOfSizeKAndAverageGreaterThanOrEqualToThresh_Approach3.py`](./Solution1343_NumberOfSubArraysOfSizeKAndAverageGreaterThanOrEqualToThresh_Approach3.py)

```python
class Solution1343_NumberOfSubArraysOfSizeKAndAverageGreaterThanOrEqualToThresh_Approach3:
    def numOfSubarrays(self, arr: List[int], k: int, threshold: int) -> int:
        res = 0
        curSum = sum(arr[:k-1])

        for L in range(len(arr) - k + 1):
            curSum += arr[L + k - 1]
            if (curSum / k) >= threshold:
                res += 1
            curSum -= arr[L]
        return res
```
