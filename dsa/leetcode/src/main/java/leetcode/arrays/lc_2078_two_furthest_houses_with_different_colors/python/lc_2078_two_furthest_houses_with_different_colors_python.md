[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #2078 — Two Furthest Houses With Different Colors (Python)

## 📖 Problem Statement

There are `n` houses evenly lined up on the street, and each house is beautifully painted. You are given a **0-indexed** integer array `colors` of length `n`, where `colors[i]` represents the color of the `i^th` house.

Return _the**maximum** distance between **two** houses with **different** colors_.

The distance between the `i^th` and `j^th` houses is `abs(i - j)`, where `abs(x)` is the **absolute value** of `x`.

**Example 1:**

![](../java/images/lc_2078_two_furthest_houses_with_different_colors_img1.png)
    
    
    **Input:** colors = [_**1**_ ,1,1,**_6_** ,1,1,1]
    **Output:** 3
    **Explanation:** In the above image, color 1 is blue, and color 6 is red.
    The furthest two houses with different colors are house 0 and house 3.
    House 0 has color 1, and house 3 has color 6. The distance between them is abs(0 - 3) = 3.
    Note that houses 3 and 6 can also produce the optimal answer.
    

**Example 2:**

![](../java/images/lc_2078_two_furthest_houses_with_different_colors_img2.png)
    
    
    **Input:** colors = [_**1**_ ,8,3,8,_**3**_]
    **Output:** 4
    **Explanation:** In the above image, color 1 is blue, color 8 is yellow, and color 3 is green.
    The furthest two houses with different colors are house 0 and house 4.
    House 0 has color 1, and house 4 has color 3. The distance between them is abs(0 - 4) = 4.
    

**Example 3:**
    
    
    **Input:** colors = [_**0**_ ,**_1_**]
    **Output:** 1
    **Explanation:** The furthest two houses with different colors are house 0 and house 1.
    House 0 has color 0, and house 1 has color 1. The distance between them is abs(0 - 1) = 1.
    

**Constraints:**

  * `n == colors.length`
  * `2 <= n <= 100`
  * `0 <= colors[i] <= 100`
  * Test data are generated such that **at least** two houses have different colors.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2078_TwoFurthestHousesWithDifferentColors_Approach1_test.py`](../../../../../../test/python/arrays/lc_2078_two_furthest_houses_with_different_colors/Solution2078_TwoFurthestHousesWithDifferentColors_Approach1_test.py) · [`Solution2078_TwoFurthestHousesWithDifferentColors_Approach2_test.py`](../../../../../../test/python/arrays/lc_2078_two_furthest_houses_with_different_colors/Solution2078_TwoFurthestHousesWithDifferentColors_Approach2_test.py) · [`Solution2078_TwoFurthestHousesWithDifferentColors_Approach3_test.py`](../../../../../../test/python/arrays/lc_2078_two_furthest_houses_with_different_colors/Solution2078_TwoFurthestHousesWithDifferentColors_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2078_TwoFurthestHousesWithDifferentColors_Approach1.py`](./Solution2078_TwoFurthestHousesWithDifferentColors_Approach1.py)

```python
class Solution2078_TwoFurthestHousesWithDifferentColors_Approach1:
    def maxDistance(self, colors: List[int]) -> int:
        n = len(colors)
        res = 0  # the maximum distance between two houses of different colors
        # traverse the indices of two houses and maintain the maximum distance
        for i in range(n):
            for j in range(i + 1, n):
                if colors[i] != colors[j]:
                    res = max(res, j - i)
        return res
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2078_TwoFurthestHousesWithDifferentColors_Approach2.py`](./Solution2078_TwoFurthestHousesWithDifferentColors_Approach2.py)

```python
class Solution2078_TwoFurthestHousesWithDifferentColors_Approach2:
    def maxDistance(self, colors: List[int]) -> int:
        ans = 0
        n = len(colors)
        for i in range(n - 1):
            if colors[i] != colors[n - 1]:
                ans = max(ans, i, n - 1 - i)
        return ans
```

### 🐍 Python 3: Greedy loop-> branchless|beats 100% — [`Solution2078_TwoFurthestHousesWithDifferentColors_Approach3.py`](./Solution2078_TwoFurthestHousesWithDifferentColors_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Maximize distance by checking endpoints against all other elements to find the furthest different color
**Approach**

<!-- Describe your approach to solving the problem. -->
1. let `n=|colors|`
2. let `c0=colors[0], cN=colors[n-1]`
3. Initialize `lMax=0, rMax=0`
4. Proceed the loop:

5. return `max(lMax, rMax)`
6. Add a branchless loop version; the -1 mask is used; this trick is also applied for solving [3713. Longest Balanced Substring I](https://leetcode.com/problems/longest-balanced-substring-i/solutions/7572431/update-cnt-only-max-frequnique-count22-m-0q6p/)
[LC 3713. Please turn on the English subtitles if necessary]
7. Add Java code
8. Add Python code
9. Add C code
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(1)$
**Code|C++ C Java Py3 0ms**

**Branchless loop|0ms**

_Explanation source: [original post](https://leetcode.com/problems/two-furthest-houses-with-different-colors/solutions/7999876/)_

```python
class Solution2078_TwoFurthestHousesWithDifferentColors_Approach3:
    def maxDistance(self, colors: List[int]) -> int:
        n=len(colors)
        c0, cN=colors[0], colors[-1]
        lMax, rMax=0, 0
        for i, c in enumerate(colors):
            if c0!=c: lMax=max(lMax, i)
            if cN!=c: rMax=max(rMax, n-1-i)
        return max(lMax, rMax)
```
