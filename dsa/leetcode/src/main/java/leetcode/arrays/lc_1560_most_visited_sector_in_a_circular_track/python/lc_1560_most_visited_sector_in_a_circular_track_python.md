[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #1560 — Most Visited Sector in a Circular Track (Python)

## 📖 Problem Statement

Given an integer `n` and an integer array `rounds`. We have a circular track which consists of `n` sectors labeled from `1` to `n`. A marathon will be held on this track, the marathon consists of `m` rounds. The `i^th` round starts at sector `rounds[i - 1]` and ends at sector `rounds[i]`. For example, round 1 starts at sector `rounds[0]` and ends at sector `rounds[1]`

Return _an array of the most visited sectors_ sorted in **ascending** order.

Notice that you circulate the track in ascending order of sector numbers in the counter-clockwise direction (See the first example).

**Example 1:**

![](../java/images/lc_1560_most_visited_sector_in_a_circular_track_img1.jpg)
    
    
    **Input:** n = 4, rounds = [1,3,1,2]
    **Output:** [1,2]
    **Explanation:** The marathon starts at sector 1. The order of the visited sectors is as follows:
    1 --> 2 --> 3 (end of round 1) --> 4 --> 1 (end of round 2) --> 2 (end of round 3 and the marathon)
    We can see that both sectors 1 and 2 are visited twice and they are the most visited sectors. Sectors 3 and 4 are visited only once.

**Example 2:**
    
    
    **Input:** n = 2, rounds = [2,1,2,1,2,1,2,1,2]
    **Output:** [2]
    

**Example 3:**
    
    
    **Input:** n = 7, rounds = [1,3,5,7]
    **Output:** [1,2,3,4,5,6,7]
    

**Constraints:**

  * `2 <= n <= 100`
  * `1 <= m <= 100`
  * `rounds.length == m + 1`
  * `1 <= rounds[i] <= n`
  * `rounds[i] != rounds[i + 1]` for `0 <= i < m`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1560_MostVisitedSectorInACircularTrack_test.py`](../../../../../../test/python/arrays/lc_1560_most_visited_sector_in_a_circular_track/Solution1560_MostVisitedSectorInACircularTrack_test.py)

### 🐍 Python 1: Simple Python Solution - Beats 100% — [`Solution1560_MostVisitedSectorInACircularTrack.py`](./Solution1560_MostVisitedSectorInACircularTrack.py)

```python
class Solution1560_MostVisitedSectorInACircularTrack:
    def mostVisited(self, n: int, rounds: list[int]) -> list[int]:
        s, e = rounds[0], rounds[-1]
        return list(range(s, e + 1)) if s <= e else list(range(1, e + 1)) + list(range(s, n + 1))
```
