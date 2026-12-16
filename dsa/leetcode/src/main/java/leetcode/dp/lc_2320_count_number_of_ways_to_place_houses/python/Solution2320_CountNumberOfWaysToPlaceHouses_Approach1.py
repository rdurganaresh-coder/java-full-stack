# Problem: Count Number of Ways to Place Houses
# Approach: ✅ One Line Solution
# Source: https://leetcode.com/problems/count-number-of-ways-to-place-houses/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2320_CountNumberOfWaysToPlaceHouses_Approach1:
    def countHousePlacements(self, n: int) -> int:
        return pow((f:=cache(lambda i:i>=n or (f(i+1)+f(i+2))%(10**9+7)))(0),2,10**9+7)
