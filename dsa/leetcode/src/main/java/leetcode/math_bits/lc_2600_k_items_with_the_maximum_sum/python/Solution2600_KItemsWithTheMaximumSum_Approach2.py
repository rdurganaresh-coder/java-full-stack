# Problem: K Items With the Maximum Sum
# Approach: Simple One Liner Python Solution - Beats 100%
# Source: https://leetcode.com/problems/k-items-with-the-maximum-sum/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2600_KItemsWithTheMaximumSum_Approach2:
    def kItemsWithMaximumSum(self, numOnes: int, numZeros: int, numNegOnes: int, k: int) -> int:
        ans = [1]*numOnes + [0]*numZeros +  [-1]*numNegOnes
        return sum(ans[:k])
