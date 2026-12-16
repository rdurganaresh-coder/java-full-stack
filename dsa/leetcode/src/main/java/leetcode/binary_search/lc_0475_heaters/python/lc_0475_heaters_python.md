[← Back to Binary Search](../../README.md)

# 🧩 #475 — Heaters (Python)

## 📖 Problem Statement

Winter is coming! During the contest, your first job is to design a standard heater with a fixed warm radius to warm all the houses.

Every house can be warmed, as long as the house is within the heater's warm radius range. 

Given the positions of `houses` and `heaters` on a horizontal line, return _the minimum radius standard of heaters so that those heaters could cover all houses._

**Notice** that all the `heaters` follow your radius standard, and the warm radius will be the same.

**Example 1:**
    
    
    **Input:** houses = [1,2,3], heaters = [2]
    **Output:** 1
    **Explanation:** The only heater was placed in the position 2, and if we use the radius 1 standard, then all the houses can be warmed.
    

**Example 2:**
    
    
    **Input:** houses = [1,2,3,4], heaters = [1,4]
    **Output:** 1
    **Explanation:** The two heaters were placed at positions 1 and 4. We need to use a radius 1 standard, then all the houses can be warmed.
    

**Example 3:**
    
    
    **Input:** houses = [1,5], heaters = [2]
    **Output:** 3
    

**Constraints:**

  * `1 <= houses.length, heaters.length <= 3 * 10^4`
  * `1 <= houses[i], heaters[i] <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0475_Heaters_test.py`](../../../../../../test/python/binary_search/lc_0475_heaters/Solution0475_Heaters_test.py)

### 🐍 Python 1: Python 3, Binary Search, bisect module, Simple Explaination  — [`Solution0475_Heaters.py`](./Solution0475_Heaters.py)

#### 📝 Explanation

**Intuition**

In order to have minimum possible radius for the heaters, every house should be heated by the heater nearest to it. So for every house we need to **SEARCH** for the nearest heater from the heaters array. Therefore we will use **Binary Search**.

**Approach**

For every house, find the nearest heater distance. The largest among these distances will be our answer.
We can use **Binary Search** using the bisect module in python to find the suitable index from the heaters array.
We have 3 cases for every house- If a house is to the left of the first heater, if a house is the the right of the last heater, if a house is in between two heaters.

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
Let n is the length of array houses.
Let m is the length of array heaters.

Sorting the heaters array: O(m*log(m))

The loop: O(n)
For each iteration of the loop involving Binary Search on the heaters array: log(m)
Combined for all the iterations of the loop: O(n * log(m))

Total time complexity would be: O((n+m)∗log(m))

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
To have array heaters sorted, we would need O(m) space.
To perform binary search we only need O(1) space
Total space complexity would be O(m).

_Explanation source: [original post](https://leetcode.com/problems/heaters/solutions/6578119/)_

```python
class Solution0475_Heaters:
    import bisect
    def findRadius(self, houses: List[int], heaters: List[int]) -> int:
        n = len(houses)
        m = len(heaters)
        heaters.sort()
        ans = 0
        for house in houses:
            index = bisect.bisect_left(heaters, house)

            if index==0:
                nearest_heater_distance = heaters[0] - house
            elif index==m:
                nearest_heater_distance = house - heaters[-1]
            else:
                nearest_heater_distance = min(heaters[index]-house, house - heaters[index-1])
            ans = max(ans, nearest_heater_distance)
        return ans
```
