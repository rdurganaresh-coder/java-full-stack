[← Back to Dynamic Programming](../../README.md)

# 🧩 #53 — Maximum Subarray (Python)

## 📖 Problem Statement

Given an integer array `nums`, find the subarray with the largest sum, and return _its sum_.

**Example 1:**
    
    
    **Input:** nums = [-2,1,-3,4,-1,2,1,-5,4]
    **Output:** 6
    **Explanation:** The subarray [4,-1,2,1] has the largest sum 6.
    

**Example 2:**
    
    
    **Input:** nums = [1]
    **Output:** 1
    **Explanation:** The subarray [1] has the largest sum 1.
    

**Example 3:**
    
    
    **Input:** nums = [5,4,-1,7,8]
    **Output:** 23
    **Explanation:** The subarray [5,4,-1,7,8] has the largest sum 23.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `-10^4 <= nums[i] <= 10^4`



**Follow up:** If you have figured out the `O(n)` solution, try coding another solution using the **divide and conquer** approach, which is more subtle.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0053_MaximumSubarray_Approach1_test.py`](../../../../../../test/python/dp/lc_0053_maximum_subarray/Solution0053_MaximumSubarray_Approach1_test.py) · [`Solution0053_MaximumSubarray_Approach2_test.py`](../../../../../../test/python/dp/lc_0053_maximum_subarray/Solution0053_MaximumSubarray_Approach2_test.py)

### 🐍 Python 1: 【Video】Simple Solution — [`Solution0053_MaximumSubarray_Approach1.py`](./Solution0053_MaximumSubarray_Approach1.py)

#### 📝 Explanation

**Solution Video Link**

**[⭐️ 53. Maximum Subarray video is available from here](https://youtu.be/xV8vFEcLBCE)**

**You can understand my solution with visualization and I have more +450 videos including System Design for technical interviews. Check it out!!**

Thank you for your support!

---

How I Studied LeetCode as a Beginner (That Actually Worked)
**[⭐️ How to Use LeetCode Effectively video is available from here](https://youtu.be/bU_dXCOWHls)**

---

---

Thank you for reading my post.

**⭐️ Subscribe URL**

---

**Related Video**

**[⭐️ 152. Maximum Product Subarray video is available from here](https://youtu.be/b_8pqvT0pdE)**

_Explanation source: [original post](https://leetcode.com/problems/maximum-subarray/solutions/6075383/)_

```python
class Solution0053_MaximumSubarray_Approach1:
    def maxSubArray(self, nums: List[int]) -> int:            
        res = nums[0]
        total = 0

        for n in nums:
            if total < 0:
                total = 0

            total += n
            res = max(res, total)

        return res
```

### 🐍 Python 2: NeetCode Python — [`Solution0053_MaximumSubarray_Approach2.py`](./Solution0053_MaximumSubarray_Approach2.py)

```python
class Solution0053_MaximumSubarray_Approach2:
    def maxSubArray(self, nums: List[int]) -> int:
        res = nums[0]

        total = 0
        for n in nums:
            total += n
            res = max(res, total)
            if total < 0:
                total = 0
        return res
```
