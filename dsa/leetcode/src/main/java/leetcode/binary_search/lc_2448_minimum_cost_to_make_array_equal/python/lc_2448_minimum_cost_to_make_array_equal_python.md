[← Back to Binary Search](../../README.md)

# 🧩 #2448 — Minimum Cost to Make Array Equal (Python)

## 📖 Problem Statement

You are given two **0-indexed** arrays `nums` and `cost` consisting each of `n` **positive** integers.

You can do the following operation **any** number of times:

  * Increase or decrease **any** element of the array `nums` by `1`.



The cost of doing one operation on the `i^th` element is `cost[i]`.

Return _the**minimum** total cost such that all the elements of the array _`nums` _become**equal**_.

**Example 1:**
    
    
    **Input:** nums = [1,3,5,2], cost = [2,3,1,14]
    **Output:** 8
    **Explanation:** We can make all the elements equal to 2 in the following way:
    - Increase the 0^th element one time. The cost is 2.
    - Decrease the 1^st element one time. The cost is 3.
    - Decrease the 2^nd element three times. The cost is 1 + 1 + 1 = 3.
    The total cost is 2 + 3 + 3 = 8.
    It can be shown that we cannot make the array equal with a smaller cost.
    

**Example 2:**
    
    
    **Input:** nums = [2,2,2,2,2], cost = [4,2,8,1,3]
    **Output:** 0
    **Explanation:** All the elements are already equal, so no operations are needed.
    

**Constraints:**

  * `n == nums.length == cost.length`
  * `1 <= n <= 10^5`
  * `1 <= nums[i], cost[i] <= 10^6`
  * Test cases are generated in a way that the output doesn't exceed 2^53-1

---

## 🐍 Python Solutions

**Python tests:** [`Solution2448_MinimumCostToMakeArrayEqual_test.py`](../../../../../../test/python/binary_search/lc_2448_minimum_cost_to_make_array_equal/Solution2448_MinimumCostToMakeArrayEqual_test.py)

### 🐍 Python 1: Greedy approach solution [EXPLAINED] — [`Solution2448_MinimumCostToMakeArrayEqual.py`](./Solution2448_MinimumCostToMakeArrayEqual.py)

#### 📝 Explanation

**Intuition**

Make all elements in the array equal, with the least cost. The cost to change any number depends on how far it is from the target value and the cost associated with each element.

**Approach**

I've used greedy approach in this problem because we want to minimize the cost by choosing the best possible target at each step. The key idea behind a greedy strategy is to make the locally optimal choice at each stage, hoping that these choices lead to a globally optimal solution.

In the case of this problem:

Goal: We need to make all elements in the array equal, but the cost to change each element is different, based on the cost array.
Greedy Choice: At each step, by considering each possible target value (from the smallest to the largest number), we evaluate the total cost of making all numbers equal to that target. We then choose the target that results in the least cost.
By performing binary search over possible target values, we can narrow down the optimal target that minimizes the total cost. This greedy approach ensures that we're always trying to minimize the cost at every step and converge towards the best possible solution efficiently.

In essence, we are trying to make a locally optimal choice (minimizing cost for each possible target) and the combination of these choices leads to the overall optimal solution.

**Complexity**

- Time complexity:
O(n log(max(nums) - min(nums))), where n is the length of the array. Binary search runs in O(log(max(nums) - min(nums))), and for each binary search step, we calculate the cost in O(n) time.

- Space complexity:
The space complexity is O(n), as we store the arrays nums and cost.

_Explanation source: [original post](https://leetcode.com/problems/minimum-cost-to-make-array-equal/solutions/6182998/)_

```python
class Solution2448_MinimumCostToMakeArrayEqual:
    def minCost(self, nums, cost):
        # Function to calculate total cost to make all nums[i] equal to target
        def calculate_cost(target):
            return sum(abs(num - target) * c for num, c in zip(nums, cost))

        # Binary search over the possible target values in range [min(nums), max(nums)]
        left, right = min(nums), max(nums)

        # Perform binary search
        while left < right:
            mid = (left + right) // 2
            left_cost = calculate_cost(mid)
            right_cost = calculate_cost(mid + 1)

            # Narrow the search range based on which cost is smaller
            if left_cost <= right_cost:
                right = mid
            else:
                left = mid + 1

        return calculate_cost(left)
```
