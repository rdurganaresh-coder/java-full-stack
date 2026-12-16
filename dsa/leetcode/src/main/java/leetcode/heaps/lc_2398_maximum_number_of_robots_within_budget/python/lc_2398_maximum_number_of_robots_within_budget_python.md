[← Back to Heaps & Priority Queues](../../README.md)

# 🧩 #2398 — Maximum Number of Robots Within Budget (Python)

## 📖 Problem Statement

You have `n` robots. You are given two **0-indexed** integer arrays, `chargeTimes` and `runningCosts`, both of length `n`. The `i^th` robot costs `chargeTimes[i]` units to charge and costs `runningCosts[i]` units to run. You are also given an integer `budget`.

The **total cost** of running `k` chosen robots is equal to `max(chargeTimes) + k * sum(runningCosts)`, where `max(chargeTimes)` is the largest charge cost among the `k` robots and `sum(runningCosts)` is the sum of running costs among the `k` robots.

Return _the**maximum** number of **consecutive** robots you can run such that the total cost **does not** exceed _`budget`.

**Example 1:**
    
    
    **Input:** chargeTimes = [3,6,1,3,4], runningCosts = [2,1,3,4,5], budget = 25
    **Output:** 3
    **Explanation:** 
    It is possible to run all individual and consecutive pairs of robots within budget.
    To obtain answer 3, consider the first 3 robots. The total cost will be max(3,6,1) + 3 * sum(2,1,3) = 6 + 3 * 6 = 24 which is less than 25.
    It can be shown that it is not possible to run more than 3 consecutive robots within budget, so we return 3.
    

**Example 2:**
    
    
    **Input:** chargeTimes = [11,12,19], runningCosts = [10,8,7], budget = 19
    **Output:** 0
    **Explanation:** No robot can be run that does not exceed the budget, so we return 0.
    

**Constraints:**

  * `chargeTimes.length == runningCosts.length == n`
  * `1 <= n <= 5 * 10^4`
  * `1 <= chargeTimes[i], runningCosts[i] <= 10^5`
  * `1 <= budget <= 10^15`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2398_MaximumNumberOfRobotsWithinBudget_Approach1_test.py`](../../../../../../test/python/heaps/lc_2398_maximum_number_of_robots_within_budget/Solution2398_MaximumNumberOfRobotsWithinBudget_Approach1_test.py) · [`Solution2398_MaximumNumberOfRobotsWithinBudget_Approach2_test.py`](../../../../../../test/python/heaps/lc_2398_maximum_number_of_robots_within_budget/Solution2398_MaximumNumberOfRobotsWithinBudget_Approach2_test.py) · [`Solution2398_MaximumNumberOfRobotsWithinBudget_Approach3_test.py`](../../../../../../test/python/heaps/lc_2398_maximum_number_of_robots_within_budget/Solution2398_MaximumNumberOfRobotsWithinBudget_Approach3_test.py)

### 🐍 Python 1: Maximum Number of Robots Within Budget — Sliding Window & Heap Optimization for Cost Constraints. — [`Solution2398_MaximumNumberOfRobotsWithinBudget_Approach1.py`](./Solution2398_MaximumNumberOfRobotsWithinBudget_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-of-robots-within-budget/solutions/8181949/)_

```python
from collections import deque

class Solution2398_MaximumNumberOfRobotsWithinBudget_Approach1:
    def maximumRobots(self, chargeTimes: List[int], runningCosts: List[int], budget: int) -> int:
        n = len(chargeTimes)
        max_dq = deque()  # Maintains indices for max(chargeTimes)
        running_sum = 0
        left = 0
        max_k = 0

        for right in range(n):
            # 1. Update running cost (The Linear Sum part of the LP)
            running_sum += runningCosts[right]

            # 2. Update max charge (The Non-linear 'max' constraint)
            while max_dq and chargeTimes[max_dq[-1]] <= chargeTimes[right]:
                max_dq.pop()
            max_dq.append(right)

            # 3. Feasibility Check: max(C) + k * sum(R) <= Budget
            # If infeasible, we 'relax' the constraint by moving the left boundary
            while max_dq and (chargeTimes[max_dq[0]] + (right - left + 1) * running_sum) > budget:
                running_sum -= runningCosts[left]
                if max_dq[0] == left:
                    max_dq.popleft()
                left += 1

            # 4. Update the objective: maximize window size k
            max_k = max(max_k, right - left + 1)

        return max_k
