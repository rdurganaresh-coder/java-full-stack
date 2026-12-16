[← Back to Trees & Tries](../../README.md)

# 🧩 #3068 — Find the Maximum Sum of Node Values (Python)

## 📖 Problem Statement

There exists an **undirected** tree with `n` nodes numbered `0` to `n - 1`. You are given a **0-indexed** 2D integer array `edges` of length `n - 1`, where `edges[i] = [u_i, v_i]` indicates that there is an edge between nodes `u_i` and `v_i` in the tree. You are also given a **positive** integer `k`, and a **0-indexed** array of **non-negative** integers `nums` of length `n`, where `nums[i]` represents the **value** of the node numbered `i`.

Alice wants the sum of values of tree nodes to be **maximum** , for which Alice can perform the following operation **any** number of times (**including zero**) on the tree:

  * Choose any edge `[u, v]` connecting the nodes `u` and `v`, and update their values as follows: 
    * `nums[u] = nums[u] XOR k`
    * `nums[v] = nums[v] XOR k`



Return _the**maximum** possible **sum** of the **values** Alice can achieve by performing the operation **any** number of times_.

**Example 1:**

![](../java/images/lc_3068_find_the_maximum_sum_of_node_values_img1.png)
    
    
    **Input:** nums = [1,2,1], k = 3, edges = [[0,1],[0,2]]
    **Output:** 6
    **Explanation:** Alice can achieve the maximum sum of 6 using a single operation:
    - Choose the edge [0,2]. nums[0] and nums[2] become: 1 XOR 3 = 2, and the array nums becomes: [1,2,1] -> [2,2,2].
    The total sum of values is 2 + 2 + 2 = 6.
    It can be shown that 6 is the maximum achievable sum of values.
    

**Example 2:**

![](../java/images/lc_3068_find_the_maximum_sum_of_node_values_img2.png)
    
    
    **Input:** nums = [2,3], k = 7, edges = [[0,1]]
    **Output:** 9
    **Explanation:** Alice can achieve the maximum sum of 9 using a single operation:
    - Choose the edge [0,1]. nums[0] becomes: 2 XOR 7 = 5 and nums[1] become: 3 XOR 7 = 4, and the array nums becomes: [2,3] -> [5,4].
    The total sum of values is 5 + 4 = 9.
    It can be shown that 9 is the maximum achievable sum of values.
    

**Example 3:**

![](../java/images/lc_3068_find_the_maximum_sum_of_node_values_img3.png)
    
    
    **Input:** nums = [7,7,7,7,7,7], k = 3, edges = [[0,1],[0,2],[0,3],[0,4],[0,5]]
    **Output:** 42
    **Explanation:** The maximum achievable sum is 42 which can be achieved by Alice performing no operations.
    

**Constraints:**

  * `2 <= n == nums.length <= 2 * 10^4`
  * `1 <= k <= 10^9`
  * `0 <= nums[i] <= 10^9`
  * `edges.length == n - 1`
  * `edges[i].length == 2`
  * `0 <= edges[i][0], edges[i][1] <= n - 1`
  * The input is generated such that `edges` represent a valid tree.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3068_FindTheMaximumSumOfNodeValues_Approach1_test.py`](../../../../../../test/python/trees/lc_3068_find_the_maximum_sum_of_node_values/Solution3068_FindTheMaximumSumOfNodeValues_Approach1_test.py) · [`Solution3068_FindTheMaximumSumOfNodeValues_Approach2_test.py`](../../../../../../test/python/trees/lc_3068_find_the_maximum_sum_of_node_values/Solution3068_FindTheMaximumSumOfNodeValues_Approach2_test.py) · [`Solution3068_FindTheMaximumSumOfNodeValues_Approach3_test.py`](../../../../../../test/python/trees/lc_3068_find_the_maximum_sum_of_node_values/Solution3068_FindTheMaximumSumOfNodeValues_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3068_FindTheMaximumSumOfNodeValues_Approach1.py`](./Solution3068_FindTheMaximumSumOfNodeValues_Approach1.py)

```python
class Solution3068_FindTheMaximumSumOfNodeValues_Approach1:
    def maxSumOfNodes(self, index, isEven, nums, k, memo):
        if index == len(nums):
            # If the operation is performed on an odd number of elements return INT_MIN
            return 0 if isEven == 1 else -float("inf")
        if memo[index][isEven] != -1:
            return memo[index][isEven]

        # No operation performed on the element
        noXorDone = nums[index] + self.maxSumOfNodes(index + 1, isEven, nums, k, memo)
        # XOR operation is performed on the element
        xorDone = (nums[index] ^ k) + self.maxSumOfNodes(
            index + 1, isEven ^ 1, nums, k, memo
        )

        # Memoize and return the result
        memo[index][isEven] = max(xorDone, noXorDone)
        return memo[index][isEven]

    def maximumValueSum(self, nums: List[int], k: int, edges: List[List[int]]) -> int:
        memo = [[-1] * 2 for _ in range(len(nums))]
        return self.maxSumOfNodes(0, 1, nums, k, memo)
```

### 🐍 Python 2: Official Editorial #2 — [`Solution3068_FindTheMaximumSumOfNodeValues_Approach2.py`](./Solution3068_FindTheMaximumSumOfNodeValues_Approach2.py)

```python
class Solution3068_FindTheMaximumSumOfNodeValues_Approach2:
    def maximumValueSum(self, nums: List[int], k: int, edges: List[List[int]]) -> int:
        n = len(nums)
        dp = [[0] * 2 for _ in range(n + 1)]
        dp[n][1] = 0
        dp[n][0] = -float('inf')

        for index in range(n - 1, -1, -1):
            for isEven in range(2):
                # Case 1: we perform an operation on this element.
                performOperation = dp[index + 1][isEven ^ 1] + (nums[index] ^ k)
                # Case 2: we don't perform operation on this element.
                dontPerformOperation = dp[index + 1][isEven] + nums[index]

                dp[index][isEven] = max(performOperation, dontPerformOperation)

        return dp[0][1]
```

### 🐍 Python 3: Official Editorial #3 — [`Solution3068_FindTheMaximumSumOfNodeValues_Approach3.py`](./Solution3068_FindTheMaximumSumOfNodeValues_Approach3.py)

```python
class Solution3068_FindTheMaximumSumOfNodeValues_Approach3:
    def maximumValueSum(self, nums: List[int], k: int, edges: List[List[int]]) -> int:
        n = len(nums)
        netChange = [(nums[i] ^ k) - nums[i] for i in range(n)]
        nodeSum = sum(nums)

        netChange.sort(reverse=True)

        for i in range(0, n, 2):
            # If netChange contains odd number of elements break the loop
            if i + 1 == n:
                break
            pairSum = netChange[i] + netChange[i + 1]
            # Include in nodeSum if pairSum is positive
            if pairSum > 0:
                nodeSum += pairSum

        return nodeSum
```
