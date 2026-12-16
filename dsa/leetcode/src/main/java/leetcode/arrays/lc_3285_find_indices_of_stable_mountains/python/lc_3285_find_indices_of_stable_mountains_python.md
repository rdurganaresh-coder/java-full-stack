[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #3285 — Find Indices of Stable Mountains (Python)

## 📖 Problem Statement

There are `n` mountains in a row, and each mountain has a height. You are given an integer array `height` where `height[i]` represents the height of mountain `i`, and an integer `threshold`.

A mountain is called **stable** if the mountain just before it (**if it exists**) has a height **strictly greater** than `threshold`. **Note** that mountain 0 is **not** stable.

Return an array containing the indices of _all_ **stable** mountains in **any** order.

**Example 1:**

**Input:** height = [1,2,3,4,5], threshold = 2

**Output:** [3,4]

**Explanation:**

  * Mountain 3 is stable because `height[2] == 3` is greater than `threshold == 2`.
  * Mountain 4 is stable because `height[3] == 4` is greater than `threshold == 2`.



**Example 2:**

**Input:** height = [10,1,10,1,10], threshold = 3

**Output:** [1,3]

**Example 3:**

**Input:** height = [10,1,10,1,10], threshold = 10

**Output:** []

**Constraints:**

  * `2 <= n == height.length <= 100`
  * `1 <= height[i] <= 100`
  * `1 <= threshold <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3285_FindIndicesOfStableMountains_Approach1_test.py`](../../../../../../test/python/arrays/lc_3285_find_indices_of_stable_mountains/Solution3285_FindIndicesOfStableMountains_Approach1_test.py) · [`Solution3285_FindIndicesOfStableMountains_Approach2_test.py`](../../../../../../test/python/arrays/lc_3285_find_indices_of_stable_mountains/Solution3285_FindIndicesOfStableMountains_Approach2_test.py)

### 🐍 Python 1: Clean & Simple ✅ | Beats 100% ⚡ | Efficient 🚀 | Easy Explanation 📖 | Beginner Friendly 🌟 — [`Solution3285_FindIndicesOfStableMountains_Approach1.py`](./Solution3285_FindIndicesOfStableMountains_Approach1.py)

#### 📝 Explanation

**Intuition**

This problem asks us to find all mountains that are "stable" - meaning the mountain immediately before them has a height greater than a given threshold. We need to check each mountain (starting from index 1) and see if its predecessor meets the height requirement for stability.

**Approach**

We'll use a sequential validation approach:
1. **Skip first mountain**: Start iteration from index 1 since mountain 0 has no predecessor
2. **Predecessor check**: For each mountain at index i, examine the height of mountain at index i-1
3. **Threshold comparison**: Compare the predecessor's height with the given threshold
4. **Index collection**: If predecessor height exceeds threshold, add current mountain's index to results
5. **Complete scan**: Process all mountains except the first one

This approach identifies stable mountains by validating their predecessors against the stability threshold.

**Complexity**

- Time complexity: $$O(n)$$
  Where n is the number of mountains, as we examine each mountain once (except the first).

- Space complexity: $$O(k)$$
  Where k is the number of stable mountains found, for storing the result indices.

_Explanation source: [original post](https://leetcode.com/problems/find-indices-of-stable-mountains/solutions/7220152/)_

```python
class Solution3285_FindIndicesOfStableMountains_Approach1(object):
    def stableMountains(self, height, threshold):
        l = []
        for i in range(1,len(height)):
            if height[i-1] > threshold :
                l.append(i)
        return l
```

### 🐍 Python 2: 🏔️ Stable Mountains – Simple One-Pass Approach — [`Solution3285_FindIndicesOfStableMountains_Approach2.py`](./Solution3285_FindIndicesOfStableMountains_Approach2.py)

#### 📝 Explanation

**Approach**

We iterate through the `height` array starting from index `1` because each index is checked based on the height of the previous element.
For every index `i`, if `height[i-1]` is greater than the given `threshold`, then index `i` is considered a stable mountain and is added to the result list.

Index `0` is skipped since it has no previous element to compare with.

**Example**

Input:
height = [1, 5, 3, 7, 2]
threshold = 4

Processing:
- i = 1 → height[0] = 1 → not greater than threshold
- i = 2 → height[1] = 5 → greater than threshold → add 2
- i = 3 → height[2] = 3 → not greater than threshold
- i = 4 → height[3] = 7 → greater than threshold → add 4

Output:
[2, 4]

**Complexity Analysis**

Time Complexity: O(n)
Space Complexity: O(n)

_Explanation source: [original post](https://leetcode.com/problems/find-indices-of-stable-mountains/solutions/7417140/)_

```python
class Solution3285_FindIndicesOfStableMountains_Approach2:
    def stableMountains(self, height: List[int], threshold: int) -> List[int]:
        lst = []

        for i in range(1,len(height)):

            if  height[i-1] > threshold:
                lst.append(i)
        return lst
```
