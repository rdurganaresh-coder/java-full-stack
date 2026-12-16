[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #2090 — K Radius Subarray Averages (Python)

## 📖 Problem Statement

You are given a **0-indexed** array `nums` of `n` integers, and an integer `k`.

The **k-radius average** for a subarray of `nums` **centered** at some index `i` with the **radius** `k` is the average of **all** elements in `nums` between the indices `i - k` and `i + k` (**inclusive**). If there are less than `k` elements before **or** after the index `i`, then the **k-radius average** is `-1`.

Build and return _an array_`avgs` _of length_`n` _where_`avgs[i]`_is the**k-radius average** for the subarray centered at index _`i`.

The **average** of `x` elements is the sum of the `x` elements divided by `x`, using **integer division**. The integer division truncates toward zero, which means losing its fractional part.

  * For example, the average of four elements `2`, `3`, `1`, and `5` is `(2 + 3 + 1 + 5) / 4 = 11 / 4 = 2.75`, which truncates to `2`.



**Example 1:**

![](../java/images/lc_2090_k_radius_subarray_averages_img1.png)
    
    
    **Input:** nums = [7,4,3,9,1,8,5,2,6], k = 3
    **Output:** [-1,-1,-1,5,4,4,-1,-1,-1]
    **Explanation:**
    - avg[0], avg[1], and avg[2] are -1 because there are less than k elements **before** each index.
    - The sum of the subarray centered at index 3 with radius 3 is: 7 + 4 + 3 + 9 + 1 + 8 + 5 = 37.
      Using **integer division** , avg[3] = 37 / 7 = 5.
    - For the subarray centered at index 4, avg[4] = (4 + 3 + 9 + 1 + 8 + 5 + 2) / 7 = 4.
    - For the subarray centered at index 5, avg[5] = (3 + 9 + 1 + 8 + 5 + 2 + 6) / 7 = 4.
    - avg[6], avg[7], and avg[8] are -1 because there are less than k elements **after** each index.
    

**Example 2:**
    
    
    **Input:** nums = [100000], k = 0
    **Output:** [100000]
    **Explanation:**
    - The sum of the subarray centered at index 0 with radius 0 is: 100000.
      avg[0] = 100000 / 1 = 100000.
    

**Example 3:**
    
    
    **Input:** nums = [8], k = 100000
    **Output:** [-1]
    **Explanation:** 
    - avg[0] is -1 because there are less than k elements before and after index 0.
    

**Constraints:**

  * `n == nums.length`
  * `1 <= n <= 10^5`
  * `0 <= nums[i], k <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2090_KRadiusSubarrayAverages_test.py`](../../../../../../test/python/two_pointers/lc_2090_k_radius_subarray_averages/Solution2090_KRadiusSubarrayAverages_test.py)

### 🐍 Python 1: w Explanation||C++/Python/C solutions Sliding Window|| Beats 98.25% — [`Solution2090_KRadiusSubarrayAverages.py`](./Solution2090_KRadiusSubarrayAverages.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
This function calculates sliding window averages for a given input vector nums and window size k. It first checks if there are enough elements in the input vector to form a valid window. If not, it returns a vector with all elements set to -1. If there are enough elements, it proceeds to calculate the sliding window averages.

**Approach**

<!-- Describe your approach to solving the problem. -->
Please turn english subtitles if neccessary
To calculate the averages, the code initializes a vector avg of the same size as the input vector, with all elements initially set to -1.

It uses a loop to iterate over the input vector, summing up the first 2 * k + 1 elements. It then calculates the average of these elements and stores it in the avg vector at the index k, representing the center of the window.

Next, the code enters another loop that starts from k + 1 and iterates until n - k - 1, where n is the size of the input vector.

Within this loop, it updates the sum by subtracting the element that moved out of the window (at index i - k - 1) and adding the element that enters the window (at index k + i). It then calculates the average based on the updated sum and stores it in the avg vector at the current index i.

Finally, the function returns the avg vector, which contains the sliding window averages for each position in the input vector.

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(n)$$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(1)$$
**Code Runtime 229 ms Beats 94.77%**

**Python solution**

**C solution**

_Explanation source: [original post](https://leetcode.com/problems/k-radius-subarray-averages/solutions/3658985/)_

```python
class Solution2090_KRadiusSubarrayAverages:
    def getAverages(self, nums: List[int], k: int) -> List[int]:
        n=len(nums)
        avg=[-1]*n
        k2_1=2*k+1
        if k2_1>n: return avg
        # wsum=sum(nums[0:k2_1])
        wsum=0
        for x in nums[0:k2_1]:
            wsum+=x
        # Can replace by sum()
        avg[k]=wsum//k2_1
        for i in range(k+1, n-k):
            wsum+=nums[k+i]-nums[i-k-1]
            avg[i]=wsum//k2_1
        return avg
```
