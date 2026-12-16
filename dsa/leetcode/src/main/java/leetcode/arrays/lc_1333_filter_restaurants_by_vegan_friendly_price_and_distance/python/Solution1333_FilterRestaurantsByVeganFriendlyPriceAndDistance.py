# Problem: Filter Restaurants by Vegan-Friendly, Price and Distance
# Approach: Optimal Solution in Python (Beats 100%)
# Source: https://leetcode.com/problems/filter-restaurants-by-vegan-friendly-price-and-distance/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1333_FilterRestaurantsByVeganFriendlyPriceAndDistance:
    def filterRestaurants(self, restaurants: List[List[int]], veganFriendly: int, maxPrice: int, maxDistance: int) -> List[int]:

        restaurants_filtered = []

        for restaurant in restaurants:
            if veganFriendly == 1 and restaurant[2] != 1:
                continue

            if restaurant[3] > maxPrice:
                continue

            if restaurant[4] > maxDistance:
                continue

            restaurants_filtered.append([restaurant[1], restaurant[0]]) # [rating, id]

        restaurants_filtered.sort()
        restaurants_filtered.reverse()

        result = []

        for restaurant in restaurants_filtered:
            result.append(restaurant[1])

        return result
