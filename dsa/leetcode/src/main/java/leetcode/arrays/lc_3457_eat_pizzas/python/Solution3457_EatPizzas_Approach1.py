# Problem: Eat Pizzas!
# Approach: Super Simple Approch ✅ | 100% Beats 🔥 | C++ | Java | Python | Js
# Source: https://leetcode.com/problems/eat-pizzas/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from typing import List

class Solution3457_EatPizzas_Approach1:
    def maxWeight(self, p: List[int]) -> int:
        p.sort()  # 🔢 Sort the pizzas in ascending order 🍕
        n = len(p)
        m = n // 4  # 📆 Total number of days (each day we eat 4 pizzas)
        odd = (m + 1) // 2  # 🔵 Number of odd days
        even = m - odd  # 🟢 Number of even days

        total_weight = 0
        l = n - 1  # 🔙 l points to the last element

        # 🔵 On odd days, we gain the weight of the heaviest pizza in the set of 4
        for _ in range(odd):
            total_weight += p[l]  # 🍕 Pick the largest pizza
            l -= 1  # ⬅ Move left

        # 🟢 On even days, we gain the weight of the second heaviest pizza in the set of 4
        for _ in range(even):
            l -= 1  # ⏩ Skip third largest pizza
            total_weight += p[l]  # 🍕 Gain the weight of the second largest pizza
            l -= 1  # ⬅ Move left again

        return total_weight  # 🔢 Return maximum weight gained 🎯
