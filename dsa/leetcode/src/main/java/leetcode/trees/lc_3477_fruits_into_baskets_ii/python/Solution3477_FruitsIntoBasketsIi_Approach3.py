# Problem: Fruits Into Baskets II
# Approach: Python3 ||  7 lines, for-else      || T/S: 96% / 88%
# Source: https://leetcode.com/problems/fruits-into-baskets-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3477_FruitsIntoBasketsIi_Approach3:
    def numOfUnplacedFruits(self, fruits: List[int], baskets: List[int]) -> int:

        n, ans = len(baskets), 0

        for fruit in fruits:
            for i in range(n):
                if fruit <= baskets[i]:
                    baskets[i] = 0
                    break

            else: ans += 1

        return ans
