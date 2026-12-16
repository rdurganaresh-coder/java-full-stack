[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #560 — Subarray Sum Equals K (Python)

## 📖 Problem Statement

Given an array of integers `nums` and an integer `k`, return _the total number of subarrays whose sum equals to_ `k`.

A subarray is a contiguous **non-empty** sequence of elements within an array.

**Example 1:**
    
    
    **Input:** nums = [1,1,1], k = 2
    **Output:** 2
    

**Example 2:**
    
    
    **Input:** nums = [1,2,3], k = 3
    **Output:** 2
    

**Constraints:**

  * `1 <= nums.length <= 2 * 10^4`
  * `-1000 <= nums[i] <= 1000`
  * `-10^7 <= k <= 10^7`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0560_SubarraySumEqualsK_Approach1_test.py`](../../../../../../test/python/arrays/lc_0560_subarray_sum_equals_k/Solution0560_SubarraySumEqualsK_Approach1_test.py) · [`Solution0560_SubarraySumEqualsK_Approach2_test.py`](../../../../../../test/python/arrays/lc_0560_subarray_sum_equals_k/Solution0560_SubarraySumEqualsK_Approach2_test.py) · [`Solution0560_SubarraySumEqualsK_Approach3_test.py`](../../../../../../test/python/arrays/lc_0560_subarray_sum_equals_k/Solution0560_SubarraySumEqualsK_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0560_SubarraySumEqualsK_Approach1.py`](./Solution0560_SubarraySumEqualsK_Approach1.py)

```python
class Solution0560_SubarraySumEqualsK_Approach1:
    def subarraySum(self, nums: List[int], k: int) -> int:
        curr_sum = 0
        prefix_sum_freq = Counter({0: 1})
        total_valid_subarray = 0

        for elem in nums:
            curr_sum += elem
            total_valid_subarray += prefix_sum_freq[curr_sum - k]
            prefix_sum_freq[curr_sum] += 1

        return total_valid_subarray
```

### 🐍 Python 2: Adding number of current total - k — [`Solution0560_SubarraySumEqualsK_Approach2.py`](./Solution0560_SubarraySumEqualsK_Approach2.py)

#### 📝 Explanation

**Intuition**

total - k is a key point.

**Solution Video**

**I explain the topic while drawing, so I believe the video is very easy to follow.**

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Approach**

A subarray is a contiguous non-empty sequence of elements within an array.

If we can find one of subarrays from beginning, that is an easy case. For example,

In this case, we find 1 at index `0`.

But how about this?

That is wrong answer. We have a subarray with a sum of `7`(= `[2,5]`).

**We need to find two types of subarrays: one that starts at index 0 and another that starts somewhere in the middle of the array.**

Since we can’t change the positions of the numbers in the subarray, let’s go through all the subarrays we can form by iterating from index `0`.

Let's foucs on `[1,1,2,5]`.

The reason `[2,5]` is the answer is because `2 + 5 = 7`. So, to create the target k (=`7`) from the current total (=`9`), we need to subtract `2`. In other words, the number of subarrays with a total equal to `total - k` corresponds to the number of subarrays that sum up to k (=`7`).

For example,

Look at all subarray above. We have `[1,1]` which is total `2`. That's why if we subtract `[1,1]` from `[1,1,2,5]`, we can create `[2,5]`. That means number of total `2` subarray should be answer in this case.

To understand the algorithm deeply, let's change the array like this.

In this case, all subarrays should be

When we create `[1,1,-1,1,2,5]`, we have two subarrays with total `2`(`total - k`), so if we subtract `[1,1]` and `[1,1,-1,1]` from `[1,1,-1,1,2,5]`, we can create subarrays with total `7`.

**In this case, the number of subarrays with a total of 7 should match the number of subarrays with a total of 2.**

This algorithm needs to have total of subarray and frequency of the total. We will use `HashMap`. **Key is total and value is frequency.**

One important is that we initialize the `HashMap` with `{0:1}`. Look at the first example.

In this case, HashMap works like this.

Every time we calculate `total - k` and search for the `HashMap`. When current subarray is `[1,1]`, that is one of target subarray. In this case,

If we don't have {0:1} in `HashMap`, we can't add `1` to return value. Or we need to deal with the situation(extra code).

---

---

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

---

Thank you for reading my post.

**⭐️ Subscribe URL**

**⭐️ Related Video**

**209 Minimum Size Subarray Sum**

_Explanation source: [original post](https://leetcode.com/problems/subarray-sum-equals-k/solutions/6156695/)_

```python
class Solution0560_SubarraySumEqualsK_Approach2:
    def subarraySum(self, nums: List[int], k: int) -> int:
        sub_num = {0:1}
        total = count = 0

        for n in nums:
            total += n

            if total - k in sub_num:
                count += sub_num[total-k]

            sub_num[total] = 1 + sub_num.get(total, 0)

        return count
```

### 🐍 Python 3: NeetCode Python — [`Solution0560_SubarraySumEqualsK_Approach3.py`](./Solution0560_SubarraySumEqualsK_Approach3.py)

```python
class Solution0560_SubarraySumEqualsK_Approach3:
    def subarraySum(self, nums: List[int], k: int) -> int:
        count = 0
        sum = 0
        dic = {}
        dic[0] = 1
        for i in range(len(nums)):
            sum += nums[i]
            if sum-k in dic:
                count += dic[sum-k]
            dic[sum] = dic.get(sum, 0)+1
        return count

# Time Complexity :
#     O(N) -> Where N is the size of the array and we are iterating over the array once

# Space Complexity:
#     O(N) -> Creating a hashmap/dictionary
```
