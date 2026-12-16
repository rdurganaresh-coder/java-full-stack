# Problem: Kids With the Greatest Number of Candies
# Approach: Clean ✅ | Simple ✨ | Beats 💯% | Easy to Understand 💡 | Efficient ⚡
# Source: https://leetcode.com/problems/kids-with-the-greatest-number-of-candies/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1431_KidsWithTheGreatestNumberOfCandies_Approach2:
    def kidsWithCandies(self, candies: List[int], extraCandies: int) -> List[bool]:
        length = max(candies)
        l = []
        for i in candies:
            if i + extraCandies >= length:
                l.append(True)
            else:
                l.append(False)
        return l
