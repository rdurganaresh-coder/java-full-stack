[← Back to Dynamic Programming](../../README.md)

# 🧩 #1691 — Maximum Height by Stacking Cuboids (Python)

## 📖 Problem Statement

Given `n` `cuboids` where the dimensions of the `i^th` cuboid is `cuboids[i] = [width_i, length_i, height_i]` (**0-indexed**). Choose a **subset** of `cuboids` and place them on each other.

You can place cuboid `i` on cuboid `j` if `width_i <= width_j` and `length_i <= length_j` and `height_i <= height_j`. You can rearrange any cuboid's dimensions by rotating it to put it on another cuboid.

Return _the**maximum height** of the stacked_ `cuboids`.

**Example 1:**

**![](../java/images/lc_1691_maximum_height_by_stacking_cuboids_img1.jpg)**
    
    
    **Input:** cuboids = [[50,45,20],[95,37,53],[45,23,12]]
    **Output:** 190
    **Explanation:**
    Cuboid 1 is placed on the bottom with the 53x37 side facing down with height 95.
    Cuboid 0 is placed next with the 45x20 side facing down with height 50.
    Cuboid 2 is placed next with the 23x12 side facing down with height 45.
    The total height is 95 + 50 + 45 = 190.
    

**Example 2:**
    
    
    **Input:** cuboids = [[38,25,45],[76,35,3]]
    **Output:** 76
    **Explanation:**
    You can't place any of the cuboids on the other.
    We choose cuboid 1 and rotate it so that the 35x3 side is facing down and its height is 76.
    

**Example 3:**
    
    
    **Input:** cuboids = [[7,11,17],[7,17,11],[11,7,17],[11,17,7],[17,7,11],[17,11,7]]
    **Output:** 102
    **Explanation:**
    After rearranging the cuboids, you can see that all cuboids have the same dimension.
    You can place the 11x7 side down on all cuboids so their heights are 17.
    The maximum height of stacked cuboids is 6 * 17 = 102.
    

**Constraints:**

  * `n == cuboids.length`
  * `1 <= n <= 100`
  * `1 <= width_i, length_i, height_i <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1691_MaximumHeightByStackingCuboids_Approach1_test.py`](../../../../../../test/python/dp/lc_1691_maximum_height_by_stacking_cuboids/Solution1691_MaximumHeightByStackingCuboids_Approach1_test.py) · [`Solution1691_MaximumHeightByStackingCuboids_Approach2_test.py`](../../../../../../test/python/dp/lc_1691_maximum_height_by_stacking_cuboids/Solution1691_MaximumHeightByStackingCuboids_Approach2_test.py)

### 🐍 Python 1: Maximum Height by Stacking Cuboids — DP & Sorting-Based 3D Stacking Optimization. — [`Solution1691_MaximumHeightByStackingCuboids_Approach1.py`](./Solution1691_MaximumHeightByStackingCuboids_Approach1.py)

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

_Explanation source: [original post](https://leetcode.com/problems/maximum-height-by-stacking-cuboids/solutions/8127918/)_

```python
class Solution1691_MaximumHeightByStackingCuboids_Approach1:
    def maxHeight(self, cuboids: list[list[int]]) -> int:
        for c in cuboids:
            c.sort()
        cuboids.sort()
        n = len(cuboids)
        dp = [0]*n
        for i in range(n):
            dp[i] = cuboids[i][2]
            for j in range(i):
                if cuboids[j][0] <= cuboids[i][0] and cuboids[j][1] <= cuboids[i][1] and cuboids[j][2] <= cuboids[i][2]:
                    dp[i]=max(dp[i], dp[j]+cuboids[i][2])
        return max(dp)
```

### 🐍 Python 2: [Python/C++/C/Java] Sort, Normalize, Stack — [`Solution1691_MaximumHeightByStackingCuboids_Approach2.py`](./Solution1691_MaximumHeightByStackingCuboids_Approach2.py)

#### 📝 Explanation

**Intuition**

Since cuboids can be rotated arbitrarily, their dimensions can be sorted internally so that each cuboid has a canonical orientation.
After normalization, stacking reduces to checking coordinate-wise dominance: a cuboid can be placed on another only if each dimension is less than or equal to the corresponding dimension of the lower cuboid.
This becomes analogous to a longest increasing subsequence–type dynamic programming problem where height is accumulated.

**Approach**

1. **Normalize orientation:**
   Sort the three dimensions of each cuboid so rotations are implicitly handled.

2. **Global sorting:**
   Sort all cuboids lexicographically. This ensures that when considering cuboid $i$, all feasible bases $j < i$ appear earlier.

3. **Dynamic Programming:**
   Define
   $dp[i] =$ maximum stack height with cuboid $i$ on top.
   Initialize $dp[i]$ with the height of cuboid $i$.

4. **Transition:**
   For each $i$, check all $j < i$.
   If each dimension of cuboids$j$ is $\le$ the corresponding dimension of cuboids$i$, then:
   $dp[i] = \max(dp[i], dp[j] + \text{height}_i)$.

5. **Result:**
   The maximum value in $dp$ is the tallest achievable stack.

**Complexity**

- **Time complexity:**
  Sorting each cuboid costs $O(n)$ total (constant dimension 3).
  Sorting all cuboids costs $O(n \log n)$.
  DP transition costs $O(n^2)$.
  Overall: $O(n^2)$.

- **Space complexity:**
  Only the DP array is extra: $O(n)$.

_Explanation source: [original post](https://leetcode.com/problems/maximum-height-by-stacking-cuboids/solutions/7566965/)_

```python
class Solution1691_MaximumHeightByStackingCuboids_Approach2:
    def maxHeight(self, cuboids: List[List[int]]) -> int:
        """
        Compute the maximum possible stacked height of cuboids.
        Each cuboid can be rotated arbitrarily; hence each cuboid's
        dimensions are sorted first so orientation is normalized.
        """

        # --- Normalize orientation of each cuboid ---
        for cuboid in cuboids:
            cuboid.sort()

        # --- Sort cuboids lexicographically ---
        # This ensures a consistent order for DP stacking checks.
        cuboids.sort()
        n = len(cuboids)

        # --- DP initialization ---
        # dp[i] = maximum stack height with cuboid i on top
        dp = [cuboid[2] for cuboid in cuboids]

        # --- Dynamic programming transition ---
        for i in range(n):
            for j in range(i):
                if (
                    cuboids[j][0] <= cuboids[i][0]
                    and cuboids[j][1] <= cuboids[i][1]
                    and cuboids[j][2] <= cuboids[i][2]
                ):
                    dp[i] = max(dp[i], dp[j] + cuboids[i][2])

        return max(dp, default=0)
```
