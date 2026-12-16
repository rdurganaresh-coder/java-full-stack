# Problem: Kids With the Greatest Number of Candies
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/kids-with-the-greatest-number-of-candies/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1431_KidsWithTheGreatestNumberOfCandies_Approach1(object):
    def kidsWithCandies(self, candies, extraCandies):
        # Find out the greatest number of candies among all the kids.
        maxCandies = max(candies)
        # For each kid, check if they will have greatest number of candies
        # among all the kids.
        result = []
        for i in range(len(candies)):            
            result.append(candies[i] + extraCandies >= maxCandies)
        return result
