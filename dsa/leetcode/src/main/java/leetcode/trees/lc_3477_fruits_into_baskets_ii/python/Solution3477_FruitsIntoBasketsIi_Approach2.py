# Problem: Fruits Into Baskets II
# Approach: 💡🏅100% Runtime Beat 🚀 | 🧩🚀 Greedy Basket Fill | 🧠 Beginner-Friendly | Fruits Into Baskets I✅✅✅
# Source: https://leetcode.com/problems/fruits-into-baskets-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3477_FruitsIntoBasketsIi_Approach2:
    def numOfUnplacedFruits(self, fruits: list[int], baskets: list[int]) -> int:
        n = len(fruits)
        alloted = 0
        for i in range(n):
            for j in range(n):
                if fruits[i] <= baskets[j]:
                    baskets[j] = -1  # mark as used
                    alloted += 1
                    break
        return n - alloted
