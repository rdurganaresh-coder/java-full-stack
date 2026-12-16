[← Back to Binary Search](../../README.md)

# 🧩 #209 — Minimum Size Subarray Sum (Python)

## 📖 Problem Statement

Given an array of positive integers `nums` and a positive integer `target`, return _the**minimal length** of a __subarray_ _whose sum is greater than or equal to_ `target`. If there is no such subarray, return `0` instead.

**Example 1:**
    
    
    **Input:** target = 7, nums = [2,3,1,2,4,3]
    **Output:** 2
    **Explanation:** The subarray [4,3] has the minimal length under the problem constraint.
    

**Example 2:**
    
    
    **Input:** target = 4, nums = [1,4,4]
    **Output:** 1
    

**Example 3:**
    
    
    **Input:** target = 11, nums = [1,1,1,1,1,1,1,1]
    **Output:** 0
    

**Constraints:**

  * `1 <= target <= 10^9`
  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^4`



**Follow up:** If you have figured out the `O(n)` solution, try coding another solution of which the time complexity is `O(n log(n))`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0209_MinimumSizeSubarraySum_Approach1_test.py`](../../../../../../test/python/binary_search/lc_0209_minimum_size_subarray_sum/Solution0209_MinimumSizeSubarraySum_Approach1_test.py) · [`Solution0209_MinimumSizeSubarraySum_Approach2_test.py`](../../../../../../test/python/binary_search/lc_0209_minimum_size_subarray_sum/Solution0209_MinimumSizeSubarraySum_Approach2_test.py) · [`Solution0209_MinimumSizeSubarraySum_Approach3_test.py`](../../../../../../test/python/binary_search/lc_0209_minimum_size_subarray_sum/Solution0209_MinimumSizeSubarraySum_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0209_MinimumSizeSubarraySum_Approach1.py`](./Solution0209_MinimumSizeSubarraySum_Approach1.py)

```python
class Solution0209_MinimumSizeSubarraySum_Approach1:
    def minSubArrayLen(self, target: int, nums: List[int]) -> int:
        left = 0
        right = 0
        sumOfCurrentWindow = 0
        res = float('inf')

        for right in range(0, len(nums)):
            sumOfCurrentWindow += nums[right]

            while sumOfCurrentWindow >= target:
                res = min(res, right - left + 1)
                sumOfCurrentWindow -= nums[left]
                left += 1

        return res if res != float('inf') else 0
```

### 🐍 Python 2: 【Video】Sliding Window Solution — [`Solution0209_MinimumSizeSubarraySum_Approach2.py`](./Solution0209_MinimumSizeSubarraySum_Approach2.py)

#### 📝 Explanation

**Intuition**

Using Sliding Window

**Solution Video**

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Approach**

We need to find minimum length of subarray whose sum is greater than or equal to target, so let's create a left pointer and a right pointer.

`cur_sum` is total number of between left and right.
`min_len` is current minimum length of subarray which is a return value.

Basically, we iterate through all numbers one by one with the `right` pointer and add a right number to `cur_sum`.

First of all, we find `2` at index `0`.

Next, check

If we meet the condition, it's time to compare current length with `min_len`.

But currently

Just move right to next.

Now we meet `cur_sum >= target`. It's time to compare current length with `min_len`

---

- Why did we set inf to `min_len`?

That's because any number greater than target could be the first answer. If we find only one length, that should be return value, so we need to keep the first length we found.

---

`cur_sum` is greater than target. Before we move next, we should reduce numbers from `cur_sum`, because if we add some number, length of the current range will expand. That is definitely not answer. That's why we make the current range short.

Move `left` to next, but don't forget to subtract `2`(= index 0) from `cur_sum`, because when `left` pointer moves to index `1`, `2`(= index 0) should be out of bounds of current range between `left` and `right`.

Subtract `2` from `cur_sum`

Move next,

cur_sum is `10`. Let's shorten the range.

still `7`. we should check length of current array.

Move `right` pointer next.
`
cur_sum is `9`. Let's shorten the range.

Then finish iteration.

Be careful, if you reach `return`, that means there is no suitable subarray. In this case return 0

---

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Step by Step Algorithm**

**Step 1: Initialize Variables**

- `min_len`: Tracks the smallest subarray length found. Initially set to infinity (`float("inf")`) to represent an impossibly large number.
- `left`: The left boundary of the sliding window, initialized to 0.
- `cur_sum`: Accumulates the sum of the current subarray, starting at 0.

**Step 2: Loop Through the Array (Right Boundary)**

The `for` loop iterates through each element of `nums` using `right` as the index (representing the right boundary of the sliding window). During each iteration, the value at `nums[right]` is added to `cur_sum`.

**Step 3: Shrink the Window While Sum Exceeds Target**

This `while` loop checks if the current sum (`cur_sum`) is greater than or equal to the `target`. If so, it means the current subarray from `left` to `right` has a valid sum, and we will try to reduce the window size to find the smallest possible valid subarray.

**Step 4: Update Minimum Length**

If the current subarray length (from `left` to `right`) is smaller than the previously recorded `min_len`, we update `min_len` to this new value.

**Step 5: Adjust the Left Boundary**

After updating the minimum length, we move the left boundary of the window to the right by incrementing `left` and subtracting the value of `nums[left]` from `cur_sum`. This process shrinks the window to potentially find a smaller valid subarray.

**Step 6: Return the Result**

Finally, if `min_len` was updated from its initial value of infinity, the function returns `min_len`. If it wasn't updated, meaning no valid subarray was found, the function returns `0`.

This algorithm efficiently finds the minimum length of a subarray with a sum greater than or equal to `target` using a sliding window technique.

---

**⭐️ Subscribe URL**

**⭐️ Related question**

**76 - Minimum Window Substring**

_Explanation source: [original post](https://leetcode.com/problems/minimum-size-subarray-sum/solutions/6743935/)_

```python
class Solution0209_MinimumSizeSubarraySum_Approach2:
    def minSubArrayLen(self, target: int, nums: List[int]) -> int:
        min_len = float("inf")
        left = 0
        cur_sum = 0

        for right in range(len(nums)):
            cur_sum += nums[right]

            while cur_sum >= target:
                if right - left + 1 < min_len:
                    min_len = right - left + 1
                cur_sum -= nums[left]
                left += 1

        return min_len if min_len != float("inf") else 0
```

### 🐍 Python 3: Easy Approach || Beats 100 % || Sliding Window — [`Solution0209_MinimumSizeSubarraySum_Approach3.py`](./Solution0209_MinimumSizeSubarraySum_Approach3.py)

```python
class Solution0209_MinimumSizeSubarraySum_Approach3:
    def minSubArrayLen(self, target: int, nums: List[int]) -> int:
        l, s, m = 0, 0, float('inf')
        for r in range(len(nums)):
            s += nums[r]
            while s >= target:
                m = min(m, r - l + 1)
                s -= nums[l]
                l += 1
        return 0 if m == float('inf') else m
```
