[← Back to Dynamic Programming](../../README.md)

# 🧩 #1191 — K-Concatenation Maximum Sum (Python)

## 📖 Problem Statement

Given an integer array `arr` and an integer `k`, modify the array by repeating it `k` times.

For example, if `arr = [1, 2]` and `k = 3 `then the modified array will be `[1, 2, 1, 2, 1, 2]`.

Return the maximum sub-array sum in the modified array. Note that the length of the sub-array can be `0` and its sum in that case is `0`.

As the answer can be very large, return the answer **modulo** `10^9 + 7`.

**Example 1:**

**Input:** arr = [1, 2], k = 3

**Output:** 9

**Explanation:**

The concatenated array is `[1, 2, 1, 2, 1, 2]`.

The maximum-sum subarray is the entire array, with sum 1 + 2 + 1 + 2 + 1 + 2 = 9.

**Example 2:**

**Input:** arr = [1, -2, 1], k = 5

**Output:** 2

**Explanation:**

The concatenated array is `[1, -2, 1, 1, -2, 1, 1, -2, 1, 1, -2, 1, 1, -2, 1]`.

The maximum-sum subarray is `[1, 1]`, formed by the last element of one copy and the first element of the next copy, with sum 1 + 1 = 2.

**Example 3:**

**Input:** arr = [-1, -2], k = 7

**Output:** 0

**Explanation:**

Every element in the concatenated array is negative, so no subarray has a positive sum. Therefore, the maximum possible sum is 0.

**Constraints:**

  * `1 <= arr.length <= 10^5`
  * `1 <= k <= 10^5`
  * `-10^4 <= arr[i] <= 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1191_KConcatenationMaximumSum_test.py`](../../../../../../test/python/dp/lc_1191_k_concatenation_maximum_sum/Solution1191_KConcatenationMaximumSum_test.py)

### 🐍 Python 1: python3 — [`Solution1191_KConcatenationMaximumSum.py`](./Solution1191_KConcatenationMaximumSum.py)

```python
class Solution1191_KConcatenationMaximumSum:
    def kConcatenationMaxSum(self, arr: List[int], k: int) -> int:

        if max(arr)<= 0 : return 0      #             arr = [-5,4,7,-2]
        sm, ct, mx,  = sum(arr), 0, 0   #              sm = 4
                                        # arr.extend(arr) = [-5,4,7,-2,-5,4,7,-2]
        if k > 1: arr.extend(arr)       #   
                                        #    n = [-5, 2, 4, 6,-5, 2, 4, 6]
        for n in arr:                   #   ct = [ 0, 4,11, 9, 4, 8,15,13]
            ct = max(ct + n, 0)         #   mx = [ 0, 4,11,11,11,11,15,15]
            mx = max(mx, ct)            #   
                                        #   15 + (3-2)*4*(3 > 1)*(4 > 0)
                                        #   15 + 1*4 * True*True = 19 <-- return
        return (mx + (k-2) * sm * (k > 1) * (sm > 0)) % 1000000007
```
