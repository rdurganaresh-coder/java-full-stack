# Problem: Can You Eat Your Favorite Candy on Your Favorite Day?
# Approach: Python
# Source: https://leetcode.com/problems/can-you-eat-your-favorite-candy-on-your-favorite-day/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1744_CanYouEatYourFavoriteCandyOnYourFavoriteDay_Approach2:
    def canEat(self, candies: List[int], queries: List[List[int]]) -> List[bool]:
        n = len(candies)
        prefix = [0] * (n+1)
        for i in range(1, n+1):
            prefix[i] = prefix[i-1] + candies[i-1]

        res = []
        for type_, day, cap in queries:
            if prefix[type_] < cap * (day+1) and prefix[type_+1] >= day + 1:
                res.append(True)
            else:
                res.append(False)
            print(day, prefix[type_ + 1], cap)
        return res
