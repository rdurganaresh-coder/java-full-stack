[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #2274 — Maximum Consecutive Floors Without Special Floors (Python)

## 📖 Problem Statement

Alice manages a company and has rented some floors of a building as office space. Alice has decided some of these floors should be **special floors** , used for relaxation only.

You are given two integers `bottom` and `top`, which denote that Alice has rented all the floors from `bottom` to `top` (**inclusive**). You are also given the integer array `special`, where `special[i]` denotes a special floor that Alice has designated for relaxation.

Return _the**maximum** number of consecutive floors without a special floor_.

**Example 1:**
    
    
    **Input:** bottom = 2, top = 9, special = [4,6]
    **Output:** 3
    **Explanation:** The following are the ranges (inclusive) of consecutive floors without a special floor:
    - (2, 3) with a total amount of 2 floors.
    - (5, 5) with a total amount of 1 floor.
    - (7, 9) with a total amount of 3 floors.
    Therefore, we return the maximum number which is 3 floors.
    

**Example 2:**
    
    
    **Input:** bottom = 6, top = 8, special = [7,6,8]
    **Output:** 0
    **Explanation:** Every floor rented is a special floor, so we return 0.
    

**Constraints:**

  * `1 <= special.length <= 10^5`
  * `1 <= bottom <= special[i] <= top <= 10^9`
  * All the values of `special` are **unique**.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2274_MaximumConsecutiveFloorsWithoutSpecialFloors_test.py`](../../../../../../test/python/arrays/lc_2274_maximum_consecutive_floors_without_special_floors/Solution2274_MaximumConsecutiveFloorsWithoutSpecialFloors_test.py)

### 🐍 Python 1: ✨SUPER EASY FOR BEGINNERS 👏 — [`Solution2274_MaximumConsecutiveFloorsWithoutSpecialFloors.py`](./Solution2274_MaximumConsecutiveFloorsWithoutSpecialFloors.py)

```python
class Solution2274_MaximumConsecutiveFloorsWithoutSpecialFloors:
    def maxConsecutive(self, bottom: int, top: int, special: List[int]) -> int:


        special.sort()
        lst = []

        # First segment
        if special[0] > bottom:
            lst.append(special[0] - bottom)

        # Gaps between specials
        for i in range(1, len(special)):
            if special[i] - special[i - 1] > 1:
                lst.append(special[i] - special[i - 1] - 1)

        # Last segment
        if special[-1] < top:
            lst.append(top - special[-1])

        return max(lst) if lst else 0





        # Correct approach but time limit exceeded

        # special.sort()
        # temp = set(special)

        # lst = []
        # for i in range(bottom, top+1):
        #     if i in temp:
        #         lst.append('_')
        #     else:
        #         lst.append(i)
        # lst.append('_')

        # print(lst)
        # num = 0
        # temp = 0
        # for i in lst:
        #     if i != '_':
        #         temp += 1
        #     else:
        #         num = max(num, temp)
        #         temp = 0
        # return num
```
