[← Back to Dynamic Programming](../../README.md)

# 🧩 #1595 — Minimum Cost to Connect Two Groups of Points (Python)

## 📖 Problem Statement

You are given two groups of points where the first group has `size_1` points, the second group has `size_2` points, and `size_1 >= size_2`.

The `cost` of the connection between any two points are given in an `size_1 x size_2` matrix where `cost[i][j]` is the cost of connecting point `i` of the first group and point `j` of the second group. The groups are connected if **each point in both groups is connected to one or more points in the opposite group**. In other words, each point in the first group must be connected to at least one point in the second group, and each point in the second group must be connected to at least one point in the first group.

Return _the minimum cost it takes to connect the two groups_.

**Example 1:**

![](../java/images/lc_1595_minimum_cost_to_connect_two_groups_of_points_img1.jpg)
    
    
    **Input:** cost = [[15, 96], [36, 2]]
    **Output:** 17
    **Explanation** : The optimal way of connecting the groups is:
    1--A
    2--B
    This results in a total cost of 17.
    

**Example 2:**

![](../java/images/lc_1595_minimum_cost_to_connect_two_groups_of_points_img2.jpg)
    
    
    **Input:** cost = [[1, 3, 5], [4, 1, 1], [1, 5, 3]]
    **Output:** 4
    **Explanation** : The optimal way of connecting the groups is:
    1--A
    2--B
    2--C
    3--A
    This results in a total cost of 4.
    Note that there are multiple points connected to point 2 in the first group and point A in the second group. This does not matter as there is no limit to the number of points that can be connected. We only care about the minimum total cost.
    

**Example 3:**
    
    
    **Input:** cost = [[2, 5, 1], [3, 4, 7], [8, 1, 2], [6, 2, 4], [3, 8, 8]]
    **Output:** 10
    

**Constraints:**

  * `size_1 == cost.length`
  * `size_2 == cost[i].length`
  * `1 <= size_1, size_2 <= 12`
  * `size_1 >= size_2`
  * `0 <= cost[i][j] <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1595_MinimumCostToConnectTwoGroupsOfPoints_Approach1_test.py`](../../../../../../test/python/dp/lc_1595_minimum_cost_to_connect_two_groups_of_points/Solution1595_MinimumCostToConnectTwoGroupsOfPoints_Approach1_test.py) · [`Solution1595_MinimumCostToConnectTwoGroupsOfPoints_Approach2_test.py`](../../../../../../test/python/dp/lc_1595_minimum_cost_to_connect_two_groups_of_points/Solution1595_MinimumCostToConnectTwoGroupsOfPoints_Approach2_test.py) · [`Solution1595_MinimumCostToConnectTwoGroupsOfPoints_Approach3_test.py`](../../../../../../test/python/dp/lc_1595_minimum_cost_to_connect_two_groups_of_points/Solution1595_MinimumCostToConnectTwoGroupsOfPoints_Approach3_test.py)

### 🐍 Python 1: Minimum Cost to Connect Two Groups of Points — Bitmask DP & Bipartite Matching Optimization. — [`Solution1595_MinimumCostToConnectTwoGroupsOfPoints_Approach1.py`](./Solution1595_MinimumCostToConnectTwoGroupsOfPoints_Approach1.py)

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

_Explanation source: [original post](https://leetcode.com/problems/minimum-cost-to-connect-two-groups-of-points/solutions/8098312/)_

```python
class Solution1595_MinimumCostToConnectTwoGroupsOfPoints_Approach1:
    def connectTwoGroups(self, cost: List[List[int]]) -> int:
        m, n = len(cost), len(cost[0])
        mn = [min(x) for x in zip(*cost)] # min cost of connecting points in 2nd group 

        @lru_cache(None)
        def fn(i, mask):
            """Return min cost of connecting group1[i:] and group2 represented as mask."""
            if i == m: return sum(mn[j] for j in range(n) if not (mask & (1<<j)))
            return min(cost[i][j] + fn(i+1, mask | 1<<j) for j in range(n))

        return fn(0, 0)
```

### 🐍 Python 2: Python (Simple DP) — [`Solution1595_MinimumCostToConnectTwoGroupsOfPoints_Approach2.py`](./Solution1595_MinimumCostToConnectTwoGroupsOfPoints_Approach2.py)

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

_Explanation source: [original post](https://leetcode.com/problems/minimum-cost-to-connect-two-groups-of-points/solutions/7480804/)_

```python
class Solution1595_MinimumCostToConnectTwoGroupsOfPoints_Approach2:
    def connectTwoGroups(self, cost):
        m, n = len(cost), len(cost[0])

        ans = [min(i) for i in zip(*cost)]

        @lru_cache(None)
        def function(i,mask):
            if i == m:
                return sum(ans[j] for j in range(n) if not ((mask>>j)&1))

            return min(cost[i][j] + function(i+1,mask|(1<<j)) for j in range(n))

        return function(0,0)
```

### 🐍 Python 3: DP, bitmasking — [`Solution1595_MinimumCostToConnectTwoGroupsOfPoints_Approach3.py`](./Solution1595_MinimumCostToConnectTwoGroupsOfPoints_Approach3.py)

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

_Explanation source: [original post](https://leetcode.com/problems/minimum-cost-to-connect-two-groups-of-points/solutions/6393680/)_

```python
class Solution1595_MinimumCostToConnectTwoGroupsOfPoints_Approach3:

    def __init__(self):
        self.mem = {}

    def findMin(self, cost, i, mask):
        m = len(cost[0])
        if i < 0:
            return 0 if sum(mask) == 0 else 10 ** 9
        if (i, mask) in self.mem:
            return self.mem[(i, mask)]
        ans = 10 ** 9
        arr = list(mask)
        for j in range(m):
            if arr[j] == 1:
                submask = tuple(arr[:j] + [0] + arr[j + 1:])
                ans = min(ans, cost[i][j] + self.findMin(cost, i - 1, submask))
                ans = min(ans, cost[i][j] + self.findMin(cost, i, submask))
        ans  = min(ans, min(cost[i]) + self.findMin(cost, i - 1, mask))
        self.mem[(i, mask)] = ans
        return ans


    def connectTwoGroups(self, cost: list[list[int]]) -> int:
        n, m = len(cost), len(cost[0])
        mask = tuple(1 for i in range(m))
        return self.findMin(cost, n - 1, mask)
```
