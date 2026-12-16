[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #2136 — Earliest Possible Day of Full Bloom (Python)

## 📖 Problem Statement

You have `n` flower seeds. Every seed must be planted first before it can begin to grow, then bloom. Planting a seed takes time and so does the growth of a seed. You are given two **0-indexed** integer arrays `plantTime` and `growTime`, of length `n` each:

  * `plantTime[i]` is the number of **full days** it takes you to **plant** the `i^th` seed. Every day, you can work on planting exactly one seed. You **do not** have to work on planting the same seed on consecutive days, but the planting of a seed is not complete **until** you have worked `plantTime[i]` days on planting it in total.
  * `growTime[i]` is the number of **full days** it takes the `i^th` seed to grow after being completely planted. **After** the last day of its growth, the flower **blooms** and stays bloomed forever.



From the beginning of day `0`, you can plant the seeds in **any** order.

Return _the**earliest** possible day where **all** seeds are blooming_.

**Example 1:**

![](../java/images/lc_2136_earliest_possible_day_of_full_bloom_img1.png)
    
    
    **Input:** plantTime = [1,4,3], growTime = [2,3,1]
    **Output:** 9
    **Explanation:** The grayed out pots represent planting days, colored pots represent growing days, and the flower represents the day it blooms.
    One optimal way is:
    On day 0, plant the 0^th seed. The seed grows for 2 full days and blooms on day 3.
    On days 1, 2, 3, and 4, plant the 1^st seed. The seed grows for 3 full days and blooms on day 8.
    On days 5, 6, and 7, plant the 2^nd seed. The seed grows for 1 full day and blooms on day 9.
    Thus, on day 9, all the seeds are blooming.
    

**Example 2:**

![](../java/images/lc_2136_earliest_possible_day_of_full_bloom_img2.png)
    
    
    **Input:** plantTime = [1,2,3,2], growTime = [2,1,2,1]
    **Output:** 9
    **Explanation:** The grayed out pots represent planting days, colored pots represent growing days, and the flower represents the day it blooms.
    One optimal way is:
    On day 1, plant the 0^th seed. The seed grows for 2 full days and blooms on day 4.
    On days 0 and 3, plant the 1^st seed. The seed grows for 1 full day and blooms on day 5.
    On days 2, 4, and 5, plant the 2^nd seed. The seed grows for 2 full days and blooms on day 8.
    On days 6 and 7, plant the 3^rd seed. The seed grows for 1 full day and blooms on day 9.
    Thus, on day 9, all the seeds are blooming.
    

**Example 3:**
    
    
    **Input:** plantTime = [1], growTime = [1]
    **Output:** 2
    **Explanation:** On day 0, plant the 0^th seed. The seed grows for 1 full day and blooms on day 2.
    Thus, on day 2, all the seeds are blooming.
    

**Constraints:**

  * `n == plantTime.length == growTime.length`
  * `1 <= n <= 10^5`
  * `1 <= plantTime[i], growTime[i] <= 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2136_EarliestPossibleDayOfFullBloom_test.py`](../../../../../../test/python/arrays/lc_2136_earliest_possible_day_of_full_bloom/Solution2136_EarliestPossibleDayOfFullBloom_test.py)

### 🐍 Python 1: ✅ Sort by grow time | One Liner — [`Solution2136_EarliestPossibleDayOfFullBloom.py`](./Solution2136_EarliestPossibleDayOfFullBloom.py)

#### 📝 Explanation

**Approach**

We can't plant in parallel so we always have to spend sum(plantTime) to plant. Therefore only the growTime values will influence the final answer. So we have to plant the longest growTime first.

**One Liner**

_Explanation source: [original post](https://leetcode.com/problems/earliest-possible-day-of-full-bloom/solutions/2335471/)_

```python
class Solution2136_EarliestPossibleDayOfFullBloom:
    def earliestFullBloom(self, plantTime: List[int], growTime: List[int]) -> int:
        plant_finish = grow_finish = 0
        for grow, plant in sorted(zip(growTime, plantTime), reverse=True):
            plant_finish += plant
            grow_finish = max(grow_finish, plant_finish + grow)

        return grow_finish
```
