[← Back to Dynamic Programming](../../README.md)

# 🧩 #2209 — Minimum White Tiles After Covering With Carpets (Python)

## 📖 Problem Statement

You are given a **0-indexed binary** string `floor`, which represents the colors of tiles on a floor:

  * `floor[i] = '0'` denotes that the `i^th` tile of the floor is colored **black**.
  * On the other hand, `floor[i] = '1'` denotes that the `i^th` tile of the floor is colored **white**.



You are also given `numCarpets` and `carpetLen`. You have `numCarpets` **black** carpets, each of length `carpetLen` tiles. Cover the tiles with the given carpets such that the number of **white** tiles still visible is **minimum**. Carpets may overlap one another.

Return _the**minimum** number of white tiles still visible._

**Example 1:**

![](../java/images/lc_2209_minimum_white_tiles_after_covering_with_carpets_img1.png)
    
    
    **Input:** floor = "10110101", numCarpets = 2, carpetLen = 2
    **Output:** 2
    **Explanation:** 
    The figure above shows one way of covering the tiles with the carpets such that only 2 white tiles are visible.
    No other way of covering the tiles with the carpets can leave less than 2 white tiles visible.
    

**Example 2:**

![](../java/images/lc_2209_minimum_white_tiles_after_covering_with_carpets_img2.png)
    
    
    **Input:** floor = "11111", numCarpets = 2, carpetLen = 3
    **Output:** 0
    **Explanation:** 
    The figure above shows one way of covering the tiles with the carpets such that no white tiles are visible.
    Note that the carpets are able to overlap one another.
    

**Constraints:**

  * `1 <= carpetLen <= floor.length <= 1000`
  * `floor[i]` is either `'0'` or `'1'`.
  * `1 <= numCarpets <= 1000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2209_MinimumWhiteTilesAfterCoveringWithCarpets_Approach1_test.py`](../../../../../../test/python/dp/lc_2209_minimum_white_tiles_after_covering_with_carpets/Solution2209_MinimumWhiteTilesAfterCoveringWithCarpets_Approach1_test.py) · [`Solution2209_MinimumWhiteTilesAfterCoveringWithCarpets_Approach2_test.py`](../../../../../../test/python/dp/lc_2209_minimum_white_tiles_after_covering_with_carpets/Solution2209_MinimumWhiteTilesAfterCoveringWithCarpets_Approach2_test.py) · [`Solution2209_MinimumWhiteTilesAfterCoveringWithCarpets_Approach3_test.py`](../../../../../../test/python/dp/lc_2209_minimum_white_tiles_after_covering_with_carpets/Solution2209_MinimumWhiteTilesAfterCoveringWithCarpets_Approach3_test.py)

### 🐍 Python 1: Minimum White Tiles After Covering With Carpets — DP & Interval Coverage Optimization. — [`Solution2209_MinimumWhiteTilesAfterCoveringWithCarpets_Approach1.py`](./Solution2209_MinimumWhiteTilesAfterCoveringWithCarpets_Approach1.py)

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

_Explanation source: [original post](https://leetcode.com/problems/minimum-white-tiles-after-covering-with-carpets/solutions/8165742/)_

```python
class Solution2209_MinimumWhiteTilesAfterCoveringWithCarpets_Approach1:
    def minimumWhiteTiles(self, floor: str, numCarpets: int, carpetLen: int) -> int:

        @cache
        def fn(i, n):
            """Return min while tiles at k with n carpets left."""
            if n < 0: return inf 
            if i >= len(floor): return 0 
            if floor[i] == '1': return min(fn(i+carpetLen, n-1), 1 + fn(i+1, n))
            return fn(i+1, n)

        return fn(0, numCarpets)
```

### 🐍 Python 2: Simple DP || Dont waste time on prefix sum the topic tag is a waste || wasted 2hrs then got sol — [`Solution2209_MinimumWhiteTilesAfterCoveringWithCarpets_Approach2.py`](./Solution2209_MinimumWhiteTilesAfterCoveringWithCarpets_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Wasted my time with doing prefix sum and overcomplicating things
**Approach**

<!-- Describe your approach to solving the problem. -->
Simple place or not place carpet at a particular index and calcuate white tiles

dont waste time thinking any other approach
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(n^2)$$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(n^2)$$

_Explanation source: [original post](https://leetcode.com/problems/minimum-white-tiles-after-covering-with-carpets/solutions/8345647/)_

```python
class Solution2209_MinimumWhiteTilesAfterCoveringWithCarpets_Approach2:
    def minimumWhiteTiles(self, floor: str, numCarpets: int, carpetLen: int) -> int:
        '''
        so we can do is check if place the carpet at any index can we reduce the number of white tiles here
        so check if at all tiles if we not place carpet and tiles is white then it will increase total tiles
        else skip the tiles till carpet len so what we do is we just calculate if we place or not place a carpet at a particular index
        '''
        n = len(floor)
        @lru_cache(None)
        def helper(idx,carpet):
            if idx >= n:
                return 0
            ans = float("inf")
            ans = min(ans,(floor[idx] == '1')+helper(idx+1,carpet))
            if carpet:
                ans = min(ans,helper(idx+carpetLen,carpet-1))
            return ans
        return helper(0,numCarpets)
```

### 🐍 Python 3: Python3 beat 65% — [`Solution2209_MinimumWhiteTilesAfterCoveringWithCarpets_Approach3.py`](./Solution2209_MinimumWhiteTilesAfterCoveringWithCarpets_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Standard DP, but with skipping some branches, as the start of a carpet must cover a white grid (greedy).

_Explanation source: [original post](https://leetcode.com/problems/minimum-white-tiles-after-covering-with-carpets/solutions/6942042/)_

```python
class Solution2209_MinimumWhiteTilesAfterCoveringWithCarpets_Approach3:
    def minimumWhiteTiles(self, floor: str, numCarpets: int, carpetLen: int) -> int:
        #prefix sum
        n=len(floor)
        pre = [0]

        for i in range(0,n):
            pre.append(pre[-1]+int(floor[i]))

        #print(pre)

        look=[]
        for i in range(n):
            tt= floor[i:].find("1")
            if tt==-1:
                look.append(n)
                break
            else:
                look.append(i+tt)
        look = look+([n]*(n-len(look)))
        print(look)
        #replace find next with look up instead
        def findNext(index):
            return look[index]



        @cache
        def dp(i,k):
            if k==0:
                return pre[-1]-pre[i]
            if i>=n-carpetLen:
                return 0
            #fill and find next white
            l=dp(findNext(i+1),k)+int(floor[i])
            r=dp(findNext(i+carpetLen),k-1)
            return min(l,r)

        return dp(findNext(0),numCarpets)
```
