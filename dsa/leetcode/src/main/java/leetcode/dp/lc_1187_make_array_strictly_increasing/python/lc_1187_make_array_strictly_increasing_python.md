[← Back to Dynamic Programming](../../README.md)

# 🧩 #1187 — Make Array Strictly Increasing (Python)

## 📖 Problem Statement

Given two integer arrays `arr1` and `arr2`, return the minimum number of operations (possibly zero) needed to make `arr1` strictly increasing.

In one operation, you can choose two indices `0 <= i < arr1.length` and `0 <= j < arr2.length` and do the assignment `arr1[i] = arr2[j]`.

If there is no way to make `arr1` strictly increasing, return `-1`.

**Example 1:**
    
    
    **Input:** arr1 = [1,5,3,6,7], arr2 = [1,3,2,4]
    **Output:** 1
    **Explanation:** Replace 5 with 2, then arr1 = [1, 2, 3, 6, 7].
    

**Example 2:**
    
    
    **Input:** arr1 = [1,5,3,6,7], arr2 = [4,3,1]
    **Output:** 2
    **Explanation:** Replace 5 with 3 and then replace 3 with 4. arr1 = [1, 3, 4, 6, 7].
    

**Example 3:**
    
    
    **Input:** arr1 = [1,5,3,6,7], arr2 = [1,6,3,3]
    **Output:** -1
    **Explanation:** You can't make arr1 strictly increasing.

**Constraints:**

  * `1 <= arr1.length, arr2.length <= 2000`
  * `0 <= arr1[i], arr2[i] <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1187_MakeArrayStrictlyIncreasing_Approach1_test.py`](../../../../../../test/python/dp/lc_1187_make_array_strictly_increasing/Solution1187_MakeArrayStrictlyIncreasing_Approach1_test.py) · [`Solution1187_MakeArrayStrictlyIncreasing_Approach2_test.py`](../../../../../../test/python/dp/lc_1187_make_array_strictly_increasing/Solution1187_MakeArrayStrictlyIncreasing_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1187_MakeArrayStrictlyIncreasing_Approach1.py`](./Solution1187_MakeArrayStrictlyIncreasing_Approach1.py)

```python
class Solution1187_MakeArrayStrictlyIncreasing_Approach1:
    def makeArrayIncreasing(self, arr1: List[int], arr2: List[int]) -> int:
        dp = {}
        arr2.sort()

        def dfs(i, prev):
            if i == len(arr1):
                return 0
            if (i, prev) in dp:
                return dp[(i, prev)]

            cost = float('inf')

            # If arr1[i] is already greater than prev, we can leave it be.
            if arr1[i] > prev:
                cost = dfs(i + 1, arr1[i])

            # Find a replacement with the smallest value in arr2.
            idx = bisect.bisect_right(arr2, prev)

            # Replace arr1[i], with a cost of 1 operation.
            if idx < len(arr2):
                cost = min(cost, 1 + dfs(i + 1, arr2[idx]))

            dp[(i, prev)] = cost
            return cost

        res = dfs(0, -1)

        return res if res < float('inf') else -1
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1187_MakeArrayStrictlyIncreasing_Approach2.py`](./Solution1187_MakeArrayStrictlyIncreasing_Approach2.py)

```python
class Solution1187_MakeArrayStrictlyIncreasing_Approach2:
    def makeArrayIncreasing(self, arr1: List[int], arr2: List[int]) -> int:
        dp = {-1: 0}
        arr2.sort()
        n = len(arr2)

        for i in range(len(arr1)):
            new_dp = collections.defaultdict(lambda: float('inf'))
            for prev in dp:
                if arr1[i] > prev:
                    new_dp[arr1[i]] = min(new_dp[arr1[i]], dp[prev])
                idx = bisect.bisect_right(arr2, prev)
                if idx < n:
                    new_dp[arr2[idx]] = min(new_dp[arr2[idx]], 1 + dp[prev])
            dp = new_dp

        return min(dp.values()) if dp else -1
```
