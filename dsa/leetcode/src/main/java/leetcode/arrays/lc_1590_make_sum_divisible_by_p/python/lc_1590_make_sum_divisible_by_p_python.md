[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #1590 — Make Sum Divisible by P (Python)

## 📖 Problem Statement

Given an array of positive integers `nums`, remove the **smallest** subarray (possibly **empty**) such that the **sum** of the remaining elements is divisible by `p`. It is **not** allowed to remove the whole array.

Return _the length of the smallest subarray that you need to remove, or_`-1` _if it's impossible_.

A **subarray** is defined as a contiguous block of elements in the array.

**Example 1:**
    
    
    **Input:** nums = [3,1,4,2], p = 6
    **Output:** 1
    **Explanation:** The sum of the elements in nums is 10, which is not divisible by 6. We can remove the subarray [4], and the sum of the remaining elements is 6, which is divisible by 6.
    

**Example 2:**
    
    
    **Input:** nums = [6,3,5,2], p = 9
    **Output:** 2
    **Explanation:** We cannot remove a single element to get a sum divisible by 9. The best way is to remove the subarray [5,2], leaving us with [6,3] with sum 9.
    

**Example 3:**
    
    
    **Input:** nums = [1,2,3], p = 3
    **Output:** 0
    **Explanation:** Here the sum is 6. which is already divisible by 3. Thus we do not need to remove anything.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^9`
  * `1 <= p <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1590_MakeSumDivisibleByP_Approach1_test.py`](../../../../../../test/python/arrays/lc_1590_make_sum_divisible_by_p/Solution1590_MakeSumDivisibleByP_Approach1_test.py) · [`Solution1590_MakeSumDivisibleByP_Approach2_test.py`](../../../../../../test/python/arrays/lc_1590_make_sum_divisible_by_p/Solution1590_MakeSumDivisibleByP_Approach2_test.py) · [`Solution1590_MakeSumDivisibleByP_Approach3_test.py`](../../../../../../test/python/arrays/lc_1590_make_sum_divisible_by_p/Solution1590_MakeSumDivisibleByP_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1590_MakeSumDivisibleByP_Approach1.py`](./Solution1590_MakeSumDivisibleByP_Approach1.py)

```python
class Solution1590_MakeSumDivisibleByP_Approach1:
    def minSubarray(self, nums: List[int], p: int) -> int:
        total_sum = sum(nums)

        # If the total sum is already divisible by p, no subarray needs to be removed
        if total_sum % p == 0:
            return 0

        n = len(nums)
        min_len = n  # Initialize min_len to the size of the array

        # Try removing every possible subarray
        for start in range(n):
            sub_sum = 0
            for end in range(start, n):
                sub_sum += nums[end]  # Calculate the subarray sum

                # Check if removing this subarray makes the remaining sum divisible by p
                remaining_sum = (total_sum - sub_sum) % p

                if remaining_sum == 0:
                    min_len = min(
                        min_len, end - start + 1
                    )  # Update the smallest subarray length

        # If no valid subarray is found, return -1
        return min_len if min_len != n else -1
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1590_MakeSumDivisibleByP_Approach2.py`](./Solution1590_MakeSumDivisibleByP_Approach2.py)

```python
class Solution1590_MakeSumDivisibleByP_Approach2:
    def minSubarray(self, nums: List[int], p: int) -> int:
        n = len(nums)
        total_sum = 0

        # Step 1: Calculate total sum and target remainder
        for num in nums:
            total_sum = (total_sum + num) % p

        target = total_sum % p
        if target == 0:
            return 0  # The array is already divisible by p

        # Step 2: Use a dict to track prefix sum mod p
        mod_map = {
            0: -1
        }  # To handle the case where the whole prefix is the answer
        current_sum = 0
        min_len = n

        # Step 3: Iterate over the array
        for i in range(n):
            current_sum = (current_sum + nums[i]) % p

            # Calculate what we need to remove
            needed = (current_sum - target + p) % p

            # If we have seen the needed remainder, we can consider this subarray
            if needed in mod_map:
                min_len = min(min_len, i - mod_map[needed])

            # Store the current remainder and index
            mod_map[current_sum] = i

        # Step 4: Return result
        return -1 if min_len == n else min_len
```

### 🐍 Python 3: ✅ EXPLAINED ✅ ⚡ C++, JAVA, PYTHON, RUST, JAVASCRIPT⚡ — [`Solution1590_MakeSumDivisibleByP_Approach3.py`](./Solution1590_MakeSumDivisibleByP_Approach3.py)

#### 📝 Explanation

**Code (Explanation Below)**

To make the sum of the array divisible by p, we need to remove the smallest subarray whose sum modulo p is equal to the overall remainder.

1. Compute the total sum of the array and take total % p.
This tells us how much extra remainder needs to be removed. Call this target.

2. If target is zero, the entire array is already divisible by p, so no subarray needs to be removed. Return 0.

3. Use prefix sums modulo p. As you move through the array, maintain prefix = current prefix sum % p.

4. For each prefix, you need an earlier prefix such that:
(current_prefix - earlier_prefix) % p == target
That difference represents the sum of a subarray you can remove.

5. Rearranging gives:
earlier_prefix % p == (current_prefix - target + p) % p.
Compute this value as need.

6. Store all seen prefix values in a hashmap with their earliest indices.
If need is found in the hashmap, compute the length of that removable subarray and update the minimum length.

7. Continue scanning, updating prefix and the hashmap.

8. If no valid removable subarray is found, return -1. Otherwise return the minimum length found.

This approach works in **LINEAR TIME** using a single scan and a map lookup for each position.

_Explanation source: [original post](https://leetcode.com/problems/make-sum-divisible-by-p/solutions/7382334/)_

```python
class Solution1590_MakeSumDivisibleByP_Approach3(object):
    def minSubarray(self, nums, p):
        total = sum(nums)
        target = total % p
        if target == 0:
            return 0

        mp = {0: -1}
        prefix = 0
        res = len(nums)

        for i, x in enumerate(nums):
            prefix = (prefix + x) % p
            need = (prefix - target + p) % p

            if need in mp:
                res = min(res, i - mp[need])

            mp[prefix] = i

        return -1 if res == len(nums) else res
```