```

### 🐍 Python 2: Monotonic Queue Approach Explained - Easy to understand — [`Solution2398_MaximumNumberOfRobotsWithinBudget_Approach2.py`](./Solution2398_MaximumNumberOfRobotsWithinBudget_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
When we see a limit over a subarray, we think of a sliding window

When the condition is violated, we shrink the window until the condition meets again

The problem's conditon is: max(window) + k * sum(window)

When shrinking the window, sum is easy to recalculate, but max is not, because in the normal sliding window, you couldn't tell what will be the largest element in the remaining elements after removing the current one

So we use monotonic queue to calculate max(window), why is it queue not stack, because we're adding and removing from different ends

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: o(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: o(n)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-of-robots-within-budget/solutions/7318912/)_

```python
class Solution2398_MaximumNumberOfRobotsWithinBudget_Approach2:
    def maximumRobots(self, chargeTimes: List[int], runningCosts: List[int], budget: int) -> int:
        desc_q = deque()
        ans = left = total_cost = sum_cost = max_cost = 0
        n = len(runningCosts)
        for right in range(n):
            sum_cost += runningCosts[right]
            max_cost = max(max_cost, chargeTimes[right])
            total_cost = (right - left + 1) * sum_cost + max_cost

            # maintain the monotonic decreasing queue
            # note: we accept duplicates inside deque
            while desc_q and chargeTimes[desc_q[-1]] < chargeTimes[right]:
                desc_q.pop()
            desc_q.append(right)

            # the classic sliding window part
            # note: do not forget to add left <= right restriction
            while total_cost > budget and left <= right:
                if desc_q and left == desc_q[0]:
                    desc_q.popleft()
                # normally desc_q has at least one current element, 
                # if it's empty, means we're removing the current element 
                # from the window, window becomes empty, thus max is zero
                max_cost = chargeTimes[desc_q[0]] if desc_q else 0
                sum_cost -= runningCosts[left]
                total_cost = max_cost + (right - left + 1) * sum_cost
                left += 1
            ans = max(ans, right - left + 1)
        return ans
```

### 🐍 Python 3: Solving the Problem Using the Sliding Window Technique — [`Solution2398_MaximumNumberOfRobotsWithinBudget_Approach3.py`](./Solution2398_MaximumNumberOfRobotsWithinBudget_Approach3.py)

#### 📝 Explanation

**Approach**

I solved this problem using the sliding window technique.

- I used two pointers: left and right, which define the current window of robots under consideration.

- The right pointer moves forward with each iteration of the loop, effectively expanding the window.

- For each new robot added at position right:

- Update the running cost sum.

- Maintain a monotonic deque to efficiently track the maximum charge time in the current window.

- I compute the total cost for the current window using this formula:

- totalCost = max(chargeTime) + 𝑘 × sum(runningCosts)
where k is the window size (right - left + 1).

- If the total cost exceeds the budget:

    I shrink the window from the left side

- Subtract the leftmost runningCost.

- Remove the max charge index from the deque if it’s moving out of the window.

- After adjusting the window, I update the result res by comparing it with the current window size.

- This way, I ensure that at each step, I'm tracking the largest window (maximum number of robots) that fits within the budget.

**Complexity**

- Time complexity:
O(n)

- Space complexity:
O(n)

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-of-robots-within-budget/solutions/6735216/)_

```python
class Solution2398_MaximumNumberOfRobotsWithinBudget_Approach3:
    def maximumRobots(self, chargeTimes: List[int], runningCosts: List[int], budget: int) -> int:
        n = len(chargeTimes)
        maxq = deque()  # Monotonic queue to keep max of chargeTimes
        total_running_cost = 0
        res = 0
        left = 0

        for right in range(n):
            # Maintain running sum
            total_running_cost += runningCosts[right]

            # Maintain monotonic decreasing queue for chargeTimes
            while maxq and chargeTimes[right] > chargeTimes[maxq[-1]]:
                maxq.pop()
            maxq.append(right)

            # Calculate total cost
            k = right - left + 1
            total_cost = chargeTimes[maxq[0]] + k * total_running_cost

            # Shrink window if cost exceeds budget
            while total_cost > budget and left <= right:
                if maxq and maxq[0] == left:
                    maxq.popleft()
                total_running_cost -= runningCosts[left]
                left += 1
                k = right - left + 1
                if k > 0 and maxq:
                    total_cost = chargeTimes[maxq[0]] + k * total_running_cost

            res = max(res, right - left + 1)
        return res
```
