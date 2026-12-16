[← Back to Dynamic Programming](../../README.md)

# 🧩 #2560 — House Robber IV (Python)

## 📖 Problem Statement

There are several consecutive houses along a street, each of which has some money inside. There is also a robber, who wants to steal money from the homes, but he **refuses to steal from adjacent homes**.

The **capability** of the robber is the maximum amount of money he steals from one house of all the houses he robbed.

You are given an integer array `nums` representing how much money is stashed in each house. More formally, the `i^th` house from the left has `nums[i]` dollars.

You are also given an integer `k`, representing the **minimum** number of houses the robber will steal from. It is always possible to steal at least `k` houses.

Return _the**minimum** capability of the robber out of all the possible ways to steal at least _`k` _houses_.

**Example 1:**
    
    
    **Input:** nums = [2,3,5,9], k = 2
    **Output:** 5
    **Explanation:** 
    There are three ways to rob at least 2 houses:
    - Rob the houses at indices 0 and 2. Capability is max(nums[0], nums[2]) = 5.
    - Rob the houses at indices 0 and 3. Capability is max(nums[0], nums[3]) = 9.
    - Rob the houses at indices 1 and 3. Capability is max(nums[1], nums[3]) = 9.
    Therefore, we return min(5, 9, 9) = 5.
    

**Example 2:**
    
    
    **Input:** nums = [2,7,9,3,1], k = 2
    **Output:** 2
    **Explanation:** There are 7 ways to rob the houses. The way which leads to minimum capability is to rob the house at index 0 and 4. Return max(nums[0], nums[4]) = 2.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^9`
  * `1 <= k <= (nums.length + 1)/2`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2560_HouseRobberIv_Approach1_test.py`](../../../../../../test/python/dp/lc_2560_house_robber_iv/Solution2560_HouseRobberIv_Approach1_test.py) · [`Solution2560_HouseRobberIv_Approach2_test.py`](../../../../../../test/python/dp/lc_2560_house_robber_iv/Solution2560_HouseRobberIv_Approach2_test.py) · [`Solution2560_HouseRobberIv_Approach3_test.py`](../../../../../../test/python/dp/lc_2560_house_robber_iv/Solution2560_HouseRobberIv_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2560_HouseRobberIv_Approach1.py`](./Solution2560_HouseRobberIv_Approach1.py)

```python
class Solution2560_HouseRobberIv_Approach1:
    def minCapability(self, nums, k):
        # Store the maximum nums value in maxReward.
        min_reward, max_reward = 1, max(nums)
        total_houses = len(nums)

        # Use binary search to find the minimum reward possible.
        while min_reward < max_reward:
            mid_reward = (min_reward + max_reward) // 2
            possible_thefts = 0

            index = 0
            while index < total_houses:
                if nums[index] <= mid_reward:
                    possible_thefts += 1
                    index += 2  # Skip the next house to maintain the non-adjacent condition
                else:
                    index += 1

            if possible_thefts >= k:
                max_reward = mid_reward
            else:
                min_reward = mid_reward + 1

        return min_reward
```

### 🐍 Python 2: ✔️ Binary Search | Python | C++ | Java | JS | C# | Go | Swift | Rust | Kotlin — [`Solution2560_HouseRobberIv_Approach2.py`](./Solution2560_HouseRobberIv_Approach2.py)

#### 📝 Explanation

**Intuition**

The robber's capability is defined as the maximum amount of money he steals from one house. We want to minimize this capability while ensuring the robber steals from at least k houses. This is a problem where we can apply **binary search** on the answer.
The key insight is that if the robber can steal from at least k houses with a capability of x, then he can also do so with any capability > x. Conversely, if he cannot steal from k houses with capability x, then he cannot do so with any capability < x. This monotonicity makes the problem suitable for **binary search**.

**Approach**

1. Use binary search on the possible capability values, which range from the minimum to maximum value in the nums array.
2. For each capability value `mid`, check if it's possible to steal at least `k` houses:
   - Create a greedy algorithm: always steal from the current house if its value is ≤ capability, then skip the adjacent house.
    - If we can steal at least `k` houses with this capability, try a lower capability (search in the left half).
    - Otherwise, search in the right half.
3. Return the minimum capability that allows stealing at least `k` houses.
**Complexity**

- Time complexity: `O(n log m)` - where n is the length of nums and m is the maximum value in nums
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: `O(1)`
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/house-robber-iv/solutions/6537473/)_

```python
class Solution2560_HouseRobberIv_Approach2:
    def minCapability(self, nums: List[int], k: int) -> int:
        def can_steal_k_houses(capability):
            count = 0
            i = 0
            while i < len(nums):
                if nums[i] <= capability:
                    count += 1
                    i += 2 
                else:
                    i += 1
            return count >= k

        left, right = min(nums), max(nums)

        while left < right:
            mid = left + (right - left) // 2
            if can_steal_k_houses(mid):
                right = mid
            else:
                left = mid + 1

        return left
```

### 🐍 Python 3: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART  — [`Solution2560_HouseRobberIv_Approach3.py`](./Solution2560_HouseRobberIv_Approach3.py)

#### 📝 Explanation

----

-----

**Intuition**

We are given a list of houses, each with some amount of money, and we can only rob non-adjacent houses. We need to find the **minimum capability** required such that we can rob **at least `k` houses** while ensuring the house we rob does not have more money than our capability.

The key idea is to **binary search** on the capability (maximum money a house can have while still being robbed).

---

**Approach**

1. **Binary Search Setup:**
   - The possible range for capability is `[min(nums), max(nums)]`.
   - The left boundary `left` is the **minimum** house value (since we must rob at least `k` houses).
   - The right boundary `right` is the **maximum** house value (if capability is set to this, we can rob all valid houses).

2. **Binary Search Execution:**
   - Calculate `mid = (left + right) / 2`, treating it as the potential **capability**.
   - Check if we can rob at least `k` houses without breaking the **non-adjacent rule** using `canRob()`.
   - If we can rob `k` houses with `mid` capability, we try a **smaller capability (`right = mid`)**.
   - Otherwise, increase the **capability (`left = mid + 1`)**.

3. **Checking Feasibility (`canRob` function):**
   - Iterate through `nums`, and when `nums[i] ≤ capability`, count it as a **robbed house** and **skip the next house (i += 2)** to maintain the **non-adjacent constraint**.
   - If we rob at least `k` houses, return `true`.

---

**Complexity**

- **Time Complexity:**
  - **Binary search** runs in **O(log M)**, where `M` is the range `[min(nums), max(nums)]`.
  - Checking feasibility (`canRob`) takes **O(N)**.
  - **Total Complexity:** **O(N log M)**.

- **Space Complexity:** **O(1)** (No extra space used apart from variables).

---

-----

 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/house-robber-iv/solutions/6537848/)_

```python
from typing import List

class Solution2560_HouseRobberIv_Approach3:
    def minCapability(self, nums: List[int], k: int) -> int:
        left, right = min(nums), max(nums)

        while left < right:
            mid = (left + right) // 2
            if self.canRob(nums, k, mid):
                right = mid
            else:
                left = mid + 1

        return left

    def canRob(self, nums: List[int], k: int, capability: int) -> bool:
        count, i = 0, 0
        while i < len(nums):
            if nums[i] <= capability:
                count += 1
                i += 2
            else:
                i += 1
            if count >= k:
                return True
        return count >= k
```
