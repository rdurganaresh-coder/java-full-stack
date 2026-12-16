# Problem: Fruits Into Baskets III
# Approach: Most Easily Explained,  NO GPT || Visual Dry Runs to Understand Better || Sqrt Decomposition
# Source: https://leetcode.com/problems/fruits-into-baskets-iii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3479_FruitsIntoBasketsIii_Approach3:
    def numOfUnplacedFruits(self, fruits: List[int], baskets: List[int]) -> int:
        rem = 0
        n = len(baskets)

        for fruit in fruits:
            placed = False

            for i in range(n):
                if fruit <= baskets[i]:
                    baskets[i] = 0
                    placed = True
                    break

            if not placed:
                rem += 1

        return rem
