# Problem: Distribute Candies Among Children I
# Approach: 2928. Distribute Candies Among Children I, Time complexity: O(N^2), Space complexity: O(1)
# Source: https://leetcode.com/problems/distribute-candies-among-children-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2928_DistributeCandiesAmongChildrenI_Approach2:
    def distributeCandies(self, n, limit):
        ret_val = 0

        count_candies_1 = 0
        while (count_candies_1 <= limit):
            count_candies_2 = 0
            while (count_candies_2 <= limit):
                count_candies_3 = n - count_candies_1 - count_candies_2
                if (0 <= count_candies_3 <= limit):
                    ret_val += 1
                count_candies_2 += 1
            count_candies_1 += 1

        return ret_val
