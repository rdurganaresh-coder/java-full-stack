[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2588 — Count the Number of Beautiful Subarrays (Python)

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums`. In one operation, you can:

  * Choose two different indices `i` and `j` such that `0 <= i, j < nums.length`.
  * Choose a non-negative integer `k` such that the `k^th` bit (**0-indexed**) in the binary representation of `nums[i]` and `nums[j]` is `1`.
  * Subtract `2^k` from `nums[i]` and `nums[j]`.



A subarray is **beautiful** if it is possible to make all of its elements equal to `0` after applying the above operation any number of times (including zero).

Return _the number of**beautiful subarrays** in the array_ `nums`.

A subarray is a contiguous **non-empty** sequence of elements within an array.

**Note** : Subarrays where all elements are initially 0 are considered beautiful, as no operation is needed.

**Example 1:**
    
    
    **Input:** nums = [4,3,1,2,4]
    **Output:** 2
    **Explanation:** There are 2 beautiful subarrays in nums: [4,_3,1,2_ ,4] and [_4,3,1,2,4_].
    - We can make all elements in the subarray [3,1,2] equal to 0 in the following way:
      - Choose [_3_ , 1, _2_] and k = 1. Subtract 2^1 from both numbers. The subarray becomes [1, 1, 0].
      - Choose [_1_ , _1_ , 0] and k = 0. Subtract 2^0 from both numbers. The subarray becomes [0, 0, 0].
    - We can make all elements in the subarray [4,3,1,2,4] equal to 0 in the following way:
      - Choose [_4_ , 3, 1, 2, _4_] and k = 2. Subtract 2^2 from both numbers. The subarray becomes [0, 3, 1, 2, 0].
      - Choose [0, _3_ , _1_ , 2, 0] and k = 0. Subtract 2^0 from both numbers. The subarray becomes [0, 2, 0, 2, 0].
      - Choose [0, _2_ , 0, _2_ , 0] and k = 1. Subtract 2^1 from both numbers. The subarray becomes [0, 0, 0, 0, 0].
    

**Example 2:**
    
    
    **Input:** nums = [1,10,4]
    **Output:** 0
    **Explanation:** There are no beautiful subarrays in nums.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `0 <= nums[i] <= 10^6`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2588_CountTheNumberOfBeautifulSubarrays_test.py`](../../../../../../test/python/math_bits/lc_2588_count_the_number_of_beautiful_subarrays/Solution2588_CountTheNumberOfBeautifulSubarrays_test.py)

### 🐍 Python 1: 🚀 Count Beautiful Subarrays using Prefix XOR + HashMap | Java  C++  Python  — [`Solution2588_CountTheNumberOfBeautifulSubarrays.py`](./Solution2588_CountTheNumberOfBeautifulSubarrays.py)

#### 📝 Explanation

**Intuition**

At first glance, checking every subarray would be **O(n²)** — too slow.

The key observation is:

> If two prefix XORs are equal, then the XOR of the subarray between them is **0**.

Why?
Because XOR cancels out:

So if:

Then:

That means instead of checking all subarrays, we just need to **count equal prefix XORs**.

---

**Approach**

1. Use a **HashMap** to store frequency of prefix XOR values.

2. Initialize:

3. Traverse the array:

   * Maintain running XOR → `presum`
   * If `presum` already exists in map:

     * It means we found subarrays with XOR = 0
     * Add its frequency to result
   * Update map with new frequency

4. Return total count

---

**Key Insight**

> “Same XOR again ⇒ everything in between cancels out ⇒ XOR = 0”

---

**Complexity**

* **Time complexity:**
  $$O(n)$$
  (Single pass through array)

* **Space complexity:**
  $$O(n)$$
  (HashMap stores prefix XORs)

---

**Important Note**

Use `long` for `count` ❗
Number of subarrays can be very large and may overflow `int`.

---

This pattern is very common:

* Subarray sum = k → Prefix Sum + HashMap
* Subarray XOR = 0 → Prefix XOR + HashMap

 Same idea, different operation!

---

**If you found this explanation helpful, please consider giving it an upvote ⭐ — it really keeps me motivated to create more beginner-friendly solutions!**

_Explanation source: [original post](https://leetcode.com/problems/count-the-number-of-beautiful-subarrays/solutions/8133748/)_

```python
class Solution2588_CountTheNumberOfBeautifulSubarrays:
    def beautifulSubarrays(self, nums):
        mp = {0: 1}
        presum = 0
        count = 0

        for x in nums:
            presum ^= x

            y = mp.get(presum, 0)
            count += y

            mp[presum] = y + 1

        return count
```
