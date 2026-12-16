# Problem: Can You Eat Your Favorite Candy on Your Favorite Day?
# Approach: Simple Python Solution - Beats 100%
# Source: https://leetcode.com/problems/can-you-eat-your-favorite-candy-on-your-favorite-day/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1744_CanYouEatYourFavoriteCandyOnYourFavoriteDay_Approach1:
    def canEat(self, candiesCount: list[int], queries: list[list[int]]) -> list[bool]:
        n = len(candiesCount)
        prefix = [0] * (n + 1)
        for i in range(1, n+1):
            prefix[i] = prefix[i-1] + candiesCount[i-1]
        ans = []
        for fav, day, cap in queries:
            countLessFav = prefix[fav]
            countFav = candiesCount[fav]
            earliestDay = countLessFav // cap
            latestDay = countLessFav + countFav - 1
            ans.append(earliestDay <= day <= latestDay)

        return ans
