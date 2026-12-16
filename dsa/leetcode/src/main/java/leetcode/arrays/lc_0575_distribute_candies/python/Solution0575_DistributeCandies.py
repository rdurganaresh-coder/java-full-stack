# Problem: Distribute Candies
# Approach: Simple to understand code with correct variable names | Python3 solution ⚡
# Source: https://leetcode.com/problems/distribute-candies/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0575_DistributeCandies:
    def distributeCandies(self, candyType: List[int]) -> int:
        unique_number_type_of_candies = len(set(candyType))
        candies_allowed_to_eat = len(candyType) // 2
        return min(candies_allowed_to_eat, unique_number_type_of_candies)
