# Problem: Candy
# Approach: CPP/JAVA/PYTHON ||🫅GREEDY ||👍100% BEATS ||😊EASY TO UNDERSTAND
# Source: https://leetcode.com/problems/candy/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0135_Candy_Approach2(object):
    def candy(self, ratings):
        """
        :type ratings: List[int]
        :rtype: int
        """
        n = len(ratings)
        candies = [1] * n  # Step 1: Give each child 1 candy initially

        # Step 2: Left to Right pass
        for i in range(1, n):
            if ratings[i] > ratings[i - 1]:
                candies[i] = candies[i - 1] + 1

        # Step 3: Right to Left pass
        for i in range(n - 2, -1, -1):
            if ratings[i] > ratings[i + 1]:
                candies[i] = max(candies[i], candies[i + 1] + 1)

        # Step 4: Return total candies
        return sum(candies)
