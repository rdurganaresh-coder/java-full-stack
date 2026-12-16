[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #16 — 3Sum Closest (Python)

## 📖 Problem Statement

You are given an integer array `nums` of length `n` and an integer `target`.

Find three integers at **distinct indices** in `nums` such that the sum is **closest** to `target`.

Return the sum of the three integers.

You may assume that each input would have **exactly** one solution.

**Example 1:**
    
    
    **Input:** nums = [-1,2,1,-4], target = 1
    **Output:** 2
    **Explanation:** The sum that is closest to the target is 2. (-1 + 2 + 1 = 2).
    

**Example 2:**
    
    
    **Input:** nums = [0,0,0], target = 1
    **Output:** 0
    **Explanation:** The sum that is closest to the target is 0. (0 + 0 + 0 = 0).
    

**Constraints:**

  * `3 <= nums.length <= 500`
  * `-1000 <= nums[i] <= 1000`
  * `-10^4 <= target <= 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0016_Problem3sumClosest_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_0016_3sum_closest/Solution0016_Problem3sumClosest_Approach1_test.py) · [`Solution0016_Problem3sumClosest_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_0016_3sum_closest/Solution0016_Problem3sumClosest_Approach2_test.py) · [`Solution0016_Problem3sumClosest_Approach3_test.py`](../../../../../../test/python/two_pointers/lc_0016_3sum_closest/Solution0016_Problem3sumClosest_Approach3_test.py)

### 🐍 Python 1: [Using Two Pointer🔥] | Easiest Explanation and Code🚀 | Java, Python, C++, JavaScript — [`Solution0016_Problem3sumClosest_Approach1.py`](./Solution0016_Problem3sumClosest_Approach1.py)

#### 📝 Explanation

**💡 Intuition**

We want the sum of three numbers closest to the target. Sorting the array allows us to use the **two-pointer** technique for efficient scanning, similar to the 3Sum problem, while always tracking the closest sum found so far.

---

**🛠️ Approach**

1. **Sort the array** to simplify two-pointer usage.
2. Fix the first element using index `i`, and apply two pointers:
   - `left = i + 1`
   - `right = n - 1`
3. At each iteration, calculate `sum = nums[i] + nums[left] + nums[right]`.
4. If it's closer to the target than the current best result, update the result.
5. Return immediately if exact target is found.

---

**⏱️ Complexity**

- **Time complexity:** $$O(n^2)$$
- **Space complexity:** $$O(1)$$

---

---

**✅ Code**

`

_Explanation source: [original post](https://leetcode.com/problems/3sum-closest/solutions/6830683/)_

```python
class Solution0016_Problem3sumClosest_Approach1:
    def threeSumClosest(self, nums: List[int], target: int) -> int:
        nums.sort()
        result = nums[0] + nums[1] + nums[2]

        for i in range(len(nums) - 2):
            left, right = i + 1, len(nums) - 1

            while left < right:
                total = nums[i] + nums[left] + nums[right]

                if abs(target - total) < abs(target - result):
                    result = total

                if total == target:
                    return target
                elif total < target:
                    left += 1
                else:
                    right -= 1

        return result
```

### 🐍 Python 2: Recursive KSumClosest: Clean and Reusable Python Logic — [`Solution0016_Problem3sumClosest_Approach2.py`](./Solution0016_Problem3sumClosest_Approach2.py)

```python
class Solution0016_Problem3sumClosest_Approach2:
    def threeSumClosest(self, nums: List[int], target: int) -> int:
        nums.sort()
        return self.KSumClosest(nums, 3, target)

    def KSumClosest(self, nums: List[int], k: int, target: int) -> int:
        N = len(nums)
        if N == k:
            return sum(nums[:k])

        # target too small
        current = sum(nums[:k])
        if current >= target:
            return current

        # target too big
        current = sum(nums[-k:])
        if current <= target:
            return current

        if k == 1:
            return min([(x, abs(target - x)) for x in nums], key = lambda x: x[1])[0]

        closest = sum(nums[:k])
        for i, x in enumerate(nums[:-k+1]):
            if i>0 and x == nums[i-1]:
                continue
            current = self.KSumClosest(nums[i+1:], k-1, target - x) + x
            if abs(target - current) < abs(target - closest):
                if current == target:
                    return target
                else:
                    closest = current

        return closest
```

### 🐍 Python 3: NeetCode Python — [`Solution0016_Problem3sumClosest_Approach3.py`](./Solution0016_Problem3sumClosest_Approach3.py)

```python
class Solution0016_Problem3sumClosest_Approach3:
    def threeSumClosest(self, nums: List[int], target: int) -> int:

        nums.sort()
        best = float('inf')
        
        for i in range(len(nums) - 2):
            
            val = nums[i]
            left = i + 1
            right = len(nums) - 1
            
            while left < right:
                
                currentGap = abs(target - (val + nums[left] + nums[right]))
                
                if abs(best - target) > currentGap:
                    best = val + nums[left] + nums[right]
                if val + nums[left] + nums[right] < target:
                    left += 1
                elif val + nums[left] + nums[right] > target:
                    right -= 1
                else: #closest it can get 
                    return target                
                
        return best
```
