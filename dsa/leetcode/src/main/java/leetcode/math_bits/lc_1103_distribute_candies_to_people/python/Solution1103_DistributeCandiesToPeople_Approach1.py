# Problem: Distribute Candies to People
# Approach: Beats 100% | Closed-Form Triangular Decomposition and Vectorized Arithmetic Progression
# Source: https://leetcode.com/problems/distribute-candies-to-people/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


import math
from typing import List
import numpy as np

class Solution1103_DistributeCandiesToPeople_Approach1:
    def distributeCandies(self, candies: int, num_people: int) -> list[int]:
        k = (math.isqrt(1 + 8 * candies) - 1) // 2
        remainder = candies - k * (k + 1) // 2
        q, r = divmod(k, num_people)

        idx = np.arange(1, num_people + 1, dtype=np.int64)
        ans = q * idx + num_people * q * (q - 1) // 2

        if r > 0:
            ans[:r] += q * num_people + idx[:r]
        if remainder > 0:
            ans[r] += remainder

        return ans.tolist()
