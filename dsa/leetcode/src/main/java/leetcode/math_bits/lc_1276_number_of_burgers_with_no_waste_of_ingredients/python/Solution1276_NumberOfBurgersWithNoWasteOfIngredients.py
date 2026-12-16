# Problem: Number of Burgers with No Waste of Ingredients
# Approach: python3
# Source: https://leetcode.com/problems/number-of-burgers-with-no-waste-of-ingredients/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1276_NumberOfBurgersWithNoWasteOfIngredients:
    def numOfBurgers(self, tomatoSlices, cheeseSlices):
        val1 = tomatoSlices - 2 * cheeseSlices
        val2 = 4 * cheeseSlices - tomatoSlices

        if val1 < 0 or val1 % 2 != 0 or val2 < 0 or val2 % 2 != 0:
            return []

        jumbo = val1 // 2
        small = val2 // 2
        return [jumbo, small]
