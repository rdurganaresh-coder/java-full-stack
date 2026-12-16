[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #3502 — Minimum Cost to Reach Every Position (Python)

## 📖 Problem Statement

You are given an integer array `cost` of size `n`. You are currently at position `n` (at the end of the line) in a line of `n + 1` people (numbered from 0 to `n`).

You wish to move forward in the line, but each person in front of you charges a specific amount to **swap** places. The cost to swap with person `i` is given by `cost[i]`.

You are allowed to swap places with people as follows:

  * If they are in front of you, you **must** pay them `cost[i]` to swap with them.
  * If they are behind you, they can swap with you for free.



Return an array `answer` of size `n`, where `answer[i]` is the **minimum** total cost to reach each position `i` in the line.

**Example 1:**

**Input:** cost = [5,3,4,1,3,2]

**Output:** [5,3,3,1,1,1]

**Explanation:**

We can get to each position in the following way:

  * `i = 0`. We can swap with person 0 for a cost of 5.
  * `i = 1`. We can swap with person 1 for a cost of 3.
  * `i = 2`. We can swap with person 1 for a cost of 3, then swap with person 2 for free.
  * `i = 3`. We can swap with person 3 for a cost of 1.
  * `i = 4`. We can swap with person 3 for a cost of 1, then swap with person 4 for free.
  * `i = 5`. We can swap with person 3 for a cost of 1, then swap with person 5 for free.



**Example 2:**

**Input:** cost = [1,2,4,6,7]

**Output:** [1,1,1,1,1]

**Explanation:**

We can swap with person 0 for a cost of 1, then we will be able to reach any position `i` for free.

**Constraints:**

  * `1 <= n == cost.length <= 100`
  * `1 <= cost[i] <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3502_MinimumCostToReachEveryPosition_Approach1_test.py`](../../../../../../test/python/arrays/lc_3502_minimum_cost_to_reach_every_position/Solution3502_MinimumCostToReachEveryPosition_Approach1_test.py) · [`Solution3502_MinimumCostToReachEveryPosition_Approach2_test.py`](../../../../../../test/python/arrays/lc_3502_minimum_cost_to_reach_every_position/Solution3502_MinimumCostToReachEveryPosition_Approach2_test.py) · [`Solution3502_MinimumCostToReachEveryPosition_Approach3_test.py`](../../../../../../test/python/arrays/lc_3502_minimum_cost_to_reach_every_position/Solution3502_MinimumCostToReachEveryPosition_Approach3_test.py)

### 🐍 Python 1: Python3 || 1 line, accumulate ||  T/S: 99% / 97% — [`Solution3502_MinimumCostToReachEveryPosition_Approach1.py`](./Solution3502_MinimumCostToReachEveryPosition_Approach1.py)

#### 📝 Explanation

The problem is is equivalent to this problem: *For each element in cost, determine the minimum value in costs preceding that element.*

[https://leetcode.com/problems/minimum-cost-to-reach-every-position/submissions/1594582551/](https://leetcode.com/problems/minimum-cost-to-reach-every-position/submissions/1594582551/)

I could be wrong, but I think that time complexity is *O*(*N*) and space complexity is *O*(*N*), in which *N* ~ `len(cost)`.

_Explanation source: [original post](https://leetcode.com/problems/minimum-cost-to-reach-every-position/solutions/6594544/)_

```python
class Solution3502_MinimumCostToReachEveryPosition_Approach1:
    def minCosts(self, cost: List[int]) -> List[int]:

        return list(accumulate(cost, min))
```

### 🐍 Python 2: ⌚【2-liner】🚀💻✅BEATS 100%⌛⚡[C++/Java/Py3/JS]🍨| EASY n CLEAN EXPLANATION⭕💌 — [`Solution3502_MinimumCostToReachEveryPosition_Approach2.py`](./Solution3502_MinimumCostToReachEveryPosition_Approach2.py)

#### 📝 Explanation

**Intuition**

The problem requires computing the minimum cost up to each index in the given `cost` array. Essentially, for each index `i`, we need to find the minimum value among all elements from the start to `i`.
To achieve this efficiently, we maintain a running minimum while iterating over the array.

**Approach**

1. Initialize an answer array `ans[]` of the same size as `cost[]`.
2. Iterate over each index `i` in `cost[]`.
3. For each index `i`, compute `ans[i]` as the minimum of:
   - The previous minimum stored in `ans[i-1]` (if `i > 0`).
   - The current `cost[i]`.
4. The first element `ans[0]` is simply `cost[0]` because there's no previous element to compare with.
5. Return the resulting `ans[]`, which contains the minimum cost up to each index.

**Complexity**

- **Time Complexity:** `O(n)`, as we traverse the `cost` array once.
- **Space Complexity:** `O(n)`, since we use an additional array of the same size as `cost`.

_Explanation source: [original post](https://leetcode.com/problems/minimum-cost-to-reach-every-position/solutions/6599254/)_

```python
class Solution3502_MinimumCostToReachEveryPosition_Approach2:
    def minCosts(self, cost: List[int]) -> List[int]:
        ans = [0] * len(cost)
        for i in range(len(cost)):
            ans[i] = min(ans[i - 1] if i > 0 else float('inf'), cost[i])
        return ans
```

### 🐍 Python 3: 🌟 Simplest Solution For Beginners 💯🔥🗿 — [`Solution3502_MinimumCostToReachEveryPosition_Approach3.py`](./Solution3502_MinimumCostToReachEveryPosition_Approach3.py)

```python
class Solution3502_MinimumCostToReachEveryPosition_Approach3:
    def minCosts(self, cost: List[int]) -> List[int]:
        for i in range(1, len(cost)):
            if cost[i] > cost[i - 1]:
                cost[i] = cost[i - 1]
        return cost
```
